package hw.task2;

/**
 * Создать два потока А и В. Поток А меняет значение Boolean переменной switcher
 * с задержкой 1000 миллисекунд (true в состояние false и наоборот).
 * Поток В ожидает состояния true переменной switcher
 * и выводит на консоль обратный отсчет от 100 с задержкой 100 миллисекунд
 * и приостанавливает свое действие,
 * как только поток А переключит состояние switcher в состояние false.
 * Условием завершения работы потоков является достижение отсчета нулевой отметки.
 * Можно воспользоваться синхронизацией для управления переменной или volatile.
 */
public class Main {
    public static void main(String[] args) {
        ThreadA threadA = new ThreadA();
        ThreadB threadB = new ThreadB(threadA);

        threadA.start();
        threadB.start();

        try {
            threadB.join();
            threadA.interrupt();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }
}
