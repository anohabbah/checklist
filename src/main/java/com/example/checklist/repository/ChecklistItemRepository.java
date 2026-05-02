package com.example.checklist.repository;

import com.example.checklist.entities.ChecklistItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

public interface ChecklistItemRepository extends JpaRepository<ChecklistItem, Long> {

  @Modifying(flushAutomatically = true, clearAutomatically = true)
  @Query(value = "UPDATE ChecklistItem c SET c.complete = :complete WHERE c.id = :id")
  void updateComplete(Long id, boolean complete);

}
