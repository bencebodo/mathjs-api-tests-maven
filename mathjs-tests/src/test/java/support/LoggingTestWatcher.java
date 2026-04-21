package support;

import org.junit.jupiter.api.extension.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Optional;


public class LoggingTestWatcher implements TestWatcher, AfterEachCallback{
    private static final Logger logger = LoggerFactory.getLogger(LoggingTestWatcher.class);

    @Override
    public void afterEach(ExtensionContext context) {
        logger.debug("Test '{}' finished execution.", context.getDisplayName());
    }

    @Override
    public void testSuccessful(ExtensionContext context){
        String testName = context.getDisplayName();
        logger.info("[PASS] Test '{}' passed successfully.}", testName);
        logger.debug("Test '{}' finished execution.", testName);
    }

    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {
        String testName = context.getDisplayName();
        logger.error("[Fail] Test '{}' failed. Error: {}", testName, cause.getMessage());
        logger.debug("Test '{}' finished execution.", testName);
    }

    @Override
    public void testDisabled(ExtensionContext context, Optional<String> reason) {
        logger.info("[Disabled] Test '{}' is disabled.", context.getDisplayName());
    }
}
