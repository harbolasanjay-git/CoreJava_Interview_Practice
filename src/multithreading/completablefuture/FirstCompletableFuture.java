package multithreading.completablefuture;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;

public class FirstCompletableFuture {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        CompletableFuture<String> future1 = CompletableFuture.supplyAsync(()-> "Hello World1!");
        CompletableFuture<String> future2 = CompletableFuture.supplyAsync(()-> "Hello World2!");
        CompletableFuture<String> future3 = CompletableFuture.supplyAsync(()-> "Hello World3!");
        CompletableFuture<String> future4 = CompletableFuture.supplyAsync(()-> "Hello World4!");

        CompletableFuture<String> finalString = future1.thenCombine(future2,(s1,s2)->s1.toUpperCase() +" 12 "+s2)
                .thenCombineAsync(future3,(s1,s2)->s1 +" 23 "+s2)
                .thenCombineAsync(future4,(s1,s2)->s1 +" 34 "+s2);
        System.out.println("Result : "+finalString.get());
    }
}
