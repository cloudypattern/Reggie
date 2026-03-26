package per.liuyu.reggie.dto;


import lombok.Data;
import lombok.EqualsAndHashCode;
import per.liuyu.reggie.entity.Dish;
import per.liuyu.reggie.entity.DishFlavor;


import java.util.ArrayList;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = false)
public class DishDto extends Dish {

    private List<DishFlavor> flavors = new ArrayList<>();

    private String categoryName;

    private Integer copies;
}
