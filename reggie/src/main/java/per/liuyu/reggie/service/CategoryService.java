package per.liuyu.reggie.service;


import com.baomidou.mybatisplus.extension.service.IService;
import per.liuyu.reggie.entity.Category;



public interface CategoryService extends IService<Category> {


    void remove (Long id);




}
