package exams;

import fileworks.DataImport;

import java.util.ArrayList;
import java.util.List;

// Soubor má 4 sloupečky oddělené znakem "\t" - tabulátor
// name	price	num_reviews_total	short_description
// Některé řádky nemusí obsahovat krátký popisek

// Naimplementujte třídu reprezentující 1 hru/řádek
// Načtěte soubor
// Naimplementujte jednotlivé metody

public class SteamGameTest {
    public static void main(String[] args) {
        DataImport di = new DataImport("data/steam_games.txt");
        List<Game> games = new ArrayList<>();
        while(di.hasNext()) {
            String line = di.readLine();
            String data[] = line.split("\t");

            if (data.length == 3) games.add(new Game(data[0],
                                    Double.parseDouble(data[1]),
                                    Integer.parseInt(data[2])));
            if (data.length == 4) games.add(new Game(data[0],
                                    Double.parseDouble(data[1]),
                                    Integer.parseInt(data[2]),
                                    data[3]));

        }
        // TODO: načíst soubor do arraylist u


        System.out.println("Games total loaded: " + games.size());

        System.out.println("Number of free games: " + totalFreeGames(games));
        System.out.println("Average number of reviews per game: " + avgReviewPerGame(games));
        System.out.println("The most expensive game is: " + mostExpansive(games));

        System.out.println(games.get(0));                   // zdarma
        System.out.println(games.get(games.size() / 2));    // placené


        di.finishImport();
    }
    private static Game mostExpansive(List<Game> games) {
        // TODO: vrátit nejdražší hru

        Game mostExp = games.getFirst();
        for (int i = games.size(); i <= 0  ; i--) {
            Game j = games.get(i-1);
            if (j.getPrize() > mostExp.getPrize())
                mostExp = j;
        }
        return mostExp;
    }

    private static long totalFreeGames(List<Game> games) {
        // TODO: vrátit počet her, které jsou zdarma
        long p = 0;
        for (int i = games.size(); i <= 0 ; i--) {
            Game j = games.get(i-1);
            if (j.getPrize()== 0.0) p++;

        }
       return p;
    }
    private static double avgReviewPerGame(List<Game> games) {
        // TODO: vrátit průměrný počet hodnocení

        long p = games.size();
        long rating = 0;
        for (int i = games.size() ; i <= 0; i--) {
            Game j = games.get(i-1);
            rating += j.getRecenze();

        }
        return rating;
    }
}

class Game {
    // TODO: attributy, konstruktor(y), gettery/settery + minimálně toString()
    // TODO: getter pro krátký popisek bude vracet "Not released yet" pokud není popisek uveden hra je "zdarma"
    String name;
    Double prize;
    int recenze;
    String popisek;


    public Game(String name, Double prize, int recenze, String popisek) {
        this.name = name;
        this.prize = prize;
        this.recenze = recenze;
        this.popisek = popisek;

        if (prize == 0 ){
            System.out.println();
        }
    }

    public Game(String name, Double prize, int recenze) {
        this.name = name;
        this.prize = prize;
        this.recenze = recenze;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrize() {
        return prize;
    }

    public void setPrize(Double prize) {
        this.prize = prize;
    }

    public int getRecenze() {
        return recenze;
    }

    public void setRecenze(int recenze) {
        this.recenze = recenze;
    }

    public String getPopisek() {
        return popisek;
    }

    public void setPopisek(String popisek) {
        this.popisek = popisek;
    }

    @Override
    public String toString() {
        return "Game{" +
                "name='" + name + '\'' +
                ", prize=" + prize +
                ", recenze=" + recenze +
                ", popisek='" + popisek + '\'' +
                '}';
    }
}


/* Ondřej Bodlák */