import java.util.ArrayList;
import java.util.List;

public class AgendaDeContatos {
    private List<Contato> contatos;

    public AgendaDeContatos() {
        this.contatos = new ArrayList<>();
    }

    public void adicionarContato(Contato contato) {
        this.contatos.add(contato);
    }

    public Contato buscarContato(String nome) {

        
        for (Contato contato : contatos) {
            if(contato.getNome().equalsIgnoreCase(nome)){
                return contato;
            }
            
        } 

        return null;
    }

    public void removerContato(String nome) {
        Contato contato = buscarContato(nome);

        if(contato != null){
            this.contatos.remove(contato);
        }
    }

    public void adicionarTelefone(String nome, Telefone telefone){
        for (Contato contato : contatos) {
            if(contato.getNome().equalsIgnoreCase(nome)){
               contato.adicionarTelefone(telefone);
            }
            
        } 
    }

    public void adicionarEmail(String nome, Email email){
        for (Contato contato : contatos) {
            if(contato.getNome().equalsIgnoreCase(nome)){
               contato.adicionarEmail(email);
            }
            
        } 
    }

    public void removerTelefone(String nome, Telefone telefone){
        for (Contato contato : contatos) {
            if(contato.getNome().equalsIgnoreCase(nome)){
               contato.removerTelefone(telefone);
            }
            
        } 
    }

    public void removerEmail(String nome, Email email){
        for (Contato contato : contatos) {
            if(contato.getNome().equalsIgnoreCase(nome)){
               contato.removerEmail(email);
            } 
        } 
    }

    public void listarContatos() {
        if(contatos.isEmpty()){
            System.out.println("SEM CONTATOS\n");
        }else{
            System.out.println("Lista de contatos:");
            for (Contato contato : contatos) {
                System.out.println(contato.toString());
            }
        }
        
    }

    public int totalDeContatos() {
        return contatos.size();
    }


}
