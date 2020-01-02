package uci.ics.mondego.tldr.maven;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;

import uci.ics.mondego.tldr.tool.Constants;

public final class SurefireMojoInterceptor extends AbstractMojoInterceptor {
    static final String UNSUPPORTED_SUREFIRE_VERSION_EXCEPTION = "Unsupported surefire version. ";

    public static void execute(Object mojo) throws Exception {
        if (!isSurefirePlugin(mojo)) {
            return;
        }
        if (isAlreadyInvoked(mojo)) {
            return;
        }
        checkSurefireVersion(mojo);
        try {
            updateExcludes(mojo);
        } catch (Exception ex) {
            throwMojoExecutionException(mojo, UNSUPPORTED_SUREFIRE_VERSION_EXCEPTION, ex);
        }
    }

    private static boolean isSurefirePlugin(Object mojo) throws Exception {
        return mojo.getClass().getName().equals(Constants.SUREFIRE_PLUGIN_BIN);
    }

    private static boolean isAlreadyInvoked(Object mojo) throws Exception {
        String key = Constants.STARTS_NAME + System.identityHashCode(mojo);
        String value = System.getProperty(key);
        System.setProperty(key, "STARTS-invoked");
        return value != null;
    }

    private static void checkSurefireVersion(Object mojo) throws Exception {
        try {
            getField(Constants.ARGLINE_FIELD, mojo);
            getField(Constants.EXCLUDES_FIELD, mojo);
        } catch (NoSuchMethodException ex) {
            throwMojoExecutionException(mojo, UNSUPPORTED_SUREFIRE_VERSION_EXCEPTION
                     + "Try setting excludesFile in the surefire configuration.", ex);
        }
    }
    
    private static void updateTests(Object mojo) throws Exception {
    	LOGGER.log(Level.FINE, "updating Excludes");
        List<String> currentExcludes = getListField(Constants.EXCLUDES_FIELD, mojo);
        List<String> newExcludes = new ArrayList<>(Arrays.asList(System.getProperty(Constants.STARTS_EXCLUDE_PROPERTY)
                .replace("[", Constants.EMPTY).replace("]", Constants.EMPTY).split(Constants.COMMA)));
        
        
        setField(Constants.TESTS, mojo, newExcludes);
    } 
    
    private static void updateExcludes(Object mojo) throws Exception {
        LOGGER.log(Level.FINE, "updating Excludes");
        List<String> currentExcludes = getListField(Constants.EXCLUDES_FIELD, mojo);
        List<String> newExcludes = new ArrayList<>(Arrays.asList(System.getProperty(Constants.STARTS_EXCLUDE_PROPERTY)
                .replace("[", Constants.EMPTY).replace("]", Constants.EMPTY).split(Constants.COMMA)));
        
        if (currentExcludes != null) {
            newExcludes.addAll(currentExcludes);
        } else {
            newExcludes.add("**/*$*");
        }
        setField(Constants.EXCLUDES_FIELD, mojo, newExcludes);
    }
}
