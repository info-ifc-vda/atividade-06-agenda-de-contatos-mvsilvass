public class Main {
    public static void main(String[] args) {
        AgendaDeContatos agenda = new AgendaDeContatos();

        Telefone t1 = new Telefone("98765-4321", Rotulo.PESSOAL);
        Telefone t2 = new Telefone("99888-7766", Rotulo.TRABALHO);

        Email e1 = new Email("maria@email.com", Rotulo.PESSOAL);
        Email e2 = new Email("contato@maria.com", Rotulo.TRABALHO);

        Contato c1 = new Contato("Maria", t1, e1);
        Contato c2 = new Contato("Lucas");

        System.out.println("Lista de contatos:");
        agenda.listarContatos();

        c2.adicionarTelefone(t2);
        c2.adicionarEmail(e2);

        agenda.adicionarContato(c1);
        agenda.adicionarContato(c2);

        agenda.listarContatos();

        System.out.println("\nBuscando contato 'Maria':");
        System.out.println(agenda.buscarContato("Maria")); 
        
        Telefone t3 = new Telefone("91234-5678", Rotulo.OUTRO);
        agenda.adicionarTelefone("Maria", t3);

        Email e3 = new Email("maria@hotmail.com", Rotulo.PESSOAL);
        agenda.adicionarEmail("Maria", e3);

        System.out.println("\nApós adicionar novo telefone e e-mail para Maria:");
        System.out.println(agenda.buscarContato("Maria")); 

        agenda.removerEmail("Lucas", e2);
        agenda.removerTelefone("Lucas", t2);

        System.out.println("\nApós remover telefone e e-mail de Lucas:");
        System.out.println(agenda.buscarContato("Lucas")); 
        
        agenda.listarContatos();

        System.out.println("\nApós remover o contato do Lucas:");
        agenda.removerContato("Lucas");

        agenda.listarContatos();

        System.out.println("\nTotal de contatos: " + agenda.totalDeContatos() + "\n");
    }
}
