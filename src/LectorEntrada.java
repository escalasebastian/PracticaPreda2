import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LectorEntrada {

    public static DatosEntrada leer(String nombreFichero) throws IOException {
        BufferedReader br = null;

        try {
            br = new BufferedReader(new FileReader(nombreFichero));
            String linea = br.readLine();

            if (linea == null || linea.trim().isEmpty()) {
                throw new IOException("El fichero está vacío");
            }

            int n = Integer.parseInt(linea.trim());
            return new DatosEntrada(n);

        } catch (NumberFormatException e) {
            throw new IOException("Formato incorrecto en el fichero. Se espera un número entero.");
        } finally {
            if (br != null) {
                br.close();
            }
        }
    }
}