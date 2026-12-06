/*    */ package WEB-INF.classes.gob.regionancash.project.rest;
/*    */ 
/*    */ import gob.regionancash.infrastructure.jpa.InfrastructureType;
/*    */ import java.util.List;
/*    */ import javax.ejb.Stateless;
/*    */ import javax.persistence.EntityManager;
/*    */ import javax.persistence.PersistenceContext;
/*    */ import javax.ws.rs.Consumes;
/*    */ import javax.ws.rs.DELETE;
/*    */ import javax.ws.rs.GET;
/*    */ import javax.ws.rs.POST;
/*    */ import javax.ws.rs.PUT;
/*    */ import javax.ws.rs.Path;
/*    */ import javax.ws.rs.PathParam;
/*    */ import javax.ws.rs.Produces;
/*    */ import org.isobit.app.ws.AbstractFacadeREST;
/*    */ 
/*    */ @Stateless
/*    */ @Path("infrastructuretype")
/*    */ public class InfrastructureTypeFacadeREST
/*    */   extends AbstractFacadeREST<InfrastructureType>
/*    */ {
/*    */   @PersistenceContext(unitName = "isobit")
/*    */   private EntityManager em;
/*    */   
/*    */   public InfrastructureTypeFacadeREST() {
/* 27 */     super(InfrastructureType.class);
/*    */   }
/*    */ 
/*    */   
/*    */   @POST
/*    */   @Consumes({"application/xml", "application/json"})
/*    */   public void create(InfrastructureType entity) {
/* 34 */     super.create(entity);
/*    */   }
/*    */   
/*    */   @PUT
/*    */   @Path("{id}")
/*    */   @Consumes({"application/xml", "application/json"})
/*    */   public void edit(@PathParam("id") Integer id, InfrastructureType entity) {
/* 41 */     edit(entity);
/*    */   }
/*    */   
/*    */   @DELETE
/*    */   @Path("{id}")
/*    */   public void remove(@PathParam("id") Integer id) {
/* 47 */     remove(find(id));
/*    */   }
/*    */   
/*    */   @GET
/*    */   @Path("{id}")
/*    */   @Produces({"application/xml", "application/json"})
/*    */   public InfrastructureType find(@PathParam("id") Integer id) {
/* 54 */     return (InfrastructureType)find(id);
/*    */   }
/*    */ 
/*    */   
/*    */   @GET
/*    */   @Produces({"application/xml", "application/json"})
/*    */   public List<InfrastructureType> findAll() {
/* 61 */     return super.findAll();
/*    */   }
/*    */   
/*    */   @GET
/*    */   @Path("{from}/{to}")
/*    */   @Produces({"application/xml", "application/json"})
/*    */   public List<InfrastructureType> findRange(@PathParam("from") Integer from, @PathParam("to") Integer to) {
/* 68 */     return findRange(new int[] { from.intValue(), to.intValue() });
/*    */   }
/*    */   
/*    */   @GET
/*    */   @Path("count")
/*    */   @Produces({"text/plain"})
/*    */   public String countREST() {
/* 75 */     return String.valueOf(count());
/*    */   }
/*    */ }


/* Location:              /Users/ealarcop/Downloads/project_web_admin.war!/WEB-INF/classes/gob/regionancash/project/rest/InfrastructureTypeFacadeREST.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */