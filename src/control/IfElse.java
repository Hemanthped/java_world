package control;
public class IfElse {
    public static void main(String[] args) {
        int input = 0;
        if (input != 0) {
            System.out.println("Input divided by "+input +" is not zero");
        }else{
            System.out.println("input can't be zero");
        }

        int hour = 22;
        if(hour<12){
            System.out.println("Good morning");
        } else if (hour >= 12 && hour < 18) {
            System.out.println("Good Afternoon");
        }else if(hour>18&&hour<21){
            System.out.println("Good evening");
    } else {
            System.out.println("Good Night");
        }

        }
    }
