package io.github.louis.lavalle.controller;

import org.springframework.web.client.RestClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.Map;
import org.springframework.http.MediaType;
import java.util.concurrent.CompletableFuture;
import org.springframework.scheduling.annotation.Async;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import io.github.louis.lavalle.services.NetflixService;
import io.github.louis.lavalle.services.ParallelService;
import io.github.louis.lavalle.services.Parallel2Service;



@RestController
public class NetflixController {
    private final RestClient restClient;
    private final NetflixService netflixService;
    private final ParallelService parallelService;
    private final Parallel2Service parallel2Service;



    public NetflixController(NetflixService netflixService,ParallelService parallelService, Parallel2Service parallel2Service ) {
        this.restClient = RestClient.builder()
            .baseUrl("https://webhook.site")
            .build();
        this.netflixService = netflixService;
        this.parallelService = parallelService;
        this.parallel2Service = parallel2Service;
    }

    @GetMapping("/netflix2")
	public CompletableFuture<String> netflix2(@RequestParam(defaultValue = "World") String name) throws InterruptedException {
        CompletableFuture<String> futureNetflix = netflixService.call(name);
        return futureNetflix;
    }

    @GetMapping("/netflix4")
    //Future: Used to show why asynchronous is useful
    public String netflix4()  throws Exception { 
        parallelService.call();
        return "OK!!!";
    }

    @GetMapping("/netflix5")
    //CompletableFuture: Little exercice to use some methods
    public String netflix5()  throws Exception { 
        parallel2Service.call();
        return "OK!!!";
    }

    @GetMapping("/netflix6")
    //CompletableFuture: Little exercice to use some methods
    public String netflix6()  throws Exception { 
        return parallel2Service.call2();
    }

    @GetMapping("/netflix7")
    //CompletableFuture: Little exercice to use some methods
    public String netflix7()  throws Exception { 
        return parallel2Service.call3();
    }

    @GetMapping("/netflix8")
    //CompletableFuture: Little exercice to use some methods
    public String netflix8()  throws Exception { 
        return parallel2Service.call4();
    }

}

/*
Useful Methods


    CompletableFuture.supplyAsync(() -> callApi());
    CompletableFuture.supplyAsync(() -> callApi(), executor);
    CompletableFuture<Void> f = CompletableFuture.runAsync(() -> doSomething());
    future.thenApply(result -> result.toUpperCase());
    future.thenCompose(result -> callAnotherAsync(result));
    future.thenAccept(result -> System.out.println(result));
    future.thenRun(() -> System.out.println("Done"));
    f1.thenCombine(f2, (r1, r2) -> r1 + r2);
    CompletableFuture.allOf(f1, f2, f3);
    CompletableFuture.anyOf(f1, f2);
    future.exceptionally(ex -> "default");
    future.handle((result, ex) -> {
    if (ex != null) return "fallback";
    return result;
});
future.whenComplete((result, ex) -> {
    if (ex != null) log.error("error");
});
future.orTimeout(2, TimeUnit.SECONDS);
future.completeOnTimeout("fallback", 2, TimeUnit.SECONDS);
}
*/