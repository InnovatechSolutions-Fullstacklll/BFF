package com.Inovatech.bff_gateway.controller;

import com.Inovatech.bff_gateway.dto.response.ProfileResponse;
import com.Inovatech.bff_gateway.dto.response.UserDashboardResponse;
import com.Inovatech.bff_gateway.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor

@Tag(
        name = "Usuarios",
        description = "Operaciones relacionadas con los usuarios del sistema."
)
public class UserController {

    private final UserService service;

    @Operation(
            summary = "Obtiene todos los usuarios",
            description = "Devuelve la lista de usuarios junto con sus roles."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Usuarios obtenidos correctamente")
    })
    @GetMapping
    public List<UserDashboardResponse> getUsers(){

        return service.getUsers();

    }

    @Operation(
            summary = "Obtiene un usuario",
            description = "Busca un usuario mediante su correo electrónico."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Usuario encontrado"),
            @ApiResponse(responseCode = "404", description = "Usuario no encontrado")
    })
    @GetMapping("/{email}")
    public UserDashboardResponse getUser(
            @PathVariable String email){

        return service.getUser(email);

    }

    @Operation(
            summary = "Obtiene el perfil completo",
            description = "Devuelve la información del usuario junto con todos los proyectos donde participa."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Perfil obtenido correctamente")
    })
    @GetMapping("/{email}/profile")
    public ProfileResponse getProfile(
            @PathVariable String email){

        return service.getFullProfile(email);

    }

}