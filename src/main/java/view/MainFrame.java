/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import javax.swing.*;
import controller.ProductController;
import controller.InvoiceController;

/**
 *
 * @author Owner
 */
public class MainFrame extends JFrame {

    public MainFrame() {
        ProductController productController = new ProductController();
        InvoiceController invoiceController = new InvoiceController();
        
        
        setTitle("Sales Management System");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        SalesHistoryPanel historyPanel = new SalesHistoryPanel(invoiceController);
        SalesPanel salesPanel = new SalesPanel(productController, historyPanel, invoiceController);

        JTabbedPane tabs = new JTabbedPane();
        tabs.add("Products", new ProductPanel(productController, salesPanel));
        tabs.add("Sales", salesPanel);
        tabs.add("History", historyPanel);

        add(tabs);
    }
}
