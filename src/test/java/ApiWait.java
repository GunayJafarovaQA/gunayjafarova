package utils;

import java.time.Duration;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class ApiWait {

    public static <T> T until(Supplier<T> requestSupplier, Predicate<T> condition, Duration timeout) {
        long deadline = System.currentTimeMillis() + timeout.toMillis();
        T last = null;

        while (System.currentTimeMillis() < deadline) {
            last = requestSupplier.get();
            if (condition.test(last)) {
                return last;
            }
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        return last;
    }
}