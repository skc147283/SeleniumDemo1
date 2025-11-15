package runners;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RunCucumberCliTest {
    @Test
    public void runCucumberFeatures() {
        String[] argv = new String[]{
                "-g", "steps",
                "-g", "hooks",
                "src/test/resources/features/login_logout.feature",
                "--plugin", "pretty",
                "--plugin", "html:build/reports/cucumber"
        };
        byte exitStatus = io.cucumber.core.cli.Main.run(argv, Thread.currentThread().getContextClassLoader());
        // exitStatus 0 means success; assert to surface failures in Gradle
        assertEquals((byte) 0, exitStatus, "Cucumber tests failed (exit status != 0)");
    }
}
