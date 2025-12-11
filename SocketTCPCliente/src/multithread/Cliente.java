package multithread;

import java.net.Socket;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Scanner;

/**
 *
 * @author Cris
 */
public class Cliente {

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        try {
            Socket socket = new Socket("127.0.0.1", 1500);
            System.out.println("Cliente conectado!");
            DataInputStream entrada = new DataInputStream(socket.getInputStream());
            DataOutputStream saida = new DataOutputStream(socket.getOutputStream());

            new Thread() {
                @Override
                public void run() {
                    while (true) {
                        try {
                            String mensagem = entrada.readUTF();
                            System.out.print("Servidor: " + mensagem);
                        } catch (IOException e) {
                            System.out.println("Erro ao receber mensagem: " + e.getMessage());
                        }
                    }
                }
            }.start();
            while (true) {
                System.out.print("Cliente: ");
                String mensagem = leitor.nextLine();
                saida.writeUTF(mensagem);
            }
        } catch (IOException e) {
            System.out.println("Erro ao enviar mensagem: " + e.getMessage());
        }
    }
}
