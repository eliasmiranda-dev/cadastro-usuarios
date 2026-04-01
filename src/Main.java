import java.util.ArrayList; //lista dinâmica do Java
import java.util.Scanner; //usado para ler dados do usuário

public class Main { // classe principal

    static Scanner scanner = new Scanner(System.in);
    static ArrayList<String> usuarios = new ArrayList<>();

    public static void main(String[] args) { // inicio do programa
        int opcao;

        do {
            exibirMenu();
            opcao = lerOpcao();

            switch (opcao) {
                case 1:
                    adicionarUsuario();
                    break;
                case 2:
                    listarUsuarios();
                    break;
                case 3:
                    removerUsuario();
                    break;
                case 0:
                    System.out.println("Encerrando...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    public static void exibirMenu() { // exibe as opções do menu
        System.out.println("\n===== MENU =====");
        System.out.println("1 - Adicionar usuário");
        System.out.println("2 - Listar usuários");
        System.out.println("3 - Remover usuário");
        System.out.println("0 - Sair");
    }

    public static int lerOpcao() {
        System.out.print("Escolha uma opção: ");

        // garante que o usuário digite um número
        while (!scanner.hasNextInt()) { 
            System.out.println("Digite apenas números!");
            scanner.next();
        }

        int opcao = scanner.nextInt();
        scanner.nextLine(); // evita problema com leitura de string
        return opcao;
    }

    public static void adicionarUsuario() {
        System.out.print("Digite o nome: ");
        String nome = scanner.nextLine();
        
        //valida campo vazio
        if (nome.isEmpty()) {
            System.out.println("Nome não pode ser vazio!");
            return;
        }

        // evita cadastro duplicado
        if (usuarioExiste(nome)) {
            System.out.println("Usuário já existe!");
            return;
        }

        usuarios.add(nome);
        System.out.println("Usuário adicionado com sucesso!");
    }

    public static void listarUsuarios() {
        // verifica se há usuários cadastrados
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
            return;
        }

        System.out.println("\nLista de usuários:");
        for (int i = 0; i < usuarios.size(); i++) {
            System.out.println(i + " - " + usuarios.get(i));
        }
    }

    public static void removerUsuario() {

        // verifica se há usuários antes de remover
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário para remover.");
            return;
        }

        listarUsuarios();

        System.out.print("Digite o índice para remover: ");

        // valida entrada numérica
        if (!scanner.hasNextInt()) {
            System.out.println("Digite um número válido!");
            scanner.next();
            return;
        }

        int index = scanner.nextInt();
        scanner.nextLine();

        // verifica se o índice existe na lista
        if (index >= 0 && index < usuarios.size()) {
            usuarios.remove(index);
            System.out.println("Usuário removido com sucesso!");
        } else {
            System.out.println("Índice inválido!");
        }
    }

    // verifica se o usuário já existe na lista
    public static boolean usuarioExiste (String nome) { 
        for (String usuario : usuarios) {
            if (usuario.equalsIgnoreCase(nome)) {
                return true;
            }
        }
        return false;
    }
}