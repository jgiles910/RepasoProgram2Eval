package logs;

import java.io.File;
import java.io.IOException;
import java.util.logging.*;

public class LoggerConFiltro {

    private static final Logger LOGGER = Logger.getLogger(LoggerConFiltro.class.getName());

    public static void main(String[] args) throws IOException {

        // Crear carpeta logs si no existe
        File carpeta = new File("./logs");
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }

        // Desactivar handler por defecto
        LOGGER.setUseParentHandlers(false);
        LOGGER.setLevel(Level.ALL);

        // Console Handler
        ConsoleHandler consoleHandler = new ConsoleHandler();
        consoleHandler.setLevel(Level.ALL);
        LOGGER.addHandler(consoleHandler);

        // File Handler
        FileHandler fileHandler = new FileHandler("./logs/app.log", true);
        fileHandler.setLevel(Level.ALL);
        fileHandler.setFormatter(new SimpleFormatter());
        LOGGER.addHandler(fileHandler);

        // 🔹 Aplicar un filtro: solo mensajes que contengan la palabra "error"
        Filter soloErrores = new Filter() {
            @Override
            public boolean isLoggable(LogRecord record) {
                return record.getMessage().toLowerCase().contains("error");
            }
        };

        // Aplicar filtro al logger completo
        LOGGER.setFilter(soloErrores);

        // Mensajes de prueba
        LOGGER.info("Inicio del programa");           // No se registrará
        LOGGER.warning("Esto es un aviso");          // No se registrará
        LOGGER.severe("Mensaje SEVERE → error crítico"); // Se registrará
        LOGGER.severe("Ocurrió un error al leer el fichero"); // Se registrará

        // Ejemplo de excepción
        try {
            int[] numeros = {1, 2, 3};
            int index = 5;
            System.out.println(numeros[index]);
        } catch (ArrayIndexOutOfBoundsException ex) {
            LOGGER.log(Level.SEVERE, "Error: índice fuera de rango", ex); // Se registrará
        }

        LOGGER.info("Fin del programa"); // No se registrará
    }
}