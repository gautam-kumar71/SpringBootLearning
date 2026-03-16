package org.example.todoapispring;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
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

    /**
     * field injection is not recommend
     */

//   here, field injection getting done by the autowired annotation
//    @Autowired
//    @Qualifier("AnotherTodoService")
//    private TodoService todoService; //dependency inversion principle
//
//    public TodoController() {
//        todoList = new ArrayList<>();
//        todoList.add(new Todo(1, true, "football", 120));
//        todoList.add(new Todo(2, false, "bathing", 120));
//        todoList.add(new Todo(3, true, "studying", 120));
//    }


    /**
     * preferred way,constructor injection
     */

    //constructor injection
    private TodoService todoService; //dependency inversion principle
    private TodoService todoService2;

    public TodoController(@Qualifier("AnotherTodoService") TodoService todoService,@Qualifier("FakeTodoService") TodoService todoService2)
    {
        todoList = new ArrayList<>();
        todoList.add(new Todo(1, true, "football", 120));
        todoList.add(new Todo(2, false, "bathing", 120));
        todoList.add(new Todo(3, true, "studying", 120));
        this.todoService=todoService;
        this.todoService2=todoService2;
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
    public ResponseEntity<List<Todo>> getTodo(@RequestParam(required = false,defaultValue = "true") Boolean isCompleted) {
//        System.out.println("all todos returned successfully");
//        return ResponseEntity.ok(todoList);
//        return ResponseEntity.status(HttpStatus.OK).body(todoList);//another way


//        returning only the todos which are completed
         List<Todo>completedTodos=todoList.stream().filter(x->x.isCompleted()==isCompleted).toList();
//         System.out.println(todoService.messageService());
         System.out.println(todoService2.messageService());
         return ResponseEntity.status(HttpStatus.OK).body(completedTodos);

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


    /**
     * another way to do the above thing manually is by like this using ResponseEntity
     */
    @PostMapping("/")
    public ResponseEntity<Todo> postTodo(@RequestBody Todo newTodo) {
        todoList.add(newTodo);
        return ResponseEntity.status(HttpStatus.CREATED).body(newTodo);
    }


    /**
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

    @DeleteMapping("/{todoId}")
    public ResponseEntity<String> deleteTodo(@PathVariable Long todoId)
    {
//        Iterator iterator=todoList.iterator();
//        while(it.hasNext())
//        {
//            Todo tempTodo=it.next();
//            if(tempTodo.getId()==todoId)
//            {
//                it.remove();
//            }
//        }

        todoList.removeIf(tempTodo->tempTodo.getId()==todoId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(String.format("Todo: %s deleted successfully",todoId));
    }

    @PatchMapping("/{todoId}")
    public ResponseEntity<Todo> patchTodo(@PathVariable Long todoId,@RequestBody Map<String,Object> updates) {
        //finding the Todo by its id first
        Todo foundTodo = todoList.stream().filter(x -> x.getId() == todoId).findFirst().orElseThrow(()->new RuntimeException("Todo not found"));
        if (foundTodo!=null) {
            updates.forEach((key, value) ->
                    {
                        switch (key) {
                            case "id"->foundTodo.setId((Integer) value);
                            case "completed"->foundTodo.setCompleted((Boolean) value);
                            case "title"-> foundTodo.setTitle((String) value);
                            case "userId"-> foundTodo.setUserId((Integer) value);
                            default -> throw new IllegalArgumentException("Arguments provided for update isn't valid...");
                        }
                    }
            );
            return ResponseEntity.ok().body(foundTodo);
        }

        return ResponseEntity.notFound().build();
    }

}
