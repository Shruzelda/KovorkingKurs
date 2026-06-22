package com.kovorking.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.Objects;

@Entity
public class Offer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "collection_id", nullable = false, unique = true)
    private Collection collection;

    @Column(name = "payment", nullable = false)
    private Short payment = 1;

    @Column(name = "price", precision = 10, scale = 2)
    private BigDecimal price;

    protected Offer() {}
    public Offer(Collection collection, Short payment) {
        this.collection = collection;
        this.payment = payment;
        this.price = null;
    }
    public Offer(Collection collection, Short payment, BigDecimal price) {
        this.collection = collection;
        this.payment = payment;
        this.price = price;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Collection getCollection() { return collection; }
    public void setCollection(Collection collection) { this.collection = collection; }
    public Short getPayment() { return payment; }
    public void setPayment(Short payment) { this.payment = payment; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public String getTypePayment() {
        return switch (payment) {
            case 1 -> "exchange"; case 2 -> "sale"; default -> "Unknown";
        };
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Offer offer)) return false;
        return Objects.equals(id, offer.id);
    }
    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return String.format("Offer{id=%d, payment='%s', price=%s}",
                id, getTypePayment(), price);
    }
}
