import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class FullCRUDSchoolGUI {

    static final String DB_URL = "jdbc:mysql://localhost:3306/school?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    static final String USER = "root";
    static final String PASS = "dbms";

    JFrame frame;

    public FullCRUDSchoolGUI() {
        frame = new JFrame("School Management System");
        frame.setSize(1000, 550);

        JTabbedPane tabs = new JTabbedPane();
        tabs.add("Students", studentPanel());
        tabs.add("Teachers", teacherPanel());
        tabs.add("Marks", marksPanel());
        tabs.add("All Data", allDataPanel());

        frame.add(tabs);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    // ================= STUDENTS =================
    JPanel studentPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        DefaultTableModel model = new DefaultTableModel(
                new String[]{"ID", "Name", "Class"}, 0);
        JTable table = new JTable(model);

        JPanel btn = new JPanel();
        JButton load = new JButton("Load");
        JButton add = new JButton("Add");
        JButton update = new JButton("Update");
        JButton delete = new JButton("Delete");

        btn.add(load); btn.add(add); btn.add(update); btn.add(delete);

        // LOAD
        load.addActionListener(e -> {
            model.setRowCount(0);
            try (Connection c = DriverManager.getConnection(DB_URL, USER, PASS);
                 Statement s = c.createStatement()) {

                ResultSet rs = s.executeQuery("SELECT * FROM student");
                while (rs.next()) {
                    model.addRow(new Object[]{
                            rs.getString("student_id"),
                            rs.getString("student_name"),
                            rs.getString("class")
                    });
                }
            } catch (Exception ex) { ex.printStackTrace(); }
        });

        // ADD
        add.addActionListener(e -> {
            JTextField id = new JTextField();
            JTextField name = new JTextField();
            JTextField cls = new JTextField();

            JPanel p = new JPanel(new GridLayout(3,2));
            p.add(new JLabel("ID")); p.add(id);
            p.add(new JLabel("Name")); p.add(name);
            p.add(new JLabel("Class")); p.add(cls);

            if (JOptionPane.showConfirmDialog(null, p, "Add Student",
                    JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {

                try (Connection c = DriverManager.getConnection(DB_URL, USER, PASS)) {
                    PreparedStatement ps = c.prepareStatement("INSERT INTO student VALUES (?, ?, ?)");
                    ps.setString(1, id.getText());
                    ps.setString(2, name.getText());
                    ps.setString(3, cls.getText());
                    ps.executeUpdate();
                    JOptionPane.showMessageDialog(null, "Added!");
                } catch (Exception ex) { ex.printStackTrace(); }
            }
        });

        // UPDATE
        update.addActionListener(e -> {
            int r = table.getSelectedRow();
            if (r == -1) { JOptionPane.showMessageDialog(null, "Select row"); return; }

            String id = model.getValueAt(r, 0).toString();

            JTextField name = new JTextField(model.getValueAt(r,1).toString());
            JTextField cls = new JTextField(model.getValueAt(r,2).toString());

            JPanel p = new JPanel(new GridLayout(2,2));
            p.add(new JLabel("Name")); p.add(name);
            p.add(new JLabel("Class")); p.add(cls);

            if (JOptionPane.showConfirmDialog(null, p, "Update Student",
                    JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {

                try (Connection c = DriverManager.getConnection(DB_URL, USER, PASS)) {
                    PreparedStatement ps = c.prepareStatement(
                            "UPDATE student SET student_name=?, class=? WHERE student_id=?");
                    ps.setString(1, name.getText());
                    ps.setString(2, cls.getText());
                    ps.setString(3, id);
                    ps.executeUpdate();
                    JOptionPane.showMessageDialog(null, "Updated!");
                } catch (Exception ex) { ex.printStackTrace(); }
            }
        });

        // DELETE
        delete.addActionListener(e -> {
            int r = table.getSelectedRow();
            if (r == -1) { JOptionPane.showMessageDialog(null, "Select row"); return; }

            String id = model.getValueAt(r, 0).toString();

            try (Connection c = DriverManager.getConnection(DB_URL, USER, PASS)) {
                PreparedStatement ps = c.prepareStatement(
                        "DELETE FROM student WHERE student_id=?");
                ps.setString(1, id);
                ps.executeUpdate();
                JOptionPane.showMessageDialog(null, "Deleted!");
            } catch (Exception ex) { ex.printStackTrace(); }
        });

        panel.add(new JScrollPane(table));
        panel.add(btn, BorderLayout.SOUTH);
        return panel;
    }

    // ================= TEACHERS =================
    JPanel teacherPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        DefaultTableModel model = new DefaultTableModel(
                new String[]{"ID", "Name", "Subject"}, 0);
        JTable table = new JTable(model);

        JPanel btn = new JPanel();
        JButton load = new JButton("Load");
        JButton add = new JButton("Add");
        JButton update = new JButton("Update");
        JButton delete = new JButton("Delete");

        btn.add(load); btn.add(add); btn.add(update); btn.add(delete);

        load.addActionListener(e -> {
            model.setRowCount(0);
            try (Connection c = DriverManager.getConnection(DB_URL, USER, PASS);
                 Statement s = c.createStatement()) {

                ResultSet rs = s.executeQuery("SELECT * FROM teacher");
                while (rs.next()) {
                    model.addRow(new Object[]{
                            rs.getString(1),
                            rs.getString(2),
                            rs.getString(3)
                    });
                }
            } catch (Exception ex) { ex.printStackTrace(); }
        });

        add.addActionListener(e -> {
            JTextField id = new JTextField();
            JTextField name = new JTextField();
            JTextField sub = new JTextField();

            JPanel p = new JPanel(new GridLayout(3,2));
            p.add(new JLabel("ID")); p.add(id);
            p.add(new JLabel("Name")); p.add(name);
            p.add(new JLabel("Subject")); p.add(sub);

            if (JOptionPane.showConfirmDialog(null, p, "Add Teacher",
                    JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {

                try (Connection c = DriverManager.getConnection(DB_URL, USER, PASS)) {
                    PreparedStatement ps = c.prepareStatement("INSERT INTO teacher VALUES (?, ?, ?)");
                    ps.setString(1, id.getText());
                    ps.setString(2, name.getText());
                    ps.setString(3, sub.getText());
                    ps.executeUpdate();
                    JOptionPane.showMessageDialog(null, "Added!");
                } catch (Exception ex) { ex.printStackTrace(); }
            }
        });

        update.addActionListener(e -> {
            int r = table.getSelectedRow();
            if (r == -1) { JOptionPane.showMessageDialog(null, "Select row"); return; }

            String id = model.getValueAt(r,0).toString();

            JTextField name = new JTextField(model.getValueAt(r,1).toString());
            JTextField sub = new JTextField(model.getValueAt(r,2).toString());

            JPanel p = new JPanel(new GridLayout(2,2));
            p.add(new JLabel("Name")); p.add(name);
            p.add(new JLabel("Subject")); p.add(sub);

            if (JOptionPane.showConfirmDialog(null, p, "Update Teacher",
                    JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {

                try (Connection c = DriverManager.getConnection(DB_URL, USER, PASS)) {
                    PreparedStatement ps = c.prepareStatement(
                            "UPDATE teacher SET teacher_name=?, subject=? WHERE teacher_id=?");
                    ps.setString(1, name.getText());
                    ps.setString(2, sub.getText());
                    ps.setString(3, id);
                    ps.executeUpdate();
                    JOptionPane.showMessageDialog(null, "Updated!");
                } catch (Exception ex) { ex.printStackTrace(); }
            }
        });

        delete.addActionListener(e -> {
            int r = table.getSelectedRow();
            if (r == -1) { JOptionPane.showMessageDialog(null, "Select row"); return; }

            String id = model.getValueAt(r,0).toString();

            try (Connection c = DriverManager.getConnection(DB_URL, USER, PASS)) {
                PreparedStatement ps = c.prepareStatement(
                        "DELETE FROM teacher WHERE teacher_id=?");
                ps.setString(1, id);
                ps.executeUpdate();
                JOptionPane.showMessageDialog(null, "Deleted!");
            } catch (Exception ex) { ex.printStackTrace(); }
        });

        panel.add(new JScrollPane(table));
        panel.add(btn, BorderLayout.SOUTH);
        return panel;
    }

    // ================= MARKS =================
    JPanel marksPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        DefaultTableModel model = new DefaultTableModel(
                new String[]{"Student ID", "Subject", "Marks"}, 0);
        JTable table = new JTable(model);

        JPanel btn = new JPanel();
        JButton load = new JButton("Load");
        JButton add = new JButton("Add");
        JButton update = new JButton("Update");
        JButton delete = new JButton("Delete");

        btn.add(load); btn.add(add); btn.add(update); btn.add(delete);

        load.addActionListener(e -> {
            model.setRowCount(0);
            try (Connection c = DriverManager.getConnection(DB_URL, USER, PASS);
                 Statement s = c.createStatement()) {

                ResultSet rs = s.executeQuery("SELECT * FROM marks");
                while (rs.next()) {
                    model.addRow(new Object[]{
                            rs.getString(1),
                            rs.getString(2),
                            rs.getInt(3)
                    });
                }
            } catch (Exception ex) { ex.printStackTrace(); }
        });

        add.addActionListener(e -> {
            JTextField id = new JTextField();
            JTextField sub = new JTextField();
            JTextField marks = new JTextField();

            JPanel p = new JPanel(new GridLayout(3,2));
            p.add(new JLabel("Student ID")); p.add(id);
            p.add(new JLabel("Subject")); p.add(sub);
            p.add(new JLabel("Marks")); p.add(marks);

            if (JOptionPane.showConfirmDialog(null, p, "Add Marks",
                    JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {

                try (Connection c = DriverManager.getConnection(DB_URL, USER, PASS)) {
                    PreparedStatement ps = c.prepareStatement("INSERT INTO marks VALUES (?, ?, ?)");
                    ps.setString(1, id.getText());
                    ps.setString(2, sub.getText());
                    ps.setInt(3, Integer.parseInt(marks.getText()));
                    ps.executeUpdate();
                    JOptionPane.showMessageDialog(null, "Added!");
                } catch (Exception ex) { ex.printStackTrace(); }
            }
        });

        update.addActionListener(e -> {
            int r = table.getSelectedRow();
            if (r == -1) { JOptionPane.showMessageDialog(null, "Select row"); return; }

            String id = model.getValueAt(r,0).toString();

            JTextField sub = new JTextField(model.getValueAt(r,1).toString());
            JTextField marks = new JTextField(model.getValueAt(r,2).toString());

            JPanel p = new JPanel(new GridLayout(2,2));
            p.add(new JLabel("Subject")); p.add(sub);
            p.add(new JLabel("Marks")); p.add(marks);

            if (JOptionPane.showConfirmDialog(null, p, "Update Marks",
                    JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {

                try (Connection c = DriverManager.getConnection(DB_URL, USER, PASS)) {
                    PreparedStatement ps = c.prepareStatement(
                            "UPDATE marks SET subject=?, marks=? WHERE student_id=?");
                    ps.setString(1, sub.getText());
                    ps.setInt(2, Integer.parseInt(marks.getText()));
                    ps.setString(3, id);
                    ps.executeUpdate();
                    JOptionPane.showMessageDialog(null, "Updated!");
                } catch (Exception ex) { ex.printStackTrace(); }
            }
        });

        delete.addActionListener(e -> {
            int r = table.getSelectedRow();
            if (r == -1) { JOptionPane.showMessageDialog(null, "Select row"); return; }

            String id = model.getValueAt(r,0).toString();

            try (Connection c = DriverManager.getConnection(DB_URL, USER, PASS)) {
                PreparedStatement ps = c.prepareStatement(
                        "DELETE FROM marks WHERE student_id=?");
                ps.setString(1, id);
                ps.executeUpdate();
                JOptionPane.showMessageDialog(null, "Deleted!");
            } catch (Exception ex) { ex.printStackTrace(); }
        });

        panel.add(new JScrollPane(table));
        panel.add(btn, BorderLayout.SOUTH);
        return panel;
    }

    // ================= ALL DATA =================
    JPanel allDataPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        DefaultTableModel model = new DefaultTableModel(
                new String[]{"Student ID","Name","Class","Subject","Marks","Teacher"},0);
        JTable table = new JTable(model);
        JButton load = new JButton("Load All Data");

        load.addActionListener(e -> {
            model.setRowCount(0);
            try (Connection c = DriverManager.getConnection(DB_URL, USER, PASS);
                 Statement s = c.createStatement()) {

                ResultSet rs = s.executeQuery(
                        "SELECT s.student_id,s.student_name,s.class,m.subject,m.marks,t.teacher_name " +
                        "FROM student s LEFT JOIN marks m ON s.student_id=m.student_id " +
                        "LEFT JOIN teacher t ON m.subject=t.subject");

                while (rs.next()) {
                    model.addRow(new Object[]{
                            rs.getString(1), rs.getString(2), rs.getString(3),
                            rs.getString(4), rs.getInt(5), rs.getString(6)
                    });
                }
            } catch (Exception ex) { ex.printStackTrace(); }
        });

        panel.add(new JScrollPane(table));
        panel.add(load, BorderLayout.SOUTH);
        return panel;
    }

    public static void main(String[] args) {
        new FullCRUDSchoolGUI();
    }
}