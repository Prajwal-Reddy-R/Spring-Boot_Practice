package com.example.Spring_Boot_Zepto.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Orders {
    @Id
    private Integer oid;
    private Integer cid;
    private Integer pid;
    private Integer quantity;
    private String orderstatus;

}
