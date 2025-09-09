import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class EjemploLeer {
    public static void main(String[] args) {
        try {
            File archivo = new File("miArchivo.txt");
            Scanner lector = new Scanner(archivo);

            System.out.println("Contenido del archivo:");
            while (lector.hasNextLine()) {
                String linea = lector.nextLine();
                System.out.println(linea);
            }
            lector.close();
        } catch (FileNotFoundException e) {
            System.out.println("No se encontró el archivo.");
            e.printStackTrace();
        }
    }
}
