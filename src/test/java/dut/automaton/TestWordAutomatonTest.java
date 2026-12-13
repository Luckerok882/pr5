package dut.automaton;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class TestWordAutomatonTest {

    private final TestWordAutomaton automaton = new TestWordAutomaton();

    @ParameterizedTest(name = "\"{0}\" -> {1}")
    @CsvSource({
            // приклади з завдання
            "abcTESTabc, F",
            "abcTES, 3",
            // слово є в рядку
            "TEST, F",
            "TESTabc, F",
            "abcTEST, F",
            "TESTTEST, F",
            "TESTxxxT, F",
            "TEXTEST, F",
            "TESTEST, F",
            // рядок закінчується на частину слова
            "T, 1",
            "TE, 2",
            "TES, 3",
            "abcT, 1",
            "abcTE, 2",
            "TEXT, 1",
            // слова немає
            "'', S",
            "abc, S",
            "test, S",
            "TESt, S",
            "TEX, S",
            "TESX, S",
            "T E S T!, S",
    })
    public void testRun(String input, String expected) {
        Assertions.assertEquals(expected, automaton.run(input).getLabel());
    }

    // завдання 3*: за початковою схемою автомат на цих рядках не доходив до F,
    // бо при помилці переходив в S і "губив" літеру T, з якої могло початися нове слово
    @ParameterizedTest(name = "\"{0}\" -> {1}")
    @CsvSource({
            "TTEST, F",
            "TETEST, F",
            "abcTTESTabc, F",
            "TTESTT, F",
            "TT, 1",
            "TET, 1",
            "TETE, 2",
    })
    public void testRepeatedT(String input, String expected) {
        Assertions.assertEquals(expected, automaton.run(input).getLabel());
    }

    @Test
    public void testNullInput() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> automaton.run(null));
    }
}
