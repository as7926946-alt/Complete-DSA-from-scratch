import java.util.InputMismatchException;
import java.util.Scanner;

// public class J {
//     public static void main(String[]args){
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         if(n<=0){
//             System.out.println("Array is empty");
//             return;
//         }
//         int[]arr=new int[n];
//         for(int i=0;i<arr.length;i++){
//             arr[i]=sc.nextInt();
//         }
//         int largest=arr[0];
//         int sl=0;
//         boolean found=false;
//         for(int i=1;i<arr.length;i++){
//             if(largest<arr[i]){
//                 sl=largest;
//                 largest=arr[i];
//                 found=true;
//             }
//             else if(largest>arr[i] && (!found || sl<arr[i])){
//                 sl=arr[i];
//                 found=true;
//             }
//         }
//         if(found){
//             System.out.println(sl);
//         }
//         else{
//             System.out.println("No second largest");
//         }
//         sc.close();
//     }
// }

// public class J{
//     public static void main(String[]args){
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         if(n<=0){
//             System.out.println("Array is empty");
//             return;
//         }
//         int[]arr=new int[n];
//         for(int i=0;i<arr.length;i++){
//             arr[i]=sc.nextInt();
//         }
        // int k=sc.nextInt();
        // if(k<=0){
        //     System.out.println("Invalid k");
        //     return;
        // }
        // if(k>=arr.length){
        //     k=k%arr.length;
        // }
//         int temp=0;
//             while(k>0){
//          for(int i=arr.length-2;i>=0;i--){
//             temp=arr[i];
//             arr[i]=arr[i+1];
//             arr[i+1]=temp;
            
//          }
//          k--;
//         }
//     }
// }

// public class J{
//     public static void reverse(int arr[],int start,int end){
//         int temp=0;
//         int i=start;
//         int j=end;
//         while(i<j){
//                 temp=arr[i];
//                 arr[i]=arr[j];
//                 arr[j]=temp;
//                 i++;
//                 j--;
//         }

//     }
//     public static void main(String[]args){
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         if(n<=0){
//             System.out.println("Array is empty");
//             return;
//         }
//         int []arr=new int[n];
//         for(int i=0;i<arr.length;i++){
//             arr[i]=sc.nextInt();
//         }
//          int k=sc.nextInt();
//         if(k<0){
//             System.out.println("Invalid k");
//             return;
//         }
//         if(k>=arr.length){
//             k=k%arr.length;
//         }
//         reverse(arr,0,arr.length-1);
//         reverse(arr,0,k-1);
//         reverse(arr,k,arr.length-1);
//          for(int i=0;i<arr.length;i++){
//             System.out.println(arr[i]);
//          }
    
//     }
   
// }

// public class J{
//     public static void main(String[]args){
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         if(n<=0){
//             System.out.println("Array is empty");
//             return;
//         }
//         int []arr=new int[n];
//         for(int i=0;i<arr.length;i++){
//             arr[i]=sc.nextInt();
//         }
//         int i=0;
//             for (int j=0;j<arr.length;j++){
//                 if(arr[j]==0){
//                     continue;
//                 }
//                 else{
//                     arr[i]=arr[j];
//                      i++;
//                 }
//             } 
//             for(int k=i;k<arr.length;k++){
//                 arr[k]=0;
//             }   
            
//              for(int p=0;p<arr.length;p++){
//                 System.out.println(arr[p]);
//             }  
//         }
        
//     }

public class J{
    public static void checkDivison(int a,int b)throws ArithmeticException{
        int result=a/b;
        System.out.println(result);
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        try{
            int a=sc.nextInt();
        int b=sc.nextInt();
            checkDivison(a, b);
        } 
        catch(ArithmeticException e){
        System.out.println("Cannot divide by 0");
    }
       catch(InputMismatchException e){
        System.out.println("Input is not valid");
        sc.next();
    }

        try{
        int n=sc.nextInt();
         if (n <= 0) {
        System.out.println("Invalid array size");
    } else {
        int[]arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int index=sc.nextInt();
        System.out.println(arr[index]);
    } 
}
    catch(ArrayIndexOutOfBoundsException e){
        System.out.println("Invalid index");
    }
    catch(NegativeArraySizeException e){
        System.out.println("Negative array size");
    }
      catch(InputMismatchException e){
        System.out.println("Input is not valid");
    }
    finally{
        System.out.println("Program execution completed");
    }
}
}