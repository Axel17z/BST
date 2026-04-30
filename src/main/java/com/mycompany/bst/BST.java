/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bst;

/**
 * Implementación de un Árbol de Búsqueda Binaria (BST - Binary Search Tree)
 * Análisis de Algoritmos
 */
public class BST {
 
    // Clase interna que representa un nodo del árbol
    static class Node {
        int value;      // Valor almacenado en el nodo
        Node left;      // Referencia al hijo izquierdo
        Node right;     // Referencia al hijo derecho
 
        // Constructor del nodo
        Node(int value) {
            this.value = value;
            this.left = null;
            this.right = null;
        }
    }
 
    // Raíz del árbol
    Node root;
 
    // Constructor del árbol vacío
    BST() {
        root = null;
    }
 
    // =========================================================
    // INSERCIÓN
    // Propósito: Insertar un nuevo valor en el árbol manteniendo
    // la propiedad BST: valores menores van a la izquierda,
    // mayores a la derecha.
    // Complejidad: O(h) donde h es la altura del árbol.
    // =========================================================
    void insert(int value) {
        root = insertRec(root, value);
    }
 
    // Método auxiliar recursivo para insertar
    Node insertRec(Node node, int value) {
        // Caso base: si el nodo es null, crear un nuevo nodo aquí
        if (node == null) {
            return new Node(value);
        }
        // Si el valor es menor, insertar en el subárbol izquierdo
        if (value < node.value) {
            node.left = insertRec(node.left, value);
        }
        // Si el valor es mayor, insertar en el subárbol derecho
        else if (value > node.value) {
            node.right = insertRec(node.right, value);
        }
        // Si el valor ya existe, no se inserta (sin duplicados)
        return node;
    }
 
    // =========================================================
    // BÚSQUEDA
    // Propósito: Verificar si un valor existe en el árbol.
    // Compara el valor buscado con el nodo actual y navega
    // izquierda o derecha según corresponda.
    // Complejidad: O(h) donde h es la altura del árbol.
    // =========================================================
    boolean search(int value) {
        return searchRec(root, value);
    }
 
    // Método auxiliar recursivo para buscar
    boolean searchRec(Node node, int value) {
        // Caso base: nodo null → valor no encontrado
        if (node == null) {
            return false;
        }
        // Valor encontrado
        if (value == node.value) {
            return true;
        }
        // Buscar en el subárbol izquierdo si el valor es menor
        if (value < node.value) {
            return searchRec(node.left, value);
        }
        // Buscar en el subárbol derecho si el valor es mayor
        return searchRec(node.right, value);
    }
 
    // =========================================================
    // ELIMINACIÓN
    // Propósito: Eliminar un nodo del árbol manteniendo la
    // propiedad BST. Se utiliza la estrategia del SUCESOR INORDEN
    // (el nodo más pequeño del subárbol derecho) para reemplazar
    // el nodo eliminado cuando tiene dos hijos.
    //
    // Casos de eliminación:
    //   1. Nodo hoja (sin hijos): se elimina directamente.
    //   2. Nodo con un hijo: se reemplaza por ese hijo.
    //   3. Nodo con dos hijos: se reemplaza con el SUCESOR INORDEN
    //      (mínimo del subárbol derecho), luego se elimina ese sucesor.
    //
    // ¿Por qué el sucesor? El sucesor inorden es el valor inmediatamente
    // mayor al nodo eliminado, garantizando que el árbol siga siendo BST.
    // Complejidad: O(h) donde h es la altura del árbol.
    // =========================================================
    void delete(int value) {
        root = deleteRec(root, value);
    }
 
