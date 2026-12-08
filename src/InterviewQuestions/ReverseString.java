package InterviewQuestions;

public class ReverseString {
    public static void main(String[] args){
        String Keyword="Jitendra";
        String RevvedString = RevString(Keyword);
        System.out.println(RevvedString);
    }

    public static String RevString(String Name){
        char[] c = Name.toCharArray();
        int j = c.length-1;
        int i=0;
        while(i<j) {
            char k = c[i];
            c[i]=c[j];
            c[j]=k;
            i++;j--;
        }
        return new String(c);

    }
}
