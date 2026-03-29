package trabalho1.compiladores.trabalho1;

import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.Token;
import trabalho1.compiladores.trabalho1.parser.Jander;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class Principal {

    public static void main(String[] args) {
        // Validação mínima de argumentos conforme o manual do corretor
        if (args.length < 2) {
            System.err.println("Uso esperado: java -jar compilador.jar <entrada> <saida>");
            return;
        }

        String caminhoEntrada = args[0];
        String caminhoSaida = args[1];

        try (PrintWriter escritor = new PrintWriter(caminhoSaida)) {
            // 1. Leitura do fluxo de caracteres do arquivo
            CharStream cs = CharStreams.fromPath(Paths.get(caminhoEntrada));
            
            // 2. Instanciação do Lexer gerado pelo ANTLR
            Jander lexer = new Jander(cs);
            
            Token t;
            // 3. Loop de processamento de tokens
            while ((t = lexer.nextToken()).getType() != Token.EOF) {
                String nomeTipo = Jander.VOCABULARY.getDisplayName(t.getType());
                String lexema = t.getText();
                int linha = t.getLine();

                // Identificação de Erros Léxicos (Para no primeiro erro)
                if (ehTokenDeErro(nomeTipo)) {
                    escritor.println(gerarMensagemErro(linha, lexema, nomeTipo));
                    break; 
                }

                // Formatação de Tokens de Sucesso
                escritor.println(formatarSaida(lexema, nomeTipo));
            }

        } catch (IOException e) {
            System.err.println("Erro ao manipular arquivos: " + e.getMessage());
        }
    }

    /**
     * Verifica se o token atual representa um erro léxico na gramática.
     */
    private static boolean ehTokenDeErro(String nome) {
        return nome.equals("ERRO") || 
               nome.equals("INVALIDO") || 
               nome.contains("NAO_FECHAD");
    }

    /**
     * Monta a mensagem de erro personalizada exigida pelo corretor.
     */
    private static String gerarMensagemErro(int linha, String texto, String nome) {
        if (nome.contains("CADEIA")) {
            return "Linha " + linha + ": cadeia literal nao fechada";
        } else if (nome.contains("COMENTARIO")) {
            return "Linha " + linha + ": comentario nao fechado";
        }
        // Padrão para símbolos não reconhecidos
        return "Linha " + linha + ": " + texto + " - simbolo nao identificado";
    }

    /**
     * Formata o token para o padrão <'lexema',TIPO> ou <'lexema','lexema'>.
     */
    private static String formatarSaida(String lexema, String tipo) {
        // Regras que exibem o nome do tipo (IDENT, CADEIA, NUMEROS)
        if (tipo.equals("IDENT") || tipo.equals("CADEIA") || 
            tipo.equals("NUM_INT") || tipo.equals("NUM_REAL")) {
            return "<'" + lexema + "'," + tipo + ">";
        } 
        // Palavras-chave e símbolos: repetem o lexema nos dois campos
        return "<'" + lexema + "','" + lexema + "'>";
    }
}