package com.semicore.jparel.services;

import com.semicore.jparel.entities.PurchaseOrder;

import java.util.List;

public interface PurchaseOrderService {

    List<PurchaseOrder> findAll();

    PurchaseOrder create(PurchaseOrder purchaseOrder);
}
