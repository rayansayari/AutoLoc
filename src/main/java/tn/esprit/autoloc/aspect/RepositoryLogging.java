package tn.esprit.autoloc.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import java.util.logging.Level;
import java.util.logging.Logger;

@Aspect
@Component
public class RepositoryLogging {

    private static final String PACKAGE_DEPOTS = "tn.esprit.autoloc.repository";

    private final Logger logger = Logger.getLogger(getClass().getName());

    // Toutes les méthodes publiques des dépôts Spring Data (méthodes déclarées et héritées : save, findAll...)
    @Pointcut("execution(public * org.springframework.data.repository.Repository+.*(..))")
    public void methodesDepots() {
        // Pointcut : ce corps reste volontairement vide
    }

    @Before("methodesDepots()")
    public void logDebut(JoinPoint joinPoint) {
        log("Début : {0}.{1}", joinPoint);
    }

    @After("methodesDepots()")
    public void logFin(JoinPoint joinPoint) {
        log("Fin   : {0}.{1}", joinPoint);
    }

    // Les arguments ne sont calculés que si le niveau INFO est actif
    private void log(String modele, JoinPoint joinPoint) {
        if (logger.isLoggable(Level.INFO)) {
            logger.log(Level.INFO, modele,
                    new Object[]{nomClasse(joinPoint), joinPoint.getSignature().getName()});
        }
    }

    // Retrouve l'interface du dépôt (ex. IAgenceRepository) même pour save() ou findAll()
    private String nomClasse(JoinPoint joinPoint) {
        Object proxy = joinPoint.getThis();
        if (proxy != null) {
            for (Class<?> interfaceDepot : proxy.getClass().getInterfaces()) {
                if (interfaceDepot.getPackageName().equals(PACKAGE_DEPOTS)) {
                    return interfaceDepot.getSimpleName();
                }
            }
        }
        return joinPoint.getSignature().getDeclaringType().getSimpleName();
    }
}