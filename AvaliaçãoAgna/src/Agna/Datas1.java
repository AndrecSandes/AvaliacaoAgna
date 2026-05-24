package Agna;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Datas1 {

    public static String ultimoDiaMes(String data) {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        LocalDate dataFormatada = LocalDate.parse(data, formatter);

        LocalDate ultimoDia = dataFormatada.withDayOfMonth (dataFormatada.lengthOfMonth());

        return ultimoDia.format(formatter);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite uma data (Ex: dd/MM/yyyy): ");

        String data = scanner.nextLine();

        System.out.println("Último dia do mês: " + ultimoDiaMes(data));

        scanner.close();
    }
}

