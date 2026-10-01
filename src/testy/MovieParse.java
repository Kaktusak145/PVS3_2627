package testy;

import fileworks.DataExport;
import fileworks.DataImport;

import java.util.ArrayList;

//Vytvořit třídu Movie.
//Film má název, rok vydání, žánr a rating.
//
//1. do konzole vypiště film s nejlepším ratingem
//2. do konzole vypište počet filmů, které vyšly po roce 2000
//3. do souboru horrors.txt vypište všechny horrory.
//
//Vygenerujte gist a ten (odkazem URL) odevzdejte na:
//https://forms.cloud.microsoft/Pages/ResponsePage.aspx?id=f_BDFfkwekCetYp67EGP_1pSNPXTVBFPg7PGychWGEdUN1U0UTg3WTRUUTRPMFkzTDBXWks4OFNLWSQlQCNjPTEu
public class MovieParse {
    public static void main(String[] args) {
        DataImport di = new DataImport("data/movieList.txt");
        DataExport de = new DataExport("horrors.txt");

        String hisgestRated = "";
        double highestRating = Double.MIN_VALUE;

        ArrayList<String> Movie = new ArrayList<>();

        while (di.hasNext()){
            String line = di.readLine();
            String[] tokens = line.split(";");
            String name = tokens[0];
            int year = Integer.parseInt(tokens[1]);
            String zanr = tokens[2];
            double rating = Double.parseDouble(tokens[3]);

          /* Movie topmovie = new Movie(name, year, zanr, rating);
            if (topmovie.getRating() > highestRating )  {
                highestRating = topmovie.getRating();

            }


            if (year > 2000 );







        }
        di.finishImport();
        di.finishExport();*/

    }
 }

}