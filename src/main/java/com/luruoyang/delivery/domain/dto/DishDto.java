package com.luruoyang.delivery.domain.dto;

import com.luruoyang.delivery.domain.entity.Dish;
import com.luruoyang.delivery.domain.entity.DishFlavor;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class DishDto extends Dish {
    private List<DishFlavor> flavors = new ArrayList<>();
    private String categoryName;
    private Integer copies;
}
