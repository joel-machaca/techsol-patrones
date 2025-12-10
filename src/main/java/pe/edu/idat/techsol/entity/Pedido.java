package pe.edu.idat.techsol.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Pedido implements Serializable {
    @Id
    @GeneratedValue
    private Long id;
    private String cliente;
    private String estado; // e.g., CREADO, PROCESADO, CANCELADO
    private double total;
    @Lob
    private String snapshot; // text representation for memento
}
