package per.liuyu.reggie.dto;


import lombok.Data;
import lombok.EqualsAndHashCode;
import per.liuyu.reggie.entity.Setmeal;
import per.liuyu.reggie.entity.SetmealDish;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = false)
public class SetmealDto extends Setmeal {

    private List<SetmealDish> setmealDishes;

    private String categoryName;
}
