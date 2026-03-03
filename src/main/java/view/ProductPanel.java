package view;

import controller.ProductController;
import model.Product;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ProductPanel extends JPanel {

    private ProductController controller;
    private DefaultTableModel model;
    private SalesPanel salesPanel;

    public ProductPanel(ProductController controller, SalesPanel  salesPanel) {
        this.controller = controller;
        this.salesPanel = salesPanel;
        setLayout(new BorderLayout());

        model = new DefaultTableModel(
                new Object[]{"ID", "Name", "Price", "Quantity"}, 0);
        JTable table = new JTable(model);
        refresh();

        JTextField txtId = new JTextField();
        JTextField txtName = new JTextField();
        JTextField txtPrice = new JTextField();
        JTextField txtQty = new JTextField();

        JButton btnAdd = new JButton("Add");
        JButton btnDelete = new JButton("Delete");

        btnAdd.addActionListener(e -> {
            controller.add(new Product(
                    Integer.parseInt(txtId.getText()),
                    txtName.getText(),
                    Double.parseDouble(txtPrice.getText()),
                    Integer.parseInt(txtQty.getText())
            ));
            refresh();
            salesPanel.refreshProducts();
        });

        btnDelete.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                int id = (int) model.getValueAt(row, 0);
                controller.delete(id);
                refresh();
                salesPanel.refreshProducts();
            }
        });

        JPanel form = new JPanel(new GridLayout(6, 2));
        form.add(new JLabel("ID"));
        form.add(txtId);
        form.add(new JLabel("Name"));
        form.add(txtName);
        form.add(new JLabel("Price"));
        form.add(txtPrice);
        form.add(new JLabel("Quantity"));
        form.add(txtQty);
        form.add(btnAdd);
        form.add(btnDelete);

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(form, BorderLayout.SOUTH);
    }

    private void refresh() {
        model.setRowCount(0);
        for (Product p : controller.getAll()) {
            model.addRow(new Object[]{
                    p.getId(), p.getName(), p.getPrice(), p.getQuantity()
            });
        }
    }
}
