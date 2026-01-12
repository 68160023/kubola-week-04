import java.io.*;
import java.util.*;

public class lab3_3 {

    static class Student {
        String id;
        int mid, fin, ass, total;
        char grade;

        Student(String id, int mid, int fin, int ass) {
            this.id = id;
            this.mid = mid;
            this.fin = fin;
            this.ass = ass;
            this.total = mid + fin + ass;
            this.grade = calGrade(total);
        }

        static char calGrade(int total) {
            if (total >= 80) return 'A';
            else if (total >= 70) return 'B';
            else if (total >= 60) return 'C';
            else if (total >= 50) return 'D';
            else return 'F';
        }
    }

    static List<Student> readFile(String fileName) throws Exception {
        List<Student> list = new ArrayList<>();
        Scanner sc = new Scanner(new File(fileName));
        while (sc.hasNext()) {
            String id = sc.next();
            int m = sc.nextInt();
            int f = sc.nextInt();
            int a = sc.nextInt();
            list.add(new Student(id, m, f, a));
        }
        sc.close();
        return list;
    }

    static double avg(int[] data) {
        double sum = 0;
        for (int x : data) sum += x;
        return sum / data.length;
    }

    static double sd(int[] data) {
        double mean = avg(data);
        double sum = 0;
        for (int x : data)
            sum += Math.pow(x - mean, 2);
        return Math.sqrt(sum / data.length);
    }

    static void writeGroup(PrintWriter pw, String title, List<Student> list) {
        pw.println(title);
        pw.println("ID\tMid\tFinal\tAssign\tTotal\tGrade");

        int[] mid = new int[list.size()];
        int[] fin = new int[list.size()];
        int[] ass = new int[list.size()];
        int[] total = new int[list.size()];

        int i = 0;
        int A=0,B=0,C=0,D=0,F=0;

        for (Student s : list) {
            pw.printf("%s\t%d\t%d\t%d\t%d\t%c%n",
                    s.id, s.mid, s.fin, s.ass, s.total, s.grade);

            mid[i] = s.mid;
            fin[i] = s.fin;
            ass[i] = s.ass;
            total[i] = s.total;

            switch (s.grade) {
                case 'A': A++; break;
                case 'B': B++; break;
                case 'C': C++; break;
                case 'D': D++; break;
                case 'F': F++; break;
            }
            i++;
        }

        pw.println("\nMax");
        pw.printf("%d\t%d\t%d\t%d%n",
                Arrays.stream(mid).max().getAsInt(),
                Arrays.stream(fin).max().getAsInt(),
                Arrays.stream(ass).max().getAsInt(),
                Arrays.stream(total).max().getAsInt());

        pw.println("\nMin");
        pw.printf("%d\t%d\t%d\t%d%n",
                Arrays.stream(mid).min().getAsInt(),
                Arrays.stream(fin).min().getAsInt(),
                Arrays.stream(ass).min().getAsInt(),
                Arrays.stream(total).min().getAsInt());

        pw.println("\nAverage");
        pw.printf("%.2f\t%.2f\t%.2f\t%.2f%n",
                avg(mid), avg(fin), avg(ass), avg(total));

        pw.println("\nSD");
        pw.printf("%.2f\t%.2f\t%.2f\t%.2f%n",
                sd(mid), sd(fin), sd(ass), sd(total));

        pw.println("\nGrade Summary");
        pw.printf("A=%d B=%d C=%d D=%d F=%d%n", A,B,C,D,F);
        pw.println("--------------------------------------------------");
    }

    public static void main(String[] args) {
        try {
            List<Student> g1 = readFile("D:\\mark1.txt");
            List<Student> g2 = readFile("D:\\mark2.txt");
            List<Student> g3 = readFile("D:\\mark3.txt");

            PrintWriter pw = new PrintWriter("D:\\reportAll.txt");

            writeGroup(pw, "Group 1", g1);
            writeGroup(pw, "Group 2", g2);
            writeGroup(pw, "Group 3", g3);

            // รวมทุกกลุ่ม
            List<Student> all = new ArrayList<>();
            all.addAll(g1);
            all.addAll(g2);
            all.addAll(g3);

            writeGroup(pw, "All Groups", all);

            pw.close();
            System.out.println("สร้างไฟล์ reportAll.txt เรียบร้อยแล้ว");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
