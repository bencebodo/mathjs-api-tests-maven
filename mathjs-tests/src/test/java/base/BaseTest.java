package base;

import interfaces.MathService;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExtendWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import support.LoggingTestWatcher;
import support.TestDependecies;

@ExtendWith(LoggingTestWatcher.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public abstract class BaseTest {
    protected static final Logger logger = LoggerFactory.getLogger(BaseTest.class);
    protected MathService mathService;

    @BeforeAll
    public void init() {
        logger.info("Initializing Test Dependencies...");
        this.mathService = TestDependecies.getMathService();
    }

    @AfterAll
    public void destroy() {

        logger.info("Destroying Test Dependencies...");
    }
}
