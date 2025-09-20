package multithreading.executor_service;

public class RunnableTask implements Runnable{
    @Override
    public void run() {
        System.out.println("Task4 : "+Thread.currentThread().getName());
        System.out.println("This is execution of Task4");
    }
}
