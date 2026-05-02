package com.example.checklist.services;

import com.example.checklist.entities.ChecklistItem;
import com.example.checklist.repository.ChecklistItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class ChecklistItemService {
  private final ChecklistItemRepository repository;

  @Transactional
  public ChecklistItem create(ChecklistItem entity) {
    return repository.save(entity);
  }

  public List<ChecklistItem> findAll() {
    return repository.findAll();
  }

  public Optional<ChecklistItem> findById(Long id) {
    return repository.findById(id);
  }

  @Transactional
  public ChecklistItem updateComplete(Long id, boolean complete) {
    repository.updateComplete(id, complete);
    return repository.findById(id).orElseThrow(() -> new RuntimeException("Checklist item not found"));
  }

  public void delete(Long id) {
    repository.deleteById(id);
  }
}
