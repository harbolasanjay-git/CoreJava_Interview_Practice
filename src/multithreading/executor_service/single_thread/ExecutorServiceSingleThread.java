package multithreading.executor_service.single_thread;

import multithreading.executor_service.RunnableTask;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorServiceSingleThread {
    public static void main(String[] args) {

        try(ExecutorService executor = Executors.newSingleThreadExecutor()) {

            Runnable task1 = () -> {
                System.out.println("Task1 : " +Thread.currentThread().getName());
                System.out.println("This is execution of Task1");
            };
            Runnable task2 = () -> {
                System.out.println("Task2 : " +Thread.currentThread().getName());
                System.out.println("This is execution of Task2");
            };
            Runnable task3 = () -> {
                System.out.println("Task3 : " +Thread.currentThread().getName());
                System.out.println("This is execution of Task3");
            };

            executor.submit(task1);
            executor.submit(task2);
            executor.submit(task3);
            executor.submit(new RunnableTask());
        }finally {
            System.out.println("Finally block executed successfully!");
        }
    }
}
