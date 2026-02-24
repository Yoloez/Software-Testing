//package org.example;

import org.example.Wallet;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class) // Wajib ditambahkan agar @Order berfungsi
class WalletTest {

    private static Wallet wallet;
    private static Wallet.Card defaultCard;

    // 1. INITCLASS: Dijalankan SEKALI sebelum semua test dimulai
    @BeforeAll
    void initClass() {
        System.out.println("--- @BeforeAll: Inisialisasi Environment ---");
        // Kita biarkan kosong atau isi dengan setup global jika ada
    }

    // 2. INITMETHOD: Dijalankan SEBELUM setiap @Test
    @BeforeEach
    void initMethod() {
        System.out.println("\n@BeforeEach: Setup Wallet awal");

        // Memastikan Wallet selalu baru dan bersih untuk setiap test
        wallet = new Wallet();
        wallet.setOwner("Hanan");

        // Menambahkan 1 kartu sebagai baseline
        defaultCard = new Wallet.Card("KTP");
        wallet.addCard(defaultCard);

        // Menambahkan uang 50000 sebagai baseline
        wallet.addCash(50000);
    }

    // 3. CLEAN METHOD: Dijalankan SETELAH setiap @Test selesai
    @AfterEach
    void cleanMethod() {
        System.out.println("@AfterEach: Pembersihan pasca-test");
        // Karena Wallet akan di-recreate di @BeforeEach,
        // kita tidak perlu melakukan clear manual di sini.
    }

    // 4. CLEAN CLASS: Dijalankan SEKALI setelah semua test selesai
    @AfterAll
    void cleanClass() {
        System.out.println("--- @AfterAll: Menghapus referensi Object ---");
        wallet = null;
        defaultCard = null;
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