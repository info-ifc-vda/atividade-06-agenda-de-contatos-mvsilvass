public class Telefone {
    private String numero;
    private Rotulo rotulo;

    public Telefone(String numero, Rotulo rotulo){
        this.numero = numero;
        this.rotulo = rotulo;
    }

    public String getEmail() {
        return numero;
    }

    public Rotulo getRotulo() {
        return rotulo;
    }

    public void setEmail(String email) {
        this.numero = email;
    }

    public void setRotulo(Rotulo rotulo) {
        this.rotulo = rotulo;
    }

    @Override
    public String toString() {
        return "{" +
                " numero='" + numero + '\'' +
                ", rótulo=" + rotulo +
                '}';
    }

}
