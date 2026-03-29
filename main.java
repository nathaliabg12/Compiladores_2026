package trabalho1.compiladores.trabalho1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class main {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Uso: java Main <entrada> <saida>");
            return;
        }

        String arquivoEntrada = args[0];
        String arquivoSaida = args[1];

        try {
            // Lendo o conteúdo do arquivo
            String texto = new String(Files.readAllBytes(Paths.get(arquivoEntrada)));

            Lexico analisador = new Lexico();
            String resultado = analisador.analyze(texto);

            // Escrevendo no arquivo de saída
            Files.write(Paths.get(arquivoSaida), resultado.getBytes());

        } catch (IOException e) {
            System.err.println("Erro ao processar arquivos: " + e.getMessage());
        }
    }
}