/*    */ package WEB-INF.classes.gob.regionancash.project.rest;
/*    */ import gob.regionancash.project.rest.InfrastructureFacadeREST;
/*    */ import gob.regionancash.project.rest.ProjectFacadeREST;
/*    */ import java.util.Set;
/*    */ import org.isobit.app.rest.CORSFilter;
/*    */ import org.isobit.process.rest.BpmRelationFacadeREST;
/*    */ 
/*    */ @ApplicationPath("api")
/*    */ public class ApplicationConfig extends Application {
/*    */   public Set<Class<?>> getClasses() {
/* 11 */     Set<Class<?>> resources = new HashSet<>();
/* 12 */     addRestResourceClasses(resources);
/* 13 */     return resources;
/*    */   }
/*    */   
/*    */   private void addRestResourceClasses(Set<Class<?>> resources) {
/* 17 */     resources.add(InfrastructureFacadeREST.class);
/* 18 */     resources.add(InfrastructureTypeFacadeREST.class);
/* 19 */     resources.add(ProjectFacadeREST.class);
/* 20 */     resources.add(CORSFilter.class);
/* 21 */     resources.add(ExceptionHandler.class);
/* 22 */     resources.add(InstallServlet.class);
/* 23 */     resources.add(BpmActivityFacadeREST.class);
/* 24 */     resources.add(BpmRelationFacadeREST.class);
/*    */   }
/*    */ }


/* Location:              /Users/ealarcop/Downloads/project_web_admin.war!/WEB-INF/classes/gob/regionancash/project/rest/ApplicationConfig.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */