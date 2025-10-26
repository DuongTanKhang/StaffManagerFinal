package Admin;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.*;

public class EmployeeAdminPanel extends JPanel {
    private DefaultTableModel model;
    private JTable tableEmployee;
    private JTextField txtSearch;
    private JButton btnAdd;
    private JPanel tableCard;
    private EmployeeFormPanel formPanel;

    // Màu sắc giao diện
    private static final Color PRIMARY_BLUE = new Color(25, 118, 210);
    private static final Color ACCENT_BLUE = new Color(33, 150, 243);
    private static final Color BG_LIGHT = new Color(250, 251, 255);
    private static final Color CARD_WHITE = new Color(255, 255, 255);
    private static final Color TEXT_PRIMARY = new Color(33, 33, 33);
    private static final Color BORDER_COLOR = new Color(224, 235, 250);
    private static final Color DANGER_RED = new Color(244, 67, 54);
    private static final Color TEAL = new Color(0, 150, 136);

    public EmployeeAdminPanel() {
        setBackground(BG_LIGHT);
        setLayout(new BorderLayout(0, 20));

        // Thanh tìm kiếm
        JPanel searchPanel = createSearchPanel();
        add(searchPanel, BorderLayout.NORTH);

        // Nội dung chính
        JPanel contentPanel = new JPanel(new BorderLayout(0, 15));
        contentPanel.setBackground(BG_LIGHT);

        // Form (ẩn mặc định)
        formPanel = new EmployeeFormPanel(this::handleFormSave, this::handleFormCancel);
        formPanel.setVisible(false);
        contentPanel.add(formPanel, BorderLayout.NORTH);

        // Bảng nhân viên
        tableCard = createTableCard();
        contentPanel.add(tableCard, BorderLayout.CENTER);

        add(contentPanel, BorderLayout.CENTER);

        // Thanh nút hành động
        JPanel actionPanel = createActionPanel();
        add(actionPanel, BorderLayout.SOUTH);
    }

