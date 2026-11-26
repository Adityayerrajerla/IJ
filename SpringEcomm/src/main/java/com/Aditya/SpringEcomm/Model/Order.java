package com.Aditya.SpringEcomm.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.engine.internal.Cascade;

import java.time.LocalDateTime;
import java.util.List;

@Entity(name = "Orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String Orderid;

    private String customerName;
    private String email;
    private String status;
    private LocalDateTime orderDate;
    @OneToMany(mappedBy = "order", cascade= CascadeType.ALL)
    private List<OrderItem> orderItems;
}
