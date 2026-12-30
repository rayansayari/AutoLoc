package tn.esprit.autoloc.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.logging.Logger;

@Aspect
@Component
public class RepositoryLogging {

    private static final String METHODES_DEPOTS = "execution(public * tn.esprit.autoloc.repository.*.*(..))";

    private final Logger logger = Logger.getLogger(getClass().getName());

    @Before(METHODES_DEPOTS)
    public void logDebut(JoinPoint joinPoint) {
        logger.info(() -> "Début : " + nomComplet(joinPoint));
    }

    @After(METHODES_DEPOTS)
    public void logFin(JoinPoint joinPoint) {
        logger.info(() -> "Fin : " + nomComplet(joinPoint));
    }

    private String nomComplet(JoinPoint joinPoint) {
        return joinPoint.getSignature().getDeclaringType().getSimpleName()
                + "." + joinPoint.getSignature().getName();
    }
}