package com.example.fsm;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class TestFSMTest {

    @ParameterizedTest
    @CsvSource({
            "'abcTESTabc', F",
            "'abcTES', S3",
            "'TEST', F",
            "'TE', S2",
            "'', S0"
    })
    void testFSM(String input, State expected) {
        assertEquals(expected, TestFSM.process(input));
    }

    @ParameterizedTest
    @CsvSource({
            "'TTEST', F",
            "'TETEST', F",
            "'TTTEST', F",
            "'TEEST', S0",
            "'TEST', F",
            "'TETES', S3"
    })
    void testFSMFixed(String input, State expected) {
        assertEquals(expected, TestFSM.processFixed(input));
    }
}
