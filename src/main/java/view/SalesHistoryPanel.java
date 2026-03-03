package view;

import controller.InvoiceController;
import model.Invoice;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class SalesHistoryPanel extends JPanel {

    // private InvoiceController controller = new InvoiceController();
    private InvoiceController invoiceController;
    private DefaultTableModel model;

    public SalesHistoryPanel(InvoiceController invoiceController) {
        this.invoiceController = invoiceController;
        setLayout(new BorderLayout());

        model = new DefaultTableModel(
                new Object[]{"Time", "Total Amount"}, 0);

        JTable table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        refresh(); // load lần đầu
    }

    public void refresh() {
        model.setRowCount(0);
        for (Invoice inv : invoiceController.getAll()) {
            model.addRow(new Object[]{
                    inv.getCreatedAt(),
                    inv.getTotalAmount()
            });
        }
    }
}
