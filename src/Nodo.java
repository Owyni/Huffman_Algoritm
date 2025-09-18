// Clase que representa un nodo
class HuffmanNode {

    // Identificar el caracter
    char data;

    // Frecuencia del caracter
    int frequency;

    // Nodos hijos izquierda y derecha (árbol binario)
    HuffmanNode left, right;

    // Constructor para parir el nodo, jajaja, parir
    HuffmanNode(char data, int frequency) {
        this.data = data;
        this.frequency = frequency;
        left = right = null;
    }
}