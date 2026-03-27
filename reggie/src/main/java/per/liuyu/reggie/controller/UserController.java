package per.liuyu.reggie.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.CacheManager;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import per.liuyu.reggie.common.R;
import per.liuyu.reggie.entity.User;
import per.liuyu.reggie.service.UserService;
import per.liuyu.reggie.util.ValidateCodeUtils;

import java.util.Map;
import java.util.concurrent.TimeUnit;

@Slf4j
@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private RedisTemplate redisTemplate;

    @Autowired
    private CacheManager cacheManager;

    @PostMapping("/sendMsg")
    public R<String> SendMsg(@RequestBody User user, HttpSession session){

        String phone = user.getPhone();

        String subject = "瑞吉外卖";

        if (StringUtils.isNotEmpty(phone)){
            String code = ValidateCodeUtils.generateValidateCode4String(4);
            String content = "【瑞吉外卖】验证码为：" + code + "，5分钟内有效。";
            log.info("验证码为：{}",code);
            // 发送邮件验证码
//            userService.sendMsg(phone,subject,content);

            // 保存验证码到Session
//            session.setAttribute(phone,code);

            // 缓存验证码到Redis
            redisTemplate.opsForValue().set(phone,code,5, TimeUnit.MINUTES);

            return R.success("Email verification code sent successfully.");
        }

        return R.error("Failed to send email verification code.");


    }

    @PostMapping("/login")
    public R<User> login(@RequestBody Map map, HttpSession session){

    log.info("data:{}",map.toString());

        String phone = map.get("phone").toString();

        String code = map.get("code").toString();

//        Object codeInSession = session.getAttribute(phone);

        // 从Redis中获取验证码
        Object codeInRedis = redisTemplate.opsForValue().get(phone);

        if (codeInRedis != null && codeInRedis.equals(code)){
            LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.eq(User::getPhone,phone);
            User user = userService.getOne(queryWrapper);
            if (user == null){

                user.setPhone(phone);
                user.setStatus(1);
                userService.save(user);

            }
            session.setAttribute("user",user.getId());

            // 删除Redis中的验证码
            redisTemplate.delete(phone);

            return R.success(user);
        }

        return R.error("Login fail");


    }

    @PostMapping("/loginout")
    public R<String> Logout(HttpServletRequest request){

        request.getSession().removeAttribute("user");

        return R.success("Exit successful.");
    }

}
