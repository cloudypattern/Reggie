package per.liuyu.reggie.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import per.liuyu.reggie.entity.Orders;

@Mapper
public interface OrderMapper extends BaseMapper<Orders> {
}
