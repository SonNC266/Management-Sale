package model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Invoice implements Serializable {

    private List<InvoiceItem> items = new ArrayList<>();
    private LocalDateTime createdAt = LocalDateTime.now();

    public void addItem(InvoiceItem item) {
        items.add(item);
    }

    public List<InvoiceItem> getItems() {
        return items;
    }

    public double getTotalAmount() {
        return items.stream()
                .mapToDouble(InvoiceItem::getTotal)
                .sum();
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
