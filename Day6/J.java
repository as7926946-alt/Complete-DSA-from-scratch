import java.util.*;
// public class J {
//     public static void main(String[]args){
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         if(n<=0){
//             System.out.println("Array is empty");
//             return;
//         }
//         int arr[]=new int[n];
//         for(int i=0;i<arr.length;i++){
//             arr[i]=sc.nextInt();
//         }
//         int i=0;
//         for(int j=1;j<arr.length;j++){
//             if(arr[j]!=arr[i]){
//                 i++;
//                 arr[i]=arr[j];
//             }
//         }
//         int count=i+1;
//         System.out.print("Unique elements: ");
//         for(int j = 0; j < count; j++) {
//             System.out.print(arr[j] + " ");
//         }

//         System.out.println("\nTotal unique elements: " + count);

//         sc.close();
        
//     }
// }

  class InvalidAgeException extends Exception{
        InvalidAgeException(String message){
            super(message);
        }
     }
public class J{
    public static void checkAge(int age) throws InvalidAgeException{
        if(age>=18){
            System.out.println("Eligible");
        }
        else {
    throw new InvalidAgeException("Age is not valid");
}
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int age=sc.nextInt();
      try{
       checkAge(age);
    }
    catch(InvalidAgeException e){
        System.out.println("Invalid age exception");
    }
    }
}