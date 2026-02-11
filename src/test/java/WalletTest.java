import org.example.Wallet;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class WalletTest {

//    @Test
//    void testWalletInitialization() {
//        Wallet wallet = new Wallet();
//        assertNotNull(wallet.getCards());
//        assertNotNull(wallet.getCashList());
//
//        assertTrue(wallet.getCards().isEmpty());
//        assertTrue(wallet.getCashList().isEmpty());
//        assertNull(wallet.getOwner());
//    }

    @Test
    void testSetGetOwner() {
        Wallet wallet = new Wallet();
        wallet.setOwner("Hanan");
        assertEquals("Hanan", wallet.getOwner());
    }

    @Test
    void testCardCreation() {
        Wallet.Card card = new Wallet.Card("VISA Platinum");
        assertEquals("VISA Platinum", card.getCardName());
    }

    @Test
    void testAddCard() {
        Wallet wallet = new Wallet();
        Wallet.Card card = new Wallet.Card("BNI TAPLUS");

        wallet.addCard(card);

        assertEquals(1, wallet.getCards().size());
        assertTrue(wallet.getCards().contains(card));
    }

    @Test
    void testRemoveCard() {
        Wallet wallet = new Wallet();
        Wallet.Card card1 = new Wallet.Card("Mandiri Debit");
        Wallet.Card card2 = new Wallet.Card("BCA Credit");

        wallet.addCard(card1);
        wallet.addCard(card2);

        wallet.removeCard(card1);

        assertEquals(1, wallet.getCards().size());
        assertFalse(wallet.getCards().contains(card1));
        assertTrue(wallet.getCards().contains(card2));
    }

    @Test
    void testAddCashAndTotal() {
        Wallet wallet = new Wallet();
        wallet.addCash(50000);
        wallet.addCash(20000);

        assertEquals(70000, wallet.getTotalCash());
        assertEquals(2, wallet.getCashList().size());
    }

    @Test
    void testAddCashFail() {
        Wallet wallet = new Wallet();
        assertThrows(IllegalArgumentException.class, () -> wallet.addCash(0));
        assertThrows(IllegalArgumentException.class, () -> wallet.addCash(-5000));
    }

    @Test
    void testWithdrawCashSuccess() {
        Wallet wallet = new Wallet();
        wallet.addCash(50000); // Lembar 1
        wallet.addCash(20000); // Lembar 2
        wallet.addCash(50000); // Lembar 3

        // Ambil salah satu lembar 50.000
        wallet.withdrawCash(50000);

        assertEquals(70000, wallet.getTotalCash()); // Sisa 50k + 20k
        assertEquals(2, wallet.getCashList().size());
    }

    @Test
    void testWithdrawCashFail() {
        Wallet wallet = new Wallet();
        wallet.addCash(50000);
        
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            wallet.withdrawCash(20000);
        });

        assertEquals("Pecahan tidak tersedia", exception.getMessage());
    }
}