package zzzzzzz.mapper;

import org.apache.ibatis.annotations.*;
import zzzzzzz.entity.User;

import java.util.List;

/**
 * @author zZZ.... <br/>
 * @description <br/>
 * @date 2026/1/4$  <br/>
 */
@Mapper
public interface UserMapper {
    @Select("SELECT * FROM msc_sys.users WHERE id = #{id}")
    User findById(Long id);

    @Select("SELECT * FROM msc_sys.users")
    List<User> findAll();

    @Insert("INSERT INTO msc_sys.users(name, email) VALUES(#{name}, #{email})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(User user);

    @Update("UPDATE msc_sys.users SET name = #{name}, email = #{email} WHERE id = #{id}")
    int update(User user);

    @Delete("DELETE FROM msc_sys.users WHERE id = #{id}")
    int deleteById(Long id);
}
