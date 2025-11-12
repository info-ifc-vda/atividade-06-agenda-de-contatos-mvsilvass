    import java.util.ArrayList;

    public class Contato {
        private String nome;
        private ArrayList<Email> emails = new ArrayList<>();
        private ArrayList<Telefone> telefones = new ArrayList<>();

        public Contato(String nome){
            this.nome = nome;
        }

        public Contato(String nome, Telefone telefone, Email email){
            this.nome = nome;
            this.emails.add(email);
            this.telefones.add(telefone);
        }

        public void adicionarTelefone(Telefone telefone){
            this.telefones.add(telefone);
        }

        public void removerTelefone(Telefone telefone){
            this.telefones.remove(telefone);
        }

        public void listarTelefones(Telefone telefone){
            this.telefones.toString();
        }

        public void adicionarEmail(Email email){
            this.emails.add(email);
        }

        public void removerEmail(Email email){
            this.emails.remove(email);
        }

        public void listarEmails(Email email){
            this.emails.toString();
        }

        public String getNome() {
            return nome;
        }

        @Override
        public String toString() {
            return "Contato: " + nome +
                    "\nTelefones: " + (telefones.isEmpty() ? "nenhum" : telefones) +
                    "\nE-mails: " + (emails.isEmpty() ? "nenhum" : emails) + "\n";
        }


    }   
