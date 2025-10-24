//package com.cesarlead.demo.example.controller;
package com.cesarlead.innovatec.banco.controller;


import java.math.BigDecimal;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cesarlead.innovatec.banco.dtos.CuentaDTO;
import com.cesarlead.innovatec.banco.model.Cuenta;
import com.cesarlead.innovatec.banco.service.PortfolioService;

@RestController
@RequestMapping("/api/v1/portafolios")
public class PortafolioController {

    private final PortfolioService portfolioService;

    public PortafolioController(PortfolioService portfolioService) {
        this.portfolioService = portfolioService;
    }
//todo transformar a stream 
      @GetMapping("/clientes/{clienteId}/cuentas")
    public ResponseEntity<List<Cuenta>> getCuentaByIdCliente(@PathVariable Integer clienteId, @RequestParam(required = false) String tipoCuenta, @RequestParam(required = false) BigDecimal saldoMinimo, @RequestParam(required = false) String moneda) {
      return portfolioService.getPortfolioFiltrado(clienteId, tipoCuenta, saldoMinimo)
                .map(cuenta -> 
                    new List<CuentaDTO>(cuenta.getId(), cuenta.getTipo(), cuenta.getSaldo()))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    } 
}
