package per.liuyu.reggie.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import per.liuyu.reggie.entity.DishFlavor;
import per.liuyu.reggie.mapper.DishFlavorMapper;
import per.liuyu.reggie.service.DishFlavorService;

@Service
public class DishFlavorServiceImpl extends ServiceImpl<DishFlavorMapper, DishFlavor> implements DishFlavorService {
}
