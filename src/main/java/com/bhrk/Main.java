package com.bhrk;

import com.bhrk.business.Garbash;
import com.bhrk.exceptions.BusinessException;
import com.bhrk.exceptions.ThreadException;

import static com.bhrk.CineRoom.history;

public class Main {
    static void main() {
        Thread threadList = new Thread(new Garbash());
        threadList.start();

        for (int i = 1; i < 10; i++) {
            Thread threadClient = new Thread(new Client(i));
            threadClient.start();
            Thread threadEmployee = new Thread(new Employee());
            threadEmployee.setDaemon(true);
            threadEmployee.start();
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new ThreadException("se pudrio toda la wea parce");
            }
        }
        threadList.interrupt();
        throw new BusinessException("el servicio para el acceso a boletos termino");
    }

}
