
import org.example.Owner;
import org.example.Wallet;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;
import org.junit.jupiter.api.extension.ExtensionContext;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class WalletTest {

    private Wallet wallet;

    @BeforeEach
    void setUp() {
        wallet = new Wallet();
    }

    @ParameterizedTest
    @ValueSource(ints = {10000, 20000, 50000, 100000})
    void testAddCashValid(int amount) {
        wallet.addCash(amount);
        assertEquals(amount, wallet.getTotalCash(), "Total uang harus sama dengan nominal yang dimasukkan");
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -10000, -50000})
    void testAddCashInvalid(int amount) {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            wallet.addCash(amount);
        });
        assertEquals("Nominal harus lebih dari 0", exception.getMessage());
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/valid_data.csv", numLinesToSkip = 1)
    void testWithdrawCashValid(int deposit, int withdraw, int expectedTotal) {
        wallet.addCash(deposit);
        if (withdraw > 0) {
            try {
                wallet.withdrawCash(withdraw);
            } catch (IllegalArgumentException e) {
                System.out.println("Pecahan tidak tersedia di Wallet untuk: " + withdraw);
            }
        }
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/invalid_data.csv", numLinesToSkip = 1)
    @DisplayName("Test Withdraw Cash - Data Invalid (CSV)")
    void testWithdrawCashInvalid(int initialDeposit, int withdraw, String exceptionType) {
        if (initialDeposit > 0) {
            wallet.addCash(initialDeposit);
        }
        Class<? extends Exception> expectedException;
        if ("InsufficientFundsException".equals(exceptionType)) {
            expectedException = org.example.InsufficientFundsException.class;
        } else {
            expectedException = IllegalArgumentException.class;
        }
        assertThrows(expectedException, () -> wallet.withdrawCash(withdraw));
    }

    static Stream<Owner> ownerProvider() {
        return Stream.of(
                new Owner("101", "Hanan", "hanan@mail.com"),
                new Owner("102", "Budi", "budi@mail.com")
        );
    }

    @ParameterizedTest
    @MethodSource("ownerProvider")
    @DisplayName("Test setOwner menggunakan @MethodSource")
    void testSetOwnerWithMethodSource(Owner testOwner) {
        wallet.setOwner(testOwner);
        assertEquals(testOwner, wallet.getOwner());
        assertEquals(testOwner.getName(), wallet.getOwner().getName());
        assertEquals(testOwner.getEmail(), wallet.getOwner().getEmail());
    }

    static class OwnerArgumentsProvider implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
            return Stream.of(
                    Arguments.of(new Owner("201", "Cici", "cici@mail.com")),
                    Arguments.of(new Owner("202", "Doni", "doni@mail.com"))
            );
        }
    }
    @ParameterizedTest
    @ArgumentsSource(OwnerArgumentsProvider.class)
    @DisplayName("Test setOwner menggunakan ArgumentsProvider")
    void testSetOwnerWithArgumentsProvider(Owner testOwner) {
        wallet.setOwner(testOwner);
        assertNotNull(wallet.getOwner());
        assertEquals(testOwner.getId(), wallet.getOwner().getId());
        assertEquals(testOwner.getEmail(), wallet.getOwner().getEmail());
    }
}