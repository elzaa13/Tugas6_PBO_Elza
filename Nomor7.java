
package PBO_6;

class MyThread extends Thread {
    // Override method run()
    public void run() {
        System.out.println("Thread baru sedang berjalan...");
    }
}

public class Nomor7 {
    public static void main(String[] args) {
       // Membuat objek dari kelas turunan
        MyThread threadBaru = new MyThread();

        // Memulai eksekusi thread
        threadBaru.start();
    }
}
