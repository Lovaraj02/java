public class Vowelcount {
    public static void main(String[] args){
        int c = 0;
        String s = "Interview";
        s = s.toLowerCase();
        for(int i=0; i<s.length();i++){
            char ch = s.charAt(i);
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                c++;
            }
        }System.out.println(c);
        
        }
    }

