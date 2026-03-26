package per.liuyu.reggie.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import per.liuyu.reggie.entity.Dish;

@Mapper
public interface DishMapper extends BaseMapper<Dish> {
}
