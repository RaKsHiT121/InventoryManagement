package com.assignment.InventoryManagement.Exception;

import com.assignment.InventoryManagement.Entity.Product;

public class ProductNotFound extends  RuntimeException{
    public ProductNotFound(String message){
        super(message);
    }
}
