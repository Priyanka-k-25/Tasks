package coreJava.Task_6;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.ThreadContext;

public class RoundSum {

    private static final Logger logger = LogManager.getLogger(RoundSum.class);

    public int roundSum(int a, int b, int c) {
        logger.info("Calculating roundSum for values: {}, {}, {}", a, b, c);

        int result = round10(a) + round10(b) + round10(c);

        logger.debug("Final rounded sum: {}", result);
        return result;
    }

    public int round10(int num) {
        logger.trace("Rounding number: {}", num);

        int remainder = num % 10;
        int roundedValue;

        if (remainder >= 5) {
            roundedValue = num + (10 - remainder);
            logger.info("Rounded UP {} to {}", num, roundedValue);
        } else {
            roundedValue = num - remainder;
            logger.info("Rounded DOWN {} to {}", num, roundedValue);
        }

        return roundedValue;
    }

    public static void main(String[] args) {

        // User-specific logging
        ThreadContext.put("user", "Priyanka");

        RoundSum obj = new RoundSum();

        logger.info("Application started");

        obj.roundSum(16, 17, 18);
        obj.roundSum(12, 13, 14);
        obj.roundSum(6, 4, 4);

        logger.warn("This is a sample WARN message");
        logger.error("This is a sample ERROR message");

        ThreadContext.clearAll();
    }
}
