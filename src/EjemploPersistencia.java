import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class EjemploPersistencia {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Escribe el texto que deseas guardar en el archivo: ");
        String texto = scanner.nextLine();

        try {
            FileWriter escritor = new FileWriter("miArchivo.txt");
            escritor.write(texto);
            escritor.close();
            System.out.println("Texto guardado en miArchivo.txt");
        } catch (IOException e) {
            System.out.println("Ocurrió un error al guardar el archivo.");
            e.printStackTrace();
        }

        scanner.close();
    }
}
