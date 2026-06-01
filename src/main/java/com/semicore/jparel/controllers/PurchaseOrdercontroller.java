package com.semicore.jparel.controllers;

import com.semicore.jparel.entities.PurchaseOrder;
import com.semicore.jparel.services.PurchaseOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/purchaseorders")
public class PurchaseOrdercontroller {

    @Autowired
    private PurchaseOrderService purchaseOrderService;

    @GetMapping
    public List<PurchaseOrder> findAll() {
       return purchaseOrderService.findAll();
    }

    @PostMapping
    public PurchaseOrder create(@RequestBody PurchaseOrder purchaseOrder) {
        return purchaseOrderService.create(purchaseOrder);
    }
}
