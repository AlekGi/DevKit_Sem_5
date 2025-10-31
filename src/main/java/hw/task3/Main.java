package hw.task3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/**
 * 3 бегуна должны прийти к старту гонки.
 * Программа должна гарантировать,
 * что гонка начнется только когда все три участника будут на старте.
 * Программа должна отсчитать "На старт", "Внимание", "Марш".
 * Программа должна завершиться, когда все участники закончат гонку.
 * Подумайте об использования примитива синхронизации *.
 */
public class Main {
    public static final int COUNT_RUNNER = 3;

    public static void main(String[] args) {
         CountDownLatch startSignal = new CountDownLatch(1);
         CountDownLatch readySignal = new CountDownLatch(COUNT_RUNNER);
         CountDownLatch finishSignal = new CountDownLatch(COUNT_RUNNER);

        List<Runner> runners = new ArrayList<>(Arrays.asList(
                new Runner("Вася", readySignal, startSignal, finishSignal),
                new Runner("Петя", readySignal, startSignal, finishSignal),
                new Runner("Коля", readySignal, startSignal, finishSignal)
        ));
        new Race(readySignal, startSignal, finishSignal).start();
        for(Runner runner : runners){
            runner.start();
        }
    }
}
