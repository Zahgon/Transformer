package com.robot.transform.demo.service;

import com.robot.transform.demo.bean.Student;
import com.robot.transform.demo.enums.Sex;
import org.apache.commons.lang3.RandomUtils;
import org.springframework.stereotype.Service;

/**
 * 学生服务（示例）
 *
 * @author R
 * @since 2022-08
 */
@Service
public class StudentService {

    /**
     * 根据id查询学生信息
     *
     * @param id 学生id
     */
    public Student getById(Long id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
