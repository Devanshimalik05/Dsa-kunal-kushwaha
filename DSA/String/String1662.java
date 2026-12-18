import java.text.StringCharacterIterator;
import javax.xml.transform.SourceLocator;
public class String1662{
    public boolean StringareEqual(String[] word1, String[] word2){
        int i=0;
        int j=0;
        int p=0; 
        int q=0;
        StringBuilder s1 = new StringBuilder();
        StringBuilder s2 = new StringBuilder();
        while(i<word1.length && j<word2.length){
            if(word1[i].charAt(p)!= word2[j].charAt(q)){
                return false;
            }
            p++;
            q++;
            if(p==word1[i].length()){
                i++;
                p=0;
            }
            if(q==word2[j].length()){
                j++;
                q=0;
            }
        }
        return i == word1.length && j == word2.length;
    }

    public static void main(String[] args) {
        String word1[] = {"a","bc"};
        String word2[] ={"ab","c"};
        String1662 obj = new String1662();
        boolean ans = obj.StringareEqual(word1, word2);
        System.out.println(ans);
    }
}


       







 


    