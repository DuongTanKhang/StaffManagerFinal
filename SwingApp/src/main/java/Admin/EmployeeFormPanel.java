package Admin;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class EmployeeFormPanel extends JPanel {
	private JTextField txtID, txtName, txtPhone, txtEmail, txtDOB;
	private JComboBox<String> cbxGender, cbxRole, cbxRestaurant;
	private JButton btnSave, btnCancel;

	private ActionListener saveListener, cancelListener;
	private boolean isAddMode = true;
	private int selectedRowForEdit = -1;

	private static final Color PRIMARY_BLUE = new Color(25, 118, 210);
	private static final Color CARD_WHITE = new Color(255, 255, 255);
	private static final Color BORDER_COLOR = new Color(224, 235, 250);
	private static final Color TEXT_PRIMARY = new Color(33, 33, 33);
	private static final Color SUCCESS_GREEN = new Color(76, 175, 80);
	private static final Color DANGER_RED = new Color(244, 67, 54);

	public EmployeeFormPanel(ActionListener save, ActionListener cancel) {
		this.saveListener = save;
		this.cancelListener = cancel;
		initUI();
	}

	private void initUI() {
		setOpaque(false);
		setLayout(new BorderLayout());
		setBorder(new EmptyBorder(20, 25, 20, 25));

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
		card.setLayout(new BorderLayout());
		card.setOpaque(false);

		JLabel title = new JLabel("THÔNG TIN NHÂN VIÊN");
		title.setFont(new Font("Segoe UI", Font.BOLD, 16));
		title.setForeground(PRIMARY_BLUE);
		title.setBorder(new EmptyBorder(0, 0, 15, 0));
		card.add(title, BorderLayout.NORTH);

		JPanel form = new JPanel(new GridBagLayout());
		form.setBackground(CARD_WHITE);
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.fill = GridBagConstraints.HORIZONTAL;
		gbc.insets = new Insets(8, 5, 8, 10);

		// Row 1
		gbc.gridx = 0;
		gbc.gridy = 0;
		form.add(label("Mã NV:"), gbc);
		gbc.gridx = 1;
		txtID = field("Auto", 100);
		txtID.setEditable(false);
		form.add(txtID, gbc);
		gbc.gridx = 2;
		form.add(label("Họ Tên:"), gbc);
		gbc.gridx = 3;
		txtName = field("", 200);
		form.add(txtName, gbc);
		gbc.gridx = 4;
		form.add(label("SĐT:"), gbc);
		gbc.gridx = 5;
		txtPhone = field("", 150);
		form.add(txtPhone, gbc);

		// Row 2
		gbc.gridy++;
		gbc.gridx = 0;
		form.add(label("Chức vụ:"), gbc);
		gbc.gridx = 1;
		cbxRole = combo(new String[] { "Phục vụ", "Thu ngân", "Đầu bếp", "Quản lý", "Bảo vệ" });
		form.add(cbxRole, gbc);
		gbc.gridx = 2;
		form.add(label("Email:"), gbc);
		gbc.gridx = 3;
		txtEmail = field("", 200);
		form.add(txtEmail, gbc);
		gbc.gridx = 4;
		form.add(label("Giới tính:"), gbc);
		gbc.gridx = 5;
		cbxGender = combo(new String[] { "Nam", "Nữ", "Khác" });
		form.add(cbxGender, gbc);

		// Row 3
		gbc.gridy++;
		gbc.gridx = 0;
		form.add(label("Ngày sinh:"), gbc);
		gbc.gridx = 1;
		txtDOB = field("01/01/1990 (dd/MM/yyyy)", 150);
		form.add(txtDOB, gbc);
		gbc.gridx = 2;
		form.add(label("Nhà Hàng:"), gbc);
		gbc.gridx = 3;
		cbxRestaurant = combo(new String[] { "Nhà hàng A", "Nhà hàng B", "Nhà hàng C" });
		form.add(cbxRestaurant, gbc);

		card.add(form, BorderLayout.CENTER);

		// Buttons
		JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
		btnPanel.setBackground(CARD_WHITE);
		btnSave = button("Lưu", SUCCESS_GREEN, e -> handleSave(e));
		btnCancel = button("Hủy", DANGER_RED, e -> handleCancel(e));
		btnPanel.add(btnCancel);
		btnPanel.add(btnSave);
		card.add(btnPanel, BorderLayout.SOUTH);
		add(card, BorderLayout.CENTER);
	}

	private JLabel label(String t) {
		JLabel l = new JLabel(t);
		l.setFont(new Font("Segoe UI", Font.BOLD, 13));
		l.setForeground(TEXT_PRIMARY);
		return l;
	}

	private JTextField field(String ph, int w) {
		JTextField f = new JTextField(ph);
		f.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		f.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(BORDER_COLOR, 1, true),
				new EmptyBorder(8, 12, 8, 12)));
		f.setPreferredSize(new Dimension(w, 38));
		return f;
	}

	private JComboBox<String> combo(String[] items) {
		JComboBox<String> c = new JComboBox<>(items);
		c.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		c.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(BORDER_COLOR, 1, true),
				new EmptyBorder(5, 8, 5, 8)));
		c.setBackground(CARD_WHITE);
		c.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		return c;
	}

	private JButton button(String text, Color color, ActionListener act) {
		JButton b = new JButton(text) {
			protected void paintComponent(Graphics g) {
				Graphics2D g2 = (Graphics2D) g;
				g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
				g2.setColor(
						getModel().isPressed() ? color.darker() : getModel().isRollover() ? color.brighter() : color);
				g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
				g2.setColor(Color.WHITE);
				FontMetrics fm = g2.getFontMetrics();
				g2.drawString(getText(), (getWidth() - fm.stringWidth(getText())) / 2,
						(getHeight() + fm.getAscent() - fm.getDescent()) / 2);
			}
		};
		b.setFont(new Font("Segoe UI", Font.BOLD, 13));
		b.setPreferredSize(new Dimension(100, 38));
		b.addActionListener(act);
		b.setContentAreaFilled(false);
		b.setFocusPainted(false);
		return b;
	}

	public void setAddMode(boolean add) {
		this.isAddMode = add;
		if (add) {
			txtID.setText("Auto");
			clear();
		}
	}

	public void setEditMode(int row, Object[] d) {
		this.isAddMode = false;
		this.selectedRowForEdit = row;
		txtID.setText(d[0].toString());
		txtName.setText(d[1].toString());
		cbxRole.setSelectedItem(d[2]);
		txtPhone.setText(d[3].toString());
		txtEmail.setText(d[4].toString());
		txtDOB.setText(d[5].toString());
		cbxGender.setSelectedItem(d[6]);
		cbxRestaurant.setSelectedItem(d[7]);
	}

	public int getSelectedRowForEdit() {
		return selectedRowForEdit;
	}

	public void focusNameField() {
		txtName.requestFocusInWindow();
	}

	public Object[] getFormData() {
		return new Object[] { txtID.getText(), txtName.getText(), cbxRole.getSelectedItem(), txtPhone.getText(),
				txtEmail.getText(), txtDOB.getText(), cbxGender.getSelectedItem(), cbxRestaurant.getSelectedItem() };
	}

	private void handleSave(ActionEvent e) {
		if (txtName.getText().trim().isEmpty() || txtPhone.getText().trim().isEmpty()
				|| txtEmail.getText().trim().isEmpty() || txtDOB.getText().trim().isEmpty()) {
			JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin!", "Cảnh báo",
					JOptionPane.WARNING_MESSAGE);
			return;
		}
		if (saveListener != null) {
			saveListener
					.actionPerformed(new ActionEvent(this, ActionEvent.ACTION_PERFORMED, isAddMode ? "add" : "update"));
		}
	}

	private void handleCancel(ActionEvent e) {
		if (cancelListener != null)
			cancelListener.actionPerformed(e);
	}

	private void clear() {
		txtName.setText("");
		txtPhone.setText("");
		txtEmail.setText("");
		txtDOB.setText("01/01/1990 (dd/MM/yyyy)");
		cbxRole.setSelectedIndex(0);
		cbxGender.setSelectedIndex(0);
		cbxRestaurant.setSelectedIndex(0);
	}
}
