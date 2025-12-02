// 1) Reverse a string without using StringBuilder.
public class Strrev{
    public static void main(String[] args){
        String s = "java";
        String re = "";
        for(int i=s.length()-1; i>=0;i--){
            re = re+s.charAt(i);
        }
        System.out.println(re);
    }
}