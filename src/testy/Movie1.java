package testy;

public class Movie1 {

    public class MovieParse {
        String name;
        int year;
        String zanr;
        double rating;



        MovieParse(String name, int year, String zanr,double rating){
            this.name = name;
            this.year = year;
            this.zanr = zanr;
            this.rating = rating;
        }

        public String getName () {
            return name;
        }

        public int getYear () {
            return year;
        }

        public String getZanr () {
            return zanr;
        }

        public double getRating () {
            return rating;
        }

        public void setName (String name){
            this.name = name;
        }

        public void setYear ( int year){
            this.year = year;
        }

        public void setZanr (String zanr){
            this.zanr = zanr;
        }

        public void setRating ( double rating){
            this.rating = rating;
        }


    }
}
