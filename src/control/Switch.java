package control;

import static java.awt.SystemColor.text;

public class Switch {
    public static void main(String[] args) {
        String format = "rar";

        switch (format){
            case "text":
               System.out.println("This is a Text file");
               break;
            case "ppt":
                System.out.println("This is a PPT file");
                break;
            case "docx":
                System.out.println("This is a document");
                break;
            case "pdf":
                System.out.println("This is a pdf file");
                break;
            case "word":
                System.out.println("This is a ms word file");
                break;
            default:
                System.out.println("File format not supported");
        }
        int month = 2;
        switch (month){
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                System.out.println("This month has 31 days");
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                System.out.println("This month has 30 days");
                break;
            default:
                System.out.println("This month has 28 or 29 days");
        }
    }
}
