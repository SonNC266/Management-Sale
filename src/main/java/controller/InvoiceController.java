package controller;

import model.Invoice;
import storage.FileStorage;

import java.util.List;

public class InvoiceController {

    private static final String FILE_NAME = "invoices.dat";
    private List<Invoice> invoices;

    public InvoiceController() {
        invoices = FileStorage.load(FILE_NAME);
    }

    public void submit(Invoice invoice) {
        invoices.add(invoice);
        FileStorage.save(FILE_NAME, invoices);
    }

    public List<Invoice> getAll() {
        return invoices;
    }
}
