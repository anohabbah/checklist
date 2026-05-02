package com.example.checklist.controller;

import com.example.checklist.dto.ChecklistItemDto;
import com.example.checklist.dto.ChecklistItemCompletePatchDto;
import com.example.checklist.entities.ChecklistItem;
import com.example.checklist.mappers.ChecklistItemMapper;
import com.example.checklist.services.ChecklistItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.net.URI;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/checklist")
public class ChecklistItemController {

  private final ChecklistItemMapper checklistItemMapper;
  private final ChecklistItemService checklistItemService;

  @PostMapping
  public ResponseEntity<ChecklistItemDto> create(@Validated  @RequestBody ChecklistItemDto checklistItemDto) {
    ChecklistItem entity = checklistItemMapper.toEntity(checklistItemDto);
    ChecklistItem saved = checklistItemService.create(entity);
    return ResponseEntity.created(URI.create("/checklist/" + saved.getId())).body(checklistItemMapper.toDto(saved));
  }

  @GetMapping
  public List<ChecklistItemDto> findAll() {
    return checklistItemService.findAll()
                               .stream()
                               .map(checklistItemMapper::toDto)
                               .toList();
  }

  @GetMapping("/{id}")
  public ResponseEntity<ChecklistItemDto> findById(@PathVariable Long id) {
    return ResponseEntity.of(checklistItemService.findById(id).map(checklistItemMapper::toDto));
  }

  @PatchMapping("/{id}")
  public ResponseEntity<ChecklistItemDto> updateComplete(@PathVariable Long id, @RequestBody ChecklistItemCompletePatchDto dto) {
    checklistItemService.findById(id).orElseThrow(() -> new RuntimeException("Checklist item not found"));
    ChecklistItem updated = checklistItemService.updateComplete(id, dto.complete());
    return ResponseEntity.ok(checklistItemMapper.toDto(updated));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ChecklistItemDto> delete(@PathVariable Long id) {
    checklistItemService.findById(id).orElseThrow(() -> new RuntimeException("Checklist item not found"));
    checklistItemService.delete(id);
    return ResponseEntity.noContent().build();
  }

}
