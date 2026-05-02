package com.example.checklist.services;

import com.example.checklist.entities.ChecklistItem;
import com.example.checklist.repository.ChecklistItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ChecklistItemService {
  private final ChecklistItemRepository repository;

  public ChecklistItem create(ChecklistItem entity) {
    return repository.save(entity);
  }

}
