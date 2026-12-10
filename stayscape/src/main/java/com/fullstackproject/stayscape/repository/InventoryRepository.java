package com.fullstackproject.stayscape.repository;

import com.fullstackproject.stayscape.entity.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryRepository extends JpaRepository<Inventory,Long> {
}
