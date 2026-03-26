package per.liuyu.reggie.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import per.liuyu.reggie.entity.ShoppingCart;
import per.liuyu.reggie.mapper.ShoppingCartMapper;
import per.liuyu.reggie.service.ShoppingCartService;


@Service
public class ShoppingCartServiceImpl extends ServiceImpl<ShoppingCartMapper, ShoppingCart> implements ShoppingCartService {

}
