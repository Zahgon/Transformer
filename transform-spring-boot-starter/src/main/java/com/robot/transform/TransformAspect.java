package com.robot.transform;

import com.robot.transform.annotation.Transform;
import com.robot.transform.util.TransformUtil;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.convert.ConversionService;
import javax.annotation.Resource;

/**
 * 转换器AOP
 *
 * @author R
 * @since 2022-9-27
 */
@Aspect
@Slf4j
public class TransformAspect {

    @Resource
    private ConversionService mvcConversionService;

    @AfterReturning(pointcut = "@annotation(transformAnnotation)", returning = "returnValue")
    public void doAfter(Object returnValue, Transform transformAnnotation) throws IllegalAccessException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
