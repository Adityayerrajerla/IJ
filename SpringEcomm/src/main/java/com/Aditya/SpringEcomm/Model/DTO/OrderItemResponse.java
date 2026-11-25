package com.Aditya.SpringEcomm.Model.DTO;

import java.math.BigDecimal;

public record OrderItemResponse(
    String ProductName,
    int Quantity,
    BigDecimal Price
    ){}
