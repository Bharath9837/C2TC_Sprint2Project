package com.mall.shopowner.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.mall.shopowner.entity.ShopOwner;
import com.mall.shopowner.service.ShopOwnerService;

@RestController
@RequestMapping("/shopowner")
public class ShopOwnerController {

    @Autowired
    private ShopOwnerService shopOwnerService;

    @PostMapping("/add")
    public ShopOwner addShopOwner(@RequestBody ShopOwner shopOwner) {
        return shopOwnerService.addShopOwner(shopOwner);
    }

    @GetMapping("/all")
    public List<ShopOwner> getAllShopOwners() {
        return shopOwnerService.getAllShopOwners();
    }

    @GetMapping("/{id}")
    public ShopOwner getShopOwnerById(@PathVariable Long id) {
        return shopOwnerService.getShopOwnerById(id);
    }
    
    @PutMapping("/update/{id}")
    public ShopOwner updateShopOwner(
            @PathVariable Long id,
            @RequestBody ShopOwner shopOwner) {

        return shopOwnerService.updateShopOwner(id, shopOwner);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteShopOwner(@PathVariable Long id) {
        shopOwnerService.deleteShopOwner(id);
        return "ShopOwner deleted successfully";
    }
}
