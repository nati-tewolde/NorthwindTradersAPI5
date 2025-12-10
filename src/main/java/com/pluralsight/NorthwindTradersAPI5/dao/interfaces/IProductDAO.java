package com.pluralsight.NorthwindTradersAPI5.dao.interfaces;

import com.pluralsight.NorthwindTradersAPI5.models.Product;

import java.util.List;

public interface IProductDAO {
    List<Product> getAll();

    Product getById(int productId);

    Product insert(Product product);

    void update(int productId, Product product);
}