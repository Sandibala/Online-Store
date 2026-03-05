package com.example.midtermSandu.repository;

import com.example.midtermSandu.model.Item;
import com.example.midtermSandu.model.ItemOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ItemOrderRepo extends JpaRepository<ItemOrder, Long> {
}
