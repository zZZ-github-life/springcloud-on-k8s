package zzzzzzz.controller;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import zzzzzzz.entity.User;
import zzzzzzz.mapper.UserMapper;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

/**
 * @author zZZ.... <br/>
 * @description <br/>
 * @date 2026/1/4$  <br/>
 */
@RestController
public class TestController {
    @Resource
    RedisTemplate<String,Object> redisTemplate;

    @Resource
    UserMapper userMapper;
    @GetMapping("/")
    public String index() {
        User user = new User();
        user.setA(3);
        user.setAge("123");
        user.setName("npkokp");
        user.setDateTime(LocalDateTime.now());
        redisTemplate.opsForZSet().add("zkeyed",user,1);

        return "你好，当前时间: " + System.currentTimeMillis();
    }

    @GetMapping("/hello")
    public String hello(@RequestParam(value = "name", defaultValue = "World") String name) {
        return String.format("你好 %s! 现在正在运行在docker容器.", name);
    }
    @GetMapping("/oom")
    public String oom(int size) {
        byte[] bytes = new byte[1024*1024*size];
        System.out.println("字节大小："+bytes.length);
        return "通过";
    }
    @GetMapping("/health")
    public String health() {
        Set<Object> zkeyed = redisTemplate.opsForZSet().range("zkeyed", 0, 0);
        for (Object o : zkeyed) {
            User user1 =(User) o;
            System.out.println(user1);
        }
        return "OK";
    }
    @GetMapping("/postgresql")
    public String postgresql(int size) {
        List<User> all = userMapper.findAll();
        return all.toString();
    }
}
