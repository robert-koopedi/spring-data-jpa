package com.Koopedi.Spring_boot_crud_examples.repository;

import com.Koopedi.Spring_boot_crud_examples.entity.Items;
import org.hibernate.cache.spi.support.AbstractReadWriteAccess;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ItemsRepository extends JpaRepository<Items, Integer> {

    List<Items> findAllByName(String name);
}
