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
import org.apache.maven.plugins.annotations.Execute;
import org.apache.maven.plugins.annotations.LifecyclePhase;
import org.apache.maven.plugins.annotations.Mojo;
import org.apache.maven.plugins.annotations.Parameter;
import org.apache.maven.plugins.annotations.ResolutionScope;
import org.apache.maven.project.MavenProject;
import org.apache.maven.surefire.booter.Classpath;
import org.apache.maven.surefire.booter.SurefireExecutionException;
import org.apache.maven.surefire.testset.TestListResolver;
import org.apache.maven.surefire.util.DefaultScanResult;

abstract class BaseMojo extends SurefirePlugin {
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
    protected String commit_hash;
    
    /**
     * Serial number of a sampled commit. This is needed to generate
     * report for each sample commit iteratively in an experiment.
     */
    @Parameter(property = "commit.serial", required = false, defaultValue = "-1")
    protected String commit_serial;
   
    /**
     * Build directory of the project upon which the plugin is invoked
     */
    @Parameter(defaultValue = "${project.build.directory}")
    protected String projectBuildDir;

    @Parameter(defaultValue = "${basedir}")
    protected File basedir;
    
    protected Classpath sureFireClassPath;

   
    public List getTestClasses() {
        long start = System.currentTimeMillis();
        DefaultScanResult defaultScanResult = null;
        try {
            Method scanMethod = AbstractSurefireMojo.class.getDeclaredMethod("scanForTestClasses", null);
            scanMethod.setAccessible(true);
            defaultScanResult = (DefaultScanResult) scanMethod.invoke(this, null);
        } catch (NoSuchMethodException nsme) {
            nsme.printStackTrace();
        } catch (InvocationTargetException ite) {
            ite.printStackTrace();
        } catch (IllegalAccessException iae) {
            iae.printStackTrace();
        }
        long end = System.currentTimeMillis();
        return (List<String>) defaultScanResult.getFiles();
    }
    
    public Classpath getSureFireClassPath() throws MojoExecutionException {
        if (sureFireClassPath == null) {
            try {
                sureFireClassPath = new Classpath(getProject().getTestClasspathElements());
            } catch (DependencyResolutionRequiredException drre) {
                drre.printStackTrace();
            }
        }
        return sureFireClassPath;
    }


}
