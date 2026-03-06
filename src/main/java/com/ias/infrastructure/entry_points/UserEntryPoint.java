package com.ias.infrastructure.entry_points;

import com.ias.domain.model.User;
import com.ias.domain.usecase.UserUseCase;
import com.ias.infrastructure.entry_points.DTO.Response;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/airline/users")
public class UserEntryPoint {
    private final UserUseCase userUseCase;

    public UserEntryPoint(UserUseCase userUseCase) {
        this.userUseCase = userUseCase;
    }

    @GetMapping("/{id}")
    public Response findById(@PathVariable Integer id){
        User user = userUseCase.findById(id);
        return new Response(user, 200, "SUCCESS");
    }
}
