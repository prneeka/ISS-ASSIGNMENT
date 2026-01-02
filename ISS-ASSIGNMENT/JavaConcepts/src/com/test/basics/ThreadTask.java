package com.test.basics;

class SharedResource {
    // volatile ensures changes are visible to all threads
    private volatile int count = 0; 

    // Method synchronized
    public synchronized void increment() {
        count++;
    }
    
    public int getCount() { return count; }
}

public class ThreadTask {
    public static void main(String[] args) throws InterruptedException {
        SharedResource resource = new SharedResource();
        
        Thread t1 = new Thread(() -> {
            for(int i=0; i<500; i++) resource.increment();
        });
        
        t1.start();
        t1.join();
        System.out.println("Final count: " + resource.getCount());
    }
}