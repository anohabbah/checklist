package com.example.checklist.controller;

import com.example.checklist.dto.ChecklistItemDto;
import com.example.checklist.entities.ChecklistItem;
import com.example.checklist.mappers.ChecklistItemMapper;
import com.example.checklist.services.ChecklistItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.net.URI;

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

}
