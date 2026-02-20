class AgeException extends Exception{
    AgeException(String message){
        super(message);
    }
}
public class Except{
    public static void ageValue(int age)throws AgeException{
        if(age<18){
            throw new AgeException("Not eligible");
        } else{
            System.out.println("Eligible");
        }
    }
    public static void main(String[] args) {
        try{
            ageValue(14);
        }
        catch(AgeException e){
            System.out.println("Error Caught: " + e.getMessage());
        }
    }
}