package per.liuyu.reggie.service;

import com.baomidou.mybatisplus.extension.service.IService;
import per.liuyu.reggie.entity.Orders;

public interface OrderService extends IService<Orders> {
    void submit(Orders orders);
}
