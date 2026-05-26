


package ui;

import interfaces.*;
import models.*;
import repository.CampusRepository;
import utils.DataManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
import java.awt.event.*;

import java.io.*;

import java.util.*;

public class SmartCampus extends JFrame {

   
    private CampusRepository<Student>    studentRepo   = new CampusRepository<>();
    private CampusRepository<Course>     courseRepo    = new CampusRepository<>();
    private CampusRepository<Department> deptRepo      = new CampusRepository<>();
    private CampusRepository<Facility>   facilityRepo  = new CampusRepository<>();
    private CampusRepository<Classroom>  classroomRepo = new CampusRepository<>();

    
    private SecurityService  security  = new SecurityService ("SEC1","Campus Security", "Main Gate");
    private HealthCenter     health    = new HealthCenter    ("HC1", "Health Center",   "Block-C");
    private TransportService transport = new TransportService("TR1", "Campus Bus",      "A->B->C->Gate","A->B->C->Gate");

    
    private static final Color DARK  = new Color(28,  54,  93);
    private static final Color BLUE  = new Color(52,  152, 219);
    private static final Color GREEN = new Color(39,  174, 96);
    private static final Color RED   = new Color(192, 57,  43);
    private static final Color BG    = new Color(245, 248, 252);


    
    public SmartCampus() {
        setTitle("Smart University Campus Management System");
        setSize(1060, 720);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);

        loadAllData();
        
        System.out.println("Students loaded: " + studentRepo.size());
    System.out.println("Courses loaded: " + courseRepo.size());
    System.out.println("Classrooms loaded: " + classroomRepo.size());
    
        buildUI();

