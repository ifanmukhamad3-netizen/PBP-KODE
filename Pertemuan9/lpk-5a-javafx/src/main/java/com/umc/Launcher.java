package com.umc;

/**
 * Kelas peluncur untuk tombol Run di IntelliJ IDEA.
 *
 * Jika MainApp (yang extends Application) dijalankan langsung dari IDE tanpa module path,
 * Java dapat menampilkan galat "JavaFX runtime components are missing". Kelas ini tidak
 * extends Application, sehingga dapat dijalankan langsung, lalu meneruskan ke MainApp.
 */
public class Launcher {
    public static void main(String[] args) {
        MainApp.main(args);
    }
}
