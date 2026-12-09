package Functional_Interface;
import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
/**
 * Lambda
 */

 /**
  * InnerLambda
  */
 
public class Lambda {

    
    public interface zero  {
       void greet();
        
    }
    public interface one{
        int square(int a);
    }
    public interface many{
        int add(int a, int b);
    }
    // public interface Predicate<T>{
    //     boolean test(int n);
    // }
    
    public static  class Student{
    String name;
    int age;

    Student(String name, int age ){
        this.name=name;
        this.age=age;
    }
    
 }
    

    public static void main(String[] args) {
        zero z=()-> System.out.println("hello");
        z.greet();
        one o=(  a) -> a*a ;
        System.out.println(o.square(5));

        many m=( a,  b) -> a+b;
       System.out.println( m.add(3,7));
     
    //  Predicate

    //    Predicate<Integer> isEven=n -> n%2==0;
    //    System.out.println(isEven.test(5));

    // Predicate<Integer> p1=n -> n%2==0;     
    // Predicate<Integer> p2=n -> n%2==0;

    List<Integer> numbers=Arrays.asList(10,15,20,25,30,35);

    Predicate<Integer> isEven= n -> n%2==0;

    numbers.stream().filter(isEven).forEach(System.out::println);

    //Function

    Function<Integer,Integer> square=n -> n*n;

    System.out.println( "Function square " +square.apply(5));


    Function<Integer,Integer> multiply=n -> n*2;
    Function<Integer,Integer> add=n -> n+10;

    Function<Integer,Integer> result=multiply.compose(add);   

    System.out.println(result.apply(5));

    // Consumer

    Consumer<Student> display=s -> {
        System.out.println("Name " + s.name );
        System.out.println("Age " + s.age);
    };

   Student s1=new Student("Amit", 20);

    display.accept(s1);
       
    // Supplier
    Supplier<Integer> randomNum=() -> new Random().nextInt(100);
    System.out.println(randomNum.get());

     Supplier<LocalDateTime> dateTime=() -> LocalDateTime.now();

     System.out.println(dateTime.get());
    }
}