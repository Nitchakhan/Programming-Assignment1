// 692115015 Nitchakhan Wongprateepsiri 
// 692115015@cmu.ac.th

import java.util.Scanner;
import java.io.File;
import java.util.Vector;

public class P1 {
    public static void main(String[] args) throws Exception {
        if (args.length < 2 || (!args[0].equals("-n") && !args[0].equals("-f") && !args[0].equals("-l"))) {
            System.out.println("Usage: java P1 <-n|-f|-l> <csv-file>");
            return;
        }

        String option = args[0];
        Vector<Student> list = new Vector<>();

        try (Scanner sc = new Scanner(new File(args[1]), "UTF-8")) {
            for (int i = 0; i < 7 && sc.hasNextLine(); i++) {
                sc.nextLine();
            }

            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] cols = line.split(",", -1);
                if (cols.length >= 4) {
                    list.add(new Student(cols[1].trim(), cols[2].trim(), cols[3].trim()));
                }
            }
        }

        for (int i = 0; i < list.size() - 1; i++) {
            int min = i;
            for (int j = i + 1; j < list.size(); j++) {
                Student a = list.get(j);
                Student b = list.get(min);
                boolean isSmaller = false;

                if (option.equals("-n")) {
                    isSmaller = Long.parseLong(a.getId()) < Long.parseLong(b.getId());
                }
                else if (option.equals("-f")) {
                    isSmaller = a.getFirstName().compareTo(b.getFirstName()) < 0;
                }
                else {
                    isSmaller = a.getLastName().compareTo(b.getLastName()) < 0;
                }

                if (isSmaller) {
                    min = j;
                }
            }
            Student temp = list.get(i);
            list.set(i, list.get(min));
            list.set(min, temp);
        }
        for (int i = 0; i < list.size(); i++) {
            Student s = list.get(i);
            System.out.println(s.getId() + " " + s.getFirstName() + " " + s.getLastName());
        }
    }
}
