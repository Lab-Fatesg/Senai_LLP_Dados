import java.util.Random;


public class Main {
    public static void main(String[] args) {
        int dadosQtd = 1;
        String[] desenho;
        Random gerador = new Random();
        if(args.length > 0){
            try {
                dadosQtd = Integer.parseInt(args[0]);
            }
            catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro para a quantidade de dados");
                return;
            }
        }


        for(int i = 1; i <= dadosQtd;i++){
            int dado = gerador.nextInt(6) + 1;
            switch (dado) {
                case 1 -> desenho = new String[]{
                    "+-------+",
                    "|       |",
                    "|   o   |",
                    "|       |",
                    "+-------+"
                };
                 case 2 -> desenho = new String[]{
                    "+-------+",
                    "| o     |",
                    "|       |",
                    "|     o |",
                    "+-------+"
                };
            case 3 -> desenho = new String[]{
                    "+-------+",
                    "| o     |",
                    "|   o   |",
                    "|     o |",
                    "+-------+"
                };
            case 4 -> desenho = new String[]{
                    "+-------+",
                    "| o   o |",
                    "|       |",
                    "| o   o |",
                    "+-------+"
                };
            case 5 -> desenho = new String[]{
                    "+-------+",
                    "| o   o |",
                    "|   o   |",
                    "| o   o |",
                    "+-------+"
                };
            case 6 -> desenho = new String[]{
                    "+-------+",
                    "| o   o |",
                    "| o   o |",
                    "| o   o |",
                    "+-------+"
                };


                default -> throw new AssertionError();
            }


            System.out.printf("O dado %d rolou o valor %d:%n", i, dado);
            for (String linha : desenho) {
                System.out.println(linha);
            }
            System.out.println();
        }
    }
}
