package modelo;

import java.util.Map;
import java.util.TreeMap; 

public class NodoTrie {
    
    private final Map<Character, NodoTrie> hijos;
   
    private boolean esFinDePalabra;

    public NodoTrie() {
        
        this.hijos = new TreeMap<>(); 
        this.esFinDePalabra = false;
    }

    public Map<Character, NodoTrie> getHijos() {
        return hijos;
    }

    public boolean esFinDePalabra() {
        return esFinDePalabra;
    }

    public void setFinDePalabra(boolean esFin) {
        this.esFinDePalabra = esFin;
    }
}
