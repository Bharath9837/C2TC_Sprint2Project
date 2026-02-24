package com.mall.shopowner.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "shop_owner")
public class ShopOwner {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String shopName;
    private String shopNumber;
    private String phone;

    public ShopOwner() {}

    public ShopOwner(Long id, String name, String shopName, String shopNumber, String phone) {
        this.id = id;
        this.name = name;
        this.shopName = shopName;
        this.shopNumber = shopNumber;
        this.phone = phone;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getShopName() {
        return shopName;
    }

    public void setShopName(String shopName) {
        this.shopName = shopName;
    }

    public String getShopNumber() {
        return shopNumber;
    }

    public void setShopNumber(String shopNumber) {
        this.shopNumber = shopNumber;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
