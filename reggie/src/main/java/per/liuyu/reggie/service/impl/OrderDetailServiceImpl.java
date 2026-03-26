package per.liuyu.reggie.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import per.liuyu.reggie.entity.OrderDetail;
import per.liuyu.reggie.mapper.OrderDetailMapper;
import per.liuyu.reggie.service.OrderDetailService;

@Service
public class OrderDetailServiceImpl extends ServiceImpl<OrderDetailMapper, OrderDetail> implements OrderDetailService {
}
