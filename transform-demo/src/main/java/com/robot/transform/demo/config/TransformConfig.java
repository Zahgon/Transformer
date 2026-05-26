package com.robot.transform.demo.config;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.robot.transform.component.UnWrapper;
import com.robot.transform.demo.bean.ResultWrapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 转换插件配置
 *
 * @author R
 */
@Configuration
public class TransformConfig {

    @Bean
    public ResultUnWrapper resultUnWrapper() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 注册ResultWrapper的解包器
     */
    public static class ResultUnWrapper implements UnWrapper<ResultWrapper<?>> {

        @Override
        public Object unWrap(ResultWrapper<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
