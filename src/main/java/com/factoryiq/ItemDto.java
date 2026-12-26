package com.factoryiq;
import jakarta.validation.constraints.*;
public record ItemDto(
 @NotBlank @Pattern(regexp="programs|production|quality|supply|service|documents") String module,
 @NotBlank @Size(max=150) String title,
 @NotBlank String status, String owner, String site,
 @Pattern(regexp="^$|\\d{4}-\\d{2}-\\d{2}") String dueDate,
 @Size(max=2000) String details) {}
