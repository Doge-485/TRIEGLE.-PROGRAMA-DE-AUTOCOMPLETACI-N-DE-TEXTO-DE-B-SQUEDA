package modelo;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;


public class Trie {
    
    private final NodoTrie raiz;
    
    public Trie() {
        this.raiz = new NodoTrie();
    }

   
    public void insertar(String palabra) {
        if (palabra == null || palabra.trim().isEmpty()) {
            return;
        }
        
        NodoTrie actual = raiz;
        String palabraLimpiada = palabra.trim().toLowerCase(); // Normalización

        for (int i = 0; i < palabraLimpiada.length(); i++) {
            char c = palabraLimpiada.charAt(i);
            
            actual.getHijos().putIfAbsent(c, new NodoTrie());
            
            actual = actual.getHijos().get(c);
        }
        actual.setFinDePalabra(true);
    }

    
    public List<String> buscarPrefijo(String prefijo) {
        List<String> resultados = new ArrayList<>();
        if (prefijo == null) {
            return resultados;
        }

        NodoTrie actual = raiz;
        String prefijoLimpio = prefijo.trim().toLowerCase();

        //Navegar por el árbol hasta alcanzar el nodo final del prefijo
        for (int i = 0; i < prefijoLimpio.length(); i++) {
            char c = prefijoLimpio.charAt(i);
            actual = actual.getHijos().get(c);
            if (actual == null) {
                return resultados; // No hay coincidencias en el grafo
            }
        }

        // Seguir desde donde culminó el prefijo
        recorrerYRecolectar(actual, prefijoLimpio, resultados);
        return resultados;
    }

    
    private void recorrerYRecolectar(NodoTrie nodo, String prefijoActual, List<String> resultados) {
        
        if (nodo.esFinDePalabra()) {
            resultados.add(prefijoActual);
        }

        
        for (Map.Entry<Character, NodoTrie> entrada : nodo.getHijos().entrySet()) {
            char siguienteCaracter = entrada.getKey();
            NodoTrie siguienteNodo = entrada.getValue();
            
            
            recorrerYRecolectar(siguienteNodo, prefijoActual + siguienteCaracter, resultados);
        }
    }
}