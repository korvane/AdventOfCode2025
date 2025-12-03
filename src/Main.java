import Days.Day1;
import Days.Day2;
import Days.Day3;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try {
            //System.out.println(Day1.p1(read("src/TestCases/d1.txt")));
            //System.out.println(Day1.p2(read("src/TestCases/d1.txt")));
            //System.out.println(Day2.p1(read("src/TestCases/d2.txt")));
            //System.out.println(Day2.p2(read("src/TestCases/d2.txt")));
            //System.out.println(Day3.p1(read("src/TestCases/d3.txt")));
            System.out.println(Day3.p2(read("src/TestCases/d3.txt")));
        } catch(IOException e) {
            e.printStackTrace();
        }
    }
    private static ArrayList<String> read(String st) throws IOException {
        ArrayList<String> ret = new ArrayList<>();
        Path file = Paths.get(st);
        Scanner s = new Scanner(file);
        while(s.hasNext()) {
            ret.add(s.nextLine());
        }
        return ret;
    }
}