package Collections;
import java.util.*;



public class Trial {
    public static class A{
        private int a=10;
        public void set(int a){
            this.a=a;
        }
        public void get(){
            System.out.println(a);

        }
    }
    public static void main(String[] args) throws Exception {
       A obj=new A();
       obj.get();

       String s=null;
       int a=0;
       System.out.println(s+" " +a);
       try{
        int c=10/0;
        System.out.println("done"+c);
       }
       catch(Exception e){
        System.out.println("has exc" + e );
       }
       


    }
}
