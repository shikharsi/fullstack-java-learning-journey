package com.shikhar.learn_spring_security.resource;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.security.RolesAllowed;

@RestController
public class TodoResouce {

    private Logger logger=LoggerFactory.getLogger(getClass());

    private static final List<Todo> Todos_List=List.of(new Todo("shikhar","Learn JAVA"),
        new Todo("shikhar","Learn DSA"));

    @GetMapping("/todos")
    public List<Todo> retrieveAllTodos(){
        return Todos_List;
    }

    @GetMapping("/users/{username}/todos")
    @PreAuthorize("hasRole('USER') and #username==authentication.name")
    @PostAuthorize("returnObject.username=='SS'")
    @RolesAllowed({"USER","ADMIN"})
    public Todo retrieveTodosForSpecificUser(@PathVariable("username") String username){
        return Todos_List.get(0);
    }

    @PostMapping("/users/{username}/todos")
    public void createTodosForSpecificUser(@PathVariable("username") String username, @RequestBody Todo todo){
        Todos_List.add(todo);
        logger.info("create {} for {}", todo, username);
    }
}

record Todo(String username, String description) {}
