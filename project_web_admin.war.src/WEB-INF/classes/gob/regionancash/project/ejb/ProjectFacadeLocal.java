package WEB-INF.classes.gob.regionancash.project.ejb;

import gob.regionancash.project.jpa.Project;
import java.io.File;
import java.util.List;
import java.util.Map;
import javax.ejb.Local;
import org.isobit.util.AbstractFacadeLocal;

@Local
public interface ProjectFacadeLocal extends AbstractFacadeLocal {
  Project prepareCreate(Project paramProject);
  
  Object memberList(Integer paramInteger);
  
  Project load(Object paramObject);
  
  List<Project> load(int paramInt1, int paramInt2, String paramString, Map<String, Object> paramMap);
  
  void create(Project paramProject);
  
  void edit(Project paramProject);
  
  void remove(Project paramProject);
  
  Project find(Object paramObject);
  
  List<Project> findAll();
  
  List<Project> findRange(int[] paramArrayOfint);
  
  long count();
  
  void remove(List<Project> paramList);
  
  Object getContent(Map paramMap);
  
  Object importFile(File paramFile);
  
  boolean exists(String paramString);
  
  List getProjectInfrastructuraPositionList(String paramString1, String paramString2, String paramString3);
  
  void traeListaInversiones(Map paramMap);
  
  List getProjectSummaryList(Map paramMap);
  
  List random();
  
  Object getProvince(Integer paramInteger1, Integer paramInteger2);
  
  Object getSummary();
}


/* Location:              /Users/ealarcop/Downloads/project_web_admin.war!/WEB-INF/classes/gob/regionancash/project/ejb/ProjectFacadeLocal.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */