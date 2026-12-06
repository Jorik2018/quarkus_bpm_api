/*    */ package WEB-INF.classes.gob.regionancash.infrastructure.ejb;
/*    */ 
/*    */ import gob.regionancash.infrastructure.ejb.InfrastructureTypeFacadeLocal;
/*    */ import gob.regionancash.infrastructure.jpa.InfrastructureType;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import javax.ejb.Stateless;
/*    */ import javax.persistence.EntityManager;
/*    */ import javax.persistence.Query;
/*    */ import org.isobit.util.AbstractFacade;
/*    */ import org.isobit.util.XUtil;
/*    */ 
/*    */ @Stateless
/*    */ public class InfrastructureTypeFacade
/*    */   extends AbstractFacade<InfrastructureType> implements InfrastructureTypeFacadeLocal {
/*    */   public List<InfrastructureType> load(int first, int pageSize, String sortField, Map<String, Object> filters) {
/* 18 */     Object filter = XUtil.isEmpty(filters.get("filter"), null);
/* 19 */     List<Query> ql = new ArrayList<>();
/*    */     
/* 21 */     EntityManager em = getEntityManager(); String sql;
/* 22 */     ql.add(em.createQuery("SELECT o " + (sql = "FROM InfrastructureType o WHERE 1=1 ") + "  ORDER BY o.name ASC"));
/*    */ 
/*    */     
/* 25 */     if (pageSize > 0) {
/* 26 */       ((Query)ql.get(0)).setFirstResult(first).setMaxResults(pageSize);
/* 27 */       ql.add(em.createQuery("SELECT COUNT(o) " + sql));
/*    */     } 
/* 29 */     for (Query q : ql) {
/* 30 */       if (filter != null) {
/* 31 */         q.setParameter("filter", "%" + filter.toString().toUpperCase().replace(" ", "%") + "%");
/*    */       }
/*    */     } 
/* 34 */     if (pageSize > 0) {
/* 35 */       filters.put("size", ((Query)ql.get(1)).getSingleResult());
/*    */     }
/* 37 */     return ((Query)ql.get(0)).getResultList();
/*    */   }
/*    */ 
/*    */   
/*    */   public void edit(InfrastructureType entity) {
/* 42 */     if (entity.getId() == null) {
/* 43 */       create(entity);
/*    */     } else {
/* 45 */       super.edit(entity);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              /Users/ealarcop/Downloads/project_web_admin.war!/WEB-INF/classes/gob/regionancash/infrastructure/ejb/InfrastructureTypeFacade.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */