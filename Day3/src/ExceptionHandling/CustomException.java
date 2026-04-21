package ExceptionHandling;

class InvalidAgeException extends Exception{
    public InvalidAgeException(String msg){
        super(msg);
    }
}

public class CustomException {
    static void checkAge(int age) throws InvalidAgeException{
        if(age>=18){
            System.out.println("You can vote...");
        }else{
            throw new InvalidAgeException("You are Minor...");
        }
    }

    public static void main(String[] args) {
        try{
            checkAge(12);
        }catch (InvalidAgeException e){
            System.out.println(e.getMessage());
        }
    }
}
