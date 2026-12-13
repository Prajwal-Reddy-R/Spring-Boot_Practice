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
public class Consumer {

    @Id
    private Integer cid;

    private String cname;
    private Integer cphone;
    private String cmail;
}
