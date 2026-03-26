package per.liuyu.reggie.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import per.liuyu.reggie.common.BaseContext;
import per.liuyu.reggie.common.R;
import per.liuyu.reggie.entity.ShoppingCart;
import per.liuyu.reggie.service.ShoppingCartService;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/shoppingCart")
public class ShoppingCartController {

    @Autowired private ShoppingCartService shoppingCartService;

    @PostMapping("/add")
   public R<ShoppingCart> add(@RequestBody ShoppingCart shoppingCart){
//        log.info("购物车数据:{}",shoppingCart);

        Long currentId = BaseContext.getCurrentId();
        shoppingCart.setUserId(currentId);

        LambdaQueryWrapper<ShoppingCart> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ShoppingCart::getUserId,currentId);

        Long dishId = shoppingCart.getDishId();
        if (dishId != null){

            queryWrapper.eq(ShoppingCart::getDishId,dishId);

        }else {

            queryWrapper.eq(ShoppingCart::getSetmealId,shoppingCart.getSetmealId());

        }

        ShoppingCart cartServiceOne = shoppingCartService.getOne(queryWrapper);

        if (cartServiceOne != null){
            Integer number = cartServiceOne.getNumber();
            cartServiceOne.setNumber(number + 1);
            shoppingCartService.updateById(cartServiceOne);
        }else {
            shoppingCart.setNumber(1);
            shoppingCartService.save(shoppingCart);
            cartServiceOne = shoppingCart;
        }

        return R.success(cartServiceOne);
   }

   @GetMapping("/list")
    public R<List<ShoppingCart>> list(){
        Long currentId = BaseContext.getCurrentId();
        LambdaQueryWrapper<ShoppingCart> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ShoppingCart::getUserId,currentId);
        queryWrapper.orderByAsc(ShoppingCart::getCreateTime);
        List<ShoppingCart> list = shoppingCartService.list(queryWrapper);
        return R.success(list);
   }

   @PostMapping("/sub")
    public R<ShoppingCart> sub(@RequestBody ShoppingCart shoppingCart){
       Long currentId = BaseContext.getCurrentId();
       shoppingCart.setUserId(currentId);

       LambdaQueryWrapper<ShoppingCart> queryWrapper = new LambdaQueryWrapper<>();
       queryWrapper.eq(ShoppingCart::getUserId,currentId);
       Long dishId = shoppingCart.getDishId();
       if (dishId != null){

           queryWrapper.eq(ShoppingCart::getDishId,dishId);

       }else {

           queryWrapper.eq(ShoppingCart::getSetmealId,shoppingCart.getSetmealId());

       }

       ShoppingCart cartServiceOne = shoppingCartService.getOne(queryWrapper);

       if (cartServiceOne != null){

           Integer number = cartServiceOne.getNumber();

           if (number == 1){
               shoppingCartService.removeById(cartServiceOne);
           }else {
               cartServiceOne.setNumber(number - 1);
               shoppingCartService.updateById(cartServiceOne);
           }

       }

       return R.success(cartServiceOne);

   }

   @DeleteMapping("/clean")
    public R<String> clean(){
       Long currentId = BaseContext.getCurrentId();
       LambdaQueryWrapper<ShoppingCart> queryWrapper = new LambdaQueryWrapper<>();
       queryWrapper.eq(ShoppingCart::getUserId,currentId);
       shoppingCartService.remove(queryWrapper);
       return R.success("清空购物车成功");
   }

}
