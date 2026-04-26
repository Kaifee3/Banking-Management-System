//public class Recursion {
//    public static int sum(int num) {
//        if (num == 0) {
//            return 0;
//        }
//        return num + sum(num - 1);
//
//    }
//
//    public static void main(String[] args) {
//        int result = sum(5);
//        System.out.println("Sum: " + result);
//    }
//}


//public class Recursion {
//    public static int oddsum(int num) {
//        if (num == 0) {
//            return 0;
//        }
//        if(num % 2 != 0) {
//             return num + oddsum(num - 1);
//        }
//        else {
//            return oddsum(num - 1);
//        }
//    }
//
//    public static void main(String[] args) {
//        int result = oddsum(5);
//        System.out.println("Sum of odd number: " + result);
//    }
//}


//public class Recursion {
//    public static int sum(int[] arr, int n) {
//        if (n == 0) {
//            return 0;
//        }
//        return sum(arr, n - 1) + arr[n - 1];
//    }
//
//    public static void main(String[] args) {
//        int[] arr ={1,2,3,4,5};
//        int n=arr.length;
//        System.out.println("Sum: " + sum(arr,n));
//    }
//}


//public class Recursion {
//    public static int Max(int[] arr,int n){
//        //int max = arr[0];
//        if(n == 1) {
//            return arr[0];
//        }
//        return Math.max(arr[n-1],Max(arr,n-1));
//    }
//    public static void main(String[] args) {
//        int[] arr ={6,1,2,3,4,5};
//        int n1=arr.length;
//        System.out.println("Max: " + Max(arr,n1));
//    }
//}


//public class Recursion {
//    public static void Reverse(int[] arr,int n) {
//       if(n<0){
//           return;
//       }
//       System.out.print(arr[n]+" ");
//       Reverse(arr,n-1);
//
//    }
//    public static void main(String[] args) {
//        int[] arr ={6,1,20,3,4,5};
//        int n=arr.length-1;
//        System.out.println("Reverse array: ");
//        Reverse(arr,n);
//
//    }
//}


public class Recursion {
    public static void Reverse(int[] arr,int i,int j) {
        if(i>=0){
            return;
        }
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
        Reverse(arr,i+1,j-1);
    }
    public static void main(String[] args) {
        int[] arr ={6,1,20,3,4,5};
        int n=arr.length-1;
        Reverse(arr,0,n-1);
        for(int i=0;i<n;i++) {
            System.out.print(arr[i] + " ");
        }
    }
}