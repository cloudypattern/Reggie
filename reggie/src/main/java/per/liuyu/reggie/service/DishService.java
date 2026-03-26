package per.liuyu.reggie.service;

import com.baomidou.mybatisplus.extension.service.IService;
import per.liuyu.reggie.dto.DishDto;
import per.liuyu.reggie.entity.Dish;

public interface DishService extends IService<Dish> {

    void saveWithFlavor(DishDto dishDto);

    DishDto getByIdWithFlavor(Long id);

    void updateWithFlavor(DishDto dishDto);

    void removeWithFlavor(String[] ids);
}
