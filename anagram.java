import java.util.Scanner;
import java.util.Arrays;
public class anagram{
    static boolean isana(char[] st1, char[] st2){
        int s1=st1.length;
        int s2=st2.length;
        if(s1!=s2){
            return false;
        }
        Arrays.sort(st1);
        Arrays.sort(st2);
        for(int i=0; i<s1; i++){
            if(st1[i]!=st2[i]){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a string: ");
        String string1=sc.nextLine();
        System.out.println("enter another string to check if it is an anagram of the other one: ");
        String string2=sc.nextLine();
        char[] st1=string1.toCharArray();
        char[] st2=string2.toCharArray();
        if(isana(st1, st2)==true){
            System.out.println("they are anagrams");
        }
        else{
            System.out.println("they are not anagrams");
        }
    }
}