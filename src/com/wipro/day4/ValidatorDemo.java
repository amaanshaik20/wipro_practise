package com.wipro.day4;

import java.util.Scanner;

class StringValidator {
	public StringValidator() {
		
	}
 
//write your Logic here:
    private String email;
    public StringValidator(String email){
        this.email=email;
    }
    public boolean isValidEmail(){
         boolean contains1=false;
         boolean contains2=false;
         for(int i=0;i<email.length();i++){
             if(email.charAt(i)=='@'){
                 contains1=true;
             }
             if(email.charAt(i)=='.'){
                 contains2=true;
             }
         }
         if(contains1&&contains2){
             return true;
         }
         return false;

    }
    

}
class PasswordValidator extends StringValidator{
    private String password;
    public PasswordValidator() {
		// TODO Auto-generated constructor stub
	}
    public PasswordValidator(String password){
        this.password=password;
    }
    public boolean containsAlpha(String str){
        for(int i=0;i<str.length();i++){
            if((str.charAt(i)>='a'&&str.charAt(i)<='z')||(str.charAt(i)>='A'&& str.charAt(i)<='Z')){
                return true;
            }
        }
        return false;
    }
    public boolean containsNum(String str){
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)>='0'&&str.charAt(i)<='9'){
                return true;
            }
        }
        return false;
    }

    public boolean isValidPassword(){
         if(password.length()<8){
             return false;
         }
         if(!containsAlpha(password)){
             return false;
         }
         if(!containsNum(password)){
             return false;
         }
         return true;
//        return true;
    }
}

//Non editable starts here    
public class ValidatorDemo {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String email = scanner.nextLine();
        StringValidator emailValidator = new StringValidator(email);

        if (emailValidator.isValidEmail()) {
            System.out.println("Valid email address.");
        } else {
            System.out.println("Invalid email address.");
        }

        String password = scanner.nextLine();
        PasswordValidator passwordValidator = new PasswordValidator(password);

        if (passwordValidator.isValidPassword()) {
            System.out.println("Valid password.");
        } else {
            System.out.println("Invalid password. Password must contain at least 8 characters, including letters and digits.");
        }

        scanner.close(); 
    }
}
//Non editable ends here
