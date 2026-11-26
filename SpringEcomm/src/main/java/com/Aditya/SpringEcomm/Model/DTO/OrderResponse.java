package com.Aditya.SpringEcomm.Model.DTO;

import java.time.LocalDate;
import java.util.List;

public record OrderResponse(
        String OrderId,
        String CustomerName,
        String email,
        String status,
        LocalDate date,
        List<OrderItemResponse> items
) {}
