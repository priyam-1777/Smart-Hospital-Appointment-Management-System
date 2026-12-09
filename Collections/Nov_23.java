package Collections;
import java.util.*;
public class Nov_23 {
    public static void main(String[] args) {
//         ArrayList<String> students = new ArrayList<>();

// students.add("Aman");
// students.add("Rahul");
// students.add("Priya");
// students.add("Nehal");
// students.add("Rohitt");

// System.out.println(students);
// System.out.println(students.get(2));
// students.set(1, "Karan");
// students.remove("Neha");
// System.out.println(students.contains("Aman"));
// System.out.println(students.size());
// System.out.println(students);

// HashSet<Integer> set1 = new HashSet<>();
// HashSet<Integer> set2 = new HashSet<>();

// set1.add(10);
// set1.add(20);
// set1.add(30);
// set1.add(40);

// set2.add(30);
// set2.add(40);
// set2.add(50);
// set2.add(60);

// HashSet<Integer> union = new HashSet<>(set1);
// union.addAll(set2);
// System.out.println("Union:" + union);

// HashSet<Integer> intersection = new HashSet<>(set1);
// intersection.retainAll(set2);
// System.out.println("Intersection:" + intersection);

// HashSet<Integer> difference = new HashSet<>(set1);
// difference.removeAll(set2);
// System.out.println(" Difference:" + difference); 

        
               
 LinkedList<Integer> list = new LinkedList<>();
list.add(10);
list.add(20);
list.add(30);
list.add(40);
list.add(50);

list.addFirst(5);
list.addLast(60);
System.out.println(list);

System.out.println("First: " + list.getFirst());
System.out.println("Last: " + list.getLast());
list.removeFirst();
list.removeLast();
System.out.println(list);

    }
}