        addWindowListener(new WindowAdapter() {
            @Override public void windowClosing(WindowEvent e) {
                saveAllData();
                dispose();
            }
        });
        

        
        new javax.swing.Timer(120_000, e -> saveAllData()).start();
    }
        public void applyRole(String role) {
    JTabbedPane tabs = (JTabbedPane) getContentPane().getComponent(0);
    if (role.equals("Teacher")) {
        // Teacher can see: Dashboard, Students, Courses, Timetable
        tabs.setEnabledAt(3, false);  // Departments
        tabs.setEnabledAt(4, false);  // Facilities
        tabs.setEnabledAt(5, false);  // Classrooms
        tabs.setEnabledAt(8, false);  // Emergency
        tabs.setEnabledAt(9, false);  // Transport
    } else if (role.equals("Student")) {
        // Student can only see: Dashboard, Timetable, Campus Map
        tabs.setEnabledAt(1, false);  // Students
        tabs.setEnabledAt(2, false);  // Courses
        tabs.setEnabledAt(3, false);  // Departments
        tabs.setEnabledAt(4, false);  // Facilities
        tabs.setEnabledAt(5, false);  // Classrooms
        tabs.setEnabledAt(8, false);  // Emergency
        tabs.setEnabledAt(9, false);  // Transport
    }
    
}
    
    private void buildUI() {
        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("SansSerif", Font.BOLD, 12));

        tabs.addTab("Dashboard",   buildDashboard());
        tabs.addTab("Students",    buildStudentPanel());
        tabs.addTab("Courses",     buildCoursePanel());
        tabs.addTab("Departments", buildDeptPanel());
        tabs.addTab("Facilities",  buildFacilityPanel());
        tabs.addTab("Classrooms",  buildClassroomPanel());
        tabs.addTab("Campus Map",  buildMapPanel());
        tabs.addTab("Timetable",   buildTimetablePanel());
        tabs.addTab("Emergency",   buildEmergencyPanel());
        tabs.addTab("Transport",   buildTransportPanel());

        add(tabs);
    }

    private JPanel buildDashboard() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(DARK);

        JLabel title = new JLabel("Smart University Campus Management System", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        title.setBorder(BorderFactory.createEmptyBorder(28, 10, 10, 10));
        p.add(title, BorderLayout.NORTH);

        JPanel cards = new JPanel(new GridLayout(2, 3, 14, 14));
        cards.setOpaque(false);
        cards.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        cards.add(statCard("Total Students",   () -> String.valueOf(Student.totalStudents), new Color(41,128,185)));
        cards.add(statCard("Total Courses",    () -> String.valueOf(Course.totalCourses),   new Color(39,174, 96)));
        cards.add(statCard("Departments",      () -> String.valueOf(deptRepo.size()),       new Color(142,68,173)));
        cards.add(statCard("Facilities",       () -> String.valueOf(facilityRepo.size()),   new Color(211,84,  0)));
        cards.add(statCard("Classrooms",       () -> String.valueOf(classroomRepo.size()),  new Color(22,160,133)));
        cards.add(statCard("Transport Routes", () -> "1",                                  new Color(44, 62, 80)));

        p.add(cards, BorderLayout.CENTER);

        JLabel footer = new JLabel("Role: Admin  |  Data auto-saved every 2 minutes", SwingConstants.CENTER);
        footer.setForeground(new Color(180, 210, 240));
        footer.setBorder(BorderFactory.createEmptyBorder(0, 0, 12, 0));
        p.add(footer, BorderLayout.SOUTH);
        return p;
    }

    private JPanel statCard(String label, java.util.function.Supplier<String> valFn, Color c) {
        JPanel card = new JPanel(new BorderLayout(5, 5));
        card.setBackground(c);
        card.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
        JLabel lbl = new JLabel(label, SwingConstants.CENTER);
        lbl.setForeground(new Color(220, 235, 255));
        lbl.setFont(new Font("SansSerif", Font.PLAIN, 13));
        JLabel val = new JLabel(valFn.get(), SwingConstants.CENTER);
        val.setForeground(Color.WHITE);
        val.setFont(new Font("SansSerif", Font.BOLD, 42));
        card.add(lbl, BorderLayout.NORTH);
        card.add(val, BorderLayout.CENTER);
        return card;
    }

    private JPanel buildStudentPanel() {
        JPanel p = new JPanel(new BorderLayout(8, 8));
        p.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        p.setBackground(BG);

        String[] cols = {"ID", "Name", "Address", "Major", "Semester"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            @Override
public boolean isCellEditable(int r, int c) {
    return false;
}
        };
        JTable table = new JTable(model);
        table.setRowHeight(24);
        refreshStudents(model);

        JTextField fId = tf(), fName = tf(), fLoc = tf(), fMajor = tf();
        JComboBox<Integer> fSem = new JComboBox<>(new Integer[]{1,2,3,4,5,6,7,8});

        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        form.setOpaque(false);
        form.setBorder(BorderFactory.createTitledBorder("Add New Student"));
        form.add(new JLabel("ID:"));       form.add(fId);
        form.add(new JLabel("Name:"));     form.add(fName);
        form.add(new JLabel("Address:")); form.add(fLoc);
        form.add(new JLabel("Major:"));    form.add(fMajor);
        form.add(new JLabel("Semester:")); form.add(fSem);

        JButton add = btn("Add Student", GREEN);
        JButton del = btn("Delete Selected", RED);
        JButton enr = btn("Enroll in Course", BLUE);
        form.add(add); form.add(del); form.add(enr);

        add.addActionListener(e -> {
            if (fId.getText().trim().isEmpty() || fName.getText().trim().isEmpty()) {
                err("ID and Name are required!"); return;
            }
            if (studentRepo.findById(fId.getText().trim()) != null) {
                err("Student ID already exists!"); return;
            }
            Student s = new Student(fId.getText().trim(), fName.getText().trim(),
                    fLoc.getText().trim(), fMajor.getText().trim(),
                    (Integer) fSem.getSelectedItem());
            studentRepo.add(s);
            refreshStudents(model);
            fId.setText(""); fName.setText(""); fLoc.setText(""); fMajor.setText("");
        });

        del.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { err("Select a student first!"); return; }
            Student s = studentRepo.findById((String) model.getValueAt(row, 0));
            studentRepo.remove(s);
            Student.totalStudents--;
            refreshStudents(model);
        });

        enr.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0 || courseRepo.size() == 0) {
                err("Select a student and add courses first!"); return;
            }
            Student s = studentRepo.findById((String) model.getValueAt(row, 0));
            String[] cNames = courseRepo.getAll().stream()
                    .map(Course::getName).toArray(String[]::new);
            String chosen = (String) JOptionPane.showInputDialog(p,
                    "Choose course for " + s.getName() + ":", "Enroll",
                    JOptionPane.PLAIN_MESSAGE, null, cNames, cNames[0]);
            if (chosen != null) {
                for (Course c : courseRepo.getAll())
                    if (c.getName().equals(chosen)) { c.enrollStudent(s); break; }
                JOptionPane.showMessageDialog(p, s.getName() + " enrolled in " + chosen + "!");
            }
        });

        p.add(new JScrollPane(table), BorderLayout.CENTER);
        p.add(form, BorderLayout.SOUTH);
        return p;
    }

    private void refreshStudents(DefaultTableModel m) {
        m.setRowCount(0);
        for (Student s : studentRepo.getAll())
            m.addRow(new Object[]{s.getEntityID(), s.getName(), s.getLocation(),
                    s.getMajor(), s.getSemester()});
    }
   
    private JPanel buildCoursePanel() {
        JPanel p = new JPanel(new BorderLayout(8, 8));
        p.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        p.setBackground(BG);

        String[] cols = {"ID","Course Name","Instructor","Timing","Room#","Enrolled"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            @Override
public boolean isCellEditable(int r, int c) {
    return false;
}
        };
        JTable table = new JTable(model); table.setRowHeight(24);
        refreshCourses(model);

        JTextField fId = tf(), fName = tf(), fInst = tf(), fTime = tf(), fLoc = tf();

        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        form.setOpaque(false);
        form.setBorder(BorderFactory.createTitledBorder("Add New Course"));
        form.add(new JLabel("ID:"));         form.add(fId);
        form.add(new JLabel("Name:"));       form.add(fName);
        form.add(new JLabel("Instructor:")); form.add(fInst);
        form.add(new JLabel("Timing:"));     form.add(fTime);
        form.add(new JLabel("Room#:"));   form.add(fLoc);

        JButton add = btn("Add Course", GREEN);
        JButton del = btn("Delete Selected", RED);
        JButton sch = btn("Show Schedule", BLUE);
        form.add(add); form.add(del); form.add(sch);

        add.addActionListener(e -> {
            if (fId.getText().trim().isEmpty() || fName.getText().trim().isEmpty()) {
                err("ID and Name required!"); return;
            }
            Course c = new Course(fId.getText().trim(), fName.getText().trim(),
                    fLoc.getText().trim(), fInst.getText().trim(), fTime.getText().trim());
            courseRepo.add(c);
            refreshCourses(model);
            fId.setText(""); fName.setText(""); fInst.setText(""); fTime.setText(""); fLoc.setText("");
        });

        del.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { err("Select a course!"); return; }
            Course c = courseRepo.findById((String) model.getValueAt(row, 0));
            courseRepo.remove(c); Course.totalCourses--; refreshCourses(model);
        });

        sch.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { err("Select a course!"); return; }
            Course c = courseRepo.findById((String) model.getValueAt(row, 0));
            JOptionPane.showMessageDialog(p, c.generateSchedule(), "Schedule", JOptionPane.INFORMATION_MESSAGE);
        });

        p.add(new JScrollPane(table), BorderLayout.CENTER);
        p.add(form, BorderLayout.SOUTH);
        return p;
    }

    private void refreshCourses(DefaultTableModel m) {
        m.setRowCount(0);
        for (Course c : courseRepo.getAll())
            m.addRow(new Object[]{c.getEntityID(), c.getName(), c.getInstructor(),
                    c.getTiming(), c.getLocation(), c.getEnrolled().size()});
    }

    
    private JPanel buildDeptPanel() {
        JPanel p = new JPanel(new BorderLayout(8, 8));
        p.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        p.setBackground(BG);

        String[] cols = {"ID","Department Name","Floors","Students","Op. Cost ($)"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
           @Override
public boolean isCellEditable(int r, int c) {
    return false;
}
        };
        JTable table = new JTable(model); table.setRowHeight(24);
        refreshDepts(model);

        JTextField fId = tf(), fName = tf(), fLoc = tf(), fStud = tf();

        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        form.setOpaque(false);
        form.setBorder(BorderFactory.createTitledBorder("Add New Department"));
        form.add(new JLabel("ID:"));         form.add(fId);
        form.add(new JLabel("Name:"));       form.add(fName);
        form.add(new JLabel("Floors:"));   form.add(fLoc);
        form.add(new JLabel("# Students:")); form.add(fStud);

        JButton add = btn("Add Dept", GREEN);
        JButton del = btn("Delete", RED);
        JButton rep = btn("View Report", BLUE);
        JButton asc = btn("Assign Course", new Color(142,68,173));
        form.add(add); form.add(del); form.add(rep); form.add(asc);

        add.addActionListener(e -> {
            try {
                if (fId.getText().trim().isEmpty() || fName.getText().trim().isEmpty()) {
                    err("ID and Name required!"); return;
                }
                Department d = new Department(fId.getText().trim(), fName.getText().trim(),
                        fLoc.getText().trim(), Integer.parseInt(fStud.getText().trim()));
                deptRepo.add(d); refreshDepts(model);
                fId.setText(""); fName.setText(""); fLoc.setText(""); fStud.setText("");
            } catch (NumberFormatException ex) { err("Students must be a number!"); }
        });

        del.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { err("Select a department!"); return; }
            deptRepo.remove(deptRepo.findById((String) model.getValueAt(row, 0)));
            refreshDepts(model);
        });

        rep.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { err("Select a department!"); return; }
            Department d = deptRepo.findById((String) model.getValueAt(row, 0));
            JOptionPane.showMessageDialog(p, d.generateReport(), "Department Report", JOptionPane.INFORMATION_MESSAGE);
        });

        asc.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0 || courseRepo.size() == 0) {
                err("Select dept and ensure courses exist!"); return;
            }
            Department d = deptRepo.findById((String) model.getValueAt(row, 0));
            String[] cNames = courseRepo.getAll().stream().map(Course::getName).toArray(String[]::new);
            String chosen = (String) JOptionPane.showInputDialog(p,
                    "Assign course to " + d.getName() + ":", "Assign Course",
                    JOptionPane.PLAIN_MESSAGE, null, cNames, cNames[0]);
            if (chosen != null) {
                for (Course c : courseRepo.getAll())
                    if (c.getName().equals(chosen)) { d.addCourse(c); break; }
                refreshDepts(model);
                JOptionPane.showMessageDialog(p, "Course assigned successfully!");
            }
        });

        p.add(new JScrollPane(table), BorderLayout.CENTER);
        p.add(form, BorderLayout.SOUTH);
        return p;
    }

    private void refreshDepts(DefaultTableModel m) {
        m.setRowCount(0);
        for (Department d : deptRepo.getAll())
            m.addRow(new Object[]{d.getEntityID(), d.getName(), d.getLocation(),
                    d.getNumStudents(), String.format("%.0f", d.calculateOperationalCost())});
    }

    private JPanel buildFacilityPanel() {
        JPanel p = new JPanel(new BorderLayout(8, 8));
        p.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        p.setBackground(BG);

        String[] cols = {"ID","Type","Capacity","Used by","Op. Cost ($)"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            @Override
public boolean isCellEditable(int r, int c) {
    return false;
}
        };
        JTable table = new JTable(model); table.setRowHeight(24);
        refreshFacilities(model);

        JTextField fId = tf(), fName = tf(), fLoc = tf(), fRooms = tf();
        fRooms.setText("50");
        JComboBox<String> fType = new JComboBox<>(new String[]{"Library","Cafeteria","Hostel"});

        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        form.setOpaque(false);
        form.setBorder(BorderFactory.createTitledBorder("Add New Facility"));
        form.add(new JLabel("ID:"));       form.add(fId);
        form.add(new JLabel("Capacity:"));     form.add(fName);
        form.add(new JLabel("Used by:")); form.add(fLoc);
        form.add(new JLabel("Type:"));     form.add(fType);
        form.add(new JLabel("Rooms:"));    form.add(fRooms);

        JButton add = btn("Add Facility", GREEN);
        JButton del = btn("Delete", RED);
        JButton rep = btn("Library Report", BLUE);
        form.add(add); form.add(del); form.add(rep);

        add.addActionListener(e -> {
            try {
                String id = fId.getText().trim(), nm = fName.getText().trim(), lc = fLoc.getText().trim();
                if (id.isEmpty() || nm.isEmpty()) { err("ID and Name required!"); return; }
                Facility f;
                switch ((String) fType.getSelectedItem()) {
                    case "Library":   f = new Library(id, nm, lc);   break;
                    case "Cafeteria": f = new Cafeteria(id, nm, lc); break;
                    default:          f = new Hostel(id, nm, lc, Integer.parseInt(fRooms.getText().trim())); break;
                }
                facilityRepo.add(f); refreshFacilities(model);
                fId.setText(""); fName.setText(""); fLoc.setText("");
            } catch (NumberFormatException ex) { err("Rooms must be a number!"); }
        });

        del.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { err("Select a facility!"); return; }
            facilityRepo.remove(facilityRepo.findById((String) model.getValueAt(row, 0)));
            refreshFacilities(model);
        });

        rep.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { err("Select a facility!"); return; }
            Facility f = facilityRepo.findById((String) model.getValueAt(row, 0));
            if (f instanceof Reportable)
                JOptionPane.showMessageDialog(p, ((Reportable) f).generateReport(), "Report", JOptionPane.INFORMATION_MESSAGE);
            else
                JOptionPane.showMessageDialog(p, "Report only available for Libraries.");
        });

        p.add(new JScrollPane(table), BorderLayout.CENTER);
        p.add(form, BorderLayout.SOUTH);
        return p;
    }

    private void refreshFacilities(DefaultTableModel m) {
        m.setRowCount(0);
        for (Facility f : facilityRepo.getAll())
            m.addRow(new Object[]{f.getEntityID(), f.getClass().getSimpleName(),
                    f.getName(), f.getLocation(), String.format("%.0f", f.calculateOperationalCost())});
    }
  
    private JPanel buildClassroomPanel() {
        JPanel p = new JPanel(new BorderLayout(8, 8));
        p.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        p.setBackground(BG);

        String[] cols = {"ID","Classroom","Department","Capacity","Status"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            @Override
public boolean isCellEditable(int r, int c) {
    return false;
}
        };
        JTable table = new JTable(model); table.setRowHeight(24);
        refreshClassrooms(model);

        JTextField fId = tf(), fName = tf(), fLoc = tf(), fCap = tf();

        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        form.setOpaque(false);
        form.setBorder(BorderFactory.createTitledBorder("Add New Classroom"));
        form.add(new JLabel("ID:"));        form.add(fId);
        form.add(new JLabel("Name:"));      form.add(fName);
        form.add(new JLabel("Department:"));  form.add(fLoc);
        form.add(new JLabel("Capacity:"));  form.add(fCap);

        JButton add = btn("Add Room", GREEN);
        JButton del = btn("Delete", RED);
        JButton tog = btn("Toggle Available/Busy", BLUE);
        form.add(add); form.add(del); form.add(tog);

        add.addActionListener(e -> {
            try {
                Classroom cr = new Classroom(fId.getText().trim(), fName.getText().trim(),
                        fLoc.getText().trim(), Integer.parseInt(fCap.getText().trim()));
                classroomRepo.add(cr); refreshClassrooms(model);
                fId.setText(""); fName.setText(""); fLoc.setText(""); fCap.setText("");
            } catch (NumberFormatException ex) { err("Capacity must be a number!"); }
        });

        del.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { err("Select a classroom!"); return; }
            classroomRepo.remove(classroomRepo.findById((String) model.getValueAt(row, 0)));
            refreshClassrooms(model);
        });

        tog.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { err("Select a classroom!"); return; }
            Classroom cr = classroomRepo.findById((String) model.getValueAt(row, 0));
            cr.setAvailable(!cr.isAvailable());
            if (!cr.isAvailable())
                JOptionPane.showMessageDialog(p,
                    "Classroom marked BUSY!\nAffected classes should be rescheduled.",
                    "Availability Alert", JOptionPane.WARNING_MESSAGE);
            refreshClassrooms(model);
        });

        p.add(new JScrollPane(table), BorderLayout.CENTER);
        p.add(form, BorderLayout.SOUTH);
        return p;
    }

    private void refreshClassrooms(DefaultTableModel m) {
        m.setRowCount(0);
        for (Classroom cr : classroomRepo.getAll())
            m.addRow(new Object[]{cr.getEntityID(), cr.getName(), cr.getLocation(),
                    cr.getNumStudents(), cr.isAvailable() ? "Available" : "Busy"});
    }
    
    private JPanel buildMapPanel() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(BG);
        p.add(new JLabel("  Campus Map  (Green dot = Active, Yellow dot = Busy)",
                SwingConstants.LEFT), BorderLayout.NORTH);

        
        Object[][] bld = {
            {"Admin Block",   80,  70,  new Color(41,128,185), "Active"},
            {"Library",       260, 70,  new Color(39,174, 96), "Active"},
            {"CS Department", 440, 70,  new Color(142,68,173), "Active"},
            {"EE Department", 620, 70,  new Color(22,160,133), "Active"},
            {"Cafeteria",     80,  230, new Color(211,84,  0), "Busy"},
            {"Health Center", 260, 230, new Color(192,57, 43), "Active"},
            {"Hostel A",      440, 230, new Color(44, 62, 80), "Active"},
            {"Hostel B",      620, 230, new Color(52, 73, 94), "Active"},
            {"Lab Block",     80,  390, new Color(39,174, 96), "Active"},
            {"Transport Hub", 260, 390, new Color(41,128,185), "Active"},
            {"Security",      440, 390, new Color(192,57, 43), "Active"},
            {"Sports Ground", 620, 390, new Color(46,204,113), "Open"},
        };

        JPanel map = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                setBackground(new Color(210, 230, 210));
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                
                g2.setColor(new Color(180, 180, 180));
                g2.fillRect(230, 60, 18, 400); g2.fillRect(410, 60, 18, 400); g2.fillRect(590, 60, 18, 400);
                g2.fillRect(60, 200, 600, 18); g2.fillRect(60, 360, 600, 18);

                for (Object[] b : bld) {
                    int x = (int)b[1], y = (int)b[2]; Color c = (Color)b[3]; String lbl = (String)b[0];
                    
                    g2.setColor(new Color(0,0,0,35));
                    g2.fillRoundRect(x+4, y+4, 148, 62, 12, 12);
                    
                    g2.setColor(c); g2.fillRoundRect(x, y, 148, 62, 12, 12);
                    g2.setColor(c.darker()); g2.drawRoundRect(x, y, 148, 62, 12, 12);
                    
                    g2.setColor(Color.WHITE);
                    g2.setFont(new Font("SansSerif", Font.BOLD, 11));
                    FontMetrics fm = g2.getFontMetrics();
                    g2.drawString(lbl, x + (148 - fm.stringWidth(lbl)) / 2, y + 36);
                    
                    String st = (String)b[4];
                    g2.setColor("Busy".equals(st) ? new Color(255,200,0) : Color.GREEN);
                    g2.fillOval(x + 128, y + 8, 13, 13);
                }
            }
        };

        p.add(map, BorderLayout.CENTER);
        return p;
    }

   
    private JPanel buildTimetablePanel() {
        JPanel p = new JPanel(new BorderLayout(8, 8));
        p.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        p.setBackground(BG);

        String[] days  = {"Time","Monday","Tuesday","Wednesday","Thursday","Friday"};
        String[] slots = {"08:00-09:00","09:00-10:00","10:00-11:00","11:00-12:00",
                          "12:00-01:00","01:00-02:00","02:00-03:00","03:00-04:00"};

        DefaultTableModel model = new DefaultTableModel(days, 0);
        for (String s : slots) model.addRow(new Object[]{s,"","","","",""});
        for (int c = 1; c <= 5; c++) model.setValueAt("LUNCH BREAK", 4, c);

        JTable table = new JTable(model);
        table.setRowHeight(36);
        table.getColumnModel().getColumn(0).setPreferredWidth(100);
        table.setFont(new Font("SansSerif", Font.PLAIN, 12));
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));

        JButton fill  = btn("Auto-Fill from Courses", BLUE);
        JButton clear = btn("Clear Table", RED);

        fill.addActionListener(e -> {
            int col = 1, row = 0;
            for (Course c : courseRepo.getAll()) {
                if (row == 4) row++;     // skip lunch row
                if (row >= 8) { row = 0; col++; }
                if (col >= 6) break;
                model.setValueAt(c.getName() + " (" + c.getInstructor() + ")", row, col);
                row++;
            }
        });

        clear.addActionListener(e -> {
            for (int r = 0; r < 8; r++)
                for (int c = 1; c < 6; c++)
                    if (!"LUNCH BREAK".equals(model.getValueAt(r, c)))
                        model.setValueAt("", r, c);
        });

        JPanel btns = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btns.add(fill); btns.add(clear);
        p.add(new JScrollPane(table), BorderLayout.CENTER);
        p.add(btns, BorderLayout.SOUTH);
        return p;
    }

    
    private JPanel buildEmergencyPanel() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(new Color(250, 240, 240));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(10, 20, 10, 20);
        g.fill   = GridBagConstraints.HORIZONTAL;
        g.gridx  = 0; g.gridy = 0; g.gridwidth = 2;

        JLabel title = new JLabel("Emergency Notification System", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 20));
        title.setForeground(RED);
        p.add(title, g);

        JLabel sub = new JLabel("Demonstrates Notifiable interface on SecurityService & HealthCenter", SwingConstants.CENTER);
        sub.setFont(new Font("SansSerif", Font.ITALIC, 12));
        sub.setForeground(Color.GRAY);
        g.gridy = 1; p.add(sub, g);

        g.gridwidth = 1;
        JButton med  = bigBtn("Medical Emergency",  new Color(192, 57,  43));
        JButton sec  = bigBtn("Security Threat",    new Color(211, 84,   0));
        JButton fire = bigBtn("Fire Alarm",         new Color(169, 50,  50));
        JButton gen  = bigBtn("General Announcement", BLUE);

        g.gridy = 2; g.gridx = 0; p.add(med,  g);
        g.gridx = 1;              p.add(sec,  g);
        g.gridy = 3; g.gridx = 0; p.add(fire, g);
        g.gridx = 1;              p.add(gen,  g);

        med.addActionListener(e -> {
            health.sendNotification("Medical emergency on campus!");
            security.sendNotification("Medical emergency – dispatch patrol to Health Center.");
        });
        sec.addActionListener(e ->
            security.sendNotification("Security threat reported! All units respond."));
        fire.addActionListener(e -> {
            security.sendNotification("FIRE ALARM! Evacuate all buildings immediately!");
            health.sendNotification("Fire emergency – medical team on standby.");
        });
        gen.addActionListener(e -> {
            String msg = JOptionPane.showInputDialog(p, "Enter announcement:");
            if (msg != null && !msg.isEmpty()) {
                security.sendNotification(msg);
                health.sendNotification(msg);
            }
        });

        return p;
    }

   private JButton bigBtn(String text, Color bg) {

    JButton b = new JButton(text);

    b.setBackground(bg);

    b.setForeground(Color.BLACK);

    b.setFont(new Font("SansSerif", Font.BOLD, 15));

    b.setPreferredSize(new Dimension(280, 60));

    b.setFocusPainted(false);

    b.setOpaque(true);

    b.setBorderPainted(false);

    return b;
}
    
    
    private JPanel buildTransportPanel() {
        JPanel p = new JPanel(new BorderLayout(10, 10));
        p.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        p.setBackground(BG);

        JTextArea area = new JTextArea(12, 45);
        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.PLAIN, 13));
        area.setText(transport.generateSchedule()
            + "\n\n  Peak Hour Routes  \n"
            + "Morning  (07:00-09:00) : Express  A -> Gate\n"
            + "Afternoon(12:00-14:00) : All stops A -> B -> C -> Gate\n"
            + "Evening  (17:00-19:00) : Express  C -> Gate\n\n"
            + "  Service Info  \n"
            + "Drivers   : " + transport.staffCount + "\n"
            + "Hours/day : " + transport.serviceHours + "\n"
            + "Daily Cost: $" + String.format("%.0f", transport.calculateOperationalCost()));

        JButton refresh = btn("Refresh / Update Schedule", BLUE);
        refresh.addActionListener(e ->
            area.setText(transport.generateSchedule() + "\n\nRoutes dynamically updated for peak hours!"));

        p.add(new JLabel("Transport Service  —  Schedulable Interface Demo"), BorderLayout.NORTH);
        p.add(new JScrollPane(area), BorderLayout.CENTER);
        p.add(refresh, BorderLayout.SOUTH);
        return p;
    }

    
  
    @SuppressWarnings("unchecked")
    private void loadAllData() {
        try { studentRepo    = DataManager.load("students.dat");   } catch (Exception ignored) {}
        try { courseRepo     = DataManager.load("courses.dat");    } catch (Exception ignored) {}
        try { deptRepo       = DataManager.load("depts.dat");      } catch (Exception ignored) {}
        try { facilityRepo   = DataManager.load("facilities.dat"); } catch (Exception ignored) {}
        try { classroomRepo  = DataManager.load("classrooms.dat"); } catch (Exception ignored) {}
        
        Student.totalStudents = studentRepo.size();
        Course.totalCourses   = courseRepo.size();
    }

    private void saveAllData() {
        try { DataManager.save("students.dat",   studentRepo);   } catch (Exception ignored) {}
        try { DataManager.save("courses.dat",    courseRepo);    } catch (Exception ignored) {}
        try { DataManager.save("depts.dat",      deptRepo);      } catch (Exception ignored) {}
        try { DataManager.save("facilities.dat", facilityRepo);  } catch (Exception ignored) {}
        try { DataManager.save("classrooms.dat", classroomRepo); } catch (Exception ignored) {}
    }
 
   
    private JTextField tf() {
        JTextField t = new JTextField(11);
        t.setFont(new Font("SansSerif", Font.PLAIN, 12));
        return t;
    }

 private JButton btn(String text, Color bg) {

    JButton b = new JButton(text);

    b.setBackground(bg);

    b.setForeground(Color.BLACK);

    b.setFont(new Font("SansSerif", Font.BOLD, 12));

    b.setFocusPainted(false);

    return b;
}
    private void err(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Input Error", JOptionPane.ERROR_MESSAGE);
    }

}