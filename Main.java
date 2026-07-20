import controlador.ControladorAutocompletar;
import modelo.Trie;
import vista.VentanaAutocompletar;

public class Main {
    public static void main(String[] args) {
        
        Trie modelo = new Trie();
        VentanaAutocompletar vista = new VentanaAutocompletar();
        
        ControladorAutocompletar controlador = new ControladorAutocompletar(modelo, vista);
        
        
        controlador.inicializar();
    }
}
