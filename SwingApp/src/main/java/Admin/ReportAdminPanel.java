package Admin;

import java.awt.BorderLayout;
import java.awt.Font;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class ReportAdminPanel extends JPanel {
	public ReportAdminPanel() {
		setLayout(new BorderLayout());
		JLabel label = new JLabel("Báo Cáo & Thống Kê", SwingConstants.CENTER);
		label.setFont(new Font("Segoe UI", Font.BOLD, 22));
		add(label, BorderLayout.CENTER);
	}
}
