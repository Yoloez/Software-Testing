//package org.example;

import org.example.Course;
import org.example.Student;
import org.junit.jupiter.api.*;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class ElokTest {

    private Course course;
    private List<Student> students;
    private Student hanan;

    // 1. INITCLASS: Dijalankan SEKALI sebelum semua test dimulai
    // 1. INITCLASS: Dijalankan SEKALI sebelum semua test dimulai
    @BeforeAll
    void initClass() {
        System.out.println("--- @BeforeAll (initclass): Membuat Object Course & List Student Kosong ---");
        course = new Course("CS101", "Pemrograman Java");
        students = new ArrayList<>();
    }

    // 2. INITMETHOD: Dijalankan SEBELUM setiap @Test
    @BeforeEach
    void initMethod() {
        System.out.println("\n@BeforeEach (initmethod): Setup Student awal");

        // Membersihkan list agar selalu mulai dari keadaan bersih setiap test berjalan
        students.clear();
        // Membuat 1 objek student
        hanan = new Student("1", "Hanan");
        // Menambahkan student tersebut ke dalam list
        students.add(hanan);
        course.enrollStudent(students.getFirst());
    }

    // 3. CLEAN METHOD (BARU): Dijalankan SETELAH setiap @Test selesai
    @AfterEach
    void cleanMethod() {
        System.out.println("@AfterEach (clean method): Menghapus/Clear semua student dari Course");
        // Mengosongkan list student agar tidak ada "sampah" untuk test berikutnya
        course.clearAllStudents();
    }

    // 4. CLEAN CLASS: Dijalankan SEKALI setelah semua test selesai
    @AfterAll
    void cleanClass() {
        System.out.println("--- @AfterAll (clean class): Menghapus Object Course ---");
        course = null;
        students = null;
    }

    // 5. TEST METHOD 1: Test Enroll
    @Test
    @DisplayName("Test 1: Enroll Student dan Verifikasi Jumlah")
    void testEnrollStudent() {
        System.out.println("-> Eksekusi Test 1: Enroll");
        Student siti = new Student("2", "siti");

        // Memastikan state awal dari @BeforeEach berhasil (ada 1 student)
        assertEquals(1, course.getStudentCount(), "Harus ada 1 student awal");
        // Action: Menambahkan siswa kedua (Siti)
        course.enrollStudent(siti);
        // Verifikasi: Jumlah harus menjadi 2
        assertEquals(2, course.getStudentCount(), "Jumlah student harus menjadi 2 setelah enroll");
        assertTrue(course.isStudentEnrolled(siti), "Siti harus terdaftar di course");
    }

    // 6. TEST METHOD 2: Test Unenroll
    @Test
    @DisplayName("Test 2: Unenroll Student dan Verifikasi Jumlah")
    void testUnenrollStudent() {
        System.out.println("-> Eksekusi Test 2: Unenroll");

        // Memastikan state awal dari @BeforeEach berhasil (ada 1 student)
        assertEquals(1, course.getStudentCount(), "Harus ada 1 student awal");
        course.unenrollStudent(hanan);

        // Verifikasi: Jumlah harus menjadi 0
        assertEquals(0, course.getStudentCount(), "Jumlah student harus menjadi 0 setelah unenroll");
        assertFalse(course.isStudentEnrolled(hanan), "Banu seharusnya sudah tidak terdaftar");
    }
}