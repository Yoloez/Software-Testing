import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.example.Calculator;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class KalkulatorTest {

    private static Stream<Arguments> provideParameters(){
        return Stream.of(
                Arguments.of("2", "4", "6"),
                Arguments.of("1", "2", "3"),
                Arguments.of("100", "200", "300")
        );
    }

    @ParameterizedTest(name = "Eksekusi ke - {index}, nilai: {arguments}")
    @ValueSource(ints = {2, 4, 6})
    void cekEven(int param){
        Calculator kalkulator = new Calculator();
        assertTrue(kalkulator.cekEven(param));
    }

//    @ParameterizedTest
//    @CsvSource({"2, 4, 6",
//            "1, 2, 3",
//            "100, 200, 300"
//    })

    @ParameterizedTest
    @MethodSource("provideParameters")
    void tambahParameterized(int a, int b, int expected){
        Calculator kalkulator = new Calculator();

        kalkulator.setAngka1(a);
        kalkulator.setAngka2(b);
        int actual = kalkulator.penjumlahan();
        assertEquals(expected, actual);
    }


}
