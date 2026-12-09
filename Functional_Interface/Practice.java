package Functional_Interface;
import java.util.*;
/**
 * Practice
 */
public class Practice {
    // static class atm{
    //     private int bal;
    //     public void showBal(){
    //         System.out.println(bal);
    //     }
         
    //     public void addAmt(int a){
    //         bal+=a;
    //     }

    // }


    // static class Mythread1 extends Thread{
         
    //     public void start(){
    //         System.out.println("running");
    //     }
    // }
    //  static class Mythread2 extends Thread{
         
    //     public void start(){
    //         System.out.println("running 2");
    //     }
    // }
    interface A{
        default void show(){
            System.out.println("a");
        }
    }
    interface B{
        default  void show(){
            System.out.println("b");
        }
    }
    static class multiple implements A,B{
        @Override 
        public void show(){
            A.super.show();
            B.super.show();
        }
    }


    public static void main(String[] args) {
        try{
            System.out.println(10/0);
        }
        catch(Exception e){
            System.out.println(e);
        }
        // Mythread1 t1=new Mythread1();
        // Mythread2 t2=new Mythread2();
        // while(true){
        //     t1.start();
        // t2.start();
        // }
        
        // multiple m=new multiple();
        // m.show();

        // char ch='a';

        // int asc= (int) ch;
        // System.out.println(asc);
        // char s=(char) asc;
        // System.out.println(s);

        // char a='5';

        // int aa=a-'0';
        // System.out.println(aa);

        int[] arr={2,7,4,8,10};

        PriorityQueue<Integer> pq=new PriorityQueue<>((a,b) -> b-a);
        for(int n:arr){
            pq.add(n);
        }

        while(!pq.isEmpty()){
            System.out.print(pq.poll() +" ");
        }
        int a=123;
        int sum=0;
        while(a!=0){
            sum+=a%10;
            a/=10;
        }
        System.out.println(sum);




    }
}