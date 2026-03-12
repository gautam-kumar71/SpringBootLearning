package org.example.todoapispring;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/api/v1/todos")
public class TodoController {

    private static List<Todo> todoList;

    public TodoController() {
        todoList = new ArrayList<>();
        todoList.add(new Todo(1, true, "football", 120));
        todoList.add(new Todo(2, false, "bathing", 120));
        todoList.add(new Todo(3, true, "studying", 120));
    }

    /*
          Get all Todos
     */

//    @GetMapping("/")
//    public List<Todo> getTodo()
//    {
//        System.out.println("todos returned successfully");
//        return todoList;
//
//    }

    //same thing as above but using response entity
    @GetMapping("/")
    public ResponseEntity<List<Todo>> getTodo() {
        System.out.println("todos returned successfully");
//      return ResponseEntity.ok(todoList);
        return ResponseEntity.status(HttpStatus.OK).body(todoList);

    }


    /*
          Post all Todos
     */

//    @PostMapping("/")
//    @ResponseStatus(HttpStatus.CREATED)
//    public Todo postTodo(@RequestBody Todo newTodo)
//    {
//        todoList.add(newTodo);
//        return newTodo;
//    }


    //another way to do the above thing manually is by like this using ResponseEntity
    @PostMapping("/")
    public ResponseEntity<Todo> postTodo(@RequestBody Todo newTodo) {
        todoList.add(newTodo);
        return ResponseEntity.status(HttpStatus.CREATED).body(newTodo);
    }


    /*
          Get Todo By id
     */

    @GetMapping("/{todoId}")
    public ResponseEntity<?> getTodoById(@PathVariable Long todoId) {//here unknown wildcard is used because it can return either Map<String,String> or Todo obj
        Todo getTodo = todoList.stream()
                .filter(x -> x.getId() == todoId)
                .findFirst()
                .orElse(null);
        System.out.println("done successfully");
        if (getTodo != null)
            return ResponseEntity.status(HttpStatus.OK).body(getTodo);
//        return ResponseEntity.notFound().build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message",String.format("Todo with id : %s not found",todoId)));
    }

}
