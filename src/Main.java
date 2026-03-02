import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        DateTimeFormatter formatadorData = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        // 1. Conteúdos
        Curso curso1 = new Curso();
        curso1.setTitulo("Curso Java POO");
        curso1.setDescricao("Desmistificando a Programação Orientada a Objetos");
        curso1.setCargaHoraria(8);

        Mentoria mentoria1 = new Mentoria();
        mentoria1.setTitulo("Mentoria de Java");
        mentoria1.setDescricao("Tirando dúvidas sobre o desafio");
        mentoria1.setData(LocalDate.now());

        // 2. Criando o Bootcamp
        Bootcamp bootcamp = new Bootcamp();
        bootcamp.setNome("Bootcamp Java Developer");
        bootcamp.setDescricao("Descrição do Bootcamp de Java");
        bootcamp.getConteudos().add(curso1);
        bootcamp.getConteudos().add(mentoria1);

        // 3. Dados editáveis
        Dev devUsuario = new Dev();
        System.out.println("########## SISTEMA DE GESTÃO DE BOOTCAMP ##########");
        System.out.print("Para começar, digite seu nome: ");
        devUsuario.setNome(leitor.nextLine());

        // Inscrição no Bootcamp
        devUsuario.inscreverBootcamp(bootcamp);
        System.out.println("\nBem-vindo(a), " + devUsuario.getNome() + "!");
        System.out.println("Você foi inscrito no: " + bootcamp.getNome());

        // 4. Menu de Opções
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n-------------------------------------------");
            System.out.println("Escolha uma ação:");
            System.out.println("1 - Listar Conteúdos Inscritos");
            System.out.println("2 - Progredir (Concluir Próximo Conteúdo)");
            System.out.println("3 - Ver Conteúdos Concluídos e XP Total");
            System.out.println("4 - Editar Nome do Desenvolvedor");
            System.out.println("5 - Adicionar Nova Mentoria (Personalizada)");
            System.out.println("0 - Sair do Sistema");
            System.out.print("Opção: ");

            try {
                opcao = Integer.parseInt(leitor.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, digite um número válido.");
                continue;
            }

            switch (opcao) {
                case 1:
                    System.out.println("\n>> Conteúdos Inscritos: " + devUsuario.getConteudosInscritos());
                    break;
                case 2:
                    devUsuario.progredir();
                    System.out.println("\n>> Sucesso! Você progrediu na trilha.");
                    break;
                case 3:
                    System.out.println("\n>> Conteúdos Concluídos: " + devUsuario.getConteudosConcluidos());
                    System.out.println(">> XP TOTAL ACUMULADO: " + devUsuario.calcularTotalXp());
                    break;
                case 4:
                    System.out.print("Digite o novo nome para o Dev: ");
                    devUsuario.setNome(leitor.nextLine());
                    System.out.println(">> Nome atualizado para: " + devUsuario.getNome());
                    break;

                case 0:
                    System.out.println("Finalizando sistema... Bons estudos, " + devUsuario.getNome() + "!");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }
        leitor.close();
    }
}