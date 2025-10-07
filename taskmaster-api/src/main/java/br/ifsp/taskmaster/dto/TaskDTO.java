package br.ifsp.taskmaster.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import br.ifsp.taskmaster.model.Priority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class TaskDTO {

    private Long id;

    @NotBlank(message = "O título não pode estar em branco.")
    @Size(max = 100, message = "O título não pode ter mais de 100 caracteres.")
    private String title;

    private String description;
    
    @NotNull(message = "A prioridade não pode ser nula.")
    private Priority priority;
    
    private LocalDate dateLimit;

    private boolean completed;

    @NotBlank(message = "A categoria não pode estar em branco.")
    private String category;

    private LocalDateTime createdAt;
}