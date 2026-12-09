
package Functional_Interface;
import java.util.*;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
public class Dec_1 {
    public static class Employee{
        String name;
        int id;
        int salary;

        Employee(String name, int id, int salary){
            this.name=name;
            this.salary=salary;
            this.id=id;
        }

        // public String toString() {
        //     return name + " (ID: " + id + ", Salary: " + salary + ")";
        // }
    }
  public static void main(String[] args){
      List<Employee> list=new ArrayList<>();

      
      list.add(new Employee("Rahul", 101, 10000));
     list.add(new Employee("Priya", 102, 55000));
     list.add(new Employee("Amit", 103, 42000));
     list.add(new Employee("Sneha", 104, 38000));
     list.add(new Employee("Vikram", 105, 68000));
     list.add(new Employee("Ananya", 106, 25000));
     list.add(new Employee("Rohan", 107, 45000));

    //  salary > 40000
    Predicate<Employee> maxSalary= e -> e.salary> 40000;

    list.stream().filter(maxSalary).forEach(System.out::println);
    
    // 
    Function<Employee,String> upperCase= e -> e.name.toUpperCase();
       for(int i=0;i<list.size();i++){
        System.out.println(upperCase.apply(list.get(i)));
       }
        
    


    // 
     
    Consumer<Employee> display = e -> {
        System.out.println("Name " + e.name + " ID " + e.id +" Salary " + e.salary);
    };

    for(int i=0;i<list.size(); i++){
        display.accept(list.get(i));
    }
}
}
