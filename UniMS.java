import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.DecimalFormat;

/** UNIVERSITY OF SINDH - FACULTY & INSTITUTE MANAGEMENT SYSTEM.
 *  Data storage remains in parallel arrays.
 *  Swing provides the desktop interface; no external library is required.*/

public class UniMS {

    // DATA STORE: parallel arrays retained from the original project
    static final int MAX_RECORDS = 100;
    static final double SEMESTER_TUITION_FEE = 32500.0;

    static int[] deptIds = new int[MAX_RECORDS];
    static String[] deptCodes = new String[MAX_RECORDS];
    static String[] deptNames = new String[MAX_RECORDS];
    static String[] deptDirectors = new String[MAX_RECORDS];
    static int[] deptTotalSeats = new int[MAX_RECORDS];
    static int[] deptLabsCount = new int[MAX_RECORDS];
    static int deptCount = 0;

    static int[] facIds = new int[MAX_RECORDS];
    static String[] facNames = new String[MAX_RECORDS];
    static String[] facDesignations = new String[MAX_RECORDS];
    static String[] facDeptCodes = new String[MAX_RECORDS];
    static String[] facSpecializations = new String[MAX_RECORDS];
    static int[] facCreditHours = new int[MAX_RECORDS];
    static double[] facSalaries = new double[MAX_RECORDS];
    static int facCount = 0;

    static int[] stdRollNos = new int[MAX_RECORDS];
    static String[] stdRollCodes = new String[MAX_RECORDS];
    static String[] stdNames = new String[MAX_RECORDS];
    static String[] stdDeptCodes = new String[MAX_RECORDS];
    static int[] stdSemesters = new int[MAX_RECORDS];
    static double[] stdCgpas = new double[MAX_RECORDS];
    static double[] stdAttendancePct = new double[MAX_RECORDS];
    static boolean[] stdFeePaid = new boolean[MAX_RECORDS];
    static double[] stdScholarshipAmt = new double[MAX_RECORDS];
    static int stdCount = 0;

    static String[] crsCodes = new String[MAX_RECORDS];
    static String[] crsTitles = new String[MAX_RECORDS];
    static String[] crsDeptCodes = new String[MAX_RECORDS];
    static int[] crsCreditHours = new int[MAX_RECORDS];
    static int[] crsAssignedFacId = new int[MAX_RECORDS];
    static String[] crsRoomOrLab = new String[MAX_RECORDS];
    static int crsCount = 0;

    // GRAPHICAL USER INTERFACE STATE
    static final Color NAVY = new Color(13, 48, 79);
    static final Color NAVY_LIGHT = new Color(22, 78, 116);
    static final Color TEAL = new Color(0, 119, 126);
    static final Color GOLD = new Color(232, 174, 57);
    static final Color CANVAS = new Color(240, 246, 250);
    static final Color INK = new Color(27, 43, 57);
    static final Color MUTED = new Color(78, 96, 112);
    static final Color BORDER = new Color(205, 218, 228);

    static JFrame frame;
    static JTabbedPane tabs;
    static DefaultTableModel departmentModel;
    static DefaultTableModel facultyModel;
    static DefaultTableModel studentModel;
    static DefaultTableModel courseModel;
    static DefaultTableModel financeModel;
    static DefaultTableModel analyticsModel;
    static DefaultTableModel searchModel;
    static JTextField searchField;
    static JPanel dashboardPanel;
    static JPanel financeSummaryPanel;
    static JLabel dashboardStatus;

    static final DecimalFormat MONEY = new DecimalFormat("#,##0.00");

    public static void main(String[] args) {
        seedInitialUniversityData();
        SwingUtilities.invokeLater(() -> createAndShowGUI());
    }

