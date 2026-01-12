package com.heithered.thread.creation.example2;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class MultiExecutor {

    public static void main(String[] args) {

        List<Runnable> tasks = new ArrayList<>();
        MultiExecutor executor = new MultiExecutor(tasks);

        executor.executeAll();
    }

    // Add any necessary member variables here
    private final List<Runnable> tasks;

    public static class Task implements Runnable {

        /**
         * Runs this operation.
         */
        @Override
        public void run() {
            System.out.println("executing task");
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /*
     * @param tasks to executed concurrently
     */
    public MultiExecutor(List<Runnable> tasks) {
        // Complete your code here
        this.tasks = tasks;
        for (int i = 0; i < 100; i++) {
            tasks.add(new Task());
        }
    }

    /**
     * Starts and executes all the tasks concurrently
     */
    public void executeAll() {
        // complete your code here
        for (Runnable task : tasks) {
            Thread thread = new Thread(task);
            thread.start();
        }
    }
}