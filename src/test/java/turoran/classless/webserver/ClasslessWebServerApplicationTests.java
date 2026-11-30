package turoran.classless.webserver;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

// Needs a real prod application.yml (MySQL, SQLite, Garage). CI has none, so this
// integration test only runs when CLASSLESS_IT=1 is set on a configured machine.
@EnabledIfEnvironmentVariable(named = "CLASSLESS_IT", matches = "1")
@SpringBootTest
@ActiveProfiles("prod")
class ClasslessWebServerApplicationTests {

    @Test
    void contextLoads() {
    }

}
