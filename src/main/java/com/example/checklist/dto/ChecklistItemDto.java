package com.example.checklist.dto;

import jakarta.validation.constraints.NotBlank;

public record ChecklistItemDto(Long id, @NotBlank String title, @NotBlank String description, boolean complete) {
}
