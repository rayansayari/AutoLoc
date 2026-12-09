package tn.esprit.autoloc.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.util.logging.Level;
import java.util.logging.Logger;

@Aspect
@Component
public class ServiceTiming {

    private final Logger logger = Logger.getLogger(getClass().getName());

    @Around("execution(public * tn.esprit.autoloc.service.*.*(..))")
    public Object mesurerTemps(ProceedingJoinPoint joinPoint) throws Throwable {
        long debut = System.nanoTime();
        try {
            return joinPoint.proceed();
        } finally {
            long dureeMs = (System.nanoTime() - debut) / 1_000_000;
            if (logger.isLoggable(Level.INFO)) {
                logger.log(Level.INFO, "{0}.{1} exécuté en {2} ms", new Object[]{
                        joinPoint.getTarget().getClass().getSimpleName(),
                        joinPoint.getSignature().getName(),
                        String.valueOf(dureeMs)});
            }
        }
    }
}