import java.util.Random;
import java.util.concurrent.CompletableFuture;

class DataAggregator {
    private final Random random = new Random();

    private double fetchPrice(String productName) {
        simulateDelayAndError();
        return 899.99;
    }

    private String fetchDescription(String productName) {
        simulateDelayAndError();
        return "Отличный ноутбук с высокой производительностью";
    }

    private double fetchRating(String productName) {
        simulateDelayAndError();
        return 4.7;
    }

    private void simulateDelayAndError() {
        try {
            int delay = 1000 + random.nextInt(2000); // 1-3 секунды
            Thread.sleep(delay);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Interrupted", e);
        }

        if (random.nextDouble() < 0.2) {
            throw new RuntimeException("Сервис временно недоступен");
        }
    }

    public ProductInfo aggregateProductInfo(String productName) {
        CompletableFuture<Double> priceFuture = CompletableFuture
                .supplyAsync(() -> fetchPrice(productName))
                .exceptionally(ex -> 0.0);

        CompletableFuture<String> descFuture = CompletableFuture
                .supplyAsync(() -> fetchDescription(productName))
                .exceptionally(ex -> "Нет данных");

        CompletableFuture<Double> ratingFuture = CompletableFuture
                .supplyAsync(() -> fetchRating(productName))
                .exceptionally(ex -> 0.0);

        // Ожидаем завершения всех задач и объединяем результаты
        CompletableFuture<ProductInfo> combined = CompletableFuture
                .allOf(priceFuture, descFuture, ratingFuture)
                .thenApply(v -> new ProductInfo(
                        productName,
                        priceFuture.join(),
                        descFuture.join(),
                        ratingFuture.join()
                ));

        return combined.join();
    }
}