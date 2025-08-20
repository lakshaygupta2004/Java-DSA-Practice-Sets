import java.util.HashSet;

class Recursion {
    // 1
    public static void towerOfHanoi(int n, String src, String helper, String dest) {
        if (n == 1) {
            System.out.println("transfer disk " + n + " from " + src + " to " + dest);
            return;
        }
        towerOfHanoi(n - 1, src, dest, helper);
        System.out.println("transfer disk " + n + " from " + src + " to " + dest);
        towerOfHanoi(n - 1, helper, src, dest);
    }
                                                                 //Recursion

    // 2
    public static void moveALLx(String str, int idx, int count, String newString){
        if(idx==str.length()){
            for(int i=0; i<count; i++){
                newString += 'x';
            }
            System.out.println(newString);
            return;
        }
        char currChar = str.charAt(idx);
        if(currChar=='x'){
            count++;
            moveALLx(str, idx+1, count, newString);
        } else{
            newString += currChar;
            moveALLx(str, idx+1, count, newString);
        }
    }

    // 3
    public static boolean[] map = new boolean[26];
    public static void removeDuplicate(String str1, int idx, String newString){
        if(idx==str1.length()){
            System.out.println(newString);
            return;
        }
        char currChar = str1.charAt(idx);
        if(map[currChar - 'a']){
            removeDuplicate(str1, idx+1, newString);
        } else{
            newString += currChar;
            map[currChar - 'a'] = true;
            removeDuplicate(str1, idx+1, newString);
        }
    }

    // 4

    public static void subsequences(String str2, int idx, String newString){
        if(idx==str2.length()){
            System.out.println(newString);
            return;
        }
        char currChar = str2.charAt(idx);
        //to be in subsequence
        subsequences(str2, idx+1, newString+currChar);
        //not to be in subsequence
        subsequences(str2, idx+1, newString);
    }


    // 5  (Unique subsequence)
    public static void subsequences(String str3, int idx, String newString, HashSet<String> set){
        if(idx==str3.length()){
            if(set.contains(newString)){
                return;
            } else{
                System.out.println(newString);
                set.add(newString);
                return;
            }
        }
        char currChar = str3.charAt(idx);
        //to be in subsequence
        subsequences(str3, idx+1, newString+currChar, set);
        //not to be in subsequence
        subsequences(str3, idx+1, newString, set);
    }


    // 6
    public static String[] keypad = {".", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tu", "vwx", "yz"};
    public static void printComb(String str4,int idx, String combination){
        if(idx==str4.length()){
            System.out.println(combination);
            return;
        }
        char currChar = str4.charAt(idx);
        String mapping = keypad[currChar - '0'];
        for(int i=0;i<mapping.length(); i++){
            printComb(str4,idx+1, combination+mapping.charAt(i));
        }
    }
    public static void main(String[] args) {
        int n=3;
        towerOfHanoi(n, "S", "H", "D");
        System.out.println();

        String str = "axbcxxd";
        moveALLx(str, 0, 0, "");
        System.out.println();

        String str1 = "abbaccda";
        removeDuplicate(str1, 0, "");
        System.out.println();

        String str2 = "abc";
        subsequences(str2, 0, "");
        System.out.println();

       String str3 = "aaa";
       HashSet<String> set = new HashSet<>();
       subsequences(str3, 0, "", set);
        System.out.println();

       String str4 = "23";
       printComb(str4, 0, "");
    }
}