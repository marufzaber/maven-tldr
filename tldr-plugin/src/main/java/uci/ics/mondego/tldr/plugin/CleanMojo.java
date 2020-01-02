/*
 * Copyright (c) 2015 - Present. The STARTS Team. All Rights Reserved.
 */

package uci.ics.mondego.tldr.plugin;

import java.io.File;

import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugins.annotations.Mojo;

/**
 * Removes STARTS plugin artifacts.
 */
@Mojo(name = "clean", requiresDirectInvocation = true)
public class CleanMojo extends BaseMojo {
    public void execute() throws MojoExecutionException {
        
    }
}
