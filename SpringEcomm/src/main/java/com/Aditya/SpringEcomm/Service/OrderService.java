package com.Aditya.SpringEcomm.Service;

import com.Aditya.SpringEcomm.Model.DTO.OrderRequest;
import com.Aditya.SpringEcomm.Model.DTO.OrderResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    public ResponseEntity<OrderResponse> placeOrder(OrderRequest orderRequest){
        OrderResponse orderResponse = null;
        return new ResponseEntity<>(orderResponse, HttpStatus.OK);
    }

    public ResponseEntity<List<OrderResponse>> getAllOrders() {
        List<OrderResponse> responses = null;
        return new  ResponseEntity<>(responses, HttpStatus.OK);
    }
}
