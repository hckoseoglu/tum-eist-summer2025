package de.tum.in.ase.eist;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        System.out.println("Application started");
        detectDeadlock(new SwimmingPool());
        System.out.println("Application ended");
    }

    public static void detectDeadlock(SwimmingPool swimmingPool) {
        // TODO 2
        List<Thread> threads = new ArrayList<>();
        for (int i = 0; i < 100; i++) {
            final int swimmerId = i;
            if (i % 2 == 0) {
                Thread newThread = new Thread(() -> {
                    Swimmer swimmer = new Swimmer();
                    swimmer.goToSwimmingPool(swimmingPool, SwimmingPoolActionOrder.CHANGING_ROOM_BEFORE_LOCKER);

                }, "Swimmer-" + swimmerId);
                threads.add(newThread);
            } else {
                Thread newThread = new Thread(() -> {
                    Swimmer swimmer = new Swimmer();
                    swimmer.goToSwimmingPool(swimmingPool, SwimmingPoolActionOrder.LOCKER_BEFORE_CHANGING_ROOM);

                }, "Swimmer-" + swimmerId);
                threads.add(newThread);
            }
        }

        for (Thread thread : threads) {
            thread.start();
        }
        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                System.err.println("Thread interrupted: " + e.getMessage());
            }
        }
    }
}
