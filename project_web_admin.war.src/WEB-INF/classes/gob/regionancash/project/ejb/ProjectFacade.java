/*      */ package WEB-INF.classes.gob.regionancash.project.ejb;
/*      */ 
/*      */ import gob.regionancash.project.dto.ProjectMonth;
/*      */ import gob.regionancash.project.dto.ProjectYear;
/*      */ import gob.regionancash.project.ejb.ProjectFacadeLocal;
/*      */ import gob.regionancash.project.jpa.Position;
/*      */ import gob.regionancash.project.jpa.Project;
/*      */ import gob.regionancash.project.jpa.ProjectInfrastructure;
/*      */ import gob.regionancash.project.jpa.ProjectMember;
/*      */ import java.io.File;
/*      */ import java.io.IOException;
/*      */ import java.lang.reflect.Field;
/*      */ import java.lang.reflect.Method;
/*      */ import java.math.BigDecimal;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Calendar;
/*      */ import java.util.Date;
/*      */ import java.util.HashMap;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ import java.util.Objects;
/*      */ import javax.annotation.PostConstruct;
/*      */ import javax.ejb.EJB;
/*      */ import javax.ejb.Stateless;
/*      */ import javax.persistence.EntityManager;
/*      */ import javax.persistence.NoResultException;
/*      */ import javax.persistence.Query;
/*      */ import javax.persistence.TypedQuery;
/*      */ import javax.sql.DataSource;
/*      */ import javax.validation.constraints.Size;
/*      */ import org.isobit.app.X;
/*      */ import org.isobit.app.ejb.NodeFacadeLocal;
/*      */ import org.isobit.app.ejb.SessionFacadeLocal;
/*      */ import org.isobit.app.ejb.UserFacadeLocal;
/*      */ import org.isobit.app.jpa.Node;
/*      */ import org.isobit.app.jpa.NodeRevision;
/*      */ import org.isobit.app.jpa.UrlAlias;
/*      */ import org.isobit.app.jpa.User;
/*      */ import org.isobit.directory.jpa.Dependency;
/*      */ import org.isobit.directory.jpa.People;
/*      */ import org.isobit.directory.jpa.Province;
/*      */ import org.isobit.process.jpa.BpmActivity;
/*      */ import org.isobit.process.jpa.BpmDispatch;
/*      */ import org.isobit.process.jpa.BpmDispatchField;
/*      */ import org.isobit.process.jpa.BpmField;
/*      */ import org.isobit.process.jpa.BpmRelation;
/*      */ import org.isobit.util.AbstractFacade;
/*      */ import org.isobit.util.ColumnProperty;
/*      */ import org.isobit.util.RandomUtil;
/*      */ import org.isobit.util.XDate;
/*      */ import org.isobit.util.XFile;
/*      */ import org.isobit.util.XMap;
/*      */ import org.isobit.util.XUtil;
/*      */ 
/*      */ 
/*      */ @Stateless
/*      */ public class ProjectFacade
/*      */   extends AbstractFacade<Project>
/*      */   implements ProjectFacadeLocal
/*      */ {
/*      */   @EJB
/*      */   private UserFacadeLocal userFacade;
/*      */   @EJB
/*      */   private SessionFacadeLocal sessionFacade;
/*      */   @EJB
/*      */   private NodeFacadeLocal nodeFacade;
/*      */   
/*      */   public List<Project> load(int first, int pageSize, String sortField, Map<String, Object> filters) {
/*   69 */     Object pim = XUtil.isEmpty(filters.get("pim"), null);
/*   70 */     Object activity = XUtil.isEmpty(filters.get("activity"), null);
/*   71 */     Object description = XUtil.isEmpty(filters.get("description"), null);
/*   72 */     Object cui = XUtil.isEmpty(filters.get("cui"), null);
/*   73 */     Object snip = XUtil.isEmpty(filters.get("snip"), null);
/*   74 */     Object cadenaFuncional = XUtil.isEmpty(filters.get("cadenaFuncional"), null);
/*   75 */     Object dependency = XUtil.isEmpty(filters.get("dependency"), null);
/*   76 */     Object province = XUtil.isEmpty(filters.get("province"), null);
/*   77 */     Object unidadEjecutora = XUtil.isEmpty(filters.get("unidadEjecutora"), null);
/*   78 */     int diff = XUtil.intValue(filters.get("diff"));
/*   79 */     List<Query> ql = new ArrayList<>();
/*      */     
/*   81 */     EntityManager em = getEntityManager();
/*   82 */     User u = this.userFacade.getCurrentUser();
/*   83 */     People people = (People)this.sessionFacade.get("people");
/*   84 */     boolean admin = this.userFacade.access("PROJECT_INVERSION_ADMIN");
/*      */     
/*      */     String sql;
/*   87 */     ql.add(em.createQuery("SELECT o,0,a.description,TRIM(CONCAT(dt.name,' ',de.name)),d " + (
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  101 */           sql = "FROM Project o LEFT JOIN BpmActivity a ON a.id=o.activityId LEFT JOIN BpmDispatch d ON d.entityId=o.id AND d.attentionDate IS NULL LEFT JOIN Dependency de ON de.id=d.dependencyId LEFT JOIN de.type dt  WHERE o.canceled=0 " + ((admin || "%".equals(dependency) || people == null) ? "" : " AND d.attentionDate IS NULL AND (d.dependencyId IN (SELECT c.dependencyId FROM Contract c WHERE c.peopleId=:peopleId AND c.active=TRUE))") + ((description != null) ? " AND UPPER(o.description) like :description" : "") + ((activity != null) ? (activity.equals("-") ? " AND (TRIM(a.description)='' OR a.description IS NULL)" : " AND UPPER(a.description) like :activity") : "") + ((cui != null) ? " AND UPPER(concat(o.cui,'')) like :cui" : "") + ((pim != null) ? " AND o.pim>:pim" : "") + ((snip != null) ? ((XUtil.intValue(snip) == -1) ? " AND (o.snip is null OR trim(o.snip)='0' OR trim(o.snip)='')" : " AND UPPER(concat(o.snip,'')) like :snip") : "") + ((cadenaFuncional != null) ? (cadenaFuncional.equals("-") ? " AND TRIM(o.cadenaFuncional)='-'" : " AND UPPER(o.cadenaFuncional) like :cadenaFuncional") : "") + ((unidadEjecutora != null) ? (unidadEjecutora.equals("-") ? " AND TRIM(o.unidadEjecutora)='-'" : " AND UPPER(o.unidadEjecutora) like :unidadEjecutora") : "") + ((province != null) ? (province.equals("-") ? " AND (TRIM(o.province)='-' OR TRIM(o.province)='' OR o.province IS NULL)" : " AND UPPER(concat(o.province,'')) like :province") : "") + ((diff > 0) ? " AND o.physicalAdvance>=o.scheduledAdvance" : "") + ((diff < 0) ? " AND o.physicalAdvance<o.scheduledAdvance" : "")) + " ORDER BY o DESC"));
/*      */ 
/*      */     
/*  104 */     if (pageSize > 0) {
/*  105 */       ((Query)ql.get(0)).setFirstResult(first).setMaxResults(pageSize);
/*  106 */       ql.add(em.createQuery("SELECT COUNT(DISTINCT o.id) " + sql));
/*      */     } 
/*  108 */     for (Query q : ql) {
/*  109 */       if (!admin && !"%".equals(dependency) && people != null) {
/*  110 */         q.setParameter("peopleId", people.getId());
/*      */       }
/*  112 */       if (description != null) {
/*  113 */         q.setParameter("description", "%" + description.toString().toUpperCase().replace(" ", "%") + "%");
/*      */       }
/*  115 */       if (pim != null) {
/*  116 */         q.setParameter("pim", Integer.valueOf(XUtil.intValue(pim)));
/*      */       }
/*  118 */       if (cui != null) {
/*  119 */         q.setParameter("cui", "%" + cui.toString().toUpperCase().replace(" ", "%") + "%");
/*      */       }
/*  121 */       if (snip != null && 
/*  122 */         XUtil.intValue(snip) >= 0) {
/*  123 */         q.setParameter("snip", "%" + snip.toString().toUpperCase().replace(" ", "%") + "%");
/*      */       }
/*      */       
/*  126 */       if (province != null && 
/*  127 */         !province.equals("-")) {
/*  128 */         q.setParameter("province", "%" + province.toString().toUpperCase().replace(" ", "%") + "%");
/*      */       }
/*      */       
/*  131 */       if (activity != null && 
/*  132 */         !activity.equals("-")) {
/*  133 */         q.setParameter("activity", "%" + activity.toString().toUpperCase().replace(" ", "%") + "%");
/*      */       }
/*      */       
/*  136 */       if (cadenaFuncional != null && 
/*  137 */         !cadenaFuncional.equals("-")) {
/*  138 */         q.setParameter("cadenaFuncional", "%" + cadenaFuncional.toString().toUpperCase().replace(" ", "%") + "%");
/*      */       }
/*      */       
/*  141 */       if (unidadEjecutora != null && 
/*  142 */         !unidadEjecutora.equals("-")) {
/*  143 */         q.setParameter("unidadEjecutora", "%" + unidadEjecutora.toString().toUpperCase().replace(" ", "%") + "%");
/*      */       }
/*      */     } 
/*      */     
/*  147 */     if (pageSize > 0) {
/*  148 */       filters.put("size", ((Query)ql.get(1)).getSingleResult());
/*      */     }
/*  150 */     List l0 = ((Query)ql.get(0)).getResultList();
/*  151 */     List<Integer> ids = new ArrayList();
/*  152 */     for (Object[] row : l0) {
/*  153 */       Project p = (Project)row[0];
/*  154 */       ids.add(p.getId());
/*      */     } 
/*  156 */     Map<Object, Object> infrastructuresMap = new HashMap<>();
/*  157 */     if (!ids.isEmpty()) {
/*  158 */       for (Object[] row : em.createQuery("SELECT pi.projectId,count(pi.infrastructureId) from ProjectInfrastructure pi where pi.projectId IN :ids group by pi.projectId")
/*  159 */         .setParameter("ids", ids).getResultList()) {
/*  160 */         infrastructuresMap.put(row[0], row[1]);
/*      */       }
/*      */     }
/*  163 */     return AbstractFacade.getColumn(l0, (AbstractFacade.RowAdapter)new Object(this, infrastructuresMap));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void edit(Project entity) {
/*  181 */     EntityManager em = getEntityManager();
/*  182 */     HashMap ext = (HashMap)entity.getExt();
/*  183 */     BpmActivity activity = null;
/*  184 */     Map dispatchMap = null;
/*  185 */     if (entity.getId() != null && !em.contains(entity)) {
/*  186 */       Project project = (Project)find(entity.getId());
/*  187 */       project.setDescription(entity.getDescription());
/*  188 */       project.setSaldoValorizar(entity.getSaldoValorizar());
/*  189 */       project.setSisgedo(entity.getSisgedo());
/*  190 */       project.setSupervicion(entity.getSupervicion());
/*  191 */       project.setResidente(entity.getResidente());
/*  192 */       project.setCoordinadorObra(entity.getCoordinadorObra());
/*  193 */       project.setMontoValorizado(entity.getMontoValorizado());
/*  194 */       if (entity.getProvince() != null) {
/*  195 */         project.setProvince(entity.getProvince());
/*      */       }
/*  197 */       if (entity.getEstadoInversion() != null) {
/*  198 */         project.setProvince(entity.getEstadoInversion());
/*      */       }
/*  200 */       if (entity.getUnidadEjecutora() != null) {
/*  201 */         project.setUnidadEjecutora(entity.getUnidadEjecutora());
/*      */       }
/*  203 */       project.setCadenaFuncional(entity.getCadenaFuncional());
/*  204 */       project.setPhysicalAdvance(entity.getPhysicalAdvance());
/*  205 */       project.setScheduledAdvance(entity.getScheduledAdvance());
/*  206 */       project.setInfobras(entity.getInfobras());
/*  207 */       project.setInfobrasCode(entity.getInfobrasCode());
/*  208 */       project.setInfobrasPim(entity.getInfobrasPim());
/*  209 */       project.setDevengadoAcumulado(entity.getDevengadoAcumulado());
/*  210 */       project.setInvestmentSituation(entity.getInvestmentSituation());
/*  211 */       project.setSnip(entity.getSnip());
/*  212 */       project.setCofinanciamiento(entity.getCofinanciamiento());
/*  213 */       project.setAporteAeo(entity.getAporteAeo());
/*  214 */       project.setPim(entity.getPim());
/*  215 */       project.setPia(entity.getPia());
/*  216 */       project.setUpdatedCost(entity.getUpdatedCost());
/*  217 */       entity = project;
/*      */     } 
/*  219 */     if (ext != null) {
/*  220 */       List<Map> l = (List<Map>)ext.get("infrastructures");
/*  221 */       if (l != null) {
/*  222 */         for (Map m : l) {
/*  223 */           if (XUtil.intValue(m.get("action")) > 0) {
/*  224 */             ProjectInfrastructure projectInfrastructure = new ProjectInfrastructure();
/*  225 */             projectInfrastructure.setInfrastructureId(Integer.valueOf(XUtil.intValue(m.get("id"))));
/*  226 */             projectInfrastructure.setProjectId(entity.getId());
/*  227 */             em.persist(projectInfrastructure);
/*      */           } 
/*      */         } 
/*      */       }
/*  231 */       Object activit = ext.get("activity");
/*  232 */       dispatchMap = (Map)ext.get("run");
/*  233 */       if (activit instanceof Map) {
/*  234 */         activity = (BpmActivity)em.find(BpmActivity.class, ((Map)activit).get("id"));
/*      */       } else {
/*  236 */         activity = (BpmActivity)activit;
/*      */       } 
/*      */       
/*  239 */       if (activity != null) {
/*  240 */         entity.setActivityId(activity.getId());
/*      */       }
/*      */     } 
/*  243 */     Node node = null;
/*  244 */     if (node == null) {
/*  245 */       node = new Node();
/*  246 */       node.setType("project");
/*  247 */       NodeRevision nodeRevision = new NodeRevision();
/*  248 */       nodeRevision.setBody("");
/*  249 */       node.setNodeRevision(nodeRevision);
/*  250 */       List<UrlAlias> urlAliasList = new ArrayList<>();
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  255 */       if (node.getExt() == null) {
/*  256 */         node.setExt(ext);
/*      */       } else {
/*  258 */         ((Map)node.getExt()).putAll(ext);
/*      */       } 
/*      */       
/*  261 */       Map m = (Map)node.getExt();
/*  262 */       Object activity2 = m.get("activity");
/*  263 */       if (activity2 instanceof Map) {
/*      */         
/*  265 */         List fieldsList = (List)((Map)activity2).get("ext");
/*  266 */         System.out.println("extEXTTT=" + node.getExt());
/*  267 */         System.out.println("fieldsList=" + fieldsList);
/*      */ 
/*      */         
/*  270 */         for (Map field : fieldsList) {
/*      */ 
/*      */           
/*  273 */           String fieldName = (String)field.get("name");
/*      */           
/*  275 */           if ("C".equals(field.get("type"))) {
/*      */             continue;
/*      */           }
/*  278 */           String value = XUtil.toString(field.get("value"));
/*      */ 
/*      */           
/*      */           try {
/*  282 */             Method method = entity.getClass().getDeclaredMethod("get" + fieldName.substring(0, 1).toUpperCase() + fieldName.substring(1), new Class[0]);
/*  283 */             Class<?> type = method.getReturnType();
/*  284 */             method = entity.getClass().getDeclaredMethod("set" + fieldName.substring(0, 1).toUpperCase() + fieldName.substring(1), new Class[] { type });
/*  285 */             Object args = value;
/*  286 */             if (args != null && (
/*  287 */               Integer.class.isAssignableFrom(type) || int.class.isAssignableFrom(type))) {
/*  288 */               args = Integer.valueOf(Integer.parseInt((String)args));
/*      */             }
/*      */ 
/*      */             
/*  292 */             System.out.println("methos=" + method);
/*  293 */             System.out.println("args=" + args);
/*      */             try {
/*  295 */               method.invoke(entity, new Object[] { args });
/*  296 */             } catch (Exception e) {
/*  297 */               throw new RuntimeException(e);
/*      */             } 
/*  299 */           } catch (NoSuchMethodException noSuchMethodException) {}
/*      */         } 
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  308 */       node.setTitle(entity.getDescription());
/*  309 */       this.nodeFacade.edit(node);
/*  310 */       entity.setNid(node.getNid());
/*      */     } 
/*  312 */     if (entity.getId() == null) {
/*  313 */       create(entity);
/*      */     } else {
/*  315 */       super.edit(entity);
/*      */     } 
/*  317 */     if (activity != null) {
/*  318 */       BpmDispatch dispatch = (dispatchMap != null) ? (BpmDispatch)em.find(BpmDispatch.class, Integer.valueOf(XUtil.intValue(dispatchMap.get("id")))) : new BpmDispatch();
/*  319 */       User u = this.userFacade.getCurrentUser();
/*  320 */       People people = (People)this.sessionFacade.get("people");
/*  321 */       dispatch.setPeopleId(Long.valueOf((people != null) ? Long.parseLong(people.getCode()) : -u.getIdDir().intValue()));
/*  322 */       dispatch.setAttentionDate(X.getServerDate());
/*  323 */       dispatch.setDependencyId(activity.getDependencyId());
/*  324 */       dispatch.setPositionId(activity.getPositionId());
/*  325 */       if (dispatchMap != null) {
/*  326 */         dispatch.setComments((String)dispatchMap.get("comments"));
/*      */       }
/*  328 */       if (dispatch.getId() == null) {
/*  329 */         dispatch.setEntityId(entity.getId());
/*  330 */         dispatch.setActivityId(activity.getId());
/*  331 */         dispatch.setInsertDate(X.getServerDate());
/*  332 */         em.persist(dispatch);
/*      */       } else {
/*  334 */         em.merge(dispatch);
/*      */       } 
/*  336 */       System.out.println("Se actualizo es mensaje atendido");
/*  337 */       Object a = ext.get("activity");
/*  338 */       if (a instanceof Map) {
/*  339 */         Map m = (Map)a;
/*  340 */         List fieldsList = (List)m.get("ext");
/*  341 */         List<BpmDispatchField> dispatchFieldList = new ArrayList<>();
/*      */         
/*  343 */         for (Map field : fieldsList) {
/*  344 */           BpmDispatchField dispatchField = new BpmDispatchField();
/*  345 */           dispatchField.setDispatchId(dispatch.getId());
/*  346 */           dispatchField.setFieldId(Integer.valueOf(XUtil.intValue(field.get("id"))));
/*  347 */           String fieldName = (String)field.get("name");
/*      */           
/*  349 */           dispatchField.setName(fieldName);
/*  350 */           if ("C".equals(field.get("type"))) {
/*  351 */             if ("contratista".equals(fieldName)) {
/*  352 */               Map peopleMap = (Map)field.get("value");
/*      */               
/*  354 */               Position p = (Position)em.createQuery("SELECT p FROM Position p WHERE UPPER(p.name)=UPPER(:position) ORDER BY p.id").setParameter("position", "CONTRATISTA").getSingleResult();
/*  355 */               Map<Long, ProjectMember> pmMap = new HashMap<>();
/*  356 */               Long peopleId = Long.valueOf(Long.parseLong(peopleMap.get("code").toString()));
/*  357 */               for (ProjectMember projectMember : em.createQuery("SELECT pm FROM ProjectMember pm WHERE pm.projectId=:projectId AND pm.positionId=:positionId")
/*  358 */                 .setParameter("positionId", p.getId())
/*  359 */                 .setParameter("projectId", entity.getId())
/*  360 */                 .getResultList()) {
/*  361 */                 pmMap.put(Long.valueOf(projectMember.getPeopleId()), projectMember);
/*      */               }
/*  363 */               ProjectMember pm = pmMap.remove(peopleId);
/*  364 */               if (pm == null) {
/*  365 */                 pm = new ProjectMember();
/*  366 */                 pm.setPeopleId(peopleId.longValue());
/*  367 */                 pm.setProjectId(entity.getId().intValue());
/*  368 */                 pm.setStatus(true);
/*  369 */                 pm.setPositionId(p.getId().intValue());
/*  370 */                 em.persist(pm);
/*      */               } 
/*      */               
/*  373 */               dispatchField.setValue(peopleId.toString());
/*  374 */             } else if ("supervisor".equals(fieldName)) {
/*  375 */               Map peopleMap = (Map)field.get("value");
/*  376 */               Map<Number, ProjectMember> pmMap = new HashMap<>();
/*  377 */               long peopleId = Long.parseLong(peopleMap.get("code").toString());
/*  378 */               Position p = null;
/*      */               
/*      */               try {
/*  381 */                 p = (Position)em.createQuery("SELECT p FROM Position p WHERE UPPER(p.name)=UPPER(:position) ORDER BY p.id").setParameter("position", "SUPERVISOR").getSingleResult();
/*  382 */               } catch (Exception e) {
/*  383 */                 throw new RuntimeException("Position SUPERVISOR not found");
/*      */               } 
/*  385 */               for (ProjectMember projectMember : em.createQuery("SELECT pm FROM ProjectMember pm WHERE pm.projectId=:projectId AND pm.positionId=:positionId")
/*  386 */                 .setParameter("positionId", p.getId())
/*  387 */                 .setParameter("projectId", entity.getId())
/*  388 */                 .getResultList()) {
/*  389 */                 pmMap.put(Long.valueOf(projectMember.getPeopleId()), projectMember);
/*      */               }
/*  391 */               ProjectMember pm = pmMap.remove(Long.valueOf(peopleId));
/*  392 */               if (pm == null) {
/*  393 */                 pm = new ProjectMember();
/*  394 */                 pm.setPeopleId(peopleId);
/*  395 */                 pm.setProjectId(entity.getId().intValue());
/*  396 */                 pm.setStatus(true);
/*      */                 
/*  398 */                 pm.setPositionId(p.getId().intValue());
/*  399 */                 em.persist(pm);
/*      */               } 
/*      */ 
/*      */               
/*  403 */               dispatchField.setValue(Objects.toString(Long.valueOf(peopleId), null));
/*  404 */             } else if ("comite_recepcion".equals(fieldName)) {
/*  405 */               List<Map> memberList = (List<Map>)field.get("value");
/*  406 */               List<Long> peopleIdList = new ArrayList();
/*  407 */               Map<Number, ProjectMember> pmMap = new HashMap<>();
/*      */               
/*  409 */               Position p = (Position)em.createQuery("SELECT p FROM Position p WHERE UPPER(p.name)=UPPER(:position) ORDER BY p.id").setParameter("position", "COMITE").getSingleResult();
/*  410 */               for (ProjectMember pm : em.createQuery("SELECT pm FROM ProjectMember pm WHERE pm.projectId=:projectId AND pm.positionId=:positionId")
/*  411 */                 .setParameter("positionId", p.getId())
/*  412 */                 .setParameter("projectId", entity.getId())
/*  413 */                 .getResultList()) {
/*  414 */                 pmMap.put(Long.valueOf(pm.getPeopleId()), pm);
/*      */               }
/*  416 */               for (Map peopleMap : memberList) {
/*  417 */                 long peopleId = XUtil.intValue(peopleMap.get("code"));
/*  418 */                 ProjectMember pm = pmMap.get(Long.valueOf(peopleId));
/*  419 */                 if (pm == null) {
/*  420 */                   pm = new ProjectMember();
/*  421 */                   pm.setPeopleId(peopleId);
/*  422 */                   pm.setProjectId(entity.getId().intValue());
/*  423 */                   pm.setStatus(true);
/*  424 */                   pm.setPositionId(p.getId().intValue());
/*  425 */                   em.persist(pm);
/*      */                 } 
/*  427 */                 peopleIdList.add(Long.valueOf(peopleId));
/*      */               } 
/*  429 */               dispatchField.setValue(XUtil.implode(peopleIdList, ", "));
/*      */             } 
/*      */           } else {
/*  432 */             String value = XUtil.toString(field.get("value"));
/*      */ 
/*      */             
/*      */             try {
/*  436 */               Method method = entity.getClass().getDeclaredMethod("get" + fieldName.substring(0, 1).toUpperCase() + fieldName.substring(1), new Class[0]);
/*  437 */               Class<?> type = method.getReturnType();
/*  438 */               method = entity.getClass().getDeclaredMethod("set" + fieldName.substring(0, 1).toUpperCase() + fieldName.substring(1), new Class[] { type });
/*  439 */               Object args = value;
/*  440 */               if (args != null && (
/*  441 */                 Integer.class.isAssignableFrom(type) || int.class.isAssignableFrom(type))) {
/*  442 */                 args = Integer.valueOf(Integer.parseInt((String)args));
/*      */               }
/*      */               
/*  445 */               System.out.println("methos=" + method);
/*  446 */               System.out.println("args=" + args);
/*      */               try {
/*  448 */                 method.invoke(entity, new Object[] { args });
/*  449 */               } catch (Exception e) {
/*  450 */                 throw new RuntimeException(e);
/*      */               } 
/*  452 */             } catch (NoSuchMethodException noSuchMethodException) {}
/*      */ 
/*      */             
/*  455 */             dispatchField.setValue(ColumnProperty.adjust(value, 200));
/*      */           } 
/*  457 */           em.persist(dispatchField);
/*  458 */           dispatchFieldList.add(dispatchField);
/*      */         } 
/*      */ 
/*      */         
/*  462 */         List<Object[]> l = em.createQuery("SELECT r,a FROM BpmRelation r JOIN BpmActivity a ON a.id=r.activityToId WHERE r.activityFromId=:activityFromId").setParameter("activityFromId", activity.getId()).getResultList();
/*  463 */         for (Object[] l2 : l) {
/*  464 */           BpmRelation relation = (BpmRelation)l2[0];
/*      */           
/*  466 */           activity = (BpmActivity)l2[1];
/*  467 */           String condition = relation.getCondition();
/*      */           
/*  469 */           boolean send = (condition == null || condition.toString().trim().length() == 0);
/*  470 */           if (!send) {
/*  471 */             String[] tc = condition.split(" ");
/*      */             
/*  473 */             if (tc.length > 2) {
/*  474 */               for (BpmDispatchField dispatchField : dispatchFieldList) {
/*  475 */                 if (dispatchField.getName().equals(tc[0])) {
/*  476 */                   boolean ok = false;
/*  477 */                   BpmField f = (BpmField)em.find(BpmField.class, dispatchField.getFieldId());
/*  478 */                   if ("N".equals(f.getType())) {
/*      */                     
/*  480 */                     double aa = XUtil.doubleValue(dispatchField.getValue());
/*  481 */                     double b = XUtil.doubleValue(tc[2]);
/*  482 */                     if (tc[1].equals(">")) {
/*  483 */                       ok = (aa > b);
/*  484 */                     } else if (tc[1].equals(">=")) {
/*  485 */                       ok = (aa >= b);
/*  486 */                     } else if (tc[1].equals("==")) {
/*  487 */                       ok = (aa == b);
/*  488 */                     } else if (tc[1].equals("<=")) {
/*  489 */                       ok = (aa <= b);
/*  490 */                     } else if (tc[1].equals("<")) {
/*  491 */                       ok = (aa < b);
/*      */                     } 
/*      */                   } else {
/*  494 */                     ok = tc[2].equals(dispatchField.getValue());
/*      */                   } 
/*  496 */                   if (ok) {
/*  497 */                     send = true;
/*  498 */                     System.out.println("enviar mensaje " + dispatchField.getName());
/*      */                   } 
/*      */                   break;
/*      */                 } 
/*      */               } 
/*      */               try {
/*  504 */                 Field field = entity.getClass().getDeclaredField(tc[0]);
/*  505 */                 field.setAccessible(true);
/*  506 */                 Object value = field.get(entity);
/*  507 */                 boolean ok = false;
/*  508 */                 if (field.getType().isAssignableFrom(String.class)) {
/*  509 */                   if (tc[1].equals("==")) {
/*  510 */                     ok = ("" + value).equalsIgnoreCase(tc[2]);
/*  511 */                   } else if (tc[1].equals("!=")) {
/*  512 */                     ok = !("" + value).equalsIgnoreCase(tc[2]);
/*      */                   } 
/*  514 */                   System.out.println("value=" + value);
/*  515 */                   System.out.println("tc[1]=" + tc[1]);
/*  516 */                   System.out.println("tc[2]=" + tc[2]);
/*  517 */                   System.out.println("ok=" + ok);
/*      */                 } else {
/*  519 */                   double aa = XUtil.doubleValue(value);
/*  520 */                   double b = XUtil.doubleValue(tc[2]);
/*  521 */                   if (tc[1].equals(">")) {
/*  522 */                     ok = (aa > b);
/*  523 */                   } else if (tc[1].equals(">=")) {
/*  524 */                     ok = (aa >= b);
/*  525 */                   } else if (tc[1].equals("==")) {
/*  526 */                     ok = (aa == b);
/*  527 */                   } else if (tc[1].equals("<=")) {
/*  528 */                     ok = (aa <= b);
/*  529 */                   } else if (tc[1].equals("<")) {
/*  530 */                     ok = (aa < b);
/*      */                   } 
/*      */                 } 
/*  533 */                 if (ok) {
/*  534 */                   send = true;
/*      */                 }
/*  536 */               } catch (Exception ex) {
/*  537 */                 ex.printStackTrace();
/*      */               } 
/*      */             } 
/*      */           } 
/*      */           
/*  542 */           if (send) {
/*  543 */             System.out.println("se enviara " + activity.getDescription());
/*  544 */             dispatch = new BpmDispatch();
/*  545 */             dispatch.setEntityId(entity.getId());
/*  546 */             dispatch.setInsertDate(X.getServerDate());
/*  547 */             dispatch.setDependencyId(activity.getDependencyId());
/*  548 */             dispatch.setPositionId(activity.getPositionId());
/*  549 */             dispatch.setActivityId(activity.getId());
/*  550 */             em.persist(dispatch);
/*      */ 
/*      */             
/*  553 */             entity.setActivityId(activity.getId());
/*  554 */             em.persist(entity);
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean exists(String codigo) {
/*  566 */     return (XUtil.intValue(getEntityManager().createQuery("SELECT count(e) FROM Project e WHERE e.codigo=:codigo")
/*  567 */         .setParameter("codigo", codigo).getSingleResult()) > 0);
/*      */   }
/*      */   
/*      */   @PostConstruct
/*      */   public void init() {
/*  572 */     add(this);
/*      */   }
/*      */ 
/*      */   
/*      */   public List getProjectSummaryList(Map<String, String> m) {
/*  577 */     Map<Object, Object> groupMap = new HashMap<>();
/*  578 */     groupMap.put("estadoInversion", new Object[] { "TRIM(case when p.estadoInversion IS NULL OR p.estadoInversion='' THEN 'SIN ESTADO INVERSION' else p.estadoInversion end)", "ESTADO INVERSION" });
/*      */     
/*  580 */     groupMap.put("estadoProceso", new Object[] { "TRIM(case when p.estadoProceso IS NULL OR p.estadoProceso='' THEN 'SIN ESTADO PROCESO' else p.estadoProceso end)", "ESTADO PROCESO" });
/*      */     
/*  582 */     groupMap.put("unidadEjecutora", new Object[] { "TRIM(case when p.unidadEjecutora IS NULL OR p.unidadEjecutora='' THEN 'SIN UNIDAD EJECUTORA' else p.unidadEjecutora end)", "UNIDAD EJECUTORA" });
/*      */     
/*  584 */     groupMap.put("cadenaFuncional", new Object[] { "TRIM(case when p.cadenaFuncional IS NULL OR p.cadenaFuncional='' THEN 'SIN CADENA FUNCIONAL' else p.cadenaFuncional end)", "CADENA FUNCIONAL" });
/*      */     
/*  586 */     groupMap.put("province", new Object[] { "TRIM(case when p.province IS NULL OR p.province='' THEN 'SIN PROVINCIA' else p.province end)", "PROVINCIA" });
/*      */     
/*  588 */     groupMap.put("statusAdvance", new Object[] { "(case when p.physicalAdvance>=100 then 'COMPLETADO' else (case when p.physicalAdvance>0 AND p.physicalAdvance>=p.scheduledAdvance then 'AVANZADO' else (case when p.scheduledAdvance IS NULL OR p.scheduledAdvance<=0 then 'SIN INICIAR' else 'ATRAZADO' end) end) end)", "ESTADO AVANCE" });
/*      */     
/*  590 */     groupMap.put("activity", new Object[] { "TRIM(case when de.name IS NULL THEN 'SIN AREA DEL PROCESO' else TRIM(CONCAT(dt.name,' ',de.name)) end)", "AREA DEL PROCESO" });
/*      */     
/*  592 */     groupMap.put("dependency", new Object[] { "TRIM(case when a.description IS NULL THEN 'SIN ACTIVIDAD DEL PROCESO' else a.description end)", "ACTIVIDAD DEL PROCESO" });
/*      */     
/*  594 */     String s = (String)m.get("groups");
/*  595 */     String[] groups = (s != null) ? s.split(",") : new String[0];
/*  596 */     String groupString = "";
/*  597 */     String title = "";
/*  598 */     int i = 0;
/*  599 */     boolean hasActivity = false;
/*  600 */     for (String g : groups) {
/*  601 */       Object[] ss = (Object[])groupMap.get(g);
/*  602 */       if (ss != null) {
/*  603 */         if ("activity".equals(g) || "dependency".equals(g)) {
/*  604 */           hasActivity = true;
/*      */         }
/*  606 */         i++;
/*  607 */         groupString = groupString + ss[0] + ",";
/*  608 */         title = title + "  /  " + ss[1];
/*      */       } 
/*      */     } 
/*  611 */     if (title.length() > 1) {
/*  612 */       title = title.substring(5);
/*      */     } else {
/*  614 */       title = "PROYECTOS";
/*      */     } 
/*  616 */     m.put("GROUP_TITLE", title);
/*  617 */     while (i < 3) {
/*  618 */       i++;
/*  619 */       groupString = groupString + "'',";
/*      */     } 
/*      */     
/*  622 */     return getEntityManager().createQuery("SELECT " + groupString + "count(p.id),sum(p.pia),sum(p.pim),sum(p.certification),sum(p.accrued),sum(p.montoEjecucionObra),sum(p.total) FROM Project p" + (
/*  623 */         hasActivity ? " LEFT JOIN BpmActivity a ON a.id=p.activityId LEFT JOIN Dependency de ON de.id=a.dependencyId LEFT JOIN de.type dt " : "") + " WHERE p.canceled=0 GROUP BY  1,2,3 ORDER BY 1,2,3")
/*  624 */       .getResultList();
/*      */   }
/*      */ 
/*      */   
/*      */   public List random() {
/*  629 */     EntityManager em = getEntityManager();
/*  630 */     for (Project pr : load(0, 0, null, new HashMap<>())) {
/*      */       
/*  632 */       pr.setDescription("MEJORAR PROYECTO DE INVERSION " + String.format("%03d", new Object[] { pr.getId() }) + ": " + RandomUtil.getW((int)RandomUtil.getNumber(100, 150, 0), true).toUpperCase());
/*  633 */       getEntityManager().merge(pr);
/*      */     } 
/*  635 */     for (People pr : getEntityManager().createQuery("SELECT p FROM People p").getResultList()) {
/*  636 */       pr.setFullName("PATERNO " + pr.getId() + " MATERNO " + pr.getId() + " NOMBRES " + pr.getId());
/*  637 */       if (pr.getFechaIng() == null) {
/*  638 */         pr.setFechaIng(X.getServerDate());
/*      */       }
/*  640 */       getEntityManager().merge(pr);
/*      */     } 
/*  642 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public Object getProvince(Integer id, Integer option) {
/*  647 */     System.out.println("option=" + option);
/*  648 */     EntityManager em = getEntityManager();
/*      */     
/*  650 */     Object[] row = (Object[])em.createQuery("SELECT p,p.drtProvinciaPK,p.region,c FROM Province p LEFT JOIN Company c ON c.ruc=p.governmentId WHERE 1*p.code=:code ").setParameter("code", id).getSingleResult();
/*  651 */     Province p = (Province)row[0];
/*  652 */     Map<Object, Object> ext = new HashMap<>();
/*  653 */     ext.put("government", row[3]);
/*  654 */     ext.put("projects", em.createQuery("SELECT p FROM Project p WHERE p.canceled=0 AND p.province=:province" + ((XUtil.intValue(option) == 1) ? " AND p.updatedCost>0 AND p.cadenaProductiva is null" : " AND p.cadenaProductiva is not null"))
/*  655 */         .setParameter("province", p.getName())
/*  656 */         .getResultList());
/*  657 */     p.setExt(ext);
/*  658 */     return p;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Map<Object, ColumnProperty> getData(Class c, Object[] header) {
/*  671 */     Map<Object, ColumnProperty> columns = new HashMap<>();
/*  672 */     Field[] fields = c.getDeclaredFields();
/*  673 */     for (int j = 0; j < header.length; j++) {
/*  674 */       boolean found = false;
/*  675 */       for (Field field : fields) {
/*  676 */         if (field.getName().equalsIgnoreCase(("" + header[j]).replace(" ", "").replace("_", ""))) {
/*  677 */           ColumnProperty co = new ColumnProperty();
/*  678 */           columns.put(field.getName(), co);
/*  679 */           Size size = field.<Size>getAnnotation(Size.class);
/*  680 */           if (size != null) {
/*  681 */             co.setSize(size.max());
/*      */           }
/*  683 */           field.setAccessible(true);
/*  684 */           co.setField(field);
/*  685 */           co.setIndex(j);
/*  686 */           co.setName(field.getName());
/*  687 */           found = true;
/*      */           break;
/*      */         } 
/*      */       } 
/*  691 */       if (!found && !XUtil.isEmpty(header[j])) {
/*  692 */         ColumnProperty co = new ColumnProperty();
/*  693 */         columns.put(header[j].toString().trim(), co);
/*  694 */         co.setName(header[j].toString().trim());
/*  695 */         co.setIndex(j);
/*      */       } 
/*      */     } 
/*  698 */     return columns;
/*      */   }
/*      */ 
/*      */   
/*      */   public Object importFile(File f) {
/*      */     List<Object[]> l;
/*      */     try {
/*  705 */       l = (List<Object[]>)((Object[])XFile.readObject(f))[0];
/*  706 */     } catch (IOException ex) {
/*  707 */       throw new RuntimeException(ex);
/*      */     } 
/*  709 */     EntityManager em = getEntityManager();
/*  710 */     Query q0 = em.createQuery("SELECT p FROM Project p WHERE p.canceled=0 AND p.cui=:cui");
/*  711 */     Query q = em.createQuery("SELECT p FROM Project p WHERE p.canceled=0 AND p.cui=:cui AND UPPER(TRIM(p.unidadEjecutora))=:unidadEjecutora");
/*  712 */     Map<Object, ColumnProperty> columns = getData(Project.class, l.get(0));
/*  713 */     Field[] fields = (new Project()).getClass().getDeclaredFields();
/*  714 */     Object[] header2 = l.get(2);
/*  715 */     Object[] header1 = l.get(2);
/*      */     
/*  717 */     if (!"reactiva".equals(((Object[])l.get(0))[0]))
/*      */     {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  803 */       if ("N°".equals(header1[3])) {
/*  804 */         importEysen1(l, columns, q);
/*  805 */       } else if ("X".equals(((Object[])l.get(0))[0])) {
/*  806 */         importEysen2(l, columns, q);
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  973 */     return Boolean.valueOf(true);
/*      */   }
/*      */ 
/*      */   
/*      */   public Object getContent(Map m) {
/*  978 */     XMap p = new XMap(new Object[0]);
/*  979 */     p.putAll(m);
/*  980 */     p.put("IS_ONE_PAGE_PER_SHEET", Boolean.valueOf(true));
/*  981 */     int option = XUtil.intValue(m.get("option"));
/*      */     
/*  983 */     if (option == 1) {
/*  984 */       p.put(DataSource.class, 
/*  985 */           getProjectSummaryList(m));
/*  986 */       p.putAll(m);
/*  987 */       return null;
/*      */     } 
/*      */     
/*  990 */     p.put(DataSource.class, 
/*  991 */         load(0, 0, null, (Map<String, Object>)p));
/*  992 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Project load(Object o) {
/* 1000 */     EntityManager em = getEntityManager();
/* 1001 */     User u = this.userFacade.getCurrentUser();
/* 1002 */     People people = (People)this.sessionFacade.get("people");
/* 1003 */     boolean admin = this.userFacade.access("SUPER_ADMIN");
/* 1004 */     Project project = (Project)find(Integer.valueOf((o instanceof Project) ? ((Project)o).getId().intValue() : XUtil.intValue(o)));
/* 1005 */     HashMap<Object, Object> ext = new HashMap<>();
/* 1006 */     List<Integer> positionIdList = new ArrayList();
/* 1007 */     if (people != null) {
/* 1008 */       positionIdList.addAll(em
/* 1009 */           .createQuery("SELECT pm.positionId FROM ProjectMember pm WHERE pm.peopleId=:peopleId AND pm.projectId=:projectId AND pm.status=TRUE")
/* 1010 */           .setParameter("peopleId", Long.valueOf(Long.parseLong(people.getCode())))
/* 1011 */           .setParameter("projectId", project.getId())
/* 1012 */           .getResultList());
/*      */     }
/*      */ 
/*      */     
/* 1016 */     if (project.getActivityId() != null) {
/* 1017 */       BpmActivity a = (BpmActivity)em.find(BpmActivity.class, project
/* 1018 */           .getActivityId());
/* 1019 */       ext.put("currentActivity", a.getDescription());
/* 1020 */       Dependency dependency = (Dependency)em.find(Dependency.class, a
/* 1021 */           .getDependencyId());
/* 1022 */       ext.put("currentDependency", dependency.getFullName());
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1029 */     if (people != null || admin) {
/* 1030 */       List<Object[]> dispatchList; if (admin) {
/*      */ 
/*      */ 
/*      */         
/* 1034 */         dispatchList = em.createQuery("SELECT r,a FROM BpmDispatch r JOIN BpmActivity a ON a.id=r.activityId WHERE r.attentionDate IS NULL AND r.entityId=:entityId").setParameter("entityId", project.getId()).getResultList();
/*      */       } else {
/* 1036 */         positionIdList.add(Integer.valueOf(0));
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1041 */         dispatchList = em.createQuery("SELECT r,a FROM BpmDispatch r JOIN BpmActivity a ON a.id=r.activityId WHERE r.attentionDate IS NULL AND (r.dependencyId IN (SELECT c.dependencyId FROM Contract c WHERE c.peopleId=:peopleId AND c.active=TRUE) OR ((r.dependencyId IS NULL OR r.dependencyId=0 ) AND r.positionId IN :positionId)) AND r.entityId=:entityId").setParameter("peopleId", people.getId()).setParameter("positionId", positionIdList).setParameter("entityId", project.getId()).getResultList();
/* 1042 */         System.out.println("dispatchList.size=" + dispatchList.size());
/*      */       } 
/* 1044 */       BpmActivity activity = null;
/* 1045 */       if (!dispatchList.isEmpty()) {
/*      */         
/* 1047 */         BpmDispatch dispatch = (BpmDispatch)((Object[])dispatchList.get(0))[0];
/* 1048 */         activity = (BpmActivity)((Object[])dispatchList.get(0))[1];
/* 1049 */         ext.put("activity", activity);
/* 1050 */         ext.put("run", dispatch);
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1055 */         List list = em.createQuery("SELECT rf FROM BpmDispatchField rf WHERE rf.dispatchId=:dispatchId").setParameter("dispatchId", dispatch.getId()).getResultList();
/*      */       }
/* 1057 */       else if (XUtil.intValue(project.getActivityId()) == 0) {
/*      */ 
/*      */         
/*      */         try {
/*      */ 
/*      */           
/* 1063 */           if (admin) {
/*      */             
/* 1065 */             activity = (BpmActivity)em.createQuery("select a from BpmActivity a where a.id=(SELECT min(a.id) from BpmActivity a)").getSingleResult();
/*      */           }
/*      */           else {
/*      */             
/* 1069 */             activity = (BpmActivity)em.createQuery("select a from BpmActivity a where a.id=(SELECT min(a.id) from BpmActivity a where a.dependencyId IN (SELECT c.dependencyId FROM Contract c WHERE c.peopleId=:people AND c.active=TRUE))").setParameter("people", people.getId()).getSingleResult();
/*      */           } 
/* 1071 */         } catch (Exception e) {
/* 1072 */           e.printStackTrace();
/*      */         }
/*      */       
/*      */       } else {
/*      */         
/* 1077 */         ext.put("error", "Usted no tiene ninguna actividad por atender");
/*      */       } 
/*      */ 
/*      */       
/* 1081 */       if (activity != null) {
/*      */ 
/*      */         
/* 1084 */         List<BpmField> fieldActivityList = em.createQuery("SELECT f FROM BpmField f WHERE f.activityId=:activity").setParameter("activity", activity.getId()).getResultList();
/* 1085 */         for (BpmField bpmField : fieldActivityList) {
/* 1086 */           String fieldName = bpmField.getName();
/* 1087 */           System.out.println("fieldName=" + fieldName);
/*      */           try {
/* 1089 */             Method method = project.getClass().getDeclaredMethod("get" + fieldName.substring(0, 1).toUpperCase() + fieldName.substring(1), new Class[0]);
/*      */             try {
/* 1091 */               bpmField.setValue(method.invoke(project, new Object[0]));
/* 1092 */               System.out.println("value=" + bpmField.getValue());
/* 1093 */             } catch (Exception e) {
/* 1094 */               throw new RuntimeException(e);
/*      */             } 
/* 1096 */           } catch (NoSuchMethodException noSuchMethodException) {}
/*      */         } 
/*      */         
/* 1099 */         activity.setExt(fieldActivityList);
/* 1100 */         ext.put("activity", activity);
/*      */       } else {
/* 1102 */         ext.put("error", "Usted no tiene ninguna actividad por atender");
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1114 */     List<Object[]> details = em.createQuery("SELECT r,ato.description,p.fullName,CONCAT(t.name,' ',de.name) ,CONCAT(f.label,'=', rf.value),po.name \nFROM BpmDispatch r \nLEFT JOIN BpmActivity ato ON ato.id=r.activityId \nLEFT JOIN People p ON p.code=r.peopleId \nLEFT JOIN Dependency de ON de.id=r.dependencyId LEFT JOIN de.type t \nLEFT JOIN Position po ON po.id=r.positionId  \nLEFT JOIN BpmDispatchField rf ON rf.dispatchId=r.id \nLEFT JOIN BpmField f ON f.id=rf.fieldId \nWHERE r.entityId=:entity ORDER BY r.id \n").setParameter("entity", project.getId()).getResultList();
/* 1115 */     List<Object[]> details2 = new ArrayList();
/* 1116 */     Object last = Boolean.valueOf(false);
/* 1117 */     List<Object> tempList = null;
/* 1118 */     for (Object[] r : details) {
/* 1119 */       BpmDispatch run = (BpmDispatch)r[0];
/* 1120 */       if (!last.equals(run.getId())) {
/* 1121 */         if (r[4] instanceof String) {
/* 1122 */           tempList = new ArrayList();
/* 1123 */           tempList.add(r[4]);
/* 1124 */           r[4] = tempList;
/*      */         } 
/* 1126 */         details2.add(r);
/* 1127 */         last = run.getId(); continue;
/*      */       } 
/* 1129 */       if (r[4] instanceof String) {
/* 1130 */         tempList.add(r[4]);
/*      */       }
/*      */     } 
/*      */     
/* 1134 */     ext.put("details", details2);
/* 1135 */     ext.put("members", getEntityManager().createQuery("SELECT pi,i.fullName,po FROM ProjectMember pi JOIN People i ON i.code=pi.peopleId Left join Position po ON po.id=pi.positionId WHERE pi.projectId=:projectId").setParameter("projectId", project.getId()).getResultList());
/* 1136 */     ext.put("infrastructures", getEntityManager().createQuery("SELECT i FROM ProjectInfrastructure pi JOIN Infrastructure i ON i.id=pi.infrastructureId WHERE pi.projectId=:projectId").setParameter("projectId", project.getId()).getResultList());
/* 1137 */     if (project.getNid() != null) {
/* 1138 */       Node node = this.nodeFacade.load(project.getNid());
/* 1139 */       if (node != null) {
/* 1140 */         ext.putAll((Map<?, ?>)node.getExt());
/*      */       }
/*      */     } 
/* 1143 */     project.setExt(ext);
/* 1144 */     return project;
/*      */   }
/*      */ 
/*      */   
/*      */   public List getProjectInfrastructuraPositionList(String query, String cadenaFuncional, String reactivated_) {
/* 1149 */     int reactivated = XUtil.intValue(reactivated_);
/* 1150 */     Query q = getEntityManager().createQuery("SELECT pi.id,CASE WHEN i.lon<0 THEN i.lon ELSE p.lon END,CASE WHEN i.lat<0 THEN i.lat ELSE p.lat END,i.name,i.infrastructureType.name,p.id,p.description,p.scheduledAdvance,p.physicalAdvance FROM Project p LEFT JOIN ProjectInfrastructure pi ON p.id=pi.projectId LEFT JOIN Infrastructure i ON i.id=pi.infrastructureId LEFT JOIN i.infrastructureType t WHERE p.canceled=0" + (
/* 1151 */         (query != null) ? " AND UPPER(p.description) LIKE :description " : "") + (
/* 1152 */         (reactivated > 0) ? " AND p.actualReactivationDate<=:today " : "") + (
/* 1153 */         (cadenaFuncional != null) ? " AND UPPER(p.cadenaFuncional) LIKE :cadenaFuncional " : ""));
/*      */     
/* 1155 */     if (query != null) {
/* 1156 */       q.setParameter("description", "%" + query.replaceAll(" ", "%").toUpperCase() + "%");
/*      */     }
/* 1158 */     if (cadenaFuncional != null) {
/* 1159 */       q.setParameter("cadenaFuncional", "%" + cadenaFuncional.replaceAll(" ", "%").toUpperCase() + "%");
/*      */     }
/* 1161 */     if (reactivated > 0) {
/* 1162 */       q.setParameter("today", X.getServerDate());
/*      */     }
/* 1164 */     return q.getResultList();
/*      */   }
/*      */ 
/*      */   
/*      */   public void traeListaInversiones(Map m) {
/* 1169 */     int CODIGO_UNICO = XUtil.intValue(m.get("CODIGO_UNICO"));
/* 1170 */     EntityManager em = getEntityManager();
/*      */     
/*      */     try {
/* 1173 */       Project p = (Project)em.createQuery("SELECT f FROM Project f WHERE f.cui=:cui").setParameter("cui", Integer.valueOf(CODIGO_UNICO)).getSingleResult();
/* 1174 */       p.setComment((String)m.get("ULT_ESTADO_SITUACIONAL"));
/*      */       
/* 1176 */       double total = 0.0D;
/* 1177 */       for (int i = 1; i <= 12; i++) {
/* 1178 */         total += Double.parseDouble(m.get("MONTO_PROGRAMADO_" + i).toString());
/*      */       }
/* 1180 */       p.setM01(Double.valueOf(Double.parseDouble(m.get("MONTO_PROGRAMADO_1").toString())));
/* 1181 */       p.setM02(Double.valueOf(Double.parseDouble(m.get("MONTO_PROGRAMADO_2").toString())));
/* 1182 */       p.setM03(Double.valueOf(Double.parseDouble(m.get("MONTO_PROGRAMADO_3").toString())));
/* 1183 */       p.setM04(Double.valueOf(Double.parseDouble(m.get("MONTO_PROGRAMADO_4").toString())));
/* 1184 */       p.setM05(Double.valueOf(Double.parseDouble(m.get("MONTO_PROGRAMADO_5").toString())));
/* 1185 */       p.setM06(Double.valueOf(Double.parseDouble(m.get("MONTO_PROGRAMADO_6").toString())));
/* 1186 */       p.setM07(Double.valueOf(Double.parseDouble(m.get("MONTO_PROGRAMADO_7").toString())));
/* 1187 */       p.setM08(Double.valueOf(Double.parseDouble(m.get("MONTO_PROGRAMADO_8").toString())));
/* 1188 */       p.setM09(Double.valueOf(Double.parseDouble(m.get("MONTO_PROGRAMADO_9").toString())));
/* 1189 */       p.setM10(Double.valueOf(Double.parseDouble(m.get("MONTO_PROGRAMADO_10").toString())));
/* 1190 */       p.setM11(Double.valueOf(Double.parseDouble(m.get("MONTO_PROGRAMADO_11").toString())));
/* 1191 */       p.setM12(Double.valueOf(Double.parseDouble(m.get("MONTO_PROGRAMADO_12").toString())));
/* 1192 */       p.setInfobrasPim(Double.valueOf(XUtil.doubleValue(m.get("PIM_ANO_VIGENTE").toString())));
/*      */       
/* 1194 */       p.setDevengadoAcumulado(Double.valueOf(XUtil.doubleValue(m.get("DEV_ACUMULADO").toString())));
/* 1195 */       p.setUpdatedCost(Double.valueOf(XUtil.doubleValue(m.get("COSTO_ACTUALIZADO").toString())));
/* 1196 */       em.merge(p);
/* 1197 */     } catch (Exception e) {
/* 1198 */       e.printStackTrace();
/*      */     } 
/*      */   }
/*      */   
/*      */   public Object memberList(Integer project) {
/* 1203 */     return getEntityManager().createQuery("SELECT pm,p.fullName FROM ProjectMember pm JOIN People p ON pm.peopleId=p.numeroPndid WHERE pm.projectId=:projectId")
/* 1204 */       .setParameter("projectId", project)
/* 1205 */       .getResultList();
/*      */   }
/*      */   
/*      */   public Project prepareCreate(Project p) {
/* 1209 */     HashMap<Object, Object> ext = new HashMap<>();
/* 1210 */     EntityManager em = getEntityManager();
/* 1211 */     List<BpmActivity> l = em.createQuery("SELECT a FROM BpmActivity a ORDER BY a.id").setMaxResults(1).getResultList();
/* 1212 */     if (!l.isEmpty()) {
/* 1213 */       BpmActivity a = l.get(0);
/* 1214 */       a.setExt(em.createQuery("SELECT f FROM BpmField f WHERE f.activityId=:activityId").setParameter("activityId", a.getId()).getResultList());
/* 1215 */       ext.put("activity", a);
/*      */     } 
/* 1217 */     ext.put("new", Boolean.valueOf(true));
/* 1218 */     p.setExt(ext);
/* 1219 */     return p;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private Date toDate(Date d) {
/* 1257 */     Calendar cal = Calendar.getInstance();
/* 1258 */     cal.setTime(d);
/* 1259 */     cal.set(11, 0);
/* 1260 */     cal.set(12, 0);
/* 1261 */     cal.set(13, 0);
/* 1262 */     cal.set(14, 0);
/* 1263 */     return cal.getTime();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void importEysen1(List<Object[]> l, Map<Object, ColumnProperty> columns, Query q) {
/* 1363 */     EntityManager em = getEntityManager();
/* 1364 */     int unidadEjecutoraIndex = columns.containsKey("unidadEjecutora") ? XUtil.intValue(columns.get("unidadEjecutora")) : -1;
/* 1365 */     int cuiIndex = columns.containsKey("cui") ? XUtil.intValue(columns.get("cui")) : -1;
/* 1366 */     for (int r = 4; r < l.size(); r += 2) {
/* 1367 */       Object[] row = l.get(r);
/* 1368 */       int cui = XUtil.intValue(row[cuiIndex]);
/* 1369 */       if (cui > 0) {
/* 1370 */         Project p = null;
/* 1371 */         if (unidadEjecutoraIndex > -1) {
/* 1372 */           String unidadEjecutora = (String)row[unidadEjecutoraIndex];
/*      */ 
/*      */           
/*      */           try {
/* 1376 */             p = (Project)q.setParameter("cui", Integer.valueOf(cui)).setParameter("unidadEjecutora", unidadEjecutora).getSingleResult();
/* 1377 */           } catch (Exception exception) {}
/*      */           
/* 1379 */           if (p == null) {
/* 1380 */             p = new Project();
/* 1381 */             p.setUnidadEjecutora(unidadEjecutora);
/*      */           } 
/*      */         } else {
/* 1384 */           String unidadEjecutora = (String)row[unidadEjecutoraIndex];
/*      */ 
/*      */           
/*      */           try {
/* 1388 */             p = (Project)q.setParameter("cui", Integer.valueOf(cui)).setParameter("unidadEjecutora", unidadEjecutora).setFirstResult(0).setMaxResults(1).getSingleResult();
/* 1389 */           } catch (Exception exception) {}
/*      */           
/* 1391 */           if (p == null) {
/* 1392 */             p = new Project();
/* 1393 */             p.setUnidadEjecutora("SIN UNIDAD EJECUTORA");
/*      */           } 
/*      */         } 
/*      */         
/* 1397 */         Object[] prev = l.get(r - 1);
/* 1398 */         for (ColumnProperty entry : columns.values()) {
/* 1399 */           int index = entry.getIndex();
/* 1400 */           Object vprev = (index < prev.length) ? prev[index] : null;
/* 1401 */           Object v = (index < row.length) ? row[index] : null;
/* 1402 */           if (vprev != null) {
/* 1403 */             if ("physicalAdvance".equals(entry.getName())) {
/* 1404 */               p.setPhysicalAdvance(Double.valueOf(XUtil.doubleValue(vprev.toString().replace('%', ' ').trim())));
/* 1405 */             } else if ("scheduledAdvance".equals(entry.getName())) {
/* 1406 */               p.setScheduledAdvance(Double.valueOf(XUtil.doubleValue(vprev.toString().replace('%', ' ').trim())));
/*      */             } 
/*      */           }
/* 1409 */           if (v != null) {
/* 1410 */             if ("physicalAdvance".equals(entry.getName())) {
/* 1411 */               p.setPhysicalAdvanceDate((v instanceof Date) ? (Date)v : XDate.parse("" + v, "dd/MM/YYYY")); continue;
/* 1412 */             }  if ("startDate".equals(entry.getName())) {
/* 1413 */               p.setStartDate((v instanceof Date) ? (Date)v : XDate.parse("" + v, "dd/MM/YYYY")); continue;
/* 1414 */             }  if ("endDate".equals(entry.getName())) {
/* 1415 */               p.setEndDate((v instanceof Date) ? (Date)v : XDate.parse("" + v, "dd/MM/YYYY")); continue;
/* 1416 */             }  if (entry.getField().getType().isAssignableFrom(String.class)) {
/*      */               try {
/* 1418 */                 entry.getField().set(p, entry.adjust(v));
/* 1419 */               } catch (Exception ex) {
/* 1420 */                 throw new RuntimeException(ex);
/*      */               }  continue;
/* 1422 */             }  if (entry.getField().getType().isAssignableFrom(Integer.class)) {
/*      */               try {
/* 1424 */                 entry.getField().set(p, Integer.valueOf(XUtil.intValue(v)));
/* 1425 */               } catch (Exception ex) {
/* 1426 */                 throw new RuntimeException(ex);
/*      */               }  continue;
/* 1428 */             }  if (entry.getField().getType().isAssignableFrom(Double.class)) {
/*      */               try {
/* 1430 */                 entry.getField().set(p, Double.valueOf(XUtil.doubleValue(v)));
/* 1431 */               } catch (Exception ex) {
/* 1432 */                 throw new RuntimeException(ex);
/*      */               } 
/*      */             }
/*      */           } 
/*      */         } 
/*      */         
/* 1438 */         if (p.getId() == null) {
/* 1439 */           em.persist(p);
/*      */         } else {
/* 1441 */           em.merge(p);
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   private void importEysen2(List<Object[]> l, Map<Object, ColumnProperty> columns, Query q) {
/* 1448 */     EntityManager em = getEntityManager();
/* 1449 */     TypedQuery<ProjectMonth> pmq = em.createQuery("SELECT pm FROM ProjectMonth pm WHERE pm.projectId=:project AND pm.month=:month", ProjectMonth.class);
/* 1450 */     int unidadEjecutoraIndex = -1, cuiIndex = -1;
/* 1451 */     if (columns.containsKey("unidadEjecutora")) {
/* 1452 */       unidadEjecutoraIndex = ((ColumnProperty)columns.get("unidadEjecutora")).getIndex();
/*      */     }
/* 1454 */     if (columns.containsKey("cui")) {
/* 1455 */       cuiIndex = ((ColumnProperty)columns.get("cui")).getIndex();
/*      */     }
/* 1457 */     for (int r = 2; r < l.size(); r++) {
/* 1458 */       Object[] row = l.get(r);
/* 1459 */       int cui = XUtil.intValue(row[cuiIndex]);
/* 1460 */       if (cui > 0) {
/* 1461 */         Project p = null;
/* 1462 */         if (unidadEjecutoraIndex > -1) {
/* 1463 */           String unidadEjecutora = (String)row[unidadEjecutoraIndex];
/*      */ 
/*      */           
/*      */           try {
/* 1467 */             p = (Project)q.setParameter("cui", Integer.valueOf(cui)).setParameter("unidadEjecutora", unidadEjecutora).getSingleResult();
/* 1468 */           } catch (Exception exception) {}
/*      */           
/* 1470 */           if (p == null) {
/* 1471 */             p = new Project();
/* 1472 */             p.setUnidadEjecutora(unidadEjecutora);
/*      */           } 
/*      */         } else {
/* 1475 */           String unidadEjecutora = "";
/*      */ 
/*      */           
/*      */           try {
/* 1479 */             p = (Project)q.setParameter("cui", Integer.valueOf(cui)).setParameter("unidadEjecutora", unidadEjecutora).setFirstResult(0).setMaxResults(1).getSingleResult();
/* 1480 */           } catch (Exception exception) {}
/*      */           
/* 1482 */           if (p == null) {
/* 1483 */             p = new Project();
/* 1484 */             p.setUnidadEjecutora("SIN UNIDAD EJECUTORA");
/*      */           } 
/*      */         } 
/* 1487 */         for (ColumnProperty entry : columns.values()) {
/* 1488 */           int index = entry.getIndex();
/* 1489 */           Object v = (index < row.length) ? row[index] : null;
/* 1490 */           if (v != null) {
/* 1491 */             if (entry.getField() != null) {
/* 1492 */               if ("physicalAdvance".equals(entry.getName())) {
/* 1493 */                 p.setPhysicalAdvanceDate((v instanceof Date) ? (Date)v : XDate.parse("" + v, "dd/MM/YYYY")); continue;
/* 1494 */               }  if ("startDate".equals(entry.getName())) {
/* 1495 */                 p.setStartDate((v instanceof Date) ? (Date)v : XDate.parse("" + v, "dd/MM/YYYY")); continue;
/* 1496 */               }  if ("endDate".equals(entry.getName())) {
/* 1497 */                 p.setEndDate((v instanceof Date) ? (Date)v : XDate.parse("" + v, "dd/MM/YYYY")); continue;
/* 1498 */               }  if (entry.getField().getType().isAssignableFrom(String.class)) {
/*      */                 try {
/* 1500 */                   entry.getField().set(p, entry.adjust(v));
/* 1501 */                 } catch (Exception ex) {
/* 1502 */                   throw new RuntimeException(ex);
/*      */                 }  continue;
/* 1504 */               }  if (entry.getField().getType().isAssignableFrom(Integer.class)) {
/*      */                 try {
/* 1506 */                   entry.getField().set(p, Integer.valueOf(XUtil.intValue(v)));
/* 1507 */                 } catch (Exception ex) {
/* 1508 */                   throw new RuntimeException(ex);
/*      */                 }  continue;
/* 1510 */               }  if (entry.getField().getType().isAssignableFrom(Double.class))
/*      */                 try {
/* 1512 */                   entry.getField().set(p, Double.valueOf(XUtil.doubleValue(v)));
/* 1513 */                 } catch (Exception ex) {
/* 1514 */                   throw new RuntimeException(ex);
/*      */                 }  
/*      */               continue;
/*      */             } 
/* 1518 */             System.out.println("entry " + entry.getName() + " v=" + v);
/*      */           } 
/*      */         } 
/*      */ 
/*      */         
/* 1523 */         p.setStatus("A");
/* 1524 */         if (p.getId() == null) {
/* 1525 */           em.persist(p);
/*      */         } else {
/* 1527 */           em.merge(p);
/*      */         } 
/* 1529 */         for (int k = 0; k < 12; k++) {
/* 1530 */           int cm = -1, cp = -1, ce = -1;
/* 1531 */           if (columns.containsKey("g_" + String.format("%02d", new Object[] { Integer.valueOf(k + 1) }))) {
/* 1532 */             cm = ((ColumnProperty)columns.get("g_" + String.format("%02d", new Object[] { Integer.valueOf(k + 1) }))).getIndex();
/*      */           }
/* 1534 */           if (columns.containsKey("p_" + String.format("%02d", new Object[] { Integer.valueOf(k + 1) }))) {
/* 1535 */             cp = ((ColumnProperty)columns.get("p_" + String.format("%02d", new Object[] { Integer.valueOf(k + 1) }))).getIndex();
/*      */           }
/* 1537 */           if (columns.containsKey("e_" + String.format("%02d", new Object[] { Integer.valueOf(k + 1) }))) {
/* 1538 */             ce = ((ColumnProperty)columns.get("e_" + String.format("%02d", new Object[] { Integer.valueOf(k + 1) }))).getIndex();
/*      */           }
/* 1540 */           if (cm > -1 || cp > -1 || ce > -1) {
/* 1541 */             ProjectMonth pm = null;
/*      */ 
/*      */             
/*      */             try {
/* 1545 */               pm = (ProjectMonth)pmq.setParameter("project", p.getId()).setParameter("month", Integer.valueOf(k + 1)).getSingleResult();
/* 1546 */             } catch (NoResultException noResultException) {}
/*      */             
/* 1548 */             if (pm == null) {
/* 1549 */               pm = new ProjectMonth();
/* 1550 */               pm.setMonth(Integer.valueOf(k + 1));
/* 1551 */               pm.setProjectId(p.getId());
/*      */             } 
/* 1553 */             if (cm > -1 && row[cm] != null) {
/* 1554 */               pm.setGoal(new BigDecimal(row[cm].toString()));
/*      */             }
/* 1556 */             if (cp > -1 && row[cp] != null) {
/* 1557 */               pm.setProgrammed(new BigDecimal(row[cp].toString()));
/*      */             }
/* 1559 */             if (ce > -1 && row[ce] != null) {
/* 1560 */               pm.setExecuted(new BigDecimal(row[ce].toString()));
/*      */             }
/* 1562 */             if (pm.getId() == null) {
/* 1563 */               em.persist(pm);
/*      */             } else {
/* 1565 */               em.merge(pm);
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public Object getSummary() {
/* 1575 */     List<ProjectMonth> l = new ArrayList();
/* 1576 */     Map<Object, Object> m = new HashMap<>();
/* 1577 */     Field[] fields = ProjectYear.class.getDeclaredFields();
/* 1578 */     for (Field field : fields) {
/* 1579 */       m.put(field.getName(), field);
/*      */     }
/* 1581 */     for (Object[] row : getEntityManager()
/* 1582 */       .createQuery("SELECT pm.month,sum(pm.goal),sum(programmed),sum(pm.executed) FROM ProjectMonth pm GROUP BY month ORDER BY pm.month")
/* 1583 */       .getResultList()) {
/* 1584 */       ProjectMonth pm = new ProjectMonth();
/* 1585 */       pm.setMonth(Integer.valueOf(XUtil.intValue(row[0])));
/* 1586 */       if (row[1] != null) {
/* 1587 */         pm.setGoal(new BigDecimal(row[1].toString()));
/*      */       }
/* 1589 */       if (row[2] != null) {
/* 1590 */         pm.setProgrammed(new BigDecimal(row[2].toString()));
/*      */       }
/* 1592 */       if (row[3] != null) {
/* 1593 */         pm.setExecuted(new BigDecimal(row[3].toString()));
/*      */       }
/* 1595 */       l.add(pm);
/*      */     } 
/* 1597 */     return l;
/*      */   }
/*      */ }


/* Location:              /Users/ealarcop/Downloads/project_web_admin.war!/WEB-INF/classes/gob/regionancash/project/ejb/ProjectFacade.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */