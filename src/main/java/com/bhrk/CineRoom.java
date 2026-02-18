package com.bhrk;

import java.util.ArrayList;
import java.util.List;

public class CineRoom {

    private static int seat = 30;
    public static final List<Integer> history = new ArrayList<>();

    public static boolean buySeat() {
        if (seat > 0) {
            System.out.println("Asiento reservado");
            seat--;
            System.out.println("quedan: " + seat + " asientos");
            return true;
        } else {
            return false;
        }
    }

    public static boolean addSeat() {
        seat = seat + 5;
        System.out.println("Asientos agregados");
        System.out.println(seat + " asientos");
        return true;
    }

    public static void addList(int id){
        history.add(id);
        System.out.println(history);
    }

    public static void clearList(){
        history.clear();
    }
}
