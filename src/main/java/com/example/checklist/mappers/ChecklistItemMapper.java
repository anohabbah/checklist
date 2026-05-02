package com.example.checklist.mappers;

import com.example.checklist.dto.ChecklistItemDto;
import com.example.checklist.entities.ChecklistItem;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ChecklistItemMapper {

  ChecklistItemDto toDto(ChecklistItem checklistItem);

  ChecklistItem toEntity(ChecklistItemDto checklistItemDto);

}
