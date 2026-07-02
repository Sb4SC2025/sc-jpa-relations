package com.semicore.jparel.entities;

import jakarta.persistence.*;
import lombok.*;


//@Setter
//@Getter
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
@ToString
@Entity
@Table(name = "price_info")
public class PriceInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "price_info_id")
    private Integer pricInfoId;

    @Column(name = "pruch_price")
    private Double pruchPrice;

    @Column(name = "discount")
    private Double discount;

    @Column(name = "sell_price")
    private Double sellPrice;
}

