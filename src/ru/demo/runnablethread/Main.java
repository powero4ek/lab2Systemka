package ru.demo.runnablethread;

class MultiThreadExample {
    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {
            MyThread thread = new MyThread(i); //запуск 10 потоков
            thread.start();
        }
        System.out.println("Все потоки запущены");
    }
}
class MyThread extends Thread {
    private int threadId;
    public MyThread(int threadId) {
        this.threadId = threadId;
    }
    @Override
    public void run() {
        System.out.println("Поток " + threadId + " начал работу");
        try {
            Thread.sleep(2000); //проверка работы потока, то есть имитация
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Поток " + threadId + " завершил работу");
    }
}