package com.pluralsight.NorthwindTradersAPI5.dao.interfaces;

import com.pluralsight.NorthwindTradersAPI5.models.Category;

import java.util.List;

public interface ICategoryDAO {
    List<Category> getAll();

    Category getById(int categoryId);

    Category insert(Category category);

    void update(int categoryId, Category category);
}