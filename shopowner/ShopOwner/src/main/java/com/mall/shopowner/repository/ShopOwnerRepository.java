package com.mall.shopowner.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.mall.shopowner.entity.ShopOwner;

public interface ShopOwnerRepository extends JpaRepository<ShopOwner, Long> {
}
