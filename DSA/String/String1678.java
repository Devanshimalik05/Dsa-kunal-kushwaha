import java.text.StringCharacterIterator;

import javax.xml.transform.SourceLocator;

public class String1678{
    public String interpret(String command){
        StringBuilder ans = new StringBuilder();
        for(int i=0; i<command.length(); i++){
            if(command.charAt(i)=='G'){
                ans.append('G');
            }
            else if(command.charAt(i)=='(' && command.charAt(i+1)==')'){
                ans.append('o');
                i++;
            }
            else{
                ans.append("al");
                i+=3;
            }
        }
        return ans.toString();
    }
    public static void main(String[] args) {
    
        String command = "G()(al)";
        String1678 obj = new String1678();
        String result = obj.interpret(command);
        System.out.println(result);
    } 
}







 


    