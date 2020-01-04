package uci.ics.mondego.tldr.plugin;

import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugin.MojoFailureException;
import org.apache.maven.plugins.annotations.Execute;
import org.apache.maven.plugins.annotations.LifecyclePhase;
import org.apache.maven.plugins.annotations.Mojo;
import org.apache.maven.plugins.annotations.ResolutionScope;

import uci.ics.mondego.tldr.TLDR;
import uci.ics.mondego.tldr.tool.TLDRRunProperty;

@Mojo(name = "run", requiresDirectInvocation = true)
public class RunMojo extends DiffMojo {

	 public void execute() throws MojoExecutionException, MojoFailureException {
	    	TLDR tldr = new TLDR();
	    	TLDRRunProperty tldrRunProperty = 
	    			new TLDRRunProperty(projectBuildDir, "math", commit_hash, commit_serial, "maven");
	    	
	    	System.out.println("***********************************************");
	    	System.out.println(" run ");
	    	System.out.println("***********************************************");
	    	super.execute();
	    }
	    
}
