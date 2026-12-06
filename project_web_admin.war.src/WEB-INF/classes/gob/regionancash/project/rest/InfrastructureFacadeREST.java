/*     */ package WEB-INF.classes.gob.regionancash.project.rest;
/*     */ 
/*     */ import gob.regionancash.infrastructure.ejb.InfrastructureFacadeLocal;
/*     */ import gob.regionancash.infrastructure.jpa.Infrastructure;
/*     */ import gob.regionancash.project.jpa.Project;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import javax.ejb.EJB;
/*     */ import javax.ejb.Stateless;
/*     */ import javax.ws.rs.Consumes;
/*     */ import javax.ws.rs.DELETE;
/*     */ import javax.ws.rs.GET;
/*     */ import javax.ws.rs.POST;
/*     */ import javax.ws.rs.PUT;
/*     */ import javax.ws.rs.Path;
/*     */ import javax.ws.rs.PathParam;
/*     */ import javax.ws.rs.Produces;
/*     */ import javax.ws.rs.QueryParam;
/*     */ import org.isobit.app.ws.AbstractFacadeREST;
/*     */ 
/*     */ 
/*     */ @Stateless
/*     */ @Path("infrastructure")
/*     */ public class InfrastructureFacadeREST
/*     */   extends AbstractFacadeREST<Infrastructure>
/*     */ {
/*     */   @EJB
/*     */   private InfrastructureFacadeLocal infrastructureFacade;
/*     */   
/*     */   @GET
/*     */   @Path("project")
/*     */   @Consumes({"application/json;charset=UTF-8"})
/*     */   @Produces({"application/json;charset=UTF-8"})
/*     */   public List getProjectList() {
/*  36 */     return this.infrastructureFacade.getProjectList();
/*     */   }
/*     */   
/*     */   @GET
/*     */   @Path("project/{project}")
/*     */   @Consumes({"application/json;charset=UTF-8"})
/*     */   @Produces({"application/json;charset=UTF-8"})
/*     */   public Project getProjectDetail(@PathParam("project") Integer project) {
/*  44 */     return this.infrastructureFacade.getProjectDetail(project);
/*     */   }
/*     */ 
/*     */   
/*     */   @POST
/*     */   @Consumes({"application/xml", "application/json;charset=UTF-8"})
/*     */   public void create(Infrastructure entity) {
/*  51 */     this.infrastructureFacade.create(entity);
/*     */   }
/*     */   
/*     */   @PUT
/*     */   @Path("{id}")
/*     */   @Consumes({"application/xml", "application/json;charset=UTF-8"})
/*     */   public void edit(@PathParam("id") Integer id, Infrastructure entity) {
/*  58 */     this.infrastructureFacade.edit(entity);
/*     */   }
/*     */   
/*     */   @DELETE
/*     */   @Path("{id}")
/*     */   public void remove(@PathParam("id") Integer id) {
/*  64 */     this.infrastructureFacade.remove((Infrastructure)find(id));
/*     */   }
/*     */   
/*     */   @GET
/*     */   @Path("{id}")
/*     */   @Produces({"application/xml", "application/json"})
/*     */   public Infrastructure find(@PathParam("id") Integer id) {
/*  71 */     return this.infrastructureFacade.find(id);
/*     */   }
/*     */ 
/*     */   
/*     */   @GET
/*     */   @Produces({"application/json"})
/*     */   public List<Infrastructure> findAll() {
/*  78 */     return this.infrastructureFacade.findAll();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @GET
/*     */   @Path("{from}/{to}")
/*     */   @Produces({"application/json;charset=UTF-8"})
/*     */   public Object findRange(@PathParam("from") Integer from, @PathParam("to") Integer to, @QueryParam("name") String name, @QueryParam("type") String type, @QueryParam("ubigeo") String ubigeo) {
/*  90 */     Map<Object, Object> m = new HashMap<>();
/*  91 */     m.put("infrastructure:name", name);
/*  92 */     m.put("ubigeo", ubigeo);
/*  93 */     List ll = this.infrastructureFacade.load(from.intValue(), to.intValue(), null, m);
/*  94 */     m.put("data", ll);
/*     */ 
/*     */     
/*  97 */     return m;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @GET
/*     */   @Path("count")
/*     */   @Produces({"text/plain"})
/*     */   public String countREST() {
/* 107 */     return String.valueOf(this.infrastructureFacade.count());
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/project_web_admin.war!/WEB-INF/classes/gob/regionancash/project/rest/InfrastructureFacadeREST.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */