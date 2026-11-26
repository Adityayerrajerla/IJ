package com.Aditya.SpringEcomm.Service;

import com.Aditya.SpringEcomm.Model.DTO.OrderItemRequest;
import com.Aditya.SpringEcomm.Model.DTO.OrderRequest;
import com.Aditya.SpringEcomm.Model.DTO.OrderResponse;
import com.Aditya.SpringEcomm.Model.Order;
import com.Aditya.SpringEcomm.Model.OrderItem;
import com.Aditya.SpringEcomm.Repository.OrderRepo;
import com.Aditya.SpringEcomm.Repository.ProductRepo;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class OrderService {

    private ProductRepo productRepo;
    private OrderRepo orderRepo;

    public ResponseEntity<OrderResponse> placeOrder(OrderRequest orderRequest){


        Order order = new Order();


        String orderID = UUID.randomUUID().toString().substring(0,8).toUpperCase();
        order.setOrderid(orderID);
        order.setCustomerName(orderRequest.customerName());
        order.setEmail(orderRequest.email());
        order.setStatus("PLACED");
        order.setOrderDate(LocalDateTime.now());

        List<OrderItem> orderitems = new ArrayList<>();
        for(OrderItemRequest itemReq:  orderRequest.orderItemRequests()){
            productRepo.getProduct.get

        }


    }

    public ResponseEntity<List<OrderResponse>> getAllOrders() {
        List<OrderResponse> responses = null;
        return new  ResponseEntity<>(responses, HttpStatus.OK);
    }
}
