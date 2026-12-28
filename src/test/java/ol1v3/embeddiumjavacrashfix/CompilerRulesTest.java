package ol1v3.embeddiumjavacrashfix;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class CompilerRulesTest {
    @ParameterizedTest
    @CsvSource({"17.0.13, false", "17.0.14, true", "17.0.15+6-LTS, true", "17.0.21.1+2, true", "21.0.5, false",
        "21.0.7, true", "22.0.1, false", "23.0.2, false", "24.0.1, false", "24.0.2, false", "25.0.1, false", "26, false"})
    void affectedVersions(String version, boolean affected) {
        assertEquals(affected, CompilerRules.affected(Runtime.Version.parse(version)));
    }

    @Test
    void javaAcceptsTheRules() throws Exception {
        assertTrue(CompilerRules.apply().startsWith("2 "));
    }
}
