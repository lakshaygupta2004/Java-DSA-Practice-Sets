import java.util.*;
class sorting{
    public void printArray(int[] arr){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
}                                                      //Sorting
public class Main {
    public static void main(String[] args) {
        int arr[] = {7,8,3,1,2};
        int temp = 0;

        //Bubble Sort

        for(int i=0; i<arr.length-1; i++){
            for(int j=0; j<arr.length-i-1; j++){
                if(arr[j] > arr[j+1]){
                    temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        sorting s = new sorting();
        s.printArray(arr);

        //Selection Sort

        int smallest = 1;
        for(int i=0; i<arr.length-1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[smallest] > arr[j]) {
                    temp = arr[smallest];
                    arr[smallest] = arr[i];
                    arr[i] = temp;
                }
            }
        }
        s.printArray(arr);

        //Insertion Sort

        for(int i=0; i<arr.length; i++){
            int current = arr[i];
            int j = i-1;
            while (j >= 0 && current < arr[j]){
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = current;
        }
        s.printArray(arr);
    }
}