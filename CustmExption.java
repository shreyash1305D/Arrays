class InvalidAgeException extends RuntimeException{
    private String msg = "Invalid age";
    InvalidAgeException(){}
    InvalidAgeException(String msg){
        this.msg = msg;  
    }

    public String toString(){
        return "InvalidAgeException: " + msg;
    }

    
}

class Site{
    private void homePage(){
        System.out.println("Welcome to this site");
    }
    public void login(int age){
        if(age>=70){
            homePage();
        }else{
            throw new InvalidAgeException(" Please enter valid age");
        }
    }
}


public class CustmExption {
    public static void main(String[] args) {
        Site s1 = new Site();
        int age = 50;
        try {
            s1.login(age);
        } catch (InvalidAgeException e) {
            System.out.println(e);
        }

    }
}
