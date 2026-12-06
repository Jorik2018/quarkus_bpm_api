/*     */ package WEB-INF.classes.gob.regionancash.infrastructure.ejb;
/*     */ 
/*     */ import gob.regionancash.infrastructure.ejb.InfrastructureFacadeLocal;
/*     */ import gob.regionancash.infrastructure.jpa.Infrastructure;
/*     */ import gob.regionancash.project.jpa.Project;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.concurrent.TimeUnit;
/*     */ import javax.annotation.PostConstruct;
/*     */ import javax.ejb.EJB;
/*     */ import javax.ejb.Stateless;
/*     */ import javax.persistence.EntityManager;
/*     */ import javax.persistence.Query;
/*     */ import org.isobit.app.X;
/*     */ import org.isobit.app.ejb.MenuFacadeLocal;
/*     */ import org.isobit.app.ejb.UserFacadeLocal;
/*     */ import org.isobit.util.AbstractFacade;
/*     */ import org.isobit.util.XDate;
/*     */ import org.isobit.util.XUtil;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Stateless
/*     */ public class InfrastructureFacade
/*     */   extends AbstractFacade<Infrastructure>
/*     */   implements InfrastructureFacadeLocal, MenuFacadeLocal.MenuModule
/*     */ {
/*     */   @EJB
/*     */   private UserFacadeLocal userFacade;
/*     */   
/*     */   public List<Infrastructure> load(int first, int pageSize, String sortField, Map<String, Object> filters) {
/*  38 */     System.out.println("filters=" + filters);
/*  39 */     Object<Integer> infrastructureType = (Object<Integer>)XUtil.isEmpty(filters.get("infrastructureType"), null);
/*  40 */     if (infrastructureType != null && infrastructureType.getClass().isArray()) {
/*  41 */       List<Integer> list = new ArrayList();
/*  42 */       for (Object o : (Object[])infrastructureType) {
/*  43 */         list.add(Integer.valueOf(XUtil.intValue(o)));
/*     */       }
/*  45 */       infrastructureType = (Object<Integer>)list;
/*     */     } 
/*  47 */     Object filter = XUtil.isEmpty(filters.get("filter"), null);
/*  48 */     Object name = XUtil.isEmpty(filters.get("infrastructure:name"), null);
/*  49 */     List<Query> ql = new ArrayList<>();
/*     */     
/*  51 */     EntityManager em = getEntityManager();
/*     */     String sql;
/*  53 */     ql.add(em.createQuery("SELECT o " + (
/*     */           
/*  55 */           sql = "FROM Infrastructure o WHERE 1=1 " + ((infrastructureType != null) ? " AND o.infrastructureType.id IN :infrastructureType" : "") + ((name != null) ? " AND UPPER(o.name) like :name" : "")) + "  ORDER BY 1 ASC"));
/*  56 */     if (pageSize > 0) {
/*  57 */       ((Query)ql.get(0)).setFirstResult(first).setMaxResults(pageSize);
/*  58 */       ql.add(em.createQuery("SELECT COUNT(o) " + sql));
/*     */     } 
/*  60 */     for (Query q : ql) {
/*  61 */       if (infrastructureType instanceof List) {
/*  62 */         q.setParameter("infrastructureType", infrastructureType);
/*     */       }
/*  64 */       if (name != null) {
/*  65 */         q.setParameter("name", "%" + name.toString().toUpperCase().replace(" ", "%") + "%");
/*     */       }
/*     */     } 
/*  68 */     if (pageSize > 0) {
/*  69 */       filters.put("size", ((Query)ql.get(1)).getSingleResult());
/*     */     }
/*  71 */     List<Infrastructure> l = ((Query)ql.get(0)).getResultList();
/*     */     
/*  73 */     List<String> ids = new ArrayList();
/*  74 */     for (Infrastructure c : l) {
/*  75 */       ids.add(c.getDistrictId());
/*     */     }
/*  77 */     if (!ids.isEmpty()) {
/*  78 */       Map<Object, Object> m = new HashMap<>();
/*  79 */       for (Object[] r : getEntityManager().createQuery("SELECT d.code,d.name,p.code,p.name FROM District d JOIN d.province p WHERE d.code IN (:ids)")
/*  80 */         .setParameter("ids", ids)
/*  81 */         .getResultList()) {
/*  82 */         m.put(r[0], r);
/*     */       }
/*  84 */       for (Infrastructure c : l) {
/*  85 */         c.setExt(m.get(c.getDistrictId()));
/*     */       }
/*     */     } 
/*  88 */     return l;
/*     */   }
/*     */ 
/*     */   
/*     */   public void edit(Infrastructure entity) {
/*  93 */     if (entity.getId() == null) {
/*  94 */       entity.setUserId(this.userFacade.getCurrentUser().getIdDir().intValue());
/*  95 */       entity.setFechaReg(X.getServerDate());
/*  96 */       create(entity);
/*     */     } else {
/*  98 */       super.edit(entity);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public Project getProjectDetail(Integer projectId) {
/* 104 */     EntityManager em = getEntityManager();
/* 105 */     Project project = (Project)em.find(Project.class, projectId);
/* 106 */     em.detach(project);
/* 107 */     Date hoy = InfrastructureFacadeLocal.toDate(X.getServerDate());
/* 108 */     HashMap<Object, Object> ext = new HashMap<>();
/* 109 */     project.setExt(ext);
/*     */     
/* 111 */     if (project.getEndDate() != null) {
/* 112 */       ext.put("endDate", XDate.toString(project.getEndDate()));
/*     */     }
/* 114 */     project.setEndDate(null);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 119 */     ext.put("STATUS", "B");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 128 */       Object[] r = (Object[])getEntityManager().createQuery("SELECT SUM(pd.budget),SUM(CASE WHEN pd.startDate<=now() THEN((1+function('TRUNCATE',DAYS_DIFF(pd.startDate,(CASE WHEN now()>pd.endDate THEN pd.endDate ELSE now() END)),0))*(pd.budget/(1+function('TRUNCATE',DAYS_DIFF(pd.startDate,pd.endDate),0))))ELSE 0 END),SUM(pd.executedBudget)FROM Project pr LEFT OUTER JOIN ProjectDetail pd ON pr.id=pd.projectId WHERE pr.id=:project").setParameter("project", project.getId()).getSingleResult();
/*     */       
/* 130 */       ext.put("expected", r[1]);
/* 131 */       if (r[0] != null) {
/* 132 */         ext.put("PROGRAMMED", r[0]);
/* 133 */         ext.put("PERCEXECUTED", Double.valueOf(Math.round(10000.0D * XUtil.doubleValue(r[2]) / XUtil.doubleValue(r[0])) / 100.0D));
/* 134 */         ext.put("PERCEXPECTED", Double.valueOf(Math.round(10000.0D * XUtil.doubleValue(r[1]) / XUtil.doubleValue(r[0])) / 100.0D));
/*     */       } 
/* 136 */       if (r[2] != null) {
/* 137 */         ext.put("EXECUTED", r[2]);
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 142 */       if (XUtil.doubleValue(r[0]) == 0.0D) {
/* 143 */         ext.put("STATUS", "B");
/* 144 */       } else if (XUtil.doubleValue(r[2]) >= XUtil.doubleValue(r[0])) {
/* 145 */         ext.put("STATUS", "C");
/* 146 */       } else if (XUtil.doubleValue(r[1]) == 0.0D) {
/* 147 */         ext.put("STATUS", "B");
/* 148 */       } else if (XUtil.doubleValue(r[2]) > XUtil.doubleValue(r[1])) {
/* 149 */         ext.put("STATUS", "G");
/*     */       } else {
/* 151 */         ext.put("STATUS", "R");
/*     */       } 
/* 153 */     } catch (Exception e) {
/* 154 */       e.printStackTrace();
/*     */     } 
/* 156 */     ext.put("infrastructureList", em.createQuery("SELECT p FROM ProjectInfrastructure p WHERE p.projectId=:project").setParameter("project", projectId).getResultList());
/* 157 */     return project;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addMenu(List<Object[]> menuList) {
/* 165 */     menuList.add(new Object[] { Boolean.valueOf(true), new MenuFacadeLocal.Tree("INFRAESTRUCTURA", "", "/admin/infrastructure", "/resources/images/procuraduria.png"), { { null, "Opciones", null, null, null, null, { { "/admin/infrastructure/infrastructure", "Infraestructuras", 
/*     */                   
/* 167 */                   Boolean.valueOf(true), null, null, null, null }, { "/admin/infrastructure/project", "Proyectos", 
/* 168 */                   Boolean.valueOf(true), null, null, null, null }, { "/admin/infrastructure/map", "Mapa", Perm.INFRASTRUCTURE_ACCESS, null, null, null, null } } } } });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @PostConstruct
/*     */   public void init() {
/* 176 */     add(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List getProjectList() {
/* 251 */     List<Object[]> l = getEntityManager().createQuery("SELECT pr.id,i.lat,i.lon,i.name,pr.status,i.infrastructureType.id,i.code,SUM(pd.budget),SUM(CASE WHEN pd.startDate<=now() THEN((1+function('TRUNCATE',DAYS_DIFF(pd.startDate,(CASE WHEN now()>pd.endDate THEN pd.endDate ELSE now() END)),0))*(pd.budget/(1+function('TRUNCATE',DAYS_DIFF(pd.startDate,pd.endDate),0))))ELSE 0 END),SUM(pd.executedBudget),pr.endDate FROM ProjectInfrastructure pi,Project pr LEFT OUTER JOIN ProjectDetail pd ON pr.id=pd.projectId,Infrastructure i WHERE pi.projectId=pr.id AND pi.infrastructureId=i.id GROUP BY pr.id,i.lat,i.lon,i.name,pr.status,i.infrastructureType.id,i.code,pr.endDate").getResultList();
/* 252 */     Date hoy = X.getServerDate();
/* 253 */     int li = 0;
/* 254 */     for (Object[] row : l) {
/* 255 */       li = row.length;
/* 256 */       row[li - 1] = (row[li - 1] != null) ? Long.valueOf(TimeUnit.DAYS.convert(((Date)row[li - 1]).getTime() - InfrastructureFacadeLocal.toDate(hoy).getTime(), TimeUnit.MILLISECONDS)) : null;
/*     */     } 
/*     */     
/* 259 */     return l;
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/project_web_admin.war!/WEB-INF/classes/gob/regionancash/infrastructure/ejb/InfrastructureFacade.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */