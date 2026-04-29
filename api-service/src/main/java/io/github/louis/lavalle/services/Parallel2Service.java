package io.github.louis.lavalle.services;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;
import org.springframework.stereotype.Service;


@Service
public class Parallel2Service {

    private final ExecutorService executor;

    public Parallel2Service() {
        this.executor = Executors.newFixedThreadPool(5);
    }

    public void callUser() throws InterruptedException {
        Thread.sleep(1000);
    }

    public void callOrders() throws InterruptedException {
        Thread.sleep(1000);
    }

    public void callPayment() throws InterruptedException {
        Thread.sleep(1000);
    }

    public String callUser2() throws InterruptedException {
        Thread.sleep(1000);
        return "USER";
    }

    public String callViewer2() throws InterruptedException {
        Thread.sleep(1000);
        return "VIEWER";
    }


    public String callOrders2(String user) throws InterruptedException {
        Thread.sleep(1000);
        return "ORDERS OF " + user;
    }


    public String marryCouple(String user, String viewer) {
         return user + " AND " + viewer;
    }

    public void call() throws Exception {        
        CompletableFuture<Void> futureUser = CompletableFuture.runAsync(() -> {try {this.callUser();} catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }, executor);
        CompletableFuture<Void> futureOrders =  CompletableFuture.runAsync(() -> {try {this.callOrders();} catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }, executor);
        CompletableFuture<Void> futurePayment = CompletableFuture.runAsync(() -> {try {this.callPayment();} catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }, executor);
        CompletableFuture<Void> futureAllRequests = CompletableFuture.allOf(futureUser,futureOrders,futurePayment);
        futureAllRequests.orTimeout(2, TimeUnit.SECONDS).exceptionally(ex -> null).join();
    }

    public String call2() throws Exception { 
        //Apply       
        CompletableFuture<String> futureUser = CompletableFuture.supplyAsync(() -> {try {return this.callUser2();} catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }, executor);
    return (futureUser.thenApply(user -> {return (user + " IS HERE!");}).join());
    }

    public String call3() throws Exception { 
        //Compose       
        CompletableFuture<String> futureUser = CompletableFuture.supplyAsync(() -> {try {return this.callUser2();} catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }, executor);
    CompletableFuture<String> futureOrders = futureUser.thenCompose(user -> CompletableFuture.supplyAsync(() -> {try {
        return callOrders2(user);} catch(InterruptedException e) {
            throw new RuntimeException(e);
        }}));
    return (futureOrders.join());
    }

    public String call4() throws Exception { 
        //Combine      
        CompletableFuture<String> futureUser = CompletableFuture.supplyAsync(() -> {try {return this.callUser2();} catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }, executor);
        CompletableFuture<String> futureViewer = CompletableFuture.supplyAsync(() -> {try {return this.callViewer2();} catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }, executor);
    CompletableFuture<String> futureCouple = futureUser.thenCombine(futureViewer, (user,viewer) ->
    {return marryCouple(user,viewer);});
    return (futureCouple.join());
    }
}