    // Método auxiliar recursivo para eliminar
    Node deleteRec(Node node, int value) {
        // Caso base: el nodo no existe
        if (node == null) {
            return null;
        }
 
        // Navegar al nodo a eliminar
        if (value < node.value) {
            // El valor está en el subárbol izquierdo
            node.left = deleteRec(node.left, value);
        } else if (value > node.value) {
            // El valor está en el subárbol derecho
            node.right = deleteRec(node.right, value);
        } else {
            // ¡Nodo encontrado! Aplicar los casos de eliminación:
 
            // Caso 1: Nodo hoja (sin hijos)
            if (node.left == null && node.right == null) {
                return null;
            }
            // Caso 2a: Solo tiene hijo derecho
            if (node.left == null) {
                return node.right;
            }
            // Caso 2b: Solo tiene hijo izquierdo
            if (node.right == null) {
                return node.left;
            }
 
            // Caso 3: Nodo con dos hijos → usar SUCESOR INORDEN
            // El sucesor es el nodo con el valor mínimo en el subárbol derecho
            Node successor = findMin(node.right);
            System.out.println("  [Sucesor inorden de " + value + " es: " + successor.value + "]");
 
            // Reemplazar el valor del nodo actual con el del sucesor
            node.value = successor.value;
 
            // Eliminar el sucesor del subárbol derecho
            node.right = deleteRec(node.right, successor.value);
        }
        return node;
    }
 
    // =========================================================
    // ENCONTRAR EL MÍNIMO
    // Propósito: Encontrar el nodo con el valor mínimo en un
    // subárbol (siempre está en el extremo izquierdo).
    // Se usa para encontrar el sucesor inorden al eliminar.
    // =========================================================
    Node findMin(Node node) {
        // El nodo más a la izquierda es el mínimo
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }
 
    // =========================================================
    // RECORRIDO INORDEN (In-Order Traversal)
    // Propósito: Recorrer el árbol en orden: izquierda → raíz → derecha.
    // La propiedad del BST garantiza que este recorrido imprime
    // los valores en orden ascendente.
    // Complejidad: O(n) donde n es el número de nodos.
    // =========================================================
    void inorder() {
        inorderRec(root);
        System.out.println(); // Nueva línea al terminar
    }
 
    // Método auxiliar recursivo para el recorrido inorden
    void inorderRec(Node node) {
        if (node != null) {
            inorderRec(node.left);          // Visitar subárbol izquierdo
            System.out.print(node.value + " "); // Imprimir nodo actual
            inorderRec(node.right);         // Visitar subárbol derecho
        }
    }
 
    // =========================================================
    // MÉTODO MAIN - Pruebas del BST
    // =========================================================
    public static void main(String[] args) {
        BST tree = new BST();
 
        // ----- a. Inserción de valores -----
        System.out.println("=== Árbol de Búsqueda Binaria (BST) ===\n");
        System.out.println("Insertando valores: 50, 30, 70, 20, 40, 60, 80");
        int[] values = {50, 30, 70, 20, 40, 60, 80};
        for (int v : values) {
            tree.insert(v);
            System.out.println("  Insertado: " + v);
        }
 
        // ----- b. Recorrido inorden ANTES de eliminar -----
        System.out.println("\nRecorrido inorden (antes de eliminar):");
        System.out.print("  ");
        tree.inorder();
 
        // ----- c. Eliminación del nodo 50 -----
        System.out.println("\nEliminando nodo con valor 50...");
        System.out.println("  (El nodo 50 tiene dos hijos: 30 y 70)");
        System.out.println("  Se aplica la estrategia del SUCESOR INORDEN:");
        System.out.println("  → El sucesor es el mínimo del subárbol derecho.");
        tree.delete(50);
 
        // ----- d. Recorrido inorden DESPUÉS de eliminar -----
        System.out.println("\nRecorrido inorden (después de eliminar 50):");
        System.out.print("  ");
        tree.inorder();
 
        // ----- e. Búsquedas -----
        System.out.println("\nBúsquedas:");
        int[] toSearch = {30, 50, 60};
        for (int val : toSearch) {
            boolean found = tree.search(val);
            System.out.println("  Buscar " + val + ": " + (found ? "ENCONTRADO" : "NO ENCONTRADO"));
        }
 
        System.out.println("\n=== Fin del programa ===");
    }
}