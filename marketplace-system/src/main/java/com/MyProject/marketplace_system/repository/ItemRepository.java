package com.MyProject.marketplace_system.repository;

//package com.example.marketplace.repository;

import com.MyProject.marketplace_system.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepository extends JpaRepository<Item, Long> {
}
