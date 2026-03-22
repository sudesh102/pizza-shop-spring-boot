package com.sudesh.pizzashop.web.dto;

public class CustomerResponse {

    private Integer cid;
    private String name;
    private String email;
    private String mobile;

    public CustomerResponse() {
    }

    public CustomerResponse(Integer cid, String name, String email, String mobile) {
        this.cid = cid;
        this.name = name;
        this.email = email;
        this.mobile = mobile;
    }

    public Integer getCid() {
        return cid;
    }

    public void setCid(Integer cid) {
        this.cid = cid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }
}
