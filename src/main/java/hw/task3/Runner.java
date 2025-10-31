package hw.task3;

import java.util.Random;
import java.util.concurrent.CountDownLatch;

public class Runner extends Thread{

    private String name;
    private CountDownLatch startSignal;
    private CountDownLatch readySignal;
    private CountDownLatch finishSignal;

    public Runner(String name,CountDownLatch readySignal, CountDownLatch startSignal, CountDownLatch finishSignal) {
        this.name = name;
        this.startSignal = startSignal;
        this.finishSignal = finishSignal;
        this.readySignal = readySignal;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(new Random().nextInt(1000, 3000));
            System.out.println("Участник " + this.name + " на старте!");
            readySignal.countDown();
            startSignal.await();
            System.out.println("Участник " + this.name + " побежал");
            Thread.sleep(new Random().nextInt(3000, 5000));
            System.out.println("Участник " + this.name + " финишировал!");
            finishSignal.countDown();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