    static void createAndShowGUI() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | UnsupportedLookAndFeelException ignored) {
            // The default Swing look and feel is an acceptable fallback.
        }

        UIManager.put("TabbedPane.selected", Color.WHITE);
        UIManager.put("TabbedPane.background", new Color(226, 236, 243));
        UIManager.put("TabbedPane.foreground", INK);
        UIManager.put("TabbedPane.contentAreaColor", CANVAS);
        UIManager.put("ProgressBar.foreground", TEAL);
        UIManager.put("ProgressBar.background", new Color(226, 234, 240));

        frame = new JFrame("University of Sindh | Faculty & Institute Management System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setMinimumSize(new Dimension(980, 640));
        Rectangle usableScreen = GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds();
        int initialWidth = Math.max(980, Math.min(1440, usableScreen.width));
        int initialHeight = Math.max(640, Math.min(900, usableScreen.height));
        frame.setSize(initialWidth, initialHeight);
        frame.setLayout(new BorderLayout());
        frame.getContentPane().setBackground(CANVAS);

        frame.add(buildHeader(), BorderLayout.NORTH);
        tabs = new JTabbedPane();
        tabs.setFont(new Font("SansSerif", Font.BOLD, 13));
        tabs.setBackground(Color.WHITE);
        tabs.setForeground(INK);
        tabs.setTabPlacement(JTabbedPane.TOP);
        tabs.setTabLayoutPolicy(JTabbedPane.SCROLL_TAB_LAYOUT);
        frame.add(tabs, BorderLayout.CENTER);
        frame.add(buildFooter(), BorderLayout.SOUTH);

        rebuildTabs();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    static JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout(18, 0)) {
            @Override
            protected void paintComponent(Graphics graphics) {
                super.paintComponent(graphics);
                Graphics2D g = (Graphics2D) graphics.create();
                g.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                g.setPaint(new GradientPaint(0, 0, new Color(11, 43, 74),
                        getWidth(), getHeight(), new Color(0, 112, 119)));
                g.fillRect(0, 0, getWidth(), getHeight());
                g.setColor(GOLD);
                g.fillRect(0, getHeight() - 4, getWidth(), 4);
                g.dispose();
            }
        };
        header.setOpaque(false);
        header.setBorder(new EmptyBorder(20, 30, 18, 30));

        JPanel identity = new JPanel();
        identity.setOpaque(false);
        identity.setLayout(new BoxLayout(identity, BoxLayout.Y_AXIS));
        JLabel university = new JLabel("UNIVERSITY OF SINDH");
        university.setForeground(Color.WHITE);
        university.setFont(new Font("SansSerif", Font.BOLD, 29));
        JLabel system = new JLabel("FACULTY & INSTITUTE MANAGEMENT PORTAL");
        system.setForeground(new Color(225, 239, 246));
        system.setFont(new Font("SansSerif", Font.BOLD, 13));
        system.setBorder(new EmptyBorder(6, 1, 0, 0));
        identity.add(university);
        identity.add(system);

        JPanel right = new JPanel();
        right.setOpaque(false);
        right.setLayout(new BoxLayout(right, BoxLayout.Y_AXIS));
        JLabel live = new JLabel("  ●  LIVE SYSTEM  ");
        live.setOpaque(true);
        live.setBackground(new Color(218, 244, 232));
        live.setForeground(new Color(13, 91, 62));
        live.setFont(new Font("SansSerif", Font.BOLD, 12));
        live.setBorder(new EmptyBorder(8, 10, 8, 10));
        live.setAlignmentX(Component.RIGHT_ALIGNMENT);
        JLabel campus = new JLabel("ACADEMIC ADMINISTRATION");
        campus.setForeground(new Color(225, 239, 246));
        campus.setFont(new Font("SansSerif", Font.BOLD, 11));
        campus.setBorder(new EmptyBorder(9, 0, 0, 0));
        campus.setAlignmentX(Component.RIGHT_ALIGNMENT);
        right.add(live);
        right.add(campus);

        header.add(identity, BorderLayout.WEST);
        header.add(right, BorderLayout.EAST);
        return header;
    }

    static JPanel buildFooter() {
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(Color.WHITE);
        footer.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, BORDER),
                new EmptyBorder(9, 22, 9, 22)));
        JLabel left = new JLabel("University of Sindh  |  Faculty & Institute Management System");
        left.setForeground(MUTED);
        left.setFont(new Font("SansSerif", Font.PLAIN, 11));
        JLabel right = new JLabel("Java Swing  ·  Data stored in memory");
        right.setForeground(MUTED);
        right.setFont(new Font("SansSerif", Font.PLAIN, 11));
        footer.add(left, BorderLayout.WEST);
        footer.add(right, BorderLayout.EAST);
        return footer;
    }

    static void rebuildTabs() {
        tabs.removeAll();
        tabs.addTab("Overview", buildDashboard());
        tabs.addTab("Departments", buildDepartmentsTab());
        tabs.addTab("Faculty", buildFacultyTab());
        tabs.addTab("Students", buildStudentsTab());
        tabs.addTab("Courses & Labs", buildCoursesTab());
        tabs.addTab("Finance", buildFinanceTab());
        tabs.addTab("Global Search", buildSearchTab());
        tabs.addTab("Analytics", buildAnalyticsTab());
        tabs.revalidate();
        tabs.repaint();
    }

    static JPanel pagePanel() {
        JPanel panel = new JPanel(new BorderLayout(14, 14));
        panel.setBackground(CANVAS);
        panel.setBorder(new EmptyBorder(20, 22, 20, 22));
        return panel;
    }

    static JLabel sectionTitle(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.BOLD, 20));
        label.setForeground(NAVY);
        return label;
    }

    static JLabel sectionSubTitle(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.PLAIN, 12));
        label.setForeground(MUTED);
        return label;
    }

    static JPanel titleBlock(String title, String subtitle) {
        JPanel block = new JPanel();
        block.setOpaque(false);
        block.setLayout(new BoxLayout(block, BoxLayout.Y_AXIS));
        JLabel heading = sectionTitle(title);
        JLabel sub = sectionSubTitle(subtitle);
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);
        sub.setAlignmentX(Component.LEFT_ALIGNMENT);
        block.add(heading);
        block.add(Box.createVerticalStrut(5));
        block.add(sub);
        return block;
    }

    static JPanel buildDashboard() {
        dashboardPanel = pagePanel();
        dashboardPanel.setLayout(new BorderLayout(16, 16));

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        top.add(titleBlock("Executive Dashboard", "A live institutional snapshot for the University of Sindh."), BorderLayout.WEST);
        JLabel date = new JLabel("ACADEMIC ADMINISTRATION  /  OVERVIEW");
        date.setForeground(TEAL);
        date.setFont(new Font("SansSerif", Font.BOLD, 11));
        top.add(date, BorderLayout.EAST);
        dashboardPanel.add(top, BorderLayout.NORTH);

        JPanel content = new JPanel(new BorderLayout(14, 14));
        content.setOpaque(false);
        content.add(buildKpiGrid(), BorderLayout.NORTH);

        JPanel visualArea = new JPanel(new GridLayout(1, 2, 14, 0));
        visualArea.setOpaque(false);
        visualArea.add(buildDepartmentChart());
        visualArea.add(buildAcademicHealthPanel());
        content.add(visualArea, BorderLayout.CENTER);
        dashboardPanel.add(content, BorderLayout.CENTER);

        dashboardStatus = new JLabel("●  All dashboard indicators are calculated from the current in-memory records.");
        dashboardStatus.setForeground(MUTED);
        dashboardStatus.setFont(new Font("SansSerif", Font.PLAIN, 11));
        dashboardPanel.add(dashboardStatus, BorderLayout.SOUTH);
        return dashboardPanel;
    }

    static JPanel buildKpiGrid() {
        int capacity = 0;
        int labs = 0;
        double cgpaSum = 0;
        double attendanceSum = 0;
        int paid = 0;
        int alerts = 0;
        double scholarships = 0;
        for (int i = 0; i < deptCount; i++) {
            capacity += deptTotalSeats[i];
            labs += deptLabsCount[i];
        }
        for (int i = 0; i < stdCount; i++) {
            cgpaSum += stdCgpas[i];
            attendanceSum += stdAttendancePct[i];
            if (stdFeePaid[i]) paid++;
            if (stdAttendancePct[i] < 75.0) alerts++;
            scholarships += stdScholarshipAmt[i];
        }
        double avgCgpa = stdCount == 0 ? 0 : cgpaSum / stdCount;
        double avgAttendance = stdCount == 0 ? 0 : attendanceSum / stdCount;

        JPanel grid = new JPanel(new GridLayout(2, 4, 12, 12));
        grid.setOpaque(false);
        grid.add(kpiCard("DEPARTMENTS / INSTITUTES", String.valueOf(deptCount), "Academic units", TEAL));
        grid.add(kpiCard("FACULTY MEMBERS", String.valueOf(facCount), "Teaching workforce", new Color(65, 112, 170)));
        grid.add(kpiCard("ENROLLED STUDENTS", String.valueOf(stdCount), "Active student records", new Color(137, 105, 180)));
        grid.add(kpiCard("ACTIVE COURSES", String.valueOf(crsCount), "Course allocations", new Color(204, 145, 52)));
        grid.add(kpiCard("SEAT CAPACITY", String.valueOf(capacity), labs + " computing / teaching labs", new Color(45, 144, 118)));
        grid.add(kpiCard("AVERAGE CGPA", String.format("%.2f", avgCgpa), "Out of 4.00", new Color(74, 131, 176)));
        grid.add(kpiCard("AVERAGE ATTENDANCE", String.format("%.1f%%", avgAttendance), alerts + " students below 75%", new Color(191, 123, 76)));
        grid.add(kpiCard("FEE CLEARANCE", paid + " / " + stdCount, "Scholarships: PKR " + MONEY.format(scholarships), new Color(122, 145, 76)));
        return grid;
    }

    static JPanel kpiCard(String title, String value, String detail, Color accent) {
        JPanel card = new JPanel(new BorderLayout(4, 7));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 4, 0, 0, accent),
                BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(BORDER), new EmptyBorder(13, 13, 12, 13))));
        JLabel titleLabel = new JLabel(title);
        titleLabel.setForeground(MUTED);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 11));
        JLabel valueLabel = new JLabel(value);
        valueLabel.setForeground(NAVY);
        valueLabel.setFont(new Font("SansSerif", Font.BOLD, value.length() > 13 ? 19 : 25));
        JLabel detailLabel = new JLabel(detail);
        detailLabel.setForeground(MUTED);
        detailLabel.setFont(new Font("SansSerif", Font.PLAIN, 11));
        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        card.add(detailLabel, BorderLayout.SOUTH);
        return card;
    }

    static JPanel chartCard(String title, String subtitle) {
        JPanel card = new JPanel(new BorderLayout(8, 10));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(BORDER), new EmptyBorder(16, 16, 16, 16)));
        JPanel headings = new JPanel();
        headings.setOpaque(false);
        headings.setLayout(new BoxLayout(headings, BoxLayout.Y_AXIS));
        JLabel t = new JLabel(title);
        t.setForeground(NAVY);
        t.setFont(new Font("SansSerif", Font.BOLD, 15));
        JLabel s = new JLabel(subtitle);
        s.setForeground(MUTED);
        s.setFont(new Font("SansSerif", Font.PLAIN, 11));
        headings.add(t);
        headings.add(Box.createVerticalStrut(4));
        headings.add(s);
        card.add(headings, BorderLayout.NORTH);
        return card;
    }

    static JPanel buildDepartmentChart() {
        JPanel card = chartCard("Departmental Student Distribution", "Enrolled student records by department code");
        JPanel chart = new JPanel() {
            @Override
            protected void paintComponent(Graphics graphics) {
                super.paintComponent(graphics);
                Graphics2D g = (Graphics2D) graphics.create();
                g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                int left = 85;
                int right = getWidth() - 28;
                int top = 22;
                int rowGap = Math.max(28, (getHeight() - 42) / Math.max(1, deptCount));
                int max = 1;
                int[] counts = new int[deptCount];
                for (int d = 0; d < deptCount; d++) {
                    counts[d] = countStudentsInDept(deptCodes[d]);
                    if (counts[d] > max) max = counts[d];
                }
                for (int d = 0; d < deptCount; d++) {
                    int y = top + d * rowGap;
                    g.setColor(INK);
                    g.setFont(new Font("SansSerif", Font.BOLD, 11));
                    g.drawString(deptCodes[d], 8, y + 14);
                    g.setColor(new Color(235, 240, 244));
                    g.fillRoundRect(left, y, Math.max(30, right - left), 18, 9, 9);
                    int barWidth = (int) ((right - left) * (counts[d] / (double) max));
                    if (counts[d] > 0) {
                        g.setColor(new Color(24, 137, 127));
                        g.fillRoundRect(left, y, Math.max(8, barWidth), 18, 9, 9);
                    }
                    g.setColor(MUTED);
                    g.setFont(new Font("SansSerif", Font.PLAIN, 10));
                    g.drawString(String.valueOf(counts[d]), right - 20, y + 14);
                }
                if (deptCount == 0) {
                    g.setColor(MUTED);
                    g.drawString("No department records available", 15, 35);
                }
                g.dispose();
            }
        };
        chart.setOpaque(false);
        card.add(chart, BorderLayout.CENTER);
        return card;
    }

    static JPanel buildAcademicHealthPanel() {
        JPanel card = chartCard("Academic & Operational Health", "Key indicators calculated from current records");
        JPanel body = new JPanel();
        body.setOpaque(false);
        body.setLayout(new GridLayout(4, 1, 0, 5));

        double attendance = 0;
        int paid = 0;
        double cgpa = 0;
        for (int i = 0; i < stdCount; i++) {
            attendance += stdAttendancePct[i];
            cgpa += stdCgpas[i];
            if (stdFeePaid[i]) paid++;
        }
        double avgAttendance = stdCount == 0 ? 0 : attendance / stdCount;
        double avgCgpa = stdCount == 0 ? 0 : cgpa / stdCount;
        double feeRate = stdCount == 0 ? 0 : paid * 100.0 / stdCount;

        body.add(metricBar("Average student attendance", avgAttendance, String.format("%.1f%%", avgAttendance), TEAL));
        body.add(metricBar("Average CGPA (scaled to 4.00)", avgCgpa / 4.0 * 100.0, String.format("%.2f / 4.00", avgCgpa), new Color(92, 126, 177)));
        body.add(metricBar("Semester fee clearance", feeRate, String.format("%.0f%%", feeRate), new Color(193, 142, 61)));
        JLabel operations = new JLabel("Monthly payroll: PKR " + MONEY.format(totalPayroll())
                + "  |  Faculty load: " + totalCreditHours() + " hours / week");
        operations.setForeground(NAVY);
        operations.setFont(new Font("SansSerif", Font.BOLD, 11));
        body.add(operations);
        card.add(body, BorderLayout.CENTER);
        return card;
    }

    static JPanel metricBar(String title, double value, String valueText, Color color) {
        JPanel panel = new JPanel(new BorderLayout(5, 7));
        panel.setOpaque(false);
        JLabel name = new JLabel(title);
        name.setForeground(INK);
        name.setFont(new Font("SansSerif", Font.BOLD, 10));
        JLabel amount = new JLabel(valueText);
        amount.setForeground(NAVY);
        amount.setFont(new Font("SansSerif", Font.BOLD, 10));
        JPanel line = new JPanel(new BorderLayout());
        line.setOpaque(false);
        line.add(name, BorderLayout.WEST);
        line.add(amount, BorderLayout.EAST);
        JProgressBar progress = new JProgressBar(0, 100);
        progress.setValue((int) Math.max(0, Math.min(100, value)));
        progress.setStringPainted(false);
        progress.setBorderPainted(false);
        progress.setBackground(new Color(234, 239, 243));
        progress.setForeground(color);
        progress.setPreferredSize(new Dimension(100, 12));
        panel.add(line, BorderLayout.NORTH);
        panel.add(progress, BorderLayout.CENTER);
        Dimension preferred = panel.getPreferredSize();
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, preferred.height));
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        return panel;
    }

    // DEPARTMENTS
    static JPanel buildDepartmentsTab() {
        JPanel page = pagePanel();
        page.add(titleBlock("Institute & Department Management", "Register academic units, review seat capacity, and update department resources."), BorderLayout.NORTH);
        departmentModel = tableModel(new String[]{"ID", "Code", "Department / Institute", "Director / Chairperson", "Labs", "Enrolled", "Seat Capacity"});
        refreshDepartmentModel();
        JTable table = createTable(departmentModel);
        page.add(tableScroll(table), BorderLayout.CENTER);
        JPanel actions = actionBar();
        actions.add(primaryButton("+  Add Department", () -> addDepartment()));
        actions.add(secondaryButton("Update Selected", () -> updateDepartment(table)));
        actions.add(secondaryButton("Refresh", () -> refreshAll()));
        page.add(actions, BorderLayout.SOUTH);
        return page;
    }

    static void addDepartment() {
        if (deptCount >= MAX_RECORDS) { alert("Department storage limit reached."); return; }
        String code = askText("Department code (e.g. BSAI):", "");
        if (code == null) return;
        code = code.trim().toUpperCase();
        if (code.isEmpty() || findDepartmentIndexByCode(code) != -1) { alert("Enter a unique, non-empty department code."); return; }
        String name = askText("Full department / institute name:", ""); if (name == null) return;
        String head = askText("Director / Chairperson name:", ""); if (head == null) return;
        Integer seats = askInt("Total seat capacity:", 0); if (seats == null || seats < 0) return;
        Integer labs = askInt("Number of labs:", 0); if (labs == null || labs < 0) return;
        deptIds[deptCount] = 101 + deptCount;
        deptCodes[deptCount] = code;
        deptNames[deptCount] = name.trim();
        deptDirectors[deptCount] = head.trim();
        deptTotalSeats[deptCount] = seats;
        deptLabsCount[deptCount] = labs;
        deptCount++;
        refreshAll();
        success("Department " + code + " added successfully.");
    }

    static void updateDepartment(JTable table) {
        int row = selectedRow(table);
        if (row < 0) return;
        int idx = row;
        Integer seats = askInt("New seat capacity:", deptTotalSeats[idx]); if (seats == null || seats < 0) return;
        Integer labs = askInt("New number of labs:", deptLabsCount[idx]); if (labs == null || labs < 0) return;
        String head = askText("Updated director / chairperson:", deptDirectors[idx]); if (head == null) return;
        deptTotalSeats[idx] = seats;
        deptLabsCount[idx] = labs;
        if (!head.trim().isEmpty()) deptDirectors[idx] = head.trim();
        refreshAll();
        success("Department information updated.");
    }

    // FACULTY
    static JPanel buildFacultyTab() {
        JPanel page = pagePanel();
        page.add(titleBlock("Faculty Directory & Workload", "Maintain teaching staff, academic designation, specialization, and weekly workload."), BorderLayout.NORTH);
        facultyModel = tableModel(new String[]{"Faculty ID", "Faculty Name", "Designation", "Department", "Specialization", "Credit Hours", "Monthly Salary (PKR)"});
        refreshFacultyModel("ALL");
        JTable table = createTable(facultyModel);
        page.add(tableScroll(table), BorderLayout.CENTER);
        JPanel actions = actionBar();
        actions.add(primaryButton("+  Add Faculty", () -> addFaculty()));
        actions.add(secondaryButton("Update Selected", () -> updateFaculty(table)));
        actions.add(new JLabel("  Filter department: "));
        JComboBox<String> filter = new JComboBox<>(departmentFilterOptions());
        filter.setFont(new Font("SansSerif", Font.PLAIN, 13));
        filter.setPreferredSize(new Dimension(145, 36));
        filter.addActionListener(e -> refreshFacultyModel(String.valueOf(filter.getSelectedItem())));
        actions.add(filter);
        page.add(actions, BorderLayout.SOUTH);
        return page;
    }

    static void addFaculty() {
        if (facCount >= MAX_RECORDS) { alert("Faculty storage limit reached."); return; }
        String name = askText("Faculty full name:", ""); if (name == null) return;
        String designation = askText("Designation (Professor / Associate Professor / Lecturer):", "Lecturer"); if (designation == null) return;
        String dept = askText("Department code:", "BSAI"); if (dept == null) return;
        dept = dept.trim().toUpperCase();
        if (findDepartmentIndexByCode(dept) == -1) { alert("Department code does not exist. Add the department first."); return; }
        String specialization = askText("Research / teaching specialization:", ""); if (specialization == null) return;
        Integer credits = askInt("Assigned weekly credit hours:", 9); if (credits == null || credits < 0) return;
        Double salary = askDouble("Monthly salary (PKR):", 0); if (salary == null || salary < 0) return;
        facIds[facCount] = 501 + facCount;
        facNames[facCount] = name.trim();
        facDesignations[facCount] = designation.trim();
        facDeptCodes[facCount] = dept;
        facSpecializations[facCount] = specialization.trim();
        facCreditHours[facCount] = credits;
        facSalaries[facCount] = salary;
        facCount++;
        refreshAll();
        success("Faculty member added successfully.");
    }

    static void updateFaculty(JTable table) {
        int row = selectedRow(table); if (row < 0) return;
        int facultyId = Integer.parseInt(String.valueOf(facultyModel.getValueAt(row, 0)));
        int idx = findFacultyIndexById(facultyId);
        if (idx < 0) return;
        String designation = askText("Updated designation:", facDesignations[idx]); if (designation == null) return;
        Integer credits = askInt("Updated weekly credit hours:", facCreditHours[idx]); if (credits == null || credits < 0) return;
        Double salary = askDouble("Updated monthly salary (PKR):", facSalaries[idx]); if (salary == null || salary < 0) return;
        if (!designation.trim().isEmpty()) facDesignations[idx] = designation.trim();
        facCreditHours[idx] = credits;
        facSalaries[idx] = salary;
        refreshAll();
        success("Faculty record updated.");
    }

    // STUDENTS
    static JPanel buildStudentsTab() {
        JPanel page = pagePanel();
        page.add(titleBlock("Student Enrollment & Academic Records", "Manage enrollment, semester, CGPA, attendance, fee status, and merit grants."), BorderLayout.NORTH);
        studentModel = tableModel(new String[]{"System ID", "Roll Code", "Student Name", "Department", "Semester", "CGPA", "Attendance", "Fee Status", "Scholarship (PKR)"});
        refreshStudentModel("ALL");
        JTable table = createTable(studentModel);
        page.add(tableScroll(table), BorderLayout.CENTER);
        JPanel actions = actionBar();
        actions.add(primaryButton("+  Enroll Student", () -> addStudent()));
        actions.add(secondaryButton("Update Selected", () -> updateStudent(table)));
        actions.add(new JLabel("  View: "));
        JComboBox<String> filter = new JComboBox<>(new String[]{"ALL", "ATTENDANCE SHORTAGE (<75%)", "HONOR ROLL (CGPA ≥3.50)"});
        filter.setFont(new Font("SansSerif", Font.PLAIN, 13));
        filter.setPreferredSize(new Dimension(235, 36));
        filter.addActionListener(e -> {
            String selected = String.valueOf(filter.getSelectedItem());
            refreshStudentModel(selected.startsWith("ATTENDANCE") ? "SHORTAGE" : selected.startsWith("HONOR") ? "HONOR" : "ALL");
        });
        actions.add(filter);
        page.add(actions, BorderLayout.SOUTH);
        return page;
    }

    static void addStudent() {
        if (stdCount >= MAX_RECORDS) { alert("Student storage limit reached."); return; }
        String roll = askText("Student roll code (e.g. 2K26/BSAI/51):", ""); if (roll == null) return;
        String name = askText("Student full name:", ""); if (name == null) return;
        String dept = askText("Department code:", "BSAI"); if (dept == null) return;
        dept = dept.trim().toUpperCase();
        if (findDepartmentIndexByCode(dept) == -1) { alert("Department code does not exist. Add the department first."); return; }
        Integer semester = askInt("Current semester (1-8):", 1); if (semester == null || semester < 1 || semester > 8) { alert("Semester must be between 1 and 8."); return; }
        Double cgpa = askDouble("Current CGPA (0.00-4.00):", 0); if (cgpa == null || cgpa < 0 || cgpa > 4) { alert("CGPA must be between 0 and 4."); return; }
        Double attendance = askDouble("Attendance percentage (0-100):", 0); if (attendance == null || attendance < 0 || attendance > 100) { alert("Attendance must be between 0 and 100."); return; }
        int fee = JOptionPane.showConfirmDialog(frame, "Has the semester fee been paid?", "Fee status", JOptionPane.YES_NO_CANCEL_OPTION);
        if (fee == JOptionPane.CANCEL_OPTION || fee == JOptionPane.CLOSED_OPTION) return;
        stdRollNos[stdCount] = 2001 + stdCount;
        stdRollCodes[stdCount] = roll.trim().toUpperCase();
        stdNames[stdCount] = name.trim();
        stdDeptCodes[stdCount] = dept;
        stdSemesters[stdCount] = semester;
        stdCgpas[stdCount] = cgpa;
        stdAttendancePct[stdCount] = attendance;
        stdFeePaid[stdCount] = fee == JOptionPane.YES_OPTION;
        stdScholarshipAmt[stdCount] = calculateMeritScholarship(cgpa, attendance);
        stdCount++;
        refreshAll();
        success("Student enrolled. Merit scholarship: PKR " + MONEY.format(stdScholarshipAmt[stdCount - 1]));
    }

    static void updateStudent(JTable table) {
        int row = selectedRow(table); if (row < 0) return;
        int idx = findStudentIndexById(Integer.parseInt(String.valueOf(studentModel.getValueAt(row, 0))));
        if (idx < 0) return;
        Integer semester = askInt("Updated semester (1-8):", stdSemesters[idx]); if (semester == null || semester < 1 || semester > 8) return;
        Double cgpa = askDouble("Updated CGPA (0.00-4.00):", stdCgpas[idx]); if (cgpa == null || cgpa < 0 || cgpa > 4) return;
        Double attendance = askDouble("Updated attendance percentage:", stdAttendancePct[idx]); if (attendance == null || attendance < 0 || attendance > 100) return;
        stdSemesters[idx] = semester;
        stdCgpas[idx] = cgpa;
        stdAttendancePct[idx] = attendance;
        stdScholarshipAmt[idx] = calculateMeritScholarship(cgpa, attendance);
        refreshAll();
        success("Academic record and merit scholarship updated.");
    }

    // COURSES & LABS
    static JPanel buildCoursesTab() {
        JPanel page = pagePanel();
        page.add(titleBlock("Course & Lab Allocation Matrix", "Review course assignments, instructor ownership, credit hours, and teaching venues."), BorderLayout.NORTH);
        courseModel = tableModel(new String[]{"Course Code", "Course Title", "Department", "Credit Hours", "Assigned Instructor", "Venue / Lab"});
        refreshCourseModel();
        JTable table = createTable(courseModel);
        page.add(tableScroll(table), BorderLayout.CENTER);
        JPanel actions = actionBar();
        actions.add(primaryButton("+  Add Course", () -> addCourse()));
        actions.add(secondaryButton("Reassign Selected", () -> updateCourse(table)));
        page.add(actions, BorderLayout.SOUTH);
        return page;
    }

    static void addCourse() {
        if (crsCount >= MAX_RECORDS) { alert("Course storage limit reached."); return; }
        String code = askText("Course code:", ""); if (code == null) return;
        code = code.trim().toUpperCase();
        if (findCourseIndexByCode(code) != -1 || code.isEmpty()) { alert("Enter a unique, non-empty course code."); return; }
        String title = askText("Course title:", ""); if (title == null) return;
        String dept = askText("Department code:", "BSAI"); if (dept == null) return;
        dept = dept.trim().toUpperCase();
        if (findDepartmentIndexByCode(dept) == -1) { alert("Department code does not exist."); return; }
        Integer hours = askInt("Credit hours:", 3); if (hours == null || hours < 1 || hours > 6) return;
        Integer facultyId = askInt("Assigned faculty ID (see Faculty tab):", facCount > 0 ? facIds[0] : 0); if (facultyId == null) return;
        if (findFacultyIndexById(facultyId) == -1) { alert("Faculty ID was not found."); return; }
        String venue = askText("Lecture room / lab:", ""); if (venue == null) return;
        crsCodes[crsCount] = code;
        crsTitles[crsCount] = title.trim();
        crsDeptCodes[crsCount] = dept;
        crsCreditHours[crsCount] = hours;
        crsAssignedFacId[crsCount] = facultyId;
        crsRoomOrLab[crsCount] = venue.trim();
        crsCount++;
        refreshAll();
        success("Course " + code + " added and assigned.");
    }

    static void updateCourse(JTable table) {
        int row = selectedRow(table); if (row < 0) return;
        String code = String.valueOf(courseModel.getValueAt(row, 0));
        int idx = findCourseIndexByCode(code); if (idx < 0) return;
        Integer facultyId = askInt("New assigned faculty ID:", crsAssignedFacId[idx]); if (facultyId == null) return;
        if (findFacultyIndexById(facultyId) == -1) { alert("Faculty ID was not found."); return; }
        String venue = askText("New lecture room / lab:", crsRoomOrLab[idx]); if (venue == null) return;
        crsAssignedFacId[idx] = facultyId;
        if (!venue.trim().isEmpty()) crsRoomOrLab[idx] = venue.trim();
        refreshAll();
        success("Course allocation updated.");
    }

    // FINANCE
    static JPanel buildFinanceTab() {
        JPanel page = pagePanel();
        JPanel financeTop = new JPanel();
        financeTop.setOpaque(false);
        financeTop.setLayout(new BoxLayout(financeTop, BoxLayout.Y_AXIS));
        JPanel financeTitle = titleBlock("Financial & Merit Scholarship Ledger", "Monitor semester fee collection, outstanding receivables, and merit awards.");
        financeTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        financeTop.add(financeTitle);
        financeTop.add(Box.createVerticalStrut(14));
        financeSummaryPanel = new JPanel(new GridLayout(1, 3, 12, 0));
        financeSummaryPanel.setOpaque(false);
        double collected = 0, receivable = 0, grants = 0;
        for (int i = 0; i < stdCount; i++) {
            if (stdFeePaid[i]) collected += SEMESTER_TUITION_FEE;
            else receivable += SEMESTER_TUITION_FEE;
            grants += stdScholarshipAmt[i];
        }
        financeSummaryPanel.add(kpiCard("FEE COLLECTED", "PKR " + MONEY.format(collected), "Paid student accounts", TEAL));
        financeSummaryPanel.add(kpiCard("OUTSTANDING", "PKR " + MONEY.format(receivable), "Pending student accounts", new Color(193, 116, 77)));
        financeSummaryPanel.add(kpiCard("MERIT SCHOLARSHIPS", "PKR " + MONEY.format(grants), "Total awards calculated", new Color(92, 126, 177)));
        financeSummaryPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        financeTop.add(financeSummaryPanel);
        page.add(financeTop, BorderLayout.NORTH);

        financeModel = tableModel(new String[]{"System ID", "Roll Code", "Student Name", "Department", "Fee Status", "Semester Fee (PKR)", "Scholarship (PKR)"});
        refreshFinanceModel();
        JTable table = createTable(financeModel);
        page.add(tableScroll(table), BorderLayout.CENTER);
        JPanel actions = actionBar();
        actions.add(secondaryButton("Toggle Fee Status", () -> toggleFeeStatus(table)));
        actions.add(secondaryButton("Refresh Ledger", () -> refreshAll()));
        page.add(actions, BorderLayout.SOUTH);
        return page;
    }

    static void toggleFeeStatus(JTable table) {
        int row = selectedRow(table); if (row < 0) return;
        int id = Integer.parseInt(String.valueOf(financeModel.getValueAt(row, 0)));
        int idx = findStudentIndexById(id); if (idx < 0) return;
        stdFeePaid[idx] = !stdFeePaid[idx];
        refreshAll();
        success("Fee status for " + stdNames[idx] + " changed to " + (stdFeePaid[idx] ? "PAID" : "PENDING") + ".");
    }

    // SEARCH TAB
    static JPanel buildSearchTab() {
        JPanel page = pagePanel();
        page.add(titleBlock("Global Institutional Search", "Search faculty, students, and courses by name, roll code, department, or specialization."), BorderLayout.NORTH);
        searchModel = tableModel(new String[]{"Record Type", "ID / Code", "Name / Title", "Department", "Matching Details"});
        JTable table = createTable(searchModel);
        page.add(tableScroll(table), BorderLayout.CENTER);

        JPanel searchControls = new JPanel(new BorderLayout(8, 0));
        searchControls.setOpaque(false);
        searchField = new JTextField();
        searchField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        searchField.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(BORDER), new EmptyBorder(9, 10, 9, 10)));
        searchField.addActionListener(e -> performSearch());
        JButton searchButton = primaryButton("Search Records", () -> performSearch());
        JButton clearButton = secondaryButton("Clear", () -> { searchField.setText(""); searchModel.setRowCount(0); });
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        buttons.setOpaque(false);
        buttons.add(searchButton);
        buttons.add(clearButton);
        searchControls.add(searchField, BorderLayout.CENTER);
        searchControls.add(buttons, BorderLayout.EAST);
        page.add(searchControls, BorderLayout.SOUTH);
        return page;
    }

    static void performSearch() {
        if (searchField == null || searchModel == null) return;
        String query = searchField.getText().trim().toLowerCase();
        searchModel.setRowCount(0);
        if (query.isEmpty()) { alert("Enter a search keyword first."); return; }
        for (int i = 0; i < facCount; i++) {
            if (contains(facNames[i], query) || contains(facDeptCodes[i], query) || contains(facSpecializations[i], query) || contains(facDesignations[i], query)) {
                searchModel.addRow(new Object[]{"Faculty", facIds[i], facNames[i], facDeptCodes[i], facDesignations[i] + " · " + facSpecializations[i]});
            }
        }
        for (int i = 0; i < stdCount; i++) {
            if (contains(stdNames[i], query) || contains(stdRollCodes[i], query) || contains(stdDeptCodes[i], query)) {
                searchModel.addRow(new Object[]{"Student", stdRollNos[i], stdNames[i], stdDeptCodes[i], stdRollCodes[i] + " · CGPA " + String.format("%.2f", stdCgpas[i])});
            }
        }
        for (int i = 0; i < crsCount; i++) {
            if (contains(crsCodes[i], query) || contains(crsTitles[i], query) || contains(crsDeptCodes[i], query)) {
                searchModel.addRow(new Object[]{"Course", crsCodes[i], crsTitles[i], crsDeptCodes[i], crsCreditHours[i] + " credit hours · " + crsRoomOrLab[i]});
            }
        }
        if (searchModel.getRowCount() == 0) alert("No matching records found.");
    }

    // ANALYTICS
    static JPanel buildAnalyticsTab() {
        JPanel page = pagePanel();
        page.add(titleBlock("Institutional Analytics & Department Summary", "Department-level view of enrollment, faculty strength, academic performance, and labs."), BorderLayout.NORTH);
        analyticsModel = tableModel(new String[]{"Department", "Department Name", "Faculty", "Students", "Average CGPA", "Labs", "Seat Capacity"});
        refreshAnalyticsModel();
        JTable table = createTable(analyticsModel);
        page.add(tableScroll(table), BorderLayout.CENTER);
        JPanel bottom = actionBar();
        bottom.add(secondaryButton("Refresh Analytics", () -> refreshAll()));
        bottom.add(secondaryButton("Export Summary (CSV)", () -> exportAnalyticsCsv()));
        page.add(bottom, BorderLayout.SOUTH);
        return page;
    }

    static void exportAnalyticsCsv() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Save departmental analytics CSV");
        chooser.setSelectedFile(new java.io.File("sindh_university_analytics.csv"));
        if (chooser.showSaveDialog(frame) != JFileChooser.APPROVE_OPTION) return;
        try (java.io.PrintWriter out = new java.io.PrintWriter(chooser.getSelectedFile())) {
            out.println("Department,Department Name,Faculty,Students,Average CGPA,Labs,Seat Capacity");
            for (int d = 0; d < deptCount; d++) {
                int fc = 0, sc = 0; double sum = 0;
                for (int f = 0; f < facCount; f++) if (facDeptCodes[f].equalsIgnoreCase(deptCodes[d])) fc++;
                for (int s = 0; s < stdCount; s++) if (stdDeptCodes[s].equalsIgnoreCase(deptCodes[d])) { sc++; sum += stdCgpas[s]; }
                double avg = sc == 0 ? 0 : sum / sc;
                out.println(csv(deptCodes[d]) + "," + csv(deptNames[d]) + "," + fc + "," + sc + "," + String.format("%.2f", avg) + "," + deptLabsCount[d] + "," + deptTotalSeats[d]);
            }
            success("Analytics CSV exported successfully.");
        } catch (Exception ex) {
            alert("Could not export CSV: " + ex.getMessage());
        }
    }

    static String csv(String value) { return "\"" + value.replace("\"", "\"\"") + "\""; }

    // TABLES, CONTROLS, REFRESH
    static DefaultTableModel tableModel(String[] columns) {
        return new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
    }

    static JTable createTable(DefaultTableModel model) {
        JTable table = new JTable(model);
        table.setFont(new Font("SansSerif", Font.PLAIN, 13));
        table.setForeground(INK);
        table.setBackground(Color.WHITE);
        table.setRowHeight(34);
        table.setGridColor(new Color(229, 236, 241));
        table.setSelectionBackground(new Color(210, 235, 232));
        table.setSelectionForeground(NAVY);
        table.setShowVerticalLines(false);
        table.setShowHorizontalLines(true);
        table.setFillsViewportHeight(true);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        table.setAutoCreateRowSorter(true);
        table.setRowMargin(1);
        table.setIntercellSpacing(new Dimension(0, 1));

        javax.swing.table.JTableHeader header = table.getTableHeader();
        header.setFont(new Font("SansSerif", Font.BOLD, 12));
        header.setBackground(NAVY_LIGHT);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(10, 42));
        header.setReorderingAllowed(false);
        header.setDefaultRenderer(new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tbl, Object value,
                    boolean selected, boolean focus, int row, int column) {
                JLabel label = (JLabel) super.getTableCellRendererComponent(
                        tbl, value, selected, focus, row, column);
                label.setOpaque(true);
                label.setBackground(NAVY_LIGHT);
                label.setForeground(Color.WHITE);
                label.setFont(new Font("SansSerif", Font.BOLD, 12));
                label.setBorder(new EmptyBorder(0, 9, 0, 9));
                label.setHorizontalAlignment(SwingConstants.LEFT);
                return label;
            }
        });

        javax.swing.table.DefaultTableCellRenderer cellRenderer =
                new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tbl, Object value,
                    boolean selected, boolean focus, int row, int column) {
                JLabel label = (JLabel) super.getTableCellRendererComponent(
                        tbl, value, selected, focus, row, column);
                label.setOpaque(true);
                label.setFont(new Font("SansSerif", Font.PLAIN, 13));
                label.setBorder(new EmptyBorder(0, 9, 0, 9));
                if (selected) {
                    label.setBackground(new Color(210, 235, 232));
                    label.setForeground(NAVY);
                } else {
                    label.setBackground(row % 2 == 0 ? Color.WHITE : new Color(245, 249, 252));
                    label.setForeground(INK);
                }
                label.setToolTipText(value == null ? null : String.valueOf(value));
                return label;
            }
        };
        table.setDefaultRenderer(Object.class, cellRenderer);

        FontMetrics metrics = table.getFontMetrics(table.getFont());
        for (int column = 0; column < table.getColumnCount(); column++) {
            int width = metrics.stringWidth(String.valueOf(model.getColumnName(column))) + 38;
            for (int row = 0; row < table.getRowCount(); row++) {
                Object value = model.getValueAt(row, column);
                if (value != null) width = Math.max(width, metrics.stringWidth(String.valueOf(value)) + 34);
            }
            width = Math.max(95, Math.min(width, 360));
            table.getColumnModel().getColumn(column).setPreferredWidth(width);
        }
        return table;
    }

    static JScrollPane tableScroll(JTable table) {
        JScrollPane scroll = new JScrollPane(table,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scroll.setBorder(BorderFactory.createLineBorder(BORDER));
        scroll.getViewport().setBackground(Color.WHITE);
        scroll.getVerticalScrollBar().setUnitIncrement(18);
        scroll.getHorizontalScrollBar().setUnitIncrement(18);

        scroll.getViewport().addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentResized(java.awt.event.ComponentEvent event) {
                int totalWidth = 0;
                for (int c = 0; c < table.getColumnCount(); c++) {
                    totalWidth += table.getColumnModel().getColumn(c).getPreferredWidth();
                }
                int available = scroll.getViewport().getExtentSize().width;
                if (available > totalWidth && table.getColumnCount() > 0) {
                    javax.swing.table.TableColumn last = table.getColumnModel()
                            .getColumn(table.getColumnCount() - 1);
                    last.setPreferredWidth(last.getPreferredWidth() + available - totalWidth);
                }
            }
        });
        return scroll;
    }

    static JPanel actionBar() {
        JPanel bar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
        bar.setOpaque(false);
        return bar;
    }

    static JButton primaryButton(String text, Runnable action) {
        JButton button = new JButton(text);
        button.setFocusPainted(false);
        button.setBackground(TEAL);
        button.setForeground(Color.BLACK);
        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setBorder(new EmptyBorder(10, 16, 10, 16));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.addActionListener(e -> action.run());
        return button;
    }

    static JButton secondaryButton(String text, Runnable action) {
        JButton button = new JButton(text);
        button.setFocusPainted(false);
        button.setBackground(new Color(249, 252, 254));
        button.setForeground(NAVY);
        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(183, 202, 216)),
                new EmptyBorder(9, 14, 9, 14)));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.addActionListener(e -> action.run());
        return button;
    }

    static String[] departmentFilterOptions() {
        String[] options = new String[deptCount + 1];
        options[0] = "ALL";
        System.arraycopy(deptCodes, 0, options, 1, deptCount);
        return options;
    }

    static int selectedRow(JTable table) {
        int row = table.getSelectedRow();
        if (row < 0) { alert("Select a record from the table first."); return -1; }
        return table.convertRowIndexToModel(row);
    }

    static void refreshAll() {
        int selected = tabs == null ? 0 : tabs.getSelectedIndex();
        rebuildTabs();
        if (tabs.getTabCount() > 0) tabs.setSelectedIndex(Math.min(Math.max(selected, 0), tabs.getTabCount() - 1));
    }

    static void refreshDepartmentModel() {
        if (departmentModel == null) return;
        departmentModel.setRowCount(0);
        for (int i = 0; i < deptCount; i++) departmentModel.addRow(new Object[]{deptIds[i], deptCodes[i], deptNames[i], deptDirectors[i], deptLabsCount[i], countStudentsInDept(deptCodes[i]), deptTotalSeats[i]});
    }

    static void refreshFacultyModel(String filter) {
        if (facultyModel == null) return;
        facultyModel.setRowCount(0);
        for (int i = 0; i < facCount; i++) {
            if ("ALL".equalsIgnoreCase(filter) || facDeptCodes[i].equalsIgnoreCase(filter))
                facultyModel.addRow(new Object[]{facIds[i], facNames[i], facDesignations[i], facDeptCodes[i], facSpecializations[i], facCreditHours[i], MONEY.format(facSalaries[i])});
        }
    }

    static void refreshStudentModel(String mode) {
        if (studentModel == null) return;
        studentModel.setRowCount(0);
        for (int i = 0; i < stdCount; i++) {
            boolean match = "ALL".equals(mode) || ("SHORTAGE".equals(mode) && stdAttendancePct[i] < 75.0) || ("HONOR".equals(mode) && stdCgpas[i] >= 3.50);
            if (match) studentModel.addRow(new Object[]{stdRollNos[i], stdRollCodes[i], stdNames[i], stdDeptCodes[i], stdSemesters[i], String.format("%.2f", stdCgpas[i]), String.format("%.1f%%", stdAttendancePct[i]), stdFeePaid[i] ? "PAID" : "PENDING", MONEY.format(stdScholarshipAmt[i])});
        }
    }

    static void refreshCourseModel() {
        if (courseModel == null) return;
        courseModel.setRowCount(0);
        for (int i = 0; i < crsCount; i++) {
            int f = findFacultyIndexById(crsAssignedFacId[i]);
            String faculty = f >= 0 ? facNames[f] + " (" + facIds[f] + ")" : "Unassigned (" + crsAssignedFacId[i] + ")";
            courseModel.addRow(new Object[]{crsCodes[i], crsTitles[i], crsDeptCodes[i], crsCreditHours[i], faculty, crsRoomOrLab[i]});
        }
    }

    static void refreshFinanceModel() {
        if (financeModel == null) return;
        financeModel.setRowCount(0);
        for (int i = 0; i < stdCount; i++) financeModel.addRow(new Object[]{stdRollNos[i], stdRollCodes[i], stdNames[i], stdDeptCodes[i], stdFeePaid[i] ? "PAID" : "PENDING", MONEY.format(SEMESTER_TUITION_FEE), MONEY.format(stdScholarshipAmt[i])});
    }

    static void refreshAnalyticsModel() {
        if (analyticsModel == null) return;
        analyticsModel.setRowCount(0);
        for (int d = 0; d < deptCount; d++) {
            int fc = 0, sc = 0; double sum = 0;
            for (int f = 0; f < facCount; f++) if (facDeptCodes[f].equalsIgnoreCase(deptCodes[d])) fc++;
            for (int s = 0; s < stdCount; s++) if (stdDeptCodes[s].equalsIgnoreCase(deptCodes[d])) { sc++; sum += stdCgpas[s]; }
            analyticsModel.addRow(new Object[]{deptCodes[d], deptNames[d], fc, sc, String.format("%.2f", sc == 0 ? 0 : sum / sc), deptLabsCount[d], deptTotalSeats[d]});
        }
    }

    // PROMPTS AND SMALL HELPERS
    static String askText(String message, String initial) {
        Object value = JOptionPane.showInputDialog(frame, message, "University of Sindh", JOptionPane.QUESTION_MESSAGE, null, null, initial);
        return value == null ? null : String.valueOf(value);
    }

    static Integer askInt(String message, int initial) {
        String value = askText(message, String.valueOf(initial));
        if (value == null) return null;
        try { return Integer.valueOf(value.trim()); }
        catch (NumberFormatException ex) { alert("Please enter a valid whole number."); return null; }
    }

    static Double askDouble(String message, double initial) {
        String value = askText(message, String.valueOf(initial));
        if (value == null) return null;
        try { return Double.valueOf(value.trim()); }
        catch (NumberFormatException ex) { alert("Please enter a valid numeric value."); return null; }
    }

    static void alert(String message) { JOptionPane.showMessageDialog(frame, message, "University of Sindh", JOptionPane.WARNING_MESSAGE); }
    static void success(String message) { JOptionPane.showMessageDialog(frame, message, "University of Sindh", JOptionPane.INFORMATION_MESSAGE); }
    static boolean contains(String value, String query) { return value != null && value.toLowerCase().contains(query); }

    static double totalPayroll() {
        double total = 0; for (int i = 0; i < facCount; i++) total += facSalaries[i]; return total;
    }

    static int totalCreditHours() {
        int total = 0; for (int i = 0; i < facCount; i++) total += facCreditHours[i]; return total;
    }

    static int countStudentsInDept(String deptCode) {
        int count = 0;
        for (int i = 0; i < stdCount; i++) if (stdDeptCodes[i].equalsIgnoreCase(deptCode)) count++;
        return count;
    }

    static double calculateMeritScholarship(double cgpa, double attendance) {
        if (attendance < 75.0) return 0.0;
        if (cgpa >= 3.85) return 25000.0;
        if (cgpa >= 3.50) return 15000.0;
        return 0.0;
    }

    static int findDepartmentIndexByCode(String code) {
        for (int i = 0; i < deptCount; i++) if (deptCodes[i].equalsIgnoreCase(code)) return i;
        return -1;
    }

    static int findFacultyIndexById(int id) {
        for (int i = 0; i < facCount; i++) if (facIds[i] == id) return i;
        return -1;
    }

    static int findStudentIndexById(int id) {
        for (int i = 0; i < stdCount; i++) if (stdRollNos[i] == id) return i;
        return -1;
    }

    static int findCourseIndexByCode(String code) {
        for (int i = 0; i < crsCount; i++) if (crsCodes[i].equalsIgnoreCase(code)) return i;
        return -1;
    }

    // SAMPLE DATA: UNIVERSITY OF SINDH / IMCS / FET
    static void seedInitialUniversityData() {
        String[] dCodes = {"BSAI", "BSCS", "BSSE", "BSCY"};
        String[] dNames = {"BS Artificial Intelligence (IMCS)", "BS Computer Science (IMCS)", "BS Software Engineering (FET)", "BS Cyber Security & Forensics"};
        String[] dHeads = {"Prof. Dr. Syed Shahzad Shah", "Prof. Dr. Khalil-ur-Rehman Arain", "Dr. Kamran Ali Pathan", "Dr. Zeeshan Hyder"};
        int[] dSeats = {120, 150, 120, 80};
        int[] dLabs = {4, 5, 4, 3};
        for (int i = 0; i < dCodes.length; i++) {
            deptIds[deptCount] = 101 + i;
            deptCodes[deptCount] = dCodes[i];
            deptNames[deptCount] = dNames[i];
            deptDirectors[deptCount] = dHeads[i];
            deptTotalSeats[deptCount] = dSeats[i];
            deptLabsCount[deptCount] = dLabs[i];
            deptCount++;
        }

        String[] fNames = {"Dr. Arbab Ali Samejo", "Dr. Dil Nawaz Hakro", "Dr. Naeem Ahmed Mahoto", "Engr. Sajjad Ali", "Dr. Farahiba Laghari", "Engr. Waqas Ahmed"};
        String[] fDesig = {"Professor", "Assoc. Prof", "Professor", "Lecturer", "Asst. Prof", "Lecturer"};
        String[] fDepts = {"BSAI", "BSAI", "BSSE", "BSCY", "BSCS", "BSAI"};
        String[] fSpecs = {"Machine Learning & Neural Nets", "Digital Logic & Computer Vision", "Data Mining & Software Arch", "Network Security & Cryptography", "Algorithms & Distributed Sys", "Core Java & Object Systems"};
        int[] fCredits = {9, 12, 9, 12, 12, 15};
        double[] fSals = {285000, 210000, 290000, 135000, 175000, 140000};
        for (int i = 0; i < fNames.length; i++) {
            facIds[facCount] = 501 + i;
            facNames[facCount] = fNames[i];
            facDesignations[facCount] = fDesig[i];
            facDeptCodes[facCount] = fDepts[i];
            facSpecializations[facCount] = fSpecs[i];
            facCreditHours[facCount] = fCredits[i];
            facSalaries[facCount] = fSals[i];
            facCount++;
        }

        String[] sRolls = {"2K26/BSAI/51", "2K26/BSAI/24", "2K26/BSCY/07", "2K25/BSSE/42", "2K25/BSCS/88", "2K26/BSAI/63"};
        String[] sNames = {"Karim Bux Junejo", "Ahsan Ali Memon", "Sanaullah Soho", "Nimra Qureshi", "Bilal Ahmed Khokhar", "Muhammad Daim Shaikh"};
        String[] sDepts = {"BSAI", "BSAI", "BSCY", "BSSE", "BSCS", "BSAI"};
        int[] sSems = {2, 2, 2, 4, 4, 2};
        double[] sCgpas = {3.92, 3.64, 3.78, 3.45, 2.95, 3.10};
        double[] sAtt = {94.5, 88.0, 91.0, 82.5, 68.0, 72.5};
        boolean[] sPaid = {true, true, true, true, false, true};
        for (int i = 0; i < sRolls.length; i++) {
            stdRollNos[stdCount] = 2001 + i;
            stdRollCodes[stdCount] = sRolls[i];
            stdNames[stdCount] = sNames[i];
            stdDeptCodes[stdCount] = sDepts[i];
            stdSemesters[stdCount] = sSems[i];
            stdCgpas[stdCount] = sCgpas[i];
            stdAttendancePct[stdCount] = sAtt[i];
            stdFeePaid[stdCount] = sPaid[i];
            stdScholarshipAmt[stdCount] = calculateMeritScholarship(sCgpas[i], sAtt[i]);
            stdCount++;
        }

        String[] cCodes = {"AI-102", "CS-104", "AI-201", "CY-105", "SE-202"};
        String[] cTitles = {"Programming Fundamentals (Java)", "Digital Logic Design & Circuits", "Intro to Artificial Intelligence", "Cyber Defense & Ethical Hacking", "Database Management Systems"};
        String[] cDepts = {"BSAI", "BSAI", "BSAI", "BSCY", "BSSE"};
        int[] cCh = {4, 3, 3, 3, 4};
        int[] cFac = {506, 502, 501, 504, 503};
        String[] cRooms = {"AI Lab-01", "DLD Hardware Lab", "Lecture Hall-03", "Cyber Sec Lab", "SE Lab-02"};
        for (int i = 0; i < cCodes.length; i++) {
            crsCodes[crsCount] = cCodes[i];
            crsTitles[crsCount] = cTitles[i];
            crsDeptCodes[crsCount] = cDepts[i];
            crsCreditHours[crsCount] = cCh[i];
            crsAssignedFacId[crsCount] = cFac[i];
            crsRoomOrLab[crsCount] = cRooms[i];
            crsCount++;
        }
    }
}