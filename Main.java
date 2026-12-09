import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import java.util.*;
public class  Main{
public static void main(String[] args) throws IOException  {
    // System.out.println("hello");
    File f1=new File("First.txt");
    // f1.createNewFile();
    // System.out.println(f1.exists());
    // System.out.println(f1.getPath());
    FileWriter fw=new FileWriter("First.txt");
    fw.write("hellllllooo ");
    fw.write("adsfdg ");
    fw.append("werfgh");

    fw.close();
    FileWriter fw2=new FileWriter("second.txt",true);
    // fw2.write("hello");
    // fw2.append( "\nworld" );
    fw2.close();
    FileReader r1=new FileReader("second.txt");
    int n=0;
    while((r1.read())!=-1){
        System.out.print((char)r1.read());
    }
}
}
