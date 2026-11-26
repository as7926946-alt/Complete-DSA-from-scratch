import java.util.*;
// public class J {
//     public static void main(String[] args) {
//     Scanner sc=new Scanner(System.in);
//     int n=sc.nextInt();
//     if(n<=0){
//         System.out.println("Array is empty ");
//         return;
//     }
//     int[]arr=new int[n];
//     for(int i=0;i<arr.length;i++){
//         arr[i]=sc.nextInt();
//     }
//     int temp=arr[0];
//     for(int i=0;i<arr.length-1;i++){
//         arr[i]=arr[i+1];
//     }
//     arr[arr.length - 1] = temp;
//     for(int i=0;i<arr.length;i++){
//         System.out.println(arr[i]);
//     }

// }
// }

public class J{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
      ArrayList<Integer> list=new ArrayList<>();
      int n=sc.nextInt();
      for(int i=0;i<n;i++){
        list.add(sc.nextInt());
      }
      System.out.println(list);
      if(list.size()>2)
      System.out.println(list.get(2));
    if(list.size()>1)
      list.set(1, 100);
    System.out.println(list);
      if(!list.isEmpty())
      list.remove(list.size()-1);
System.out.println(list);
System.out.println(list.size());

    }
}