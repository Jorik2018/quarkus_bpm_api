/*     */ package WEB-INF.classes.gob.regionancash.infrastructure.ejb;
/*     */ 
/*     */ import gob.regionancash.project.jpa.Project;
/*     */ import gob.regionancash.project.jpa.ProjectCategory;
/*     */ import gob.regionancash.project.jpa.ProjectDetail;
/*     */ import gob.regionancash.project.jpa.ProjectExecuted;
/*     */ import java.math.BigDecimal;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.concurrent.TimeUnit;
/*     */ import javax.ejb.EJB;
/*     */ import javax.ejb.Stateless;
/*     */ import javax.persistence.EntityManager;
/*     */ import org.isobit.app.X;
/*     */ import org.isobit.app.ejb.UserFacadeLocal;
/*     */ import org.isobit.app.jpa.User;
/*     */ import org.isobit.util.AbstractFacade;
/*     */ import org.isobit.util.XDate;
/*     */ import org.isobit.util.XUtil;
/*     */ 
/*     */ @Stateless
/*     */ public class ProjectDetailFacade
/*     */   extends AbstractFacade<ProjectDetail>
/*     */ {
/*     */   public List<ProjectDetail> load(int first, int pageSize, String sortField, Map<String, Object> filters) {
/*  29 */     Object project = filters.get("project");
/*  30 */     System.out.println("filters=" + filters);
/*     */     
/*  32 */     List<ProjectDetail> l = getEntityManager().createQuery("SELECT d FROM ProjectDetail d WHERE d.projectId=:project ORDER BY d.parentId").setParameter("project", (project instanceof Project) ? ((Project)project).getId() : project).getResultList();
/*  33 */     Date hoy = X.getServerDate();
/*  34 */     for (ProjectDetail pd : l) {
/*  35 */       int diff = XDate.getDaysDiff(pd.getStartDate().getTime(), pd.getEndDate().getTime()) + 1;
/*  36 */       int diff2 = XDate.getDaysDiff(
/*  37 */           (pd.getExecutedStartDate() != null) ? pd.getExecutedStartDate().getTime() : (
/*  38 */           (pd.getExecutedEndDate() != null && pd.getExecutedEndDate().before(pd.getStartDate())) ? pd.getExecutedEndDate().getTime() : pd.getStartDate().getTime()), 
/*  39 */           (pd.getExecutedEndDate() != null) ? pd.getExecutedEndDate().getTime() : hoy.getTime()) + 1;
/*     */ 
/*     */       
/*  42 */       pd.setExt(new Object[] {
/*  43 */             Integer.valueOf(diff), 
/*  44 */             (pd.getBudget() != null) ? Double.valueOf(pd.getBudget().doubleValue() / diff) : null, 
/*  45 */             Integer.valueOf(diff2), 
/*  46 */             (pd.getExecutedBudget() != null) ? Double.valueOf(pd.getExecutedBudget().doubleValue() / diff2) : null
/*     */           });
/*     */     } 
/*     */     
/*  50 */     return l;
/*     */   }
/*     */   @EJB
/*     */   private UserFacadeLocal userFacade;
/*     */   public void edit(ProjectDetail entity) {
/*  55 */     Map m = (Map)entity.getExt();
/*  56 */     Object category = m.get("category");
/*  57 */     if (!XUtil.isEmpty(category)) {
/*  58 */       ProjectCategory pc = new ProjectCategory();
/*  59 */       pc.setProjectId(Integer.valueOf(entity.getProjectId()));
/*  60 */       pc.setDescription(category.toString().toUpperCase());
/*  61 */       getEntityManager().persist(pc);
/*  62 */       entity.setParentId(pc.getId());
/*     */     } 
/*     */     
/*  65 */     if (entity.getId() == null) {
/*  66 */       create(entity);
/*     */     } else {
/*  68 */       super.edit(entity);
/*     */     } 
/*  70 */     getEntityManager().createQuery("UPDATE Project p SET p.endDate=(SELECT MAX(d.endDate) FROM ProjectDetail d WHERE d.projectId=:project) WHERE p.id=:project")
/*  71 */       .setParameter("project", Integer.valueOf(entity.getProjectId())).executeUpdate();
/*     */   }
/*     */   
/*     */   public void save(List<ProjectDetail> l) {
/*  75 */     for (ProjectDetail programado : l) {
/*  76 */       ProjectDetail ejecutado = (ProjectDetail)programado.getExt();
/*  77 */       if (ejecutado.getId() == null && 
/*  78 */         XUtil.isEmpty(ejecutado.getStartDate()) && 
/*  79 */         XUtil.isEmpty(ejecutado.getEndDate()) && 
/*  80 */         XUtil.isEmpty(ejecutado.getBudget())) {
/*     */         continue;
/*     */       }
/*  83 */       ejecutado.setParentId(Integer.valueOf(programado.getProjectId()));
/*  84 */       ejecutado.setParentId(programado.getId());
/*  85 */       ejecutado.setExecuted(Boolean.TRUE);
/*  86 */       edit(ejecutado);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ProjectDetail load(Object d) {
/*  94 */     ProjectDetail programmed = (ProjectDetail)find(((ProjectDetail)d).getId());
/*     */ 
/*     */ 
/*     */     
/*  98 */     List<ProjectExecuted> l = getEntityManager().createQuery("SELECT pe FROM ProjectExecuted pe WHERE pe.detailId=:detail AND pe.projectId=:project ORDER BY pe.endDate ASC").setParameter("project", Integer.valueOf(programmed.getProjectId())).setParameter("detail", programmed.getId()).getResultList();
/*     */     
/* 100 */     SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
/* 101 */     Date hoy = null;
/*     */     try {
/* 103 */       hoy = formatter.parse(formatter.format(X.getServerDate()));
/* 104 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 112 */     Date executedStartDate = programmed.getExecutedStartDate();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 119 */     if (executedStartDate == null) {
/* 120 */       executedStartDate = programmed.getStartDate();
/*     */     }
/*     */     
/* 123 */     Map<Object, Object> ext = new HashMap<>();
/* 124 */     ext.put("today", hoy);
/* 125 */     ext.put("startExecution", executedStartDate);
/*     */     
/* 127 */     int days = XDate.getDaysDiff(programmed.getStartDate().getTime(), programmed.getEndDate().getTime()) + 1;
/* 128 */     ext.put("days", Integer.valueOf(days));
/* 129 */     double valorDiario = programmed.getBudget().doubleValue() / days;
/* 130 */     ext.put("vd", Double.valueOf(valorDiario));
/* 131 */     if (programmed.getQuantity() != null) {
/* 132 */       ext.put("vu", Double.valueOf(programmed.getBudget().doubleValue() / programmed.getQuantity().doubleValue()));
/*     */     }
/*     */     
/* 135 */     Date executedEndDate = programmed.getExecutedEndDate();
/*     */ 
/*     */     
/* 138 */     boolean siCurrent = false;
/* 139 */     double currentQuantity = 0.0D;
/* 140 */     for (ProjectExecuted pe : l) {
/* 141 */       if (XDate.compareDate(pe.getEndDate(), hoy) == 0) {
/* 142 */         siCurrent = true;
/* 143 */         currentQuantity = pe.getQuantity().doubleValue();
/*     */       } 
/*     */     } 
/* 146 */     double meAcumulado = 0.0D;
/* 147 */     for (ProjectExecuted pe : l) {
/* 148 */       Double progress = pe.getProgress();
/* 149 */       if (progress != null) {
/* 150 */         meAcumulado += progress.doubleValue();
/*     */       }
/*     */     } 
/*     */     
/* 154 */     if (meAcumulado < 1.0D && !siCurrent) {
/* 155 */       ProjectExecuted pe = new ProjectExecuted();
/* 156 */       pe.setEndDate(hoy);
/* 157 */       pe.setBudget(Double.valueOf(0.0D));
/* 158 */       pe.setQuantity(Double.valueOf(0.0D));
/* 159 */       if (l.isEmpty()) {
/*     */         
/* 161 */         pe.setDays(Integer.valueOf(XDate.getDaysDiff(executedStartDate.getTime(), pe.getEndDate().getTime()) + 1));
/*     */       }
/*     */       else {
/*     */         
/* 165 */         pe.setDays(Integer.valueOf(XDate.getDaysDiff(((ProjectExecuted)l.get(l.size() - 1)).getEndDate().getTime(), pe.getEndDate().getTime())));
/*     */       } 
/* 167 */       l.add(pe);
/*     */     } 
/* 169 */     meAcumulado = 0.0D;
/* 170 */     double mpAcumulado = 0.0D;
/* 171 */     double cpAcumulado = 0.0D;
/* 172 */     double ceAcumulado = 0.0D;
/* 173 */     Date startDate = programmed.getStartDate();
/* 174 */     for (ProjectExecuted executed : l) {
/*     */       
/* 176 */       Double double_ = programmed.getQuantity();
/* 177 */       if (double_ == null) {
/* 178 */         double_ = Double.valueOf(1.0D);
/*     */       }
/*     */       
/* 181 */       int availableDays = XDate.getDaysDiff(startDate.getTime(), 
/* 182 */           executed.getEndDate().before(programmed.getEndDate()) ? 
/* 183 */           executed.getEndDate().getTime() : 
/* 184 */           programmed.getEndDate().getTime()) + 1;
/*     */       
/* 186 */       ceAcumulado += executed.getBudget().doubleValue();
/* 187 */       meAcumulado += executed.getQuantity().doubleValue();
/* 188 */       mpAcumulado += availableDays * double_.doubleValue() / days;
/* 189 */       cpAcumulado += availableDays * valorDiario;
/*     */       
/* 191 */       executed.setExt(new Object[] {
/* 192 */             Double.valueOf(availableDays * valorDiario), 
/* 193 */             Double.valueOf(availableDays * double_.doubleValue() / days), 
/*     */             
/* 195 */             Double.valueOf(Math.round(ceAcumulado * 100.0D) / 100.0D), 
/* 196 */             Double.valueOf(meAcumulado), 
/* 197 */             Double.valueOf(mpAcumulado), 
/* 198 */             Double.valueOf(cpAcumulado), 
/* 199 */             Double.valueOf(100.0D * cpAcumulado / programmed.getBudget().doubleValue()), 
/* 200 */             Double.valueOf(100.0D * ceAcumulado / programmed.getBudget().doubleValue()), 
/*     */             
/* 202 */             Long.valueOf(TimeUnit.DAYS.convert(executed.getEndDate().getTime() - programmed.getEndDate().getTime(), TimeUnit.MILLISECONDS))
/*     */           });
/* 204 */       System.out.println("XDate.getDaysDiff(programmed.getEndDate().getTime(),executed.getEndDate().getTime())=" + TimeUnit.DAYS
/* 205 */           .convert(executed.getEndDate().getTime() - programmed.getEndDate().getTime(), TimeUnit.MILLISECONDS));
/* 206 */       System.out.println("programmed.getEndDate()=" + programmed.getEndDate());
/* 207 */       System.out.println("executed.getEndDate()=" + executed.getEndDate());
/* 208 */       if (XDate.compareDate(executed.getEndDate(), hoy) == 0) {
/* 209 */         siCurrent = true;
/*     */       }
/*     */ 
/*     */       
/* 213 */       startDate = new Date(XDate.addDays(executed.getEndDate().getTime(), 1));
/*     */     } 
/* 215 */     ext.put("executedList", l);
/* 216 */     Double quantity = programmed.getQuantity();
/* 217 */     if (quantity == null) {
/* 218 */       quantity = Double.valueOf(1.0D);
/*     */     }
/*     */     
/* 221 */     BigDecimal db = (new BigDecimal("" + quantity)).subtract(new BigDecimal("" + meAcumulado)).add(new BigDecimal("" + currentQuantity));
/*     */ 
/*     */ 
/*     */     
/* 225 */     ext.put("remaining", db);
/* 226 */     programmed.setExt(ext);
/* 227 */     return programmed;
/*     */   }
/*     */   
/*     */   public void save2(ProjectDetail programmed) {
/* 231 */     Map m = (Map)programmed.getExt();
/* 232 */     List<ProjectExecuted> l = (List<ProjectExecuted>)m.get("executedList");
/*     */ 
/*     */     
/* 235 */     double meAcumulado = 0.0D;
/* 236 */     double mpAcumulado = 0.0D;
/* 237 */     double cpAcumulado = 0.0D;
/* 238 */     double ceAcumulado = 0.0D;
/* 239 */     double peAcumulado = 0.0D;
/* 240 */     int days = XDate.getDaysDiff(programmed.getStartDate().getTime(), programmed.getEndDate().getTime()) + 1;
/* 241 */     double valorDiario = programmed.getBudget().doubleValue() / days;
/* 242 */     Date startDate = programmed.getStartDate();
/* 243 */     EntityManager em = getEntityManager();
/* 244 */     for (ProjectExecuted executed : l) {
/*     */       
/* 246 */       Double quantity = programmed.getQuantity();
/* 247 */       if (quantity == null) {
/* 248 */         quantity = Double.valueOf(1.0D);
/*     */       }
/*     */       
/* 251 */       executed.setProgress(Double.valueOf(executed.getQuantity().doubleValue() / quantity.doubleValue()));
/* 252 */       executed.setBudget(Double.valueOf(executed.getProgress().doubleValue() * programmed.getBudget().doubleValue()));
/* 253 */       executed.setProjectId(programmed.getProjectId());
/* 254 */       executed.setDetailId(programmed.getId().intValue());
/* 255 */       User user = this.userFacade.getCurrentUser();
/*     */       
/* 257 */       executed.setPeopleId(user.getIdDir());
/* 258 */       executed.setRegistered(X.getServerDate());
/* 259 */       if (executed.getId() == null) {
/* 260 */         em.persist(executed);
/*     */       } else {
/* 262 */         em.merge(executed);
/*     */       } 
/* 264 */       int availableDays = XDate.getDaysDiff(startDate.getTime(), 
/* 265 */           executed.getEndDate().before(programmed.getEndDate()) ? 
/* 266 */           executed.getEndDate().getTime() : 
/* 267 */           programmed.getEndDate().getTime()) + 1;
/*     */       
/* 269 */       ceAcumulado += executed.getBudget().doubleValue();
/* 270 */       meAcumulado += executed.getQuantity().doubleValue();
/* 271 */       mpAcumulado += availableDays * quantity.doubleValue() / days;
/* 272 */       cpAcumulado += availableDays * valorDiario;
/* 273 */       executed.setExt(new Object[] {
/* 274 */             Double.valueOf(availableDays * valorDiario), 
/* 275 */             Double.valueOf(availableDays * quantity.doubleValue() / days), 
/* 276 */             Double.valueOf(Math.round(ceAcumulado * 100.0D) / 100.0D), 
/* 277 */             Double.valueOf(meAcumulado), 
/* 278 */             Double.valueOf(mpAcumulado), 
/* 279 */             Double.valueOf(cpAcumulado), 
/* 280 */             Double.valueOf(100.0D * cpAcumulado / programmed.getBudget().doubleValue()), 
/* 281 */             Double.valueOf(peAcumulado = 100.0D * ceAcumulado / programmed.getBudget().doubleValue()), 
/*     */             
/* 283 */             Long.valueOf(TimeUnit.DAYS.convert(executed
/* 284 */                 .getEndDate().getTime() - programmed.getEndDate().getTime(), TimeUnit.MILLISECONDS))
/*     */           });
/*     */       
/* 287 */       startDate = new Date(XDate.addDays(executed.getEndDate().getTime(), 1));
/*     */     } 
/* 289 */     peAcumulado = Math.round(peAcumulado * 100.0D) / 100.0D;
/* 290 */     programmed.setExecutedBudget(Double.valueOf(ceAcumulado));
/* 291 */     programmed.setExecutedEndDate((peAcumulado >= 100.0D) ? ((ProjectExecuted)l.get(l.size() - 1)).getEndDate() : null);
/*     */     
/* 293 */     em.merge(programmed);
/* 294 */     Object[] r = (Object[])em.createQuery("SELECT COUNT(pd.id),COUNT(pd.endDate),COUNT(pd.executedEndDate),MAX(pd.executedEndDate) FROM ProjectDetail pd WHERE pd.projectId=:project").setParameter("project", Integer.valueOf(programmed.getProjectId())).getSingleResult();
/*     */ 
/*     */ 
/*     */     
/* 298 */     em.createQuery("UPDATE Project pr SET pr.executedEndDate=:executedEndDate WHERE pr.id=:project")
/* 299 */       .setParameter("executedEndDate", (XUtil.intValue(r[2]) >= XUtil.intValue(r[2])) ? r[3] : null)
/* 300 */       .setParameter("project", Integer.valueOf(programmed.getProjectId())).executeUpdate();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List getCategoryList(Object o) {
/* 306 */     return getEntityManager().createQuery("SELECT pc FROM ProjectCategory pc ORDER BY pc.description").getResultList();
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/project_web_admin.war!/WEB-INF/classes/gob/regionancash/infrastructure/ejb/ProjectDetailFacade.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */