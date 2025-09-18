import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.PriorityQueue;

// Clase principal ejecutable
public class ProgramaHuffman {
    public static void main(String[] args) {

        // Verificar si se proporcionó un archivo como argumento
        if (args.length < 1) {
            System.out.println("Uso: java ProgramaHuffman <archivo.txt>");
            return;
        }

        String mensaje = "";
        try {
            // Leer el contenido completo del archivo como una sola cadena
            mensaje = new String(Files.readAllBytes(Paths.get(args[0])));
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
            return;
        }

        // HashMap para encontrar la frecuencia de cada carácter
        HashMap<Character, Integer> hashMapFrecuencia = new HashMap<>();

        for (char c : mensaje.toCharArray()) {
            hashMapFrecuencia.put(c, hashMapFrecuencia.getOrDefault(c, 0) + 1);
        }

        // Uso de PriorityQueue para construir el árbol de Huffman
        PriorityQueue<HuffmanNode> priorityQueue =
                new PriorityQueue<>((a, b) -> a.frequency - b.frequency);

        // Crear un nodo Huffman para cada carácter y meterlo en la cola (Queue)
        for (char c : hashMapFrecuencia.keySet()) {
            priorityQueue.add(new HuffmanNode(c, hashMapFrecuencia.get(c)));
        }

        // Construcción del árbol binario de Huffman
        while (priorityQueue.size() > 1) {
            // Sacar los dos nodos con menor frecuencia
            HuffmanNode left = priorityQueue.poll();
            HuffmanNode right = priorityQueue.poll();

            // Nuevo nodo interno
            HuffmanNode newNode =
                    new HuffmanNode('$', left.frequency + right.frequency);

            newNode.left = left;
            newNode.right = right;
            priorityQueue.add(newNode);
        }

        // Nodo raiz, o sea el restante
        HuffmanNode root = priorityQueue.poll();

        // Imprimir los códigos Huffman (en consola y archivo.TXT)
        try (PrintWriter writer = new PrintWriter("salida.txt")) {
            System.out.println("Códigos Huffman:");
            writer.println("Códigos Huffman:");
            printCodes(root, new StringBuilder(), writer);
            System.out.println(">> Los códigos también se guardaron en salida.txt");
        } catch (IOException e) {
            System.out.println("Error al escribir el archivo de salida: " + e.getMessage());
        }
    }

    // Imprimir en archivo
    public static void printCodes(HuffmanNode root, StringBuilder code, PrintWriter writer) {
        if (root == null) return;

        if (root.data != '$') {
            String linea = root.data + ": " + code.toString();
            System.out.println(linea);
            writer.println(linea);
        }

        if (root.left != null) {
            printCodes(root.left, code.append('0'), writer);
            code.deleteCharAt(code.length() - 1);
        }

        if (root.right != null) {
            printCodes(root.right, code.append('1'), writer);
            code.deleteCharAt(code.length() - 1);
        }
    }
}