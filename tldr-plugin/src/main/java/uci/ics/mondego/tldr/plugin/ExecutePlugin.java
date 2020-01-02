package uci.ics.mondego.tldr.plugin;

import java.io.File;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugin.MojoFailureException;
import org.apache.maven.plugin.surefire.SurefirePlugin;
import org.apache.maven.plugins.annotations.Mojo;
import org.apache.maven.plugins.annotations.Parameter;
import org.apache.maven.plugins.annotations.ResolutionScope;

import uci.ics.mondego.tldr.TLDR;

@Mojo( name = "ole", requiresDirectInvocation = true, requiresDependencyResolution = ResolutionScope.TEST)
public class ExecutePlugin extends SurefirePlugin{
	
	
    
    
   
	public void execute()
    {		
         /*try {
        	 
        	 System.out.println("PROJECT BUILD DIRECTORY : "+projectBuildDir);
        	 
        	 TLDR app = new TLDR();
        	 TLDR.selectTests(projectBuildDir);
        	 
        	 if(app.completeTestCaseSet.size() == 0){
        		 System.out.println("NO TEST WAS EXECUTED");
        		 return;
        	 }
        	 
        	 String filter = getTestFilterForMaven(app.completeTestCaseSet);
        	 
        	 if(filter.charAt(filter.length() - 1) == ',')
        		 filter = filter.substring(0, filter.lastIndexOf(','));
        	 
        	 super.setTest(filter);        	 
    		 super.execute();		 
			 
		} catch (MojoFailureException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			
		} catch (MojoExecutionException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}   */
    }
	
	
	private String getTestFilterForMaven(Map<String, Integer> completeTestCaseSet){
		   /*StringBuilder sb = new StringBuilder();
	       Set<Map.Entry<String, Integer>> all = completeTestCaseSet.entrySet();
	       int i=0;
	       for(Entry<String, Integer> es: all){
	    	   if(es.getKey().contains("<init>") || es.getKey().contains("clinit"))
	    		   continue;
	    	   String pkg = es.getKey().substring(0, es.getKey().lastIndexOf('('));
	    	   sb.append(pkg.substring(0,pkg.lastIndexOf('.')));
	    	   String func = pkg.substring(pkg.lastIndexOf('.')+1);
	    	   sb.append("#");
	    	   sb.append(func);
	    	   i++;	    	  
	    	   sb.append(",");
	       }
	       return sb.toString();*/
		return null;
	    }
}
