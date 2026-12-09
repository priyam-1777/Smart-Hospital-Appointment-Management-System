package Collections;

public class Collect {

    static class A<T>{
        T a;
        A(T a){
            this.a=a;
        }

        T result(){
            return a;
        }
    }
    public static void main(String[] args) {
        A obj=new A("Hello");
        System.out.println(obj.result());
        A obj1=new A(15);
        System.out.println(obj1.result());
    }
}
