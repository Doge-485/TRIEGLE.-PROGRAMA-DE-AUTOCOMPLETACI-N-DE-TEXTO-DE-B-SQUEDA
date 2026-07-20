package controlador;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.Normalizer;
import java.util.List;
import modelo.Trie;
import vista.VentanaAutocompletar;

public class ControladorAutocompletar {
    private final Trie modelo;
    private final VentanaAutocompletar vista;

    public ControladorAutocompletar(Trie modelo, VentanaAutocompletar vista) {
        this.modelo = modelo;
        this.vista = vista;
        completarCargaDiccionario(); 
        registrarEventos();          
    }

    public void inicializar() {
        vista.setVisible(true);
        vista.configurarEstadoInicial();
    }

    private void completarCargaDiccionario() {
        try {
            InputStream in = getClass().getResourceAsStream("/modelo/diccionario.txt");
            if (in == null) {
                System.err.println("Error: No se encontró el archivo 'diccionario.txt' en el paquete modelo.");
                return;
            }
            BufferedReader lector = new BufferedReader(new InputStreamReader(in));
            String linea;
            while ((linea = lector.readLine()) != null) {
                if (!linea.trim().isEmpty()) {
                    // Almacenamos las palabras en el Trie de forma normalizada (sin tildes y en minúsculas)
                    modelo.insertar(normalizarTexto(linea.trim()));
                }
            }
            lector.close();
        } catch (Exception e) {
            System.err.println("Error crítico al procesar la persistencia externa: " + e.getMessage());
        }
    }

    private void registrarEventos() {
        vista.getTxtBusqueda().addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                capturarEntradaTexto();
            }
        });

        vista.getListaSugerencias().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 1) { 
                    String seleccion = vista.getListaSugerencias().getSelectedValue();
                    if (seleccion != null) {
                        vista.establecerTexto(seleccion);
                        vista.getTxtBusqueda().setForeground(new java.awt.Color(33, 37, 41));
                        vista.actualizarSugerencias(List.of()); 
                    }
                }
            }
        });
    }

    private void capturarEntradaTexto() {
        String prefijo = vista.obtenerTexto();
        
        if (prefijo.trim().isEmpty()) {
            vista.actualizarSugerencias(List.of()); 
            return;
        }

        // Normalizamos el prefijo que escribe el usuario para que coincida con la estructura del Trie
        String prefijoNormalizado = normalizarTexto(prefijo);
        List<String> sugerencias = modelo.buscarPrefijo(prefijoNormalizado);
        
        vista.actualizarSugerencias(sugerencias);
    }

    /**
     * Convierte el texto a minúsculas y elimina acentos, tildes y diéresis.
     */
    private String normalizarTexto(String texto) {
        if (texto == null) {
            return "";
        }
        String descompuesto = Normalizer.normalize(texto, Normalizer.Form.NFD);
        return descompuesto.replaceAll("[^\\p{ASCII}]", "").toLowerCase();
    }
}