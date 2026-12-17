package com.truper.orden.compra.config;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Aspect
@Component
@Slf4j
public class LogAspect {

    @Around("execution(* com.truper.orden.compra.controller..*(..))")
    public Object medirTiempo(ProceedingJoinPoint joinPoint) throws Throwable {
        long inicio = System.currentTimeMillis();
        Object resultado = joinPoint.proceed();
        long duracion = System.currentTimeMillis() - inicio;
        
        log.info("Metodo [{}] ejecutado en {} ms", joinPoint.getSignature().toShortString(), duracion);
        return resultado;
    }

}
