package com.example.day1.service.impl;

import com.example.day1.model.Todo;
import com.example.day1.reponsitory.ITodoRepository;
import com.example.day1.service.IAnimalService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TodoServiceImpl implements IAnimalService {
    private final ITodoRepository todoRepository;
    @Override
    public List<Todo> getAllTodo() {
        return todoRepository.findAll();
    }
}
