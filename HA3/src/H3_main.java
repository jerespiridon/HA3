public class H3_main {
    
    public static void main(String[] args) throws Exception {
        int max = 100;
        int fix = 10;
        int wartend = 50;
        boolean istVoll = false;

        if(max - fix >= wartend) {
            fix += wartend;
            wartend = 0;
            if(fix == max) {
                istVoll = true;
            }   
            else {
                istVoll = false;
            }
        }
        else {
           wartend -= (max - fix);
           fix = max;
           istVoll = true;
        }
    }
    
}
