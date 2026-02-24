package com.mall.shopowner.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.mall.shopowner.entity.ShopOwner;
import com.mall.shopowner.repository.ShopOwnerRepository;

@Service
public class ShopOwnerService {

    @Autowired
    private ShopOwnerRepository shopOwnerRepository;

    public ShopOwner addShopOwner(ShopOwner shopOwner) {
        return shopOwnerRepository.save(shopOwner);
    }

    public List<ShopOwner> getAllShopOwners() {
        return shopOwnerRepository.findAll();
    }

    public ShopOwner getShopOwnerById(Long id) {
        return shopOwnerRepository.findById(id).orElse(null);
    }
    public ShopOwner updateShopOwner(Long id, ShopOwner updatedOwner) {

        ShopOwner owner = shopOwnerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("ShopOwner not found"));

        owner.setName(updatedOwner.getName());
        owner.setShopName(updatedOwner.getShopName());
        owner.setShopNumber(updatedOwner.getShopNumber());
        owner.setPhone(updatedOwner.getPhone());

        return shopOwnerRepository.save(owner);
    }

    public void deleteShopOwner(Long id) {
        shopOwnerRepository.deleteById(id);
    }
}
