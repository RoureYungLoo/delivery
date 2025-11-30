package com.luruoyang.delivery.domain.dto;

import com.luruoyang.delivery.domain.entity.Setmeal;
import com.luruoyang.delivery.domain.entity.SetmealDish;
import lombok.Data;

import java.util.List;

@Data
public class SetmealDto extends Setmeal {
    private List<SetmealDish> setmealDishList;
    private String categoryName;

}
