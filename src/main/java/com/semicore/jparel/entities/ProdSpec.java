package com.semicore.jparel.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@NoArgsConstructor
//@Setter
//@Getter
@Entity
@Table(name = "prod_specs")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProdSpec {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "prod_spec_id")
        private Long id;

        @Column(name = "spec_name")
        private String specName;

        @Column(name = "spec_value")
        private String specValue;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "prod_id")
        @JsonIgnore
        private Product product;
/*
    public ProdSpec() {
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

        public ProdSpec(String specName, String specValue) {
            this.specName = specName;
            this.specValue = specValue;
        }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSpecName() {
            return specName;
        }

        public void setSpecName(String specName) {
            this.specName = specName;
        }

        public String getSpecValue() {
            return specValue;
        }

        public void setSpecValue(String specValue) {
            this.specValue = specValue;
        }

*/
}
