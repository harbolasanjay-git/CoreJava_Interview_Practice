package multithreading.executor_service.fixed_thread;

import multithreading.executor_service.RunnableTask;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorServiceFixedThreadPool {
    public static void main(String[] args) {

        try(ExecutorService executor = Executors.newFixedThreadPool(3)) {

            Runnable Task1 = () -> {
                System.out.println("Task1 : " + Thread.currentThread().getName());
                System.out.println("This is execution of Task1..");
            };

            Runnable Task2 = () -> {
                System.out.println("Task2 : " + Thread.currentThread().getName());
                System.out.println("This is execution of Task2..");
            };

            Runnable Task3 = () -> {
                System.out.println("Task3 : " + Thread.currentThread().getName());
                System.out.println("This is execution of Task3..");
            };

            executor.submit(Task1);
            executor.submit(Task2);
            executor.submit(Task3);
            executor.submit(new RunnableTask());
        }finally {
            System.out.println("Finally block executed successfully!!!");
        }
    }
}
