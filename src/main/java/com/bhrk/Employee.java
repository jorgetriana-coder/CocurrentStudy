package com.bhrk;

import com.bhrk.exceptions.ThreadException;

import java.util.concurrent.locks.ReentrantLock;

public class Employee implements Runnable{

        private static final ReentrantLock lock = new ReentrantLock(true);

    @Override
    public void run() {
            lock.lock();
            try {
                if (CineRoom.addSeat()) {
                    Thread.sleep(2000);
                } else {
                    System.out.println("no fue posible agregar asientos");
                }
            } catch (InterruptedException e) {
                throw new ThreadException("error por interrupcion de hilos" + e.getMessage());
            } finally {
                lock.unlock();
            }

    }
}

