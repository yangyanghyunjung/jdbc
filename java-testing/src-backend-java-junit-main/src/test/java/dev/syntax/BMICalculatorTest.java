package dev.syntax;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import static org.junit.jupiter.api.Assertions.*;

class BMICalculatorTest {

    @Test
    @DisplayName("전달된 파라미터의 값이 다이어트가 추천되는 정도일 경우, True를 반환한다.")
    void 전달된_파라미터의_값이() {
        // Given
        double weight = 89.0;
        double height = 1.72;

        // When
        boolean recommended = BMICalculator.isDietRecommended(weight, height);

        // Then
        assertTrue(recommended); // recommended값이 true일 것이다.
    }

    @Test
    @DisplayName("전달된 파라미터 중 키가 0일 경우, ArithmeticException을 던진다.")
    void should_ThrowArithmeticException_When_HeightZero() {
        // given
        double weight = 50.0;
        double height = 0.0;

        // when
        Executable executable = () -> BMICalculator.isDietRecommended(weight, height);

        // then
        // 예외를 던지는지? 테스트
        assertThrows(ArithmeticException.class, executable);

    }

    // findCoderWithWortBMI() 메서드 테스트
    @Test
    @DisplayName("코더 목록이 비어있지 않을 경우, Worst BMI를 가진 코더를 반환한다.")
    void should_ReturnCoderWithWorstBMI_When_CoderListNotEmty() {
        // given
        List<Coder> coders = new ArrayList<>();
        coders.add(new Coder(1.80, 60.0));
        coders.add(new Coder(1.82, 98.0));
        coders.add(new Coder(1.82, 64.7));

        // when
        Coder coderWorstBMI = BMICalculator.findCoderWithWorstBMI(coders);
//        assertEquals(1.82, coderWorstBMI.getHeight());
//        assertEquals(98.0, coderWorstBMI.getWeight()); // 테스트 실행 X

        // 2개 이상의 단정문 테스트
        assertAll(() -> assertEquals(1.82, coderWorstBMI.getHeight()),
                  () ->assertEquals(98.0, coderWorstBMI.getWeight()));
    }

    // getBMIScores() 테스트
    @Test
    @DisplayName("getBMIScores()에 빈 배열이 전달되지 않을 경우, 정확한 BMI 점수 배열이 반환된다.")
    void should_ReturnCorrectBMIScoreArray_When_CoderListNotEmpty() {
        // given
        List<Coder> coders = new ArrayList<>();
        coders.add(new Coder(1.80, 60.0));
        coders.add(new Coder(1.82, 98.0));
        coders.add(new Coder(1.82, 64.7));

        double[] expected = { 18.52, 29.59, 19.53 };

        // when
        double[] bmiScores = BMICalculator.getBMIScores(coders);

        assertArrayEquals(expected, bmiScores);

    }

}
