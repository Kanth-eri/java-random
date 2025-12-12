import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        String textoBruto = "Paulínia – SP (28 de fevereiro)\n" +
                "Uberaba – MG (02 de março)\n" +
                "Horizonte – CE (06 de março)\n" +
                "Telêmaco Borba – PR (21 de março)\n" +
                "Monte Mor – SP (24 de março)\n" +
                "Suzano – SP (02 de abril)\n" +
                "Vinhedo – SP (02 de abril)\n" +
                "Botucatu – SP (14 de abril)\n" +
                "Goiana – PE (05 de maio)\n" +
                "Otacílio Costa – SC (10 de maio)\n" +
                "Agudos – SP (27 de julho)\n" +
                "Piracicaba – SP (01 de agosto)\n" +
                "Rio Verde – GO (05 de agosto)\n" +
                "Campo Grande – MS (26 de agosto)\n" +
                "Santa Rosa de Viterbo – SP (04 de setembro)\n" +
                "Ponta Grossa – PR (15 de setembro)\n" +
                "Feira de Santana – BA (18 de setembro)\n" +
                "Porto Feliz – SP (13 de outubro)\n" +
                "Itapira – SP (24 de outubro)\n" +
                "Itatiba – SP (01 de novembro)\n" +
                "Itapetininga – SP (05 de novembro)\n" +
                "Araçatuba – SP (02 de dezembro)\n" +
                "Sapucaia – RJ (07 de dezembro)\n" +
                "Ouro Branco – MG (12 de dezembro)\n" +
                "Jundiaí – SP (14 de dezembro)\n" +
                "Betim – MG (17 de dezembro)\n" +
                "Dourados – MS (20 de dezembro)";
        String[] linhas = textoBruto.split("\n");
        int numeroLinhas = linhas.length;

        System.out.println(numeroLinhas);


    }
}