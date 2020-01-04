package uci.ics.mondego.tldr.plugin;

import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugin.MojoFailureException;
import org.apache.maven.plugins.annotations.Execute;
import org.apache.maven.plugins.annotations.LifecyclePhase;
import org.apache.maven.plugins.annotations.Mojo;
import org.apache.maven.plugins.annotations.ResolutionScope;

@Mojo(name = "diff", requiresDirectInvocation = true, requiresDependencyResolution = ResolutionScope.TEST)
@Execute(phase = LifecyclePhase.TEST_COMPILE)
public class DiffMojo extends BaseMojo {
	
    public void execute() throws MojoExecutionException , MojoFailureException {
    	
    	System.out.println("***********************************************");
    	System.out.println(" diff ");
    	System.out.println("***********************************************");
    	//setTest("org.apache.commons.math4.fitting.PolynomialCurveFitterTest");

    }

}
