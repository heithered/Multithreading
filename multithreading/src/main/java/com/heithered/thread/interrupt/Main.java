package com.heithered.thread.interrupt;

import java.time.Duration;

public class Main {

    public static void main(String[] args) {

        Thread thread = new Thread(new BlockingTast());

        thread.start();

        //thread.interrupt();



    }

    private static class BlockingTast implements Runnable {

        /**
         * Runs this operation.
         */
        @Override
        public void run() {
            try {
                Thread.sleep(Duration.ofMillis(500000));
            } catch (InterruptedException e) {
                System.out.println("Exiting blocking thread");
            }
        }
    }
}
