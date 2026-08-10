import java.util.Scanner;

public class Main {

    static boolean trava = false;

    static void entrar(String nome) {

        if (trava == false) {
            trava = true;
            System.out.println(nome + " entrou.");
        } else {
            System.out.println(nome + " tentou entrar, mas está ocupado.");
        }
    }

    static void sair(String nome) {
        trava = false;
        System.out.println(nome + " saiu.");
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        Thread thread2 = new Thread(() -> {

            try {
                Thread.sleep(3000);
            } catch (Exception e) {
            }

            entrar("Thread 2");
        });


        System.out.println("Aperte ENTER para a Thread 1 entrar.");
        teclado.nextLine();

        entrar("Thread 1");

        thread2.start();

        System.out.println("Aperte ENTER para a Thread 1 sair.");
        teclado.nextLine();

        sair("Thread 1");
    }
}