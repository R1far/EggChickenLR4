public class Main {
    private static volatile String lastWord = "";
    private static final Object lock = new Object();

    public static void main(String[] args) throws InterruptedException {
        Thread chicken = new Thread(new ChickenRunnable());
        Thread egg = new Thread(new EggRunnable());

        chicken.start();
        egg.start();

        while (chicken.isAlive() || egg.isAlive()) {
            System.out.println("Спор продолжается...");
            Thread.sleep(100);
        }

        chicken.join();
        egg.join();

        System.out.println("\nРЕЗУЛЬТАТ СПОРА");
        System.out.println("Последнее слово за: " + lastWord);
        System.out.println(lastWord + " появилось первым!");
    }

    static class ChickenRunnable implements Runnable {
        public void run() {
            for (int i = 0; i < 5; i++) {
                synchronized(lock) {
                    System.out.println("Курица!");
                    lastWord = "Курица";
                }
                try {
                    Thread.sleep(50);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    static class EggRunnable implements Runnable {
        public void run() {
            for (int i = 0; i < 5; i++) {
                synchronized(lock) {
                    System.out.println("Яйцо!");
                    lastWord = "Яйцо";
                }
                try {
                    Thread.sleep(50);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}