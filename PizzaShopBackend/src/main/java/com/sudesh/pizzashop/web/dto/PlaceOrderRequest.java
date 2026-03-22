package com.sudesh.pizzashop.web.dto;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;

public class PlaceOrderRequest {

    @NotNull
    @Positive
    private Integer cid;

    @NotNull
    @Positive
    private Integer mid;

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
