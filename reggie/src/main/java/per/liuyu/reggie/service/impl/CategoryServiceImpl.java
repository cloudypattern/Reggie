package per.liuyu.reggie.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import per.liuyu.reggie.common.CustomException;
import per.liuyu.reggie.common.R;
import per.liuyu.reggie.entity.Category;
import per.liuyu.reggie.entity.Dish;
import per.liuyu.reggie.entity.Setmeal;
import per.liuyu.reggie.mapper.CategoryMapper;
import per.liuyu.reggie.service.CategoryService;
import per.liuyu.reggie.service.DishService;
import per.liuyu.reggie.service.SetmealService;

@Service
public class CategoryServiceImpl extends ServiceImpl<CategoryMapper, Category> implements CategoryService {

    @Autowired
    private DishService dishService;

    @Autowired
    private SetmealService setmealService;

    @Override
    public void remove(Long id) {

        LambdaQueryWrapper<Dish> dishLambdaQueryWrapper = new LambdaQueryWrapper<>();
        dishLambdaQueryWrapper.eq(Dish::getCategoryId,id);
        int count = (int) dishService.count(dishLambdaQueryWrapper);

        if (count>0){

            throw new CustomException("Can't remove,because link to dish.");

        }

        LambdaQueryWrapper<Setmeal> setmealLambdaQueryWrapper = new LambdaQueryWrapper<>();
        setmealLambdaQueryWrapper.eq(Setmeal::getCategoryId,id);
        int count2 = (int) setmealService.count(setmealLambdaQueryWrapper);

        if (count2>0){

            throw new CustomException("Can't remove,because link to setmeal.");

        }

        super.removeById(id);

    }



}
