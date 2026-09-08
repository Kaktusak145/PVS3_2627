package Výuka.basics;

import fileworks.DataExport;
import fileworks.DataImport;

import java.io.IOException;
import java.sql.SQLOutput;

public class ParseFile {
    public static void main(String[] args) throws IOException {
        String path = "data/countries.txt";

        DataImport di = new DataImport(path);

        // di.printFile();

        // System.out.println(di.readLine()); // výpis jednoho řádku

        // TODO: Vypsat informace jednoho řádku

        // vypsat celý obsah bez PrintFile

        // di.reinitializeRead();

        // while (di.hasNext())
        //System.out.println(di.readLine());

        // String name;
        // String continent;
        // long population;
        // double avgAge;

        // di.readLine();
        // di.readLine();
        // di.readLine();
        // di.readLine();

        // di.hasNext();
        // načíst je z jednoho řádku
        // String radek = di.readLine();
        // String[]tokens = radek.split(";");

        // name = tokens[0];
        // continent = tokens[1];
        // population = Long.parseLong(tokens[2]);
        // avgAge = Double.parseDouble(tokens[3]);

        // System.out.println();
        // di.finishImport();


        Country czechia = new Country("Czech Republic",
                "Europe",
                10_000_000,
                85.0);
        System.out.println(czechia);

        DataExport de = new DataExport("output.txt");

        // Vypsat všechny řádky jako objekty (třídy Country)
        // 1. přečíst soubor
        // 1.1 přečíst radek
        // 1.2 do souboru output vypsat pouze země Evropy

        while (di.hasNext()) {
            String line = di.readLine();
            // rozsekat řádek
            String[] tokens = line.split(";");
            // udělat jednotlivy části
            String name = tokens[0];
            String continent = tokens[1];
            long population = Long.parseLong(tokens[2]);
            double avgAge = Double.parseDouble(tokens[3]);


            Country oneCountry = new Country(
                    name,
                    continent,
                    population,
                    avgAge
            );

            if (oneCountry.continent.equals("Europe")){
                de.writeLine(oneCountry.toString());

            }
            System.out.println(oneCountry);

            de.finishExport();
            di.finishImport();
        }
    }
}