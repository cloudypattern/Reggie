package per.liuyu.reggie.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.*;
import per.liuyu.reggie.common.R;
import per.liuyu.reggie.entity.Employee;
import per.liuyu.reggie.service.EmployeeService;

import java.time.LocalDateTime;


@Slf4j
@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/login")
    public R<Employee> login(HttpServletRequest request, @RequestBody Employee employee){

        String password = employee.getPassword();
        password = DigestUtils.md5DigestAsHex(password.getBytes());

        LambdaQueryWrapper<Employee> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Employee::getUsername,employee.getUsername());
        Employee emp = employeeService.getOne(queryWrapper);

        if (emp == null){
            return R.error("Login fail");
        }

        if (!emp.getPassword().equals(password)){
            return R.error("Login fail");
        }

        if (emp.getStatus() == 0){
            return R.error("Account is baned.");
        }

        request.getSession().setAttribute("employee",emp.getId());

        return R.success(emp);
    }

    @PostMapping("/logout")
    public R<String> Logout(HttpServletRequest request){

        request.getSession().removeAttribute("employee");

        return R.success("Exit successful.");
    }

    @PostMapping
    public R<String> save(HttpServletRequest request, @RequestBody Employee employee){

        log.info("data:{}",employee.toString());

        employee.setPassword(DigestUtils.md5DigestAsHex("123456".getBytes()));





        employeeService.save(employee);

        return R.success("Created successful.");

    }

    @GetMapping("/page")
    public R<Page> page(int page, int pageSize, String name){

        log.info("page:{},pageSize:{},name:{}",page,pageSize,name);

        Page pageInfo = new Page(page, pageSize);

        LambdaQueryWrapper<Employee> queryWrapper = new LambdaQueryWrapper();

        queryWrapper.like(StringUtils.isNotEmpty(name), employee -> employee.getName(),name);

        queryWrapper.orderByDesc(Employee::getUpdateTime);

        employeeService.page(pageInfo,queryWrapper);

        return R.success(pageInfo);

    }

    @PutMapping
    public R<String> update(HttpServletRequest request ,@RequestBody Employee employee){

        log.info(employee.toString());

        Long empId = (Long) request.getSession().getAttribute("employee");
        employee.setUpdateUser(empId);
        employee.setUpdateTime(LocalDateTime.now());

        employeeService.updateById(employee);

        return R.success("The employee info alter successful.");
    }

    @GetMapping("/{id}")
    public R<Employee> getById(@PathVariable Long id){

        log.info("empInfo was search according to empId");

        Employee employee = employeeService.getById(id);

        return R.success(employee);

    }

}
