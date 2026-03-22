package com.sudesh.pizzashop.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * Maps to the {@code orders} table (named {@code PizzaOrder} to avoid JPQL keyword {@code Order}).
 */
@Entity
@Table(name = "orders")
public class PizzaOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "oid")
    private Integer oid;

    @Column(name = "cid")
    private Integer cid;

    @Column(name = "mid")
    private Integer mid;

    public PizzaOrder() {
    }

    public PizzaOrder(Integer cid, Integer mid) {
        this.cid = cid;
        this.mid = mid;
    }

    public Integer getOid() {
        return oid;
    }

    public void setOid(Integer oid) {
        this.oid = oid;
    }

    public Integer getCid() {
        return cid;
    }

    public void setCid(Integer cid) {
        this.cid = cid;
    }

    public Integer getMid() {
        return mid;
    }

    public void setMid(Integer mid) {
        this.mid = mid;
    }
}
