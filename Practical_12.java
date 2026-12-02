// Practical 12: Student Result Processing with GUI (Swing) and File Handling
import java.awt.*;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.*;

public class Practical_12 {

    // Stores names and totals of all students entered (for ranking)
    static ArrayList<String> names = new ArrayList<>();
    static ArrayList<Integer> totals = new ArrayList<>();

    public static void main(String[] args) {
        JFrame f = new JFrame("Student Result Processing");
        f.setSize(420, 520);
        f.setLayout(new GridLayout(11, 2, 5, 5));
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextField nameField = new JTextField();
        JTextField[] marks = new JTextField[5];
        for (int i = 0; i < 5; i++) {
            marks[i] = new JTextField();
        }

        JLabel totalLbl = new JLabel();
        JLabel gradeLbl = new JLabel();
        JLabel cgpaLbl = new JLabel();
        JLabel rankLbl = new JLabel();
        JButton btn = new JButton("Calculate & Save");
        JLabel msgLbl = new JLabel();

        f.add(new JLabel(" Student Name:"));
        f.add(nameField);
        for (int i = 0; i < 5; i++) {
            f.add(new JLabel(" Subject " + (i + 1) + " Marks (0-100):"));
            f.add(marks[i]);
        }
        f.add(new JLabel(" Total Marks:"));
        f.add(totalLbl);
        f.add(new JLabel(" Grade:"));
        f.add(gradeLbl);
        f.add(new JLabel(" CGPA:"));
        f.add(cgpaLbl);
        f.add(new JLabel(" Rank:"));
        f.add(rankLbl);
        f.add(btn);
        f.add(msgLbl);

        btn.addActionListener(e -> {
            try {
                String name = nameField.getText().trim();
                if (name.isEmpty()) {
                    JOptionPane.showMessageDialog(f, "Please enter student name");
                    return;
                }

                // Total marks
                int total = 0;
                for (int i = 0; i < 5; i++) {
                    int m = Integer.parseInt(marks[i].getText().trim());
                    if (m < 0 || m > 100) {
                        JOptionPane.showMessageDialog(f, "Marks must be between 0 and 100");
                        return;
                    }
                    total = total + m;
                }

                // Percentage, Grade and CGPA
                double percent = total / 5.0;
                String grade;
                if (percent >= 90) grade = "O";
                else if (percent >= 80) grade = "A+";
                else if (percent >= 70) grade = "A";
                else if (percent >= 60) grade = "B+";
                else if (percent >= 50) grade = "B";
                else if (percent >= 40) grade = "C";
                else grade = "F";
                double cgpa = percent / 9.5;

                // Rank among classmates (higher total = better rank)
                names.add(name);
                totals.add(total);
                int rank = 1;
                for (int t : totals) {
                    if (t > total) rank++;
                }

                totalLbl.setText(total + " / 500");
                gradeLbl.setText(grade);
                cgpaLbl.setText(String.format("%.2f", cgpa));
                rankLbl.setText(rank + " out of " + totals.size());

                // Save report card into file
                // try-with-resources: file is closed automatically
                try (FileWriter fw = new FileWriter("report_cards.txt", true)) {
                    fw.write("===== REPORT CARD =====\n");
                    fw.write("Name  : " + name + "\n");
                    for (int i = 0; i < 5; i++) {
                        fw.write("Subject " + (i + 1) + " : " + marks[i].getText().trim() + "\n");
                    }
                    fw.write("Total : " + total + " / 500\n");
                    fw.write("Grade : " + grade + "\n");
                    fw.write("CGPA  : " + String.format("%.2f", cgpa) + "\n");
                    fw.write("Rank  : " + rank + " out of " + totals.size() + "\n\n");
                }

                msgLbl.setText("Saved to report_cards.txt");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(f, "Please enter valid numeric marks");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(f, "Error saving file: " + ex.getMessage());
            }
        });

        f.setVisible(true);
    }
}
