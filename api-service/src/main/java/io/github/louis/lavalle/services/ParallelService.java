package io.github.louis.lavalle.services;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;
import org.springframework.stereotype.Service;


@Service
public class ParallelService {

    private final ExecutorService executor;

    public ParallelService() {
        this.executor = Executors.newFixedThreadPool(5);
    }

    public String callApi() throws InterruptedException {
        Thread.sleep(1000);
        return "OK";
    }

    public void sequentialCalls() throws InterruptedException {
        long start = System.currentTimeMillis();

        for (int i = 0; i < 50; i++) {
            callApi();
        }

        long end = System.currentTimeMillis();
        System.out.println("Sequential time: " + (end - start) + " ms");
    }

    public void parallelCalls() throws InterruptedException, ExecutionException {
        long start = System.currentTimeMillis();
        List<Future<String>> futures = new ArrayList<>();
        for (int i = 0; i < 50; i++) {
            futures.add(executor.submit(() -> callApi()));
        }
        for (Future<String> future : futures) {
            future.get();
        }
        long end = System.currentTimeMillis();
        System.out.println("Parallel time: " + (end - start) + " ms");
    }

    public void shutdown() {
        executor.shutdown();
    }

    public void call() throws Exception {
        ParallelService service = new ParallelService();

        service.sequentialCalls();
        service.parallelCalls();

        service.shutdown();
    }
}