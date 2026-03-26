package per.liuyu.reggie.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import per.liuyu.reggie.entity.User;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}