    private JPanel createSearchPanel() {
        JPanel panel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(CARD_WHITE);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                g2.setColor(BORDER_COLOR);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 15, 15);
            }
        };
        panel.setOpaque(false);
        panel.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 15));
        panel.setPreferredSize(new Dimension(0, 70));

        txtSearch = createTextField("Tìm kiếm theo tên, email, SĐT...", 400);
        JButton btnSearch = createButton("Tìm Kiếm", PRIMARY_BLUE, 120);
        btnAdd = createButton("+ Thêm Mới", ACCENT_BLUE, 130);

        btnSearch.addActionListener(e -> searchEmployee());
        btnAdd.addActionListener(e -> addEmployee());

        panel.add(txtSearch);
        panel.add(btnSearch);
        panel.add(Box.createHorizontalStrut(200));
        panel.add(btnAdd);
        return panel;
    }

    private JPanel createTableCard() {
        JPanel card = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(0, 0, 0, 8));
                g2.fillRoundRect(2, 2, getWidth() - 4, getHeight() - 4, 15, 15);
                g2.setColor(CARD_WHITE);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
            }
        };
        card.setOpaque(false);
        card.setLayout(new BorderLayout());
        card.setBorder(new EmptyBorder(20, 25, 20, 25));

        JLabel header = new JLabel("DANH SÁCH NHÂN VIÊN");
        header.setFont(new Font("Segoe UI", Font.BOLD, 18));
        header.setForeground(PRIMARY_BLUE);
        header.setBorder(new EmptyBorder(0, 0, 15, 0));

        String[] cols = {
            "Mã NV", "Họ tên", "Giới tính", "Ngày sinh",
            "Chức danh", "Phòng ban", "Khu vực",
            "Email công ty", "Ngày vào làm", "Thử việc", "Ngày chính thức",
            "Ngày nghỉ việc", "Loại hợp đồng", "Hệ số lương",
            "Loại thuế TNCN", "Số phụ thuộc", "Ngân hàng", "Số TK"
        };

        Object[][] data = {
            {"NV001", "Nguyễn Văn A", "Nam", "01/01/1990",
             "Nhân viên", "Kinh doanh", "TP.HCM",
             "nva@company.com", "01/01/2022", "2 tháng", "01/03/2022",
             "", "Chính thức", 0.85, "Cư trú", 1, "Vietcombank", "0123456789"},
            {"NV002", "Trần Thị B", "Nữ", "15/05/1992",
             "Kế toán", "Tài chính", "Hà Nội",
             "ttb@company.com", "10/05/2021", "2 tháng", "10/07/2021",
             "", "Thử việc", 0.8, "Cư trú", 0, "ACB", "1234567890"}
        };

        model = new DefaultTableModel(data, cols) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        tableEmployee = new JTable(model);
        styleTable(tableEmployee);
        setupColumnWidths(tableEmployee);

        tableEmployee.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = tableEmployee.getSelectedRow();
                if (row != -1) {
                    formPanel.setEditMode(row, getRowData(row));
                    formPanel.setVisible(true);
                    tableCard.setVisible(false);
                    btnAdd.setVisible(false);
                    formPanel.focusNameField();
                }
            }
        });

        JScrollPane scroll = new JScrollPane(tableEmployee);
        scroll.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));
        scroll.getViewport().setBackground(CARD_WHITE);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        tableEmployee.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        card.add(header, BorderLayout.NORTH);
        card.add(scroll, BorderLayout.CENTER);
        return card;
    }

    private void setupColumnWidths(JTable table) {
        TableColumnModel columnModel = table.getColumnModel();
        int[] widths = {
            80, 150, 80, 100,
            120, 120, 90, 180,
            110, 100, 120, 120,
            120, 90, 120, 110, 120, 130
        };
        for (int i = 0; i < columnModel.getColumnCount(); i++) {
            columnModel.getColumn(i).setPreferredWidth(widths[i]);
        }
    }

    private JPanel createActionPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        panel.setBackground(BG_LIGHT);

        JButton btnDelete = createButton("Xóa", DANGER_RED, 110);
        btnDelete.addActionListener(e -> deleteEmployee());
        JButton btnContract = createButton("Hợp Đồng", PRIMARY_BLUE, 130);
        btnContract.addActionListener(e -> manageContract());
        JButton btnPDF = createButton("Xuất PDF", TEAL, 120);
        btnPDF.addActionListener(e -> printPDF());

        panel.add(btnDelete);
        panel.add(btnContract);
        panel.add(btnPDF);
        return panel;
    }

    // ====================== UI Helper ======================
    private JTextField createTextField(String ph, int w) {
        JTextField f = new JTextField(ph);
        f.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        f.setForeground(TEXT_PRIMARY);
        f.setBackground(new Color(248, 250, 252));
        f.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR, 1, true),
            new EmptyBorder(8, 12, 8, 12)));
        f.setPreferredSize(new Dimension(w, 38));
        return f;
    }

    private JButton createButton(String t, Color c, int w) {
        JButton b = new JButton(t) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isPressed() ? c.darker() : getModel().isRollover() ? c.brighter() : c);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.setColor(Color.WHITE);
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString(getText(), (getWidth() - fm.stringWidth(getText())) / 2,
                        (getHeight() + fm.getAscent() - fm.getDescent()) / 2);
            }
        };
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        b.setForeground(Color.WHITE);
        b.setPreferredSize(new Dimension(w, 38));
        b.setBorderPainted(false);
        b.setFocusPainted(false);
        b.setContentAreaFilled(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    private void styleTable(JTable t) {
        JTableHeader h = t.getTableHeader();
        h.setFont(new Font("Segoe UI", Font.BOLD, 13));
        h.setForeground(Color.WHITE);
        h.setPreferredSize(new Dimension(0, 45));
        h.setReorderingAllowed(false);

        TableCellRenderer headerRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                                                           boolean hasFocus, int row, int column) {
                JLabel lbl = (JLabel) super.getTableCellRendererComponent(
                        table, value, isSelected, hasFocus, row, column);
                lbl.setHorizontalAlignment(SwingConstants.CENTER);
                lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
                lbl.setForeground(Color.WHITE);
                lbl.setBackground(PRIMARY_BLUE);
                lbl.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, Color.WHITE));
                return lbl;
            }
        };
        h.setDefaultRenderer(headerRenderer);

        t.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        t.setRowHeight(45);
        t.setSelectionBackground(new Color(232, 240, 254));
        t.setSelectionForeground(TEXT_PRIMARY);
        t.setGridColor(new Color(220, 220, 220));
        t.setShowVerticalLines(true);
        t.setShowHorizontalLines(true);
        t.setIntercellSpacing(new Dimension(1, 1));
    }

    // ====================== Chức năng xử lý ======================
    private void addEmployee() {
        formPanel.setAddMode(true);
        formPanel.setVisible(true);
        tableCard.setVisible(false);
        btnAdd.setVisible(false);
        formPanel.focusNameField();
    }

    private void handleFormSave(ActionEvent e) {
        Object[] data = formPanel.getFormData();
        if ("add".equals(e.getActionCommand())) {
            int newId = model.getRowCount() + 1;
            data[0] = "NV" + String.format("%03d", newId);
            model.addRow(data);
            JOptionPane.showMessageDialog(this, "Thêm nhân viên thành công!");
        } else {
            int row = formPanel.getSelectedRowForEdit();
            for (int i = 1; i < data.length; i++)
                model.setValueAt(data[i], row, i);
            JOptionPane.showMessageDialog(this, "Cập nhật nhân viên thành công!");
        }

        formPanel.setVisible(false);
        tableCard.setVisible(true);
        btnAdd.setVisible(true);
    }

    private void handleFormCancel(ActionEvent e) {
        formPanel.setVisible(false);
        tableCard.setVisible(true);
        btnAdd.setVisible(true);
    }

    private Object[] getRowData(int row) {
        Object[] d = new Object[model.getColumnCount()];
        for (int i = 0; i < d.length; i++)
            d[i] = model.getValueAt(row, i);
        return d;
    }

    private void searchEmployee() {
        JOptionPane.showMessageDialog(this, "Chức năng tìm kiếm (demo)");
    }

    private void deleteEmployee() {
        int row = tableEmployee.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn nhân viên cần xóa!");
            return;
        }
        if (JOptionPane.showConfirmDialog(this, "Xóa nhân viên này?", "Xác nhận",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            model.removeRow(row);
            JOptionPane.showMessageDialog(this, "Đã xóa nhân viên.");
        }
    }

    private void manageContract() {
        JOptionPane.showMessageDialog(this, "Chức năng quản lý hợp đồng (demo)");
    }

    private void printPDF() {
        try {
            tableEmployee.print();
            JOptionPane.showMessageDialog(this, "Xuất PDF thành công!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Lỗi xuất PDF: " + ex.getMessage());
        }
    }
}
