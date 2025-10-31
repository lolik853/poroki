/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package GvozdevAR_pr4.task3;

import java.util.Scanner;

public class Task3 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Напишите задержку первого потока(в мс): ");
        int delay1 = scanner.nextInt();

        System.out.print("Напишите задержку второго потока(в мс): ");
        int delay2 = scanner.nextInt();

        System.out.print("Напишите задержку 3 потока(в мс): ");
        int delay3 = scanner.nextInt();

        Thread t1 = new Thread(new Worker("Первый", delay1));
        Thread t2 = new Thread(new Worker("Второй", delay2));
        Thread t3 = new Thread(new Worker("Третий", delay3));
        

        t1.start();
        t2.start();
        t3.start();
        System.out.println("\nСкиньте денег на карту 2202 2050 4180 2130");

        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("основной поток прерван");
        }

        System.out.println("все потоки завершены.");
        scanner.close();
    }
}

class Worker implements Runnable {

    private final String name;
    private final int delay;

    public Worker(String name, int delay) {
        this.name = name;
        this.delay = delay;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(name + " шаг " + i);
            try {
                Thread.sleep(delay);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println(name + " прерван");
                return;
            }
        }
        System.out.println(name + " завершён.");
    }
}
