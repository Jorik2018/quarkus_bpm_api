/*     */ package WEB-INF.classes.gob.regionancash.project.rest;
/*     */ 
/*     */ import gob.regionancash.project.ejb.ProjectFacadeLocal;
/*     */ import gob.regionancash.project.jpa.Project;
/*     */ import java.io.BufferedReader;
/*     */ import java.io.File;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.InputStreamReader;
/*     */ import java.net.URL;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import javax.ejb.EJB;
/*     */ import javax.ejb.Stateless;
/*     */ import javax.net.ssl.HttpsURLConnection;
/*     */ import javax.ws.rs.Consumes;
/*     */ import javax.ws.rs.DELETE;
/*     */ import javax.ws.rs.GET;
/*     */ import javax.ws.rs.POST;
/*     */ import javax.ws.rs.PUT;
/*     */ import javax.ws.rs.Path;
/*     */ import javax.ws.rs.PathParam;
/*     */ import javax.ws.rs.Produces;
/*     */ import javax.ws.rs.QueryParam;
/*     */ import javax.ws.rs.client.Client;
/*     */ import javax.ws.rs.client.ClientBuilder;
/*     */ import javax.ws.rs.client.Entity;
/*     */ import javax.ws.rs.core.Response;
/*     */ import org.isobit.app.X;
/*     */ import org.isobit.app.ws.AbstractFacadeREST;
/*     */ import org.isobit.jreport.JR;
/*     */ import org.isobit.util.XFile;
/*     */ import org.isobit.util.XMap;
/*     */ import org.isobit.util.XUtil;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Stateless
/*     */ @Path("project")
/*     */ public class ProjectFacadeREST
/*     */   extends AbstractFacadeREST<Project>
/*     */ {
/*     */   @EJB
/*     */   private ProjectFacadeLocal ejbFacade;
/*     */   
/*     */   @POST
/*     */   @Path("traeListaInversiones")
/*     */   @Consumes({"application/json;charset=UTF-8"})
/*     */   public Map login(List<Map> l) {
/*  56 */     Map m = l.get(0);
/*  57 */     this.ejbFacade.traeListaInversiones(m);
/*  58 */     System.out.println(X.gson.toJson(m));
/*  59 */     return (Map)new XMap(new Object[0]);
/*     */   }
/*     */ 
/*     */   
/*     */   @POST
/*     */   @Consumes({"application/json;charset=UTF-8"})
/*     */   public void create(Project entity) {
/*  66 */     this.ejbFacade.edit(entity);
/*     */   }
/*     */   
/*     */   @PUT
/*     */   @Path("{id}")
/*     */   @Consumes({"application/json;charset=UTF-8"})
/*     */   public void edit(@PathParam("id") Integer id, Project entity) {
/*  73 */     this.ejbFacade.edit(entity);
/*     */   }
/*     */ 
/*     */   
/*     */   @DELETE
/*     */   @Path("{id}")
/*     */   public void remove(@PathParam("id") Integer id) {}
/*     */ 
/*     */   
/*     */   @GET
/*     */   @Path("prepare")
/*     */   @Produces({"application/json;charset=UTF-8"})
/*     */   public Object prepare() {
/*  86 */     return this.ejbFacade.prepareCreate(new Project());
/*     */   }
/*     */   
/*     */   @POST
/*     */   @Path("download")
/*     */   @Produces({"application/octet-stream"})
/*     */   @Consumes({"application/json"})
/*     */   public Response downloadFileWithPost(Map<?, ?> params) {
/*  94 */     Map<Object, Object> m = new HashMap<>();
/*  95 */     m.putAll(params);
/*  96 */     m.put("rest", Boolean.valueOf(true));
/*  97 */     String format = (String)XUtil.isEmpty(params.get("format"), "pdf");
/*  98 */     m.put(JR.EXTENSION, format);
/*  99 */     return 
/* 100 */       Response.ok(this.ejbFacade.getContent(m), "application/octet-stream")
/* 101 */       .header("content-disposition", "attachment; filename = projects." + format)
/* 102 */       .build();
/*     */   }
/*     */   
/*     */   @GET
/*     */   @Path("{id}")
/*     */   @Produces({"application/json;charset=UTF-8"})
/*     */   public Project find(@PathParam("id") Integer id) {
/* 109 */     return this.ejbFacade.load(id);
/*     */   }
/*     */   
/*     */   @GET
/*     */   @Path("province/{id}")
/*     */   @Produces({"application/json;charset=UTF-8"})
/*     */   public Object getProvince(@PathParam("id") Integer id, @QueryParam("option") Integer option) {
/* 116 */     return this.ejbFacade.getProvince(id, option);
/*     */   }
/*     */   
/*     */   @GET
/*     */   @Path("{id}/members")
/*     */   @Produces({"application/json;charset=UTF-8"})
/*     */   public Object memberList(@PathParam("id") Integer id) {
/* 123 */     return this.ejbFacade.memberList(id);
/*     */   }
/*     */   
/*     */   @GET
/*     */   @Path("summary")
/*     */   @Produces({"application/json;charset=UTF-8"})
/*     */   public Object getSummary() {
/* 130 */     return this.ejbFacade.getSummary();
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
/*     */   @GET
/*     */   @Produces({"application/json;charset=UTF-8"})
/*     */   public Object load(@QueryParam("description") String description, @QueryParam("cui") String cui, @QueryParam("dependency") String dependency, @QueryParam("province") String province, @QueryParam("unidadEjecutora") String unidadEjecutora, @QueryParam("cadenaFuncional") String cadenaFuncional, @QueryParam("snip") String snip, @QueryParam("activity") String activity, @QueryParam("diff") Integer diff, @QueryParam("pim") String pim) {
/* 147 */     return load(Integer.valueOf(0), Integer.valueOf(0), description, cui, dependency, province, unidadEjecutora, cadenaFuncional, snip, activity, diff, pim);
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
/*     */   @GET
/*     */   @Path("{from}/{to}")
/*     */   @Produces({"application/json;charset=UTF-8"})
/*     */   public Object load(@PathParam("from") Integer from, @PathParam("to") Integer to, @QueryParam("description") String description, @QueryParam("cui") String cui, @QueryParam("dependency") String dependency, @QueryParam("province") String province, @QueryParam("unidadEjecutora") String unidadEjecutora, @QueryParam("cadenaFuncional") String cadenaFuncional, @QueryParam("snip") String snip, @QueryParam("activity") String activity, @QueryParam("diff") Integer diff, @QueryParam("pim") String pim) {
/* 165 */     HashMap<Object, Object> m = new HashMap<>();
/* 166 */     if (activity != null) {
/* 167 */       m.put("activity", activity);
/*     */     }
/* 169 */     if (pim != null) {
/* 170 */       m.put("pim", pim);
/*     */     }
/* 172 */     if (dependency != null) {
/* 173 */       m.put("dependency", dependency);
/*     */     }
/* 175 */     if (description != null) {
/* 176 */       m.put("description", description);
/*     */     }
/* 178 */     if (province != null) {
/* 179 */       m.put("province", province);
/*     */     }
/* 181 */     if (unidadEjecutora != null) {
/* 182 */       m.put("unidadEjecutora", unidadEjecutora);
/*     */     }
/* 184 */     if (cui != null) {
/* 185 */       m.put("cui", cui);
/*     */     }
/* 187 */     if (snip != null) {
/* 188 */       m.put("snip", snip);
/*     */     }
/* 190 */     if (cadenaFuncional != null) {
/* 191 */       m.put("cadenaFuncional", cadenaFuncional);
/*     */     }
/* 193 */     if (diff != null) {
/* 194 */       m.put("diff", diff);
/*     */     }
/* 196 */     m.put("data", this.ejbFacade.load(from.intValue(), to.intValue(), null, m));
/* 197 */     return m;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @GET
/*     */   @Path("count")
/*     */   @Produces({"text/plain"})
/*     */   public String countREST() {
/*     */     try {
/* 210 */       URL url = new URL("https://ofi5.mef.gob.pe/inviertews/Dashboard/traeListaInversionesCODIGO/2059284");
/* 211 */       HttpsURLConnection con = (HttpsURLConnection)url.openConnection();
/* 212 */       con.setRequestMethod("GET");
/*     */       
/* 214 */       int status = con.getResponseCode();
/* 215 */       BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
/*     */       
/* 217 */       StringBuffer content = new StringBuffer(); String inputLine;
/* 218 */       while ((inputLine = in.readLine()) != null) {
/* 219 */         content.append(inputLine);
/*     */       }
/* 221 */       in.close();
/* 222 */       con.disconnect();
/* 223 */       System.out.println("Response status: " + status);
/* 224 */       System.out.println(content.toString());
/* 225 */     } catch (Exception e) {
/* 226 */       e.printStackTrace();
/*     */     } 
/* 228 */     return String.valueOf(count());
/*     */   }
/*     */   
/* 231 */   private Client client = ClientBuilder.newClient();
/*     */ 
/*     */ 
/*     */   
/*     */   @POST
/*     */   @Path("import/{fileName}")
/*     */   @Produces({"application/json;charset=UTF-8"})
/*     */   public Object importFile(@PathParam("fileName") String fileName) throws IOException {
/* 239 */     InputStream is2 = (InputStream)this.client.target("http://localhost:" + X.getRequest().getLocalPort() + "/xls/api/jao/" + fileName).request().post(Entity.text(""), InputStream.class);
/* 240 */     return this.ejbFacade.importFile(new File(File.createTempFile("temp-file-name", ".tmp").getParentFile(), fileName));
/*     */   }
/*     */   
/*     */   @POST
/*     */   @Path("coordinates")
/*     */   @Consumes({"application/json;charset=UTF-8"})
/*     */   public Object editCoordinates(List<Project> entityList) {
/* 247 */     for (Project entity : entityList) {
/* 248 */       Project i = this.ejbFacade.find(entity.getId());
/* 249 */       i.setLat(entity.getLat());
/* 250 */       i.setLon(entity.getLon());
/* 251 */       this.ejbFacade.edit(i);
/*     */     } 
/* 253 */     return entityList;
/*     */   }
/*     */ 
/*     */   
/*     */   @GET
/*     */   @Path("export")
/*     */   @Produces({"application/octet-stream"})
/*     */   public Response exportFile() throws IOException {
/* 261 */     String fileName = "data.jao";
/* 262 */     List<Object[]> data = new ArrayList();
/* 263 */     List<Object[]> columns = new ArrayList();
/* 264 */     columns.add(new Object[] { "o.cui", "o.description", "o.province", "o.snip", "o.infobras", "o.cadenaFuncional" });
/*     */ 
/*     */     
/* 267 */     data.add(new Object[] { { "CUI", 
/* 268 */             Integer.valueOf(50) }, { "DESCRIPCION", 
/* 269 */             Integer.valueOf(200) }, { "PROVINCIA/DISTRITO", 
/* 270 */             Integer.valueOf(100) }, { "SNIP", 
/* 271 */             Integer.valueOf(80) }, { "INFOBRAS", 
/* 272 */             Integer.valueOf(80) }, "CADENA_FUNCIONAL", "UNIDAD_FORMULADORA", "UNIDAD EVALUADORA", "CONTRATISTA", "RUC", "PROVEEDOR", "PIA", "PIM", "DEVENGADO ACUMULADO", "SITUACION INVERSION", "AVANCE PROGRAMADO", "AVANCE FISICO", "COMENTARIOS" });
/*     */ 
/*     */ 
/*     */     
/* 276 */     for (Project p : this.ejbFacade.load(0, 0, null, (Map)new XMap(new Object[] { "columns", columns }))) {
/* 277 */       data.add(new Object[] { p
/* 278 */             .getCui(), p
/* 279 */             .getDescription(), p
/* 280 */             .getProvince(), p
/* 281 */             .getSnip(), p
/* 282 */             .getInfobras(), p
/* 283 */             .getCadenaFuncional(), p
/* 284 */             .getUnidadFormuladora(), p
/* 285 */             .getUnidadEvaluadora(), p
/* 286 */             .getContratista(), p
/* 287 */             .getRuc(), p
/* 288 */             .getProvider(), p
/* 289 */             .getPia(), p
/* 290 */             .getPim(), p
/* 291 */             .getDevengadoAcumulado(), p
/* 292 */             .getInvestmentSituation(), p
/* 293 */             .getScheduledAdvance(), p
/* 294 */             .getPhysicalAdvance(), p
/* 295 */             .getComment() });
/*     */     } 
/*     */     
/* 298 */     XFile.saveObject((new File(File.createTempFile("temp-file-name", ".tmp").getParentFile(), fileName)).getAbsolutePath(), data, new Object[0]);
/*     */ 
/*     */     
/* 301 */     String fileName2 = (String)this.client.target("http://localhost:" + X.getRequest().getLocalPort() + "/xls/api/export/" + fileName).request().post(Entity.text(""), String.class);
/* 302 */     return Response.ok(new Object(this, fileName2), "application/octet-stream")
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
/* 323 */       .header("content-disposition", "attachment; filename = " + fileName2)
/* 324 */       .build();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @GET
/*     */   @Path("project-infrastructura-position-list")
/*     */   @Produces({"application/json;charset=UTF-8"})
/*     */   public List getProjectInfrastructuraPositionList(@QueryParam("query") String query, @QueryParam("cadenaFuncional") String cadenaFuncional, @QueryParam("reactivated") String reactivated) {
/* 335 */     return this.ejbFacade.getProjectInfrastructuraPositionList(query, cadenaFuncional, reactivated);
/*     */   }
/*     */   
/*     */   @GET
/*     */   @Path("project-summary-list")
/*     */   @Produces({"application/json;charset=UTF-8"})
/*     */   public List getSummaryList(@QueryParam("groups") String groups) {
/* 342 */     return this.ejbFacade.getProjectSummaryList((Map)new XMap(new Object[] { "groups", groups }));
/*     */   }
/*     */   
/*     */   @GET
/*     */   @Path("random")
/*     */   @Produces({"application/json;charset=UTF-8"})
/*     */   public List random() {
/* 349 */     return this.ejbFacade.random();
/*     */   }
/*     */   
/*     */   @GET
/*     */   @Path("sync")
/*     */   @Produces({"application/json;charset=UTF-8"})
/*     */   public Object sync(@QueryParam("code") String code, @QueryParam("option") Integer option) {
/* 356 */     Client client = ClientBuilder.newClient();
/* 357 */     if (XUtil.intValue(option) == 2)
/* 358 */       return client.target("https://ofi5.mef.gob.pe/ssi/wsSosem.asmx/ListarInfoSiaf")
/* 359 */         .request()
/* 360 */         .post(Entity.json(new XMap(new Object[] { "flagSnip", Boolean.valueOf(false), "codigo", code }, )), Map.class); 
/* 361 */     if (XUtil.intValue(option) == 1) {
/* 362 */       return client.target("https://ofi5.mef.gob.pe/ssi/wsSosem.asmx/ListarInfoObras")
/* 363 */         .request()
/* 364 */         .post(Entity.json(new XMap(new Object[] { "codigo", code }, )), Map.class);
/*     */     }
/*     */     
/* 367 */     return client.target("https://ofi5.mef.gob.pe/ssi/wsSosem.asmx/ListarInfoSnip")
/* 368 */       .request()
/* 369 */       .post(Entity.json(new XMap(new Object[] { "flagSnip", Boolean.valueOf(false), "codigo", code }, )), Map.class);
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/project_web_admin.war!/WEB-INF/classes/gob/regionancash/project/rest/ProjectFacadeREST.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */