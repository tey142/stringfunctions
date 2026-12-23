import java.util.Scanner;
public class pangram {
    static boolean ispan(String str){
        boolean[] seen=new boolean[26];
        int uniquecount=0;
        for(char c:str.toLowerCase().toCharArray()){
            if(c>='a' && c<='z'){
                int index=c-'a';
                if(!seen[index]){
                    seen[index]=true;
                    uniquecount++;
                    if(uniquecount==26){
                        return true;
                    }
                }
            }
        }
        return false;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the string to check whether or not is is a pangram: ");
        String str=sc.nextLine();
        System.out.println(ispan(str));
    }
}
