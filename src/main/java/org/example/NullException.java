package org.example;

public class Main {
    static Integer generateException(){
        Integer i = null;
        return i;
    }
}
class Main1{
    public static void main(String[] args){
        try{
            Integer j = Main.generateException();
            j.toString();
        }
        catch (NullPointerException e) {
            System.out.println("The variable contains a null reference");
            System.out.println("\n" +e);
            System.out.println("\n Stack trace: ");
            e.printStackTrace();
        }
    }
}