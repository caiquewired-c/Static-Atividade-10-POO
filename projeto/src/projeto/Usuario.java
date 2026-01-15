package projeto;

public class Usuario {
    private static int contador = 0;
    
    public Usuario() {
        contador++;
    }
    
    public static int getContador() {
        return contador;
    }
    
    public static void main(String[] args) {
        System.out.println("Contador: " + Usuario.getContador());
        
        Usuario u1 = new Usuario();
        Usuario u2 = new Usuario();
        Usuario u3 = new Usuario();
        
        System.out.println("Contador: " + Usuario.getContador());
    }
}