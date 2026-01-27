public class Main {
    public static void main(String[] args) {
        String tipo = "admin";
        Usuario user;

        if (tipo.equals("admin")) {
            user=new Admin();
        } else if (tipo.equals("cliente")) {
            user=new Cliente();
        } else {
            user=new Invitado();
        }
        user.mostrarRol();
    }
}
