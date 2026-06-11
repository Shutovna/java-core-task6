public class Main {
    public static void main(String[] args) {
        DataAggregator aggregator = new DataAggregator();
        long start = System.currentTimeMillis();

        // Запускаем сбор данных (основной поток не блокируется до вызова join внутри метода)
        ProductInfo product = aggregator.aggregateProductInfo("Ноутбук");

        long elapsed = System.currentTimeMillis() - start;
        System.out.println(product);
        System.out.println("Время выполнения: " + elapsed + " мс");
    }
}