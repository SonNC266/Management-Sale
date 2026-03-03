package view;

import controller.InvoiceController;
import controller.ProductController;
import model.Invoice;
import model.InvoiceItem;
import model.Product;

import javax.swing.*;
import java.awt.*;

public class SalesPanel extends JPanel {

    private ProductController productController;
    private SalesHistoryPanel salesHistoryPanel;
//    private InvoiceController invoiceController = new InvoiceController();
    private InvoiceController invoiceController;

    private Invoice currentInvoice = new Invoice();

    private JComboBox<Product> cbProduct = new JComboBox<>();
    private JTextArea area = new JTextArea();
    private JLabel lblTotal = new JLabel("Total: 0");

    public SalesPanel(ProductController productController, SalesHistoryPanel salesHistoryPanel, InvoiceController invoiceController) {
        this.productController = productController;
        this.salesHistoryPanel = salesHistoryPanel;
        this.invoiceController = invoiceController;
        setLayout(new BorderLayout());

        refreshProducts();

        JTextField txtQty = new JTextField();

        JButton btnAdd = new JButton("Add Item");
        JButton btnSubmit = new JButton("Submit Invoice");

        btnAdd.addActionListener(e -> {
            Product p = (Product) cbProduct.getSelectedItem();
            if (p == null) return;

            int qty = Integer.parseInt(txtQty.getText());

            currentInvoice.addItem(
                    new InvoiceItem(p.getName(), p.getPrice(), qty));

            area.append(p.getName() + " x " + qty + "\n");
            lblTotal.setText("Total: " + currentInvoice.getTotalAmount());
        });

        btnSubmit.addActionListener(e -> {
            if (currentInvoice.getItems().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Invoice is empty!");
                return;
            }

            invoiceController.submit(currentInvoice);

            JOptionPane.showMessageDialog(this,
                    "Invoice submitted successfully!");

            currentInvoice = new Invoice();
            area.setText("");
            lblTotal.setText("Total: 0");
            
            salesHistoryPanel.refresh();
        });

        JPanel top = new JPanel(new GridLayout(5, 2));
        top.add(new JLabel("Product"));
        top.add(cbProduct);
        top.add(new JLabel("Quantity"));
        top.add(txtQty);
        top.add(btnAdd);
        top.add(lblTotal);
        top.add(btnSubmit);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(area), BorderLayout.CENTER);
    }

    // 🔑 REAL-TIME PRODUCT UPDATE
    public final void refreshProducts() {
        cbProduct.removeAllItems();
        for (Product p : productController.getAll()) {
            cbProduct.addItem(p);
        }
    }
}
