package per.liuyu.reggie.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.stereotype.Service;
import per.liuyu.reggie.dto.SetmealDto;
import per.liuyu.reggie.entity.Setmeal;
import per.liuyu.reggie.entity.SetmealDish;


public interface SetmealService extends IService<Setmeal> {

    public void saveWithDish(SetmealDto setmealDto);

    SetmealDto getByIdWithDish(Long id);

    void updateWithDish(SetmealDto setmealDto);

    void removeWithFlavor(String[] ids);
}
