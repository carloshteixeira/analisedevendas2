package application;

import entities.Sale;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
import java.util.Set;

public class Program {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Entre o caminho do arquivo: ");
        String path = sc.nextLine();

        List<Sale> sales = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] fields = line.split(",");

                Integer month = Integer.parseInt(fields[0]);
                Integer year = Integer.parseInt(fields[1]);
                String seller = fields[2];
                Integer items = Integer.parseInt(fields[3]);
                Double total = Double.parseDouble(fields[4]);

                sales.add(new Sale(month, year, seller, items, total));
            }

            Set<String> sellers = new HashSet<>();

            for (Sale sale : sales) {
                sellers.add(sale.getSeller());
            }

            System.out.println();
            System.out.println("Total de vendas por vendedor:");

            for (String seller : sellers) {

                Double totalSold = sales.stream()
                        .filter(s -> s.getSeller().equals(seller))
                        .map(Sale::getTotal)
                        .reduce(0.0, Double::sum);

                System.out.printf("%s - R$ %.2f%n",
                        seller,
                        totalSold);
            }

        } catch (IOException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        sc.close();
    }
}