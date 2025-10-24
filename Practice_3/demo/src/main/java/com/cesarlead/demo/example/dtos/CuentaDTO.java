package com.cesarlead.demo.example.dtos;

import java.math.BigDecimal;

public record CuentaDTO(Integer id, String tipo, String moneda, BigDecimal saldo) {

}
