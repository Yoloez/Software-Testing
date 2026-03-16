//package org.example;

import org.example.Wallet;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class WalletTest {

    private Wallet wallet;
    private Wallet.Card defaultCard;

    @BeforeAll
    void initAll(){
        defaultCard = new Wallet.Card("KTM");
    }

    @BeforeEach
    void initMethod() {
        wallet = new Wallet();
        wallet.setOwner("Hanan");
        wallet.addCard(defaultCard);
    }

    @AfterAll
    void cleanClass() {
        wallet = null;
        defaultCard = null;
    }

    @Nested
    class DepositTests {
        @BeforeEach
        void setUpDeposit() {
            System.out.println("uang awal sudah 0");
        }

        @Test
        @DisplayName("Test deposit menambah total saldo")
        void testDepositSuccess() {
            assertEquals(0, wallet.getTotalCash(), "Saldo awal harus 0");
            wallet.addCash(25000);
            assertEquals(25000, wallet.getTotalCash(), "Saldo harus menjadi 25000");
        }
    }

    @Nested
    @DisplayName("Skenario: Withdraw Cash")
    class WithdrawTests {
        @BeforeEach
        void setUpWithdraw() {
            wallet.addCash(100000);
        }

        @Test
        void testWithdrawPartial() {
            assertEquals(100000, wallet.getTotalCash(), "Saldo awal harus 100000");
            wallet.withdrawCash(40000);
            assertEquals(60000, wallet.getTotalCash(), "Saldo harus tersisa 60000");
        }

        @Test
        @DisplayName("Test withdraw menarik seluruh uang")
        void testWithdrawAll() {
            wallet.withdrawCash(100000);
            assertEquals(0, wallet.getTotalCash(), "Saldo harus habis (0)");
        }
    }


    // --- DAFTAR TEST BERDASARKAN URUTAN (@Order) ---

    @Test
    @Order(1)
    @DisplayName("Test 1: Cek dan Ubah Owner Wallet")
    void testOwner() {
        System.out.println("-> Eksekusi Test 1: testOwner");

        // Verifikasi baseline
        assertEquals("Hanan", wallet.getOwner(), "Owner awal harus Hanan");

        // Action & Verifikasi
        wallet.setOwner("Budi");
        assertEquals("Budi", wallet.getOwner(), "Owner harus berubah menjadi Budi");
    }

    @Test
    @Order(2)
    @DisplayName("Test 2: Tambah Uang (Add Cash)")
    void testAddCash() {
        System.out.println("-> Eksekusi Test 2: testAddCash");

        // Verifikasi baseline
        assertEquals(50000, wallet.getTotalCash(), "Uang awal harus 50000");

        // Action: Tambah 20000
        wallet.addCash(20000);

        // Verifikasi
        assertEquals(70000, wallet.getTotalCash(), "Total uang harus 70000");
        assertEquals(2, wallet.getCashList().size(), "Harus ada 2 lembar uang di dalam list");
    }

    @Test
    @Order(3)
    @DisplayName("Test 3: Tarik Uang (Withdraw Cash)")
    void testWithdrawCash() {
        System.out.println("-> Eksekusi Test 3: testWithdrawCash");

        // Action: Tarik uang 50000 yang ada dari baseline
        wallet.withdrawCash(50000);

        // Verifikasi
        assertEquals(0, wallet.getTotalCash(), "Uang harus 0 setelah ditarik semua");
        assertTrue(wallet.getCashList().isEmpty(), "List uang harus kosong");
    }

    @Test
    @Order(4)
    @DisplayName("Test 4: Tambah dan Hapus Kartu (Card Operations)")
    void testCardOperations() {
        System.out.println("-> Eksekusi Test 4: testCardOperations");

        // Verifikasi baseline
        assertEquals(1, wallet.getCards().size(), "Harus ada 1 kartu awal");

        // Action 1: Tambah kartu baru
        Wallet.Card simCard = new Wallet.Card("SIM");
        wallet.addCard(simCard);
        assertEquals(2, wallet.getCards().size(), "Harus ada 2 kartu setelah ditambah");

        // Action 2: Hapus kartu default (KTP)
        wallet.removeCard(defaultCard);

        // Verifikasi Akhir
        assertEquals(1, wallet.getCards().size(), "Harus tersisa 1 kartu");
        assertFalse(wallet.getCards().contains(defaultCard), "Kartu KTP seharusnya sudah terhapus");
        assertTrue(wallet.getCards().contains(simCard), "Kartu SIM harus masih ada");
    }
}