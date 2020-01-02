/*
 * Copyright (c) 2015 - Present. The STARTS Team. All Rights Reserved.
 */

package uci.ics.mondego.tldr.plugin;

import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;

import uci.ics.mondego.tldr.TLDR;
import uci.ics.mondego.tldr.tool.Constants;
import uci.ics.mondego.tldr.tool.PomUtil;
import uci.ics.mondego.tldr.tool.TLDRRunProperty;

import org.apache.maven.artifact.DependencyResolutionRequiredException;
import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugin.MojoFailureException;
import org.apache.maven.plugin.surefire.AbstractSurefireMojo;
import org.apache.maven.plugin.surefire.SurefirePlugin;
import org.apache.maven.plugin.surefire.util.DirectoryScanner;
import org.apache.maven.plugins.annotations.Mojo;
import org.apache.maven.plugins.annotations.Parameter;
import org.apache.maven.plugins.annotations.ResolutionScope;
import org.apache.maven.project.MavenProject;
import org.apache.maven.surefire.booter.Classpath;
import org.apache.maven.surefire.booter.SurefireExecutionException;
import org.apache.maven.surefire.testset.TestListResolver;
import org.apache.maven.surefire.util.DefaultScanResult;

/**
 * Base MOJO for the JDeps-Based STARTS.
 */
@Mojo(name = "run", requiresDependencyResolution = ResolutionScope.TEST)
public class BaseMojo extends SurefirePlugin {
    static final String STAR = "*";
   
    /**
     * Log levels as defined in java.util.logging.Level.
     */
    @Parameter(property = "TLDRLogging", defaultValue = "CONFIG")
    protected String loggingLevel;
    
    /**
     * Hash code of a commit. This is needed to generate report for each 
     * sample commit iteratively in an experiment.
     */
    @Parameter(property = "commit.hash", required = false, defaultValue = "0000F")
    private String commit_hash;
    
    /**
     * Serial number of a sampled commit. This is needed to generate
     * report for each sample commit iteratively in an experiment.
     */
    @Parameter(property = "commit.serial", required = false, defaultValue = "-1")
    private String commit_serial;
   
    /**
     * Build directory of the project upon which the plugin is invoked
     */
    @Parameter(defaultValue = "${project.build.directory}")
    protected String projectBuildDir;

    @Parameter(defaultValue = "${basedir}")
    protected File basedir;
    
    private Classpath sureFireClassPath;

    public void execute() throws MojoExecutionException, MojoFailureException {
    	TLDR tldr = new TLDR();
    	TLDRRunProperty tldrRunProperty = 
    			new TLDRRunProperty(projectBuildDir, "math", commit_hash, commit_serial, "maven");
    	System.out.println(tldr.getImpactedTest(tldrRunProperty));
    	super.execute();
    }


}
