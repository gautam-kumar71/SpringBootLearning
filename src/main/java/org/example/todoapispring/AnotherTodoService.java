package org.example.todoapispring;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service("AnotherTodoService")//name of the class
//@Primary  //it will execute now
public class AnotherTodoService implements TodoService{
    @Override
    public String messageService() {
        return "Todo:From another todo service";
    }
}
