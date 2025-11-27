package hotel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class RoomManagementUI extends JFrame {

  
	private static final long serialVersionUID = 1L;

	RoomManagement rm = new RoomManagement();

    JTextField txtRoomNumber, txtRoomType, txtPrice, txtSearch;
    JCheckBox chkAvailable;
    JTable table;
    DefaultTableModel model;

    public RoomManagementUI() {
        setTitle("Hotel Room Management System");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblTitle = new JLabel("ROOM MANAGEMENT SYSTEM");
        lblTitle.setBounds(250, 10, 400, 30);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        add(lblTitle);

        // Labels + Inputs
        JLabel lblRoomNum = new JLabel("Room Number:");
        lblRoomNum.setBounds(20, 60, 100, 25);
        add(lblRoomNum);
        txtRoomNumber = new JTextField();
        txtRoomNumber.setBounds(120, 60, 150, 25);
        add(txtRoomNumber);

        JLabel lblType = new JLabel("Room Type:");
        lblType.setBounds(20, 100, 100, 25);
        add(lblType);
        txtRoomType = new JTextField();
        txtRoomType.setBounds(120, 100, 150, 25);
        add(txtRoomType);

        JLabel lblPrice = new JLabel("Price:");
        lblPrice.setBounds(20, 140, 100, 25);
        add(lblPrice);
        txtPrice = new JTextField();
        txtPrice.setBounds(120, 140, 150, 25);
        add(txtPrice);

        chkAvailable = new JCheckBox("Available");
        chkAvailable.setBounds(120, 180, 150, 25);
        add(chkAvailable);

        JButton btnAdd = new JButton("Add Room");
        btnAdd.setBounds(20, 230, 120, 30);
        add(btnAdd);

        JButton btnUpdate = new JButton("Update");
        btnUpdate.setBounds(150, 230, 120, 30);
        add(btnUpdate);

        JButton btnDelete = new JButton("Delete");
        btnDelete.setBounds(20, 270, 120, 30);
        add(btnDelete);

        JLabel lblSearch = new JLabel("Search Room:");
        lblSearch.setBounds(320, 60, 100, 25);
        add(lblSearch);
        txtSearch = new JTextField();
        txtSearch.setBounds(420, 60, 150, 25);
        add(txtSearch);
        JButton btnSearch = new JButton("Search");
        btnSearch.setBounds(580, 60, 100, 25);
        add(btnSearch);

        // TABLE
        model = new DefaultTableModel(new String[]{"Room No", "Type", "Price", "Available"}, 0);
        table = new JTable(model);
        JScrollPane pane = new JScrollPane(table);
        pane.setBounds(320, 100, 450, 300);
        add(pane);

        // BUTTON ACTIONS

        btnAdd.addActionListener(e -> {
            int rn = Integer.parseInt(txtRoomNumber.getText());
            String rt = txtRoomType.getText();
            double p = Double.parseDouble(txtPrice.getText());
            boolean a = chkAvailable.isSelected();

            rm.addRoom(new Room(rn, rt, p, a));
            model.addRow(new Object[]{rn, rt, p, a});
            JOptionPane.showMessageDialog(this, "Room Added!");
        });

        btnSearch.addActionListener(e -> {
            int rn = Integer.parseInt(txtSearch.getText());
            Room r = rm.searchRoom(rn);

            if (r != null) {
                JOptionPane.showMessageDialog(this, "Found: " + r.getRoomType());
            } else {
                JOptionPane.showMessageDialog(this, "Room Not Found!");
            }
        });

        btnDelete.addActionListener(e -> {
            int rn = Integer.parseInt(txtRoomNumber.getText());

            if (rm.deleteRoom(rn)) {
                JOptionPane.showMessageDialog(this, "Room Deleted!");

                // Remove from table
                for (int i = 0; i < model.getRowCount(); i++) {
                    if ((int) model.getValueAt(i, 0) == rn) {
                        model.removeRow(i);
                        break;
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, "Room Not Found!");
            }
        });

        btnUpdate.addActionListener(e -> {
            int rn = Integer.parseInt(txtRoomNumber.getText());
            Room r = rm.searchRoom(rn);

            if (r != null) {
                r.setRoomType(txtRoomType.getText());
                r.setPricePerNight(Double.parseDouble(txtPrice.getText()));
                r.setAvailable(chkAvailable.isSelected());

                // Update row in table
                for (int i = 0; i < model.getRowCount(); i++) {
                    if ((int) model.getValueAt(i, 0) == rn) {
                        model.setValueAt(r.getRoomType(), i, 1);
                        model.setValueAt(r.getPricePerNight(), i, 2);
                        model.setValueAt(r.isAvailable(), i, 3);
                        break;
                    }
                }

                JOptionPane.showMessageDialog(this, "Room Updated!");
            } else {
                JOptionPane.showMessageDialog(this, "Room Not Found!");
            }
        });

    }
}
