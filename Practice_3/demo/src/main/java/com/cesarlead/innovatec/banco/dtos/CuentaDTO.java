package com.cesarlead.innovatec.banco.dtos;

import java.math.BigDecimal;

public record CuentaDTO(Integer id, String tipo, String moneda, BigDecimal saldo) {

}
