public class Main {
    public static void main(String[] args) {

                                                                 //Practice set
     /*  float [] marks = {45.7f,67.5f,78.6f,56.4f,34.2f};
       float sum = 0;
       for(float element:marks){
           sum = sum + element;
       }
        System.out.println(sum);       */

      /*  float [] marks = {45.7f,67.5f,78.6f,56.4f,34.2f};
        float num = 45.7f;
        boolean isinarray = false;
        for(float element:marks){
            if(num==element){
                isinarray = true;
                break;
            }
        }
        if(isinarray){
            System.out.println("value is present in the array");
        }
        else{
            System.out.println("value is not present in the array");
        }                                                                    */

      /*  float [] marks = {45.7f,67.5f,78.6f,56.4f,34.2f};
        float sum = 0;
        for(float element:marks){
            sum = sum + element;
        }
        System.out.println(sum/marks.length);         */

     /*   int [][] mat1 = { {1 ,2 ,3},
                          {4 ,5 ,6}};
        int [][] mat2 = { {5 ,2 ,8},
                          {4 ,7 ,3}};
        int [][] result = { {0 ,0 ,0},
                            {0 ,0 ,0}};
        for (int i=0;i<mat1.length;i++){
            for (int j=0;j<mat1[i].length;j++){
                result[i][j] = mat1[i][j] + mat2[i][j];
                System.out.print(result[i][j] + " ");
            }
            System.out.println("");
        }                               */

    /*    int [] arr = {1 ,2 ,3 ,4 ,5 ,6};
        int l = arr.length;
        int temp;
        int n = Math.floorDiv(l,2);
        for (int i=0;i<n;i++){
            temp = arr[i];
            arr[i] = arr[l-i-1];
            arr[l-i-1] = temp;
        }
        for (int element: arr){
            System.out.println(element + " ");
        }                                               */

    /*    int [] arr = {1 ,2 ,3 ,45 ,4 ,5 ,0 ,6};
        int max = 0;
        for (int e: arr){
            if(e>max){
                max = e;
            }
        }
        System.out.println("maximum value of this array = " + max);    */

     /*   int [] arr = {1 ,2 ,3 ,45 ,4 ,5 ,0 ,6};
        int min = 0;
        for (int e: arr){
            if(e<min){
                min = e;
            }
        }
        System.out.println("minimum value of this array = " + min);     */

        int [] arr = {1 ,2 ,3 ,4 ,5 ,6};
        boolean issorted = true;
        for (int i=0;i<arr.length-1;i++){
            if (arr[i] > arr[i+1]){
                issorted = false;
                break;
            }
        }
        if(issorted){
            System.out.println("array is sorted");
        }
        else{
            System.out.println("array is not sorted");
        }
    }
}