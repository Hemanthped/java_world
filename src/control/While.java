package control;

public class While {
    public static void main(String[] args) {
        boolean notFound = true;
        while (notFound){
            int randomnumber = (int)(Math.random()*11);
            System.out.println("Generated Random number: "+randomnumber);
            if(randomnumber==10){
                notFound = false;
            }
        }

    }
}
