class recursion{
    // 7

    public static void printRev(String str, int idx){
        if(idx==0){
            System.out.print(str.charAt(idx));
            return;
        }
        System.out.print(str.charAt(idx));
        printRev(str, idx-1);
    }


    // 8
    public static void printPerm(String str1, String permutation){
        if(str1.length()==0){
            System.out.println(permutation);
            return;
        }
        for(int i=0; i< str1.length(); i++){
            char currChar = str1.charAt(i);
            String newStr = str1.substring(0, i) + str1.substring(i+1);
            printPerm(newStr, permutation+currChar);
        }
    }


    // 9
    public static int countPaths(int i, int j, int n, int m){
        if(i == n || j == m){
            return 0;
        }
        if(i == n-1 && j == n-1){
            return 1;
        }
        // move downwards
        int downPaths = countPaths(i+1, j, n, m );
        // move right
        int rightPaths = countPaths(i, j+1, n, m);
        return downPaths + rightPaths;
    }


    // 10
    public static int placeTiles(int n, int m){
        if(n == m){
            return 2;
        }
        if(n < m){
            return 1;
        }
        //Vertically
        int vertPlacements = placeTiles(n-m, m);
        //Horizontally
        int horiPlacements = placeTiles(n-1, m);
        return vertPlacements + horiPlacements;
    }
                                               //Recursion
    public static void main(String[] args) {

        String str = "abcd";
        printRev(str, str.length()-1);
        System.out.println();
        System.out.println();

        String str1 = "abc";
        printPerm(str1, "");
        System.out.println();

        int n = 3, m = 3;
        int totalPaths = countPaths(0, 0, n, m);
        System.out.println(totalPaths);
        System.out.println();

        System.out.println(placeTiles(4, 2));
    }
}