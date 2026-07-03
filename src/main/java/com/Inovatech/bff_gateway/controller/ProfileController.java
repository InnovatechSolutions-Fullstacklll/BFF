package com.Inovatech.bff_gateway.controller;

import com.Inovatech.bff_gateway.dto.response.ProfileResponse;
import com.Inovatech.bff_gateway.service.ProfileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profile")
@RequiredArgsConstructor
@Tag(
        name = "Perfil",
        description = "Información detallada del usuario."
)
public class ProfileController {

    private final ProfileService profileService;

    @Operation(
            summary = "Obtiene el perfil de un usuario",
            description = "Busca un usuario por correo y devuelve sus datos junto con los proyectos en los que participa."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Perfil encontrado"),
            @ApiResponse(responseCode = "404", description = "Usuario no encontrado")
    })

    @GetMapping("/{email}")
    public ProfileResponse getProfile(

            @PathVariable String email){

        return profileService.getProfile(email);

    }

}