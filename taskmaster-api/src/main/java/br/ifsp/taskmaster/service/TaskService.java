package br.ifsp.taskmaster.service;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.ifsp.taskmaster.dto.TaskDTO;
import br.ifsp.taskmaster.exception.ResourceNotFoundException;
import br.ifsp.taskmaster.model.Task;
import br.ifsp.taskmaster.repository.TaskRepository;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final ModelMapper modelMapper;

    public TaskService(TaskRepository taskRepository, ModelMapper modelMapper) {
        this.taskRepository = taskRepository;
        this.modelMapper = modelMapper;
    }

    @Transactional
    public TaskDTO createTask(TaskDTO taskDTO) {    
        Task task = modelMapper.map(taskDTO, Task.class);
        Task savedTask = taskRepository.save(task);
        return modelMapper.map(savedTask, TaskDTO.class);
    }


    @Transactional(readOnly = true)
    public Page<TaskDTO> findAllTasks(String category, Pageable pageable) {
        Page<Task> tasksPage;
        if (category != null && !category.isEmpty()) {
            tasksPage = taskRepository.findByCategoryIgnoreCase(category, pageable);
        } else {
            tasksPage = taskRepository.findAll(pageable);
        }
        return tasksPage.map(task -> modelMapper.map(task, TaskDTO.class));
    }

    @Transactional(readOnly = true)
    public TaskDTO findTaskById(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task não encontrada com id: " + id));
        return modelMapper.map(task, TaskDTO.class);
    }

    @Transactional
    public TaskDTO updateTask(Long id, TaskDTO taskDTO) {
        Task existingTask = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task não encontrada com id: " + id));

        modelMapper.map(taskDTO, existingTask);
        existingTask.setId(id);

        Task updatedTask = taskRepository.save(existingTask);
        return modelMapper.map(updatedTask, TaskDTO.class);
    }

    @Transactional
    public void deleteTask(Long id) {
        if (!taskRepository.existsById(id)) {
            throw new ResourceNotFoundException("Task não encontrada com id: " + id);
        }
        taskRepository.deleteById(id);
    }

    @Transactional
    public TaskDTO setTaskAsCompleted(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task não encontrada com id: " + id));
        task.setCompleted(true);
        Task updatedTask = taskRepository.save(task);
        return modelMapper.map(updatedTask, TaskDTO.class);
    }
}