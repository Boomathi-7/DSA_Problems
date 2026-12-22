class SecondLargest{
    public static void main(String[] args){
        int[] arr = {3, 10, 10, 5, 6};
        int max = arr[0];
        int second = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++){
            if (arr[i] > max){
                second = max;
                max = arr[i];
            }
            else if (arr[i] > second && arr[i] != max){
                second = arr[i];
            }
        }
        if (second == Integer.MIN_VALUE){
            System.out.println("Not Exist");
        }
        else{
            System.out.println(second);
        }
    }
}





import java.util.*;
class Main{
    public static void readArray(int arr[], int n, Scanner scan){
        for (int i = 0; i < n; i++){
            arr[i] = scan.nextInt();
        }
    }
    public static int secondLargest(int arr[], int n){
        Arrays.sort(arr);
        return arr[n-2];
    }
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int[] nums = new int[n];
        readArray(nums, n, scan);
        System.out.println(secondLargest(nums, n));
    }
}

// Another Method
import java.util.*;
class Main{
    public static void readArray(int arr[], int n, Scanner scan){
        for (int i = 0; i < n; i++){
            arr[i] = scan.nextInt();
        }
    } 
    public static int secondLargest(int arr[], int n){
        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        
        for (int j = 0; j < n; j++){
            if (arr[j] > largest){
                second = largest;
                largest = arr[j];
            }
            else if (arr[j] > second){
                second = arr[j];
            }
        }
        return second;
    }
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int[] nums = new int[n];
        readArray(nums, n, scan);
        System.out.println(secondLargest(nums, n));
    }
}
