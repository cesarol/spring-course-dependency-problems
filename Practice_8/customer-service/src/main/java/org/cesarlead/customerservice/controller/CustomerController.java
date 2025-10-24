package org.cesarlead.customerservice.controller;

import org.cesarlead.customerservice.model.Customer;
import org.cesarlead.customerservice.service.CustomerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/customers")
@Tag(name = "Gestión de Clientes", description = "Endpoints para CRUD de clientes")
public class CustomerController {

    private final CustomerService customerService;


    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Obtener cliente por ID",
            description = "Devuelve los detalles de un cliente específico."
    )
    @ApiResponses(value = {
        @ApiResponse(
                responseCode = "200",
                description = "Producto encontrado exitosamente",
                content = {@Content(
                        mediaType = "application/json",
                        schema = @Schema(implementation = Customer.class) //modificar a el dto que usaremos
                )}
        ),
        @ApiResponse(
                responseCode = "404",
                description = "Producto no encontrado",
                content = @Content // Respuesta 404 sin cuerpo
        ),
        @ApiResponse(
                responseCode = "500",
                description = "Error interno del servidor",
                content = @Content
        )
})
    public ResponseEntity<Customer> getCustomerById(
        @Parameter(description = "ID único del cliente", required = true, example = "123")
        @PathVariable Long id) {

        return customerService.findCustomerById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
