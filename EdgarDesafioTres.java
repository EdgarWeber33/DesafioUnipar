
import java.util.Scanner;
import java.util.ArrayList;

public class EdgarDesafioTres {


    public static void main(String[]args ){


        //Varíavel caixa pra mostrar o valor que tenho no meu caixa atualmente.

        double caixa = 100.0;


        ArrayList<String> nomes = new ArrayList<>();
        ArrayList<Double> precos = new ArrayList<>();
        ArrayList<Integer> quantidades = new ArrayList<>();


        //Menu de opções para escolha : ( compra / venda / estoque / financeiro.


        Scanner scanner =  new Scanner(System.in);
        int opcao;


        while(true){

            System.out.println("====Menu de opções====");
            System.out.println("1- Setor de compras");
            System.out.println("2- Setor de vendas");
            System.out.println("3- Setor estoque");
            System.out.println("4- Setor financeiro");
            System.out.println("5- Sair");

            opcao = scanner.nextInt();



            switch(opcao){
                case 1:
                    System.out.println("Você escolheu o setor de compras: ");
                    caixa = comprar(nomes, precos, quantidades, scanner, caixa);

                    break;

                case 2:
                    System.out.println("Você escolheu o setor de vendas: ");
                    caixa = venda(nomes, precos, quantidades, scanner, caixa);

                    break;

                case 3:
                    System.out.println("Você escolheu o setor de estoque: ");
                    estoque(nomes, quantidades);

                    break;

                case 4:
                    System.out.println("Você escolheu o setor financeiro: ");
                    financeiro(caixa);

                    break;

                case 5:
                    System.out.println("Sair do sistema..");
                    return; // encerra o programa

                default:
                    System.out.println("Opção invalida!");
            }





        }




    }



    public static  double comprar(ArrayList<String> nomes, ArrayList<Double> precos, ArrayList<Integer> quantidades ,Scanner scanner, double caixa){
        //Qual produto?
        System.out.println("Digite o nome do produto: ");
        scanner.nextLine();  // limpa o ENTER que ficou no buffer
        String nome = scanner.nextLine();


        //Qual valor do produto?
        System.out.println("Digite o valor do produto: ");
        double preco = scanner.nextDouble();

        //Qual a quantidade do produto?
        System.out.println("Digite o quantidade do produto: ");
        int quantidade = scanner.nextInt();
        scanner.nextLine();  // Limpar o buffer

        double valorTotal = preco * quantidade;



        if(valorTotal > caixa){
            System.out.println("Valor insuficiente! Você tem o total de R$ " + caixa + "e precisa de R$ " + valorTotal + ".");
            return caixa;
        }



        nomes.add(nome);
        precos.add(preco);
        quantidades.add(quantidade);

        caixa = caixa - valorTotal;


        System.out.println("Produto adicionado com sucesso! Agora você tem o total de R$ " + caixa);
        return caixa;



    }




    public static double venda(ArrayList<String> nomes, ArrayList<Double> precos, ArrayList<Integer> quantidades, Scanner scanner, double caixa){

        System.out.println("Produtos disponiveis para a venda: ");
        for (int i = 0; i < nomes.size(); i++) {
            System.out.println("Produto: " + nomes.get(i) + "Quantidade: " + quantidades.get(i));

        }

        System.out.println("Qual produto deseja vender? ");
        String nome =  scanner.nextLine();

        int posicao = nomes.indexOf(nome);  // preciso entender BEM melhor isso aqui

        if(posicao >= 0){
            System.out.println("Produto encontrado");
            System.out.println("Preço: " + precos.get(posicao));
            System.out.println("Quantidade: " + quantidades.get(posicao));


            //Qual quantidade quero vender?

            System.out.println("Qual a quantidade que você deseja vender? ");
            int quantidade = scanner.nextInt();

            scanner.nextLine(); // limpando buffer



            // verificação se tenho a quantidade disponível dentro da minha Array,
            if(quantidade <= quantidades.get(posicao)){

                double valorFinal = precos.get(posicao) * quantidade * 1.05;  // Ditando qual será o valor final

                caixa = caixa + valorFinal;  // Atualizando o valor que recebi no meu caixa após a venda.


                int quantidadeAtual = quantidades.get(posicao);
                int novaQuantidade = quantidadeAtual - quantidade;

                quantidades.set(posicao, novaQuantidade);


            }


            System.out.println("Venda realizada com sucesso! Novo caixa R$" + caixa + ".");

        }
        else{
            System.out.println("Nenhum produto encontrado");
        }

        return caixa;




    }



    public static void estoque(ArrayList<String> nomes, ArrayList<Double> precos, ArrayList<Integer> quantidades){

        System.out.println("Produtos disponiveis para a estoque: ");
        for (int i = 0; i < nomes.size(); i++) {
            System.out.println("Produto: " + nomes.get(i) + "Quantidade: " + quantidades.get(i));
        }

    }





    public static void financeiro(double caixa){

        System.out.println("====FINANCEIRO====");
        System.out.println("Saldo em caixa: R$" + caixa);


    }









}
