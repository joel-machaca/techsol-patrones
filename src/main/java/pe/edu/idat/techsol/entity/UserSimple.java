package pe.edu.idat.techsol.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserSimple {
    @Id
    @GeneratedValue
    private Long id;
    private String username;
    private String role; // "GERENTE","CONTADOR","COMPRAS","USER"
}

