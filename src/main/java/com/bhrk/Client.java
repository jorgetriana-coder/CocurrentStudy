package com.bhrk;

import com.bhrk.exceptions.ThreadException;

import java.util.concurrent.locks.ReentrantLock;

public class Client implements Runnable {

    private int id;

    public Client(int id) {
        this.id = id;
    }

    private static final ReentrantLock lock = new ReentrantLock(true);

    @Override
    public void run() {
            try {
                lock.lock();
                if (CineRoom.buySeat()) {
                    CineRoom.addList(id);
                    Thread.sleep(1000);
                } else {
                    System.out.println("ya no hay asientos vale mia");
                }
            } catch (InterruptedException e) {
                throw new ThreadException("error por interrupcion de hilos" + e.getMessage());
            } finally {
                lock.unlock();
            }

    }

}

