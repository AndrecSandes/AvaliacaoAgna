package Agna;

import java.util.Scanner;

public class Data {

    public static String nomeDoMes(String data) {
        String mesNumero = data.substring(2, 4);
        
        switch (mesNumero) {
            case "01":
                return "Janeiro";

            case "02":
                return "Fevereiro";

            case "03":
                return "Março";

            case "04":
                return "Abril";

            case "05":
                return "Maio";

            case "06":
                return "Junho";

            case "07":
                return "Julho";

            case "08":
                return "Agosto";

            case "09":
                return "Setembro";

            case "10":
                return "Outubro";

            case "11":
                return "Novembro";

            case "12":
                return "Dezembro";

            default:
                return "Mês inválido";
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite uma data (Ex: DDMMAAAA): ");
        String data = scanner.nextLine();

        String resultado = nomeDoMes(data);

        System.out.println("Mês: " + resultado);

        scanner.close();
    }
}