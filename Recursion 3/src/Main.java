import java.util.ArrayList;

class recursion{
    // 11
    public static boolean isSorted(int arr[], int idx){
        if(idx==arr.length-1){
            return true;
        }
        if(arr[idx] < arr[idx+1]){
            return isSorted(arr, idx+1);
        }
        else{
            return false;
        }
    }

    // Recursion
    // 12
    public static int callGuests(int n){
        if(n <= 1){
            return 1;
        }
        //Single
        int ways1 = callGuests(n-1);
        //Pair
        int ways2 = (n-1) * callGuests(n-2);
        return ways1 + ways2;
    }


    // 13
    public static void printSubset(ArrayList<Integer> subset){
        for(int i=0; i<subset.size(); i++){
            System.out.print(subset.get(i) + " ");
        }
        System.out.println();
    }
    public static void findSubsets(int n, ArrayList<Integer> subset){
        if(n == 0){
            printSubset(subset);
            return;
        }
        //add
        subset.add(n);
        findSubsets(n-1, subset);
        //does not add
        subset.remove(subset.size()-1);
        findSubsets(n-1, subset);
    }

    public static void main(String[] args) {
        int arr[] = {1,3,3};
        System.out.println(isSorted(arr, 0));
        System.out.println();

        System.out.println(callGuests(4));
        System.out.println();

        int n = 3;
        ArrayList<Integer> subset = new ArrayList<>();
        findSubsets(n, subset);
    }
}