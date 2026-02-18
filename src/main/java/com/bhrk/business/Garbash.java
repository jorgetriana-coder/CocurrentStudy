package com.bhrk.business;

import com.bhrk.CineRoom;
import com.bhrk.exceptions.ThreadException;

import java.util.concurrent.locks.ReentrantLock;

public class Garbash implements Runnable {

    private static final ReentrantLock lock = new ReentrantLock(true);

    @Override
    public void run() {
        while (true) {
            lock.lock();
            try {
                Thread.sleep(10000);
            } catch (InterruptedException e) {
                throw new ThreadException("se putio la wea");
            }
            CineRoom.clearList();
        }
    }
}
