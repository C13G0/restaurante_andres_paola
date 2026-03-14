package com.example.restaurante.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "pedidos")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String descripcion;
    private Double total;

    @ManyToOne
    @JoinColumn(name = "mesa_id")
    private Mesa mesa;

   @OneToOne
    @JoinColumn(name = "mesero_id")
    private Mesero mesero;
}