package tn.esprit.autoloc.exception;

public class MultipleResourcesFoundException extends RuntimeException {
    public MultipleResourcesFoundException(String ressource, String attribut, Object valeur, int nombre) {
        super(nombre + " " + ressource + "(s) avec " + attribut + " = '" + valeur + "' : résultat non unique");
    }
}
