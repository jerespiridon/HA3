public class H1_main {




    public static void main(String[] args) throws Exception {
       
     double guthaben = 500.0;
     double monEingang = 100.0;
     int rating = 5;
     boolean warnhinweis = false;
     boolean negativ = false;

        if (guthaben < 0) {
            negativ = true;
            
        }
        else {
            negativ = false;
        }
        if (guthaben > 0) {
            rating += 3 ;
        }
        if (guthaben == 0) {
            rating += 2 ;
        }
        if(guthaben < 0 && Math.abs(monEingang) >= Math.abs(guthaben)) {
            rating += 1 ;
        }
        if (guthaben < 0 && Math.abs(monEingang) < Math.abs(guthaben)) {
            rating -= 1;
        }
        if (guthaben < 0 && Math.abs(monEingang) < Math.abs(guthaben) && rating < 0) {
            warnhinweis = true;
        }
        else {
            warnhinweis = false;
        }
    }
}
