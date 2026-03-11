import java.util.regex.*;
/**
 * Write a description of class Question2 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Question2
{
    public static void main(String[] args){
        String name = " ";
        String age = "abc";
        String phone = "98A76";
        
        boolean valid = true;
        if(name.trim().isEmpty()){
            System.out.println("Name cannot be empty");
            valid = false;
        }
        
        if(!age.matches("[0-9]+")){
            System.out.println("Age must be numeric");
            valid = false;
        }
        
        if(age.matches("[0-9]+")){
            int ageValue = Integer.parseInt(age);
            if(ageValue < 16 || ageValue > 100){
                System.out.println("Age must be between 16 and 100");
                valid = false;
            }
        }
        
        if(!Pattern.matches("[0-9]{10}", phone)){
            System.out.println("Phone number must contain 10 digits");
            valid = false;
        }
        
        if(valid){
            System.out.println("All inputs are valid");
        }
        }
}