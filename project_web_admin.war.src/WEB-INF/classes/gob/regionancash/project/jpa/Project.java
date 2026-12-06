/*     */ package WEB-INF.classes.gob.regionancash.project.jpa;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.Date;
/*     */ import javax.persistence.Column;
/*     */ import javax.persistence.Entity;
/*     */ import javax.persistence.GeneratedValue;
/*     */ import javax.persistence.GenerationType;
/*     */ import javax.persistence.Id;
/*     */ import javax.persistence.Table;
/*     */ import javax.persistence.Temporal;
/*     */ import javax.persistence.TemporalType;
/*     */ import javax.persistence.Transient;
/*     */ import javax.validation.constraints.Size;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "prj_project")
/*     */ public class Project
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Column(name = "id")
/*     */   private Integer id;
/*     */   @Size(max = 50)
/*     */   @Column(name = "estatus_seace")
/*     */   private String estadoProceso;
/*     */   @Size(max = 50)
/*     */   @Column(name = "estado_inversion")
/*     */   private String estadoInversion;
/*     */   @Size(max = 255)
/*     */   @Column(name = "unidad_ejecutora")
/*     */   private String unidadEjecutora;
/*     */   @Column(name = "cui")
/*     */   private Integer cui;
/*     */   @Size(max = 255)
/*     */   @Column(name = "province")
/*     */   private String province;
/*     */   @Column(name = "district")
/*     */   private String district;
/*     */   @Column(name = "snip")
/*     */   private Integer snip;
/*     */   @Column(name = "infobras")
/*     */   private Integer infobras;
/*     */   @Column(name = "sisgedo")
/*     */   private Integer sisgedo;
/*     */   @Column(name = "infobras_code")
/*     */   private String infobrasCode;
/*     */   @Column(name = "cadena_productiva")
/*     */   private String cadenaProductiva;
/*     */   @Column(name = "category")
/*     */   private String categoria;
/*     */   @Size(max = 350)
/*     */   @Column(name = "description")
/*     */   private String description;
/*     */   @Size(max = 255)
/*     */   @Column(name = "rubro_financiamiento")
/*     */   private String rubroFinanciamiento;
/*     */   @Size(max = 100)
/*     */   @Column(name = "cadena_funcional")
/*     */   private String cadenaFuncional;
/*     */   @Size(max = 255)
/*     */   @Column(name = "unidad_formuladora")
/*     */   private String unidadFormuladora;
/*     */   @Size(max = 255)
/*     */   @Column(name = "unidad_evaluadora")
/*     */   private String unidadEvaluadora;
/*     */   @Size(max = 255)
/*     */   @Column(name = "executing_contractor")
/*     */   private String contratista;
/*     */   @Size(max = 40)
/*     */   @Column(name = "ruc")
/*     */   private String ruc;
/*     */   @Column(name = "activity_id")
/*     */   private Integer activityId;
/*     */   @Column(name = "run_id")
/*     */   private Integer dispatchId;
/*     */   @Size(max = 255)
/*     */   @Column(name = "tipo_proceso")
/*     */   private String tipoProceso;
/*     */   @Size(max = 255)
/*     */   @Column(name = "provider")
/*     */   private String provider;
/*     */   @Size(max = 255)
/*     */   @Column(name = "contract")
/*     */   private String contract;
/*     */   @Column(name = "limit_date")
/*     */   private Integer limitDate;
/*     */   @Column(name = "execution_time")
/*     */   private String plazoEjecucion;
/*     */   @Column(name = "star_date")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date startDate;
/*     */   @Column(name = "end_date")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date endDate;
/*     */   @Column(name = "actual_reactivation_date")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date actualReactivationDate;
/*     */   @Column(name = "announcement_date")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date announcementDate;
/*     */   @Column(name = "file_amount")
/*     */   private Double fileAmount;
/*     */   @Column(name = "execution_amount")
/*     */   private Double montoEjecucionObra;
/*     */   @Size(max = 255)
/*     */   private String extension;
/*     */   @Size(max = 255)
/*     */   @Column(name = "modalidad_ejecucion")
/*     */   private String modalidadEjecucion;
/*     */   @Size(max = 255)
/*     */   @Column(name = "supervising_contractor")
/*     */   private String supervicion;
/*     */   @Column(name = "supervision_amount")
/*     */   private Double supervisionAmount;
/*     */   @Size(max = 100)
/*     */   @Column(name = "tipo_inversion")
/*     */   private String tipoInversion;
/*     */   @Size(max = 255)
/*     */   @Column(name = "resident")
/*     */   private String residente;
/*     */   @Size(max = 255)
/*     */   @Column(name = "coordinator")
/*     */   private String coordinadorObra;
/*     */   @Size(max = 255)
/*     */   @Column(name = "monto_valorizado")
/*     */   private String montoValorizado;
/*     */   @Size(max = 255)
/*     */   @Column(name = "saldo_valorizar")
/*     */   private String saldoValorizar;
/*     */   @Size(max = 255)
/*     */   @Column(name = "responsable")
/*     */   private String responsable;
/*     */   @Size(max = 600)
/*     */   @Column(name = "investment_situation")
/*     */   private String investmentSituation;
/*     */   @Column(name = "physical_advance")
/*     */   private Double physicalAdvance;
/*     */   @Column(name = "physical_advance_date")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date physicalAdvanceDate;
/*     */   @Column(name = "scheduled_advance")
/*     */   private Double scheduledAdvance;
/*     */   @Column(name = "infobras_pim")
/*     */   private Double infobrasPim;
/*     */   @Column(name = "updated_cost")
/*     */   private Double updatedCost;
/*     */   @Column(name = "devengado_acumulado")
/*     */   private Double devengadoAcumulado;
/*     */   @Column(name = "accrual_balance")
/*     */   private Double saldoDevengar;
/*     */   @Column(name = "pia")
/*     */   private Double pia;
/*     */   @Column(name = "pim")
/*     */   private Double pim;
/*     */   @Column(name = "certification")
/*     */   private Double certification;
/*     */   @Column(name = "accrued")
/*     */   private Double accrued;
/*     */   @Size(max = 600)
/*     */   @Column(name = "comment")
/*     */   private String comment;
/*     */   @Column(name = "m_01")
/*     */   private Double m01;
/*     */   @Column(name = "m_02")
/*     */   private Double m02;
/*     */   @Column(name = "m_03")
/*     */   private Double m03;
/*     */   @Column(name = "m_04")
/*     */   private Double m04;
/*     */   @Column(name = "m_05")
/*     */   private Double m05;
/*     */   @Column(name = "m_06")
/*     */   private Double m06;
/*     */   @Column(name = "m_07")
/*     */   private Double m07;
/*     */   @Column(name = "m_08")
/*     */   private Double m08;
/*     */   @Column(name = "m_09")
/*     */   private Double m09;
/*     */   @Column(name = "m_10")
/*     */   private Double m10;
/*     */   @Column(name = "m_11")
/*     */   private Double m11;
/*     */   @Column(name = "m_12")
/*     */   private Double m12;
/*     */   @Column(name = "total")
/*     */   private Double total;
/*     */   @Column(name = "current_progress")
/*     */   private Double currentProgress;
/*     */   @Transient
/*     */   private Object ext;
/*     */   @Column(name = "lat")
/*     */   private Double lat;
/*     */   @Column(name = "lon")
/*     */   private Double lon;
/*     */   @Column(name = "nid")
/*     */   private Integer nid;
/*     */   @Column(name = "canceled")
/*     */   private boolean canceled = false;
/*     */   @Column(name = "status")
/*     */   private String status;
/*     */   @Column(name = "infobras_status")
/*     */   private String infobrasStatus;
/*     */   @Column(name = "cofinanciamiento")
/*     */   private Double cofinanciamiento;
/*     */   @Column(name = "aporte_aeo")
/*     */   private Double aporteAeo;
/*     */   @Column(name = "notebook_type")
/*     */   private String notebookType;
/*     */   
/*     */   public String getNotebookType() {
/* 219 */     return this.notebookType;
/*     */   }
/*     */   
/*     */   public void setNotebookType(String notebookType) {
/* 223 */     this.notebookType = notebookType;
/*     */   }
/*     */   
/*     */   public String getStatus() {
/* 227 */     return this.status;
/*     */   }
/*     */   
/*     */   public void setStatus(String status) {
/* 231 */     this.status = status;
/*     */   }
/*     */   
/*     */   public Double getCofinanciamiento() {
/* 235 */     return this.cofinanciamiento;
/*     */   }
/*     */   
/*     */   public void setCofinanciamiento(Double cofinanciamiento) {
/* 239 */     this.cofinanciamiento = cofinanciamiento;
/*     */   }
/*     */   
/*     */   public Double getAporteAeo() {
/* 243 */     return this.aporteAeo;
/*     */   }
/*     */   
/*     */   public void setAporteAeo(Double aporteAeo) {
/* 247 */     this.aporteAeo = aporteAeo;
/*     */   }
/*     */   
/*     */   public Integer getNid() {
/* 251 */     return this.nid;
/*     */   }
/*     */   
/*     */   public void setNid(Integer nid) {
/* 255 */     this.nid = nid;
/*     */   }
/*     */   
/*     */   public String getInfobrasStatus() {
/* 259 */     return this.infobrasStatus;
/*     */   }
/*     */   
/*     */   public void setInfobrasStatus(String infobrasStatus) {
/* 263 */     this.infobrasStatus = infobrasStatus;
/*     */   }
/*     */   
/*     */   public Object getExt() {
/* 267 */     return this.ext;
/*     */   }
/*     */   
/*     */   public void setExt(Object ext) {
/* 271 */     this.ext = ext;
/*     */   }
/*     */ 
/*     */   
/*     */   public Project() {}
/*     */   
/*     */   public Project(Integer id) {
/* 278 */     this.id = id;
/*     */   }
/*     */   
/*     */   public Date getPhysicalAdvanceDate() {
/* 282 */     return this.physicalAdvanceDate;
/*     */   }
/*     */   
/*     */   public void setPhysicalAdvanceDate(Date physicalAdvanceDate) {
/* 286 */     this.physicalAdvanceDate = physicalAdvanceDate;
/*     */   }
/*     */   
/*     */   public Integer getId() {
/* 290 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(Integer id) {
/* 294 */     this.id = id;
/*     */   }
/*     */   
/*     */   public Integer getSisgedo() {
/* 298 */     return this.sisgedo;
/*     */   }
/*     */   
/*     */   public void setSisgedo(Integer sisgedo) {
/* 302 */     this.sisgedo = sisgedo;
/*     */   }
/*     */   
/*     */   public String getPlazoEjecucion() {
/* 306 */     return this.plazoEjecucion;
/*     */   }
/*     */   
/*     */   public Double getLat() {
/* 310 */     return this.lat;
/*     */   }
/*     */   
/*     */   public void setLat(Double lat) {
/* 314 */     this.lat = lat;
/*     */   }
/*     */   
/*     */   public Double getLon() {
/* 318 */     return this.lon;
/*     */   }
/*     */   
/*     */   public void setLon(Double lon) {
/* 322 */     this.lon = lon;
/*     */   }
/*     */   
/*     */   public void setPlazoEjecucion(String plazoEjecucion) {
/* 326 */     this.plazoEjecucion = plazoEjecucion;
/*     */   }
/*     */   
/*     */   public String getEstadoProceso() {
/* 330 */     return this.estadoProceso;
/*     */   }
/*     */   
/*     */   public void setEstadoProceso(String estatusSeace) {
/* 334 */     this.estadoProceso = estatusSeace;
/*     */   }
/*     */   
/*     */   public String getUnidadEjecutora() {
/* 338 */     return this.unidadEjecutora;
/*     */   }
/*     */   
/*     */   public void setUnidadEjecutora(String unidadEjecutora) {
/* 342 */     this.unidadEjecutora = unidadEjecutora;
/*     */   }
/*     */   
/*     */   public Integer getCui() {
/* 346 */     return this.cui;
/*     */   }
/*     */   
/*     */   public void setCui(Integer cui) {
/* 350 */     this.cui = cui;
/*     */   }
/*     */   
/*     */   public String getProvince() {
/* 354 */     return this.province;
/*     */   }
/*     */   
/*     */   public void setProvince(String province) {
/* 358 */     this.province = province;
/*     */   }
/*     */   
/*     */   public boolean getCanceled() {
/* 362 */     return this.canceled;
/*     */   }
/*     */   
/*     */   public void setCanceled(boolean canceled) {
/* 366 */     this.canceled = canceled;
/*     */   }
/*     */   
/*     */   public Integer getSnip() {
/* 370 */     return this.snip;
/*     */   }
/*     */   
/*     */   public void setSnip(Integer snip) {
/* 374 */     this.snip = snip;
/*     */   }
/*     */   
/*     */   public String getDistrict() {
/* 378 */     return this.district;
/*     */   }
/*     */   
/*     */   public void setDistrict(String district) {
/* 382 */     this.district = district;
/*     */   }
/*     */   
/*     */   public String getCadenaProductiva() {
/* 386 */     return this.cadenaProductiva;
/*     */   }
/*     */   
/*     */   public void setCadenaProductiva(String cadenaProductiva) {
/* 390 */     this.cadenaProductiva = cadenaProductiva;
/*     */   }
/*     */   
/*     */   public String getCategoria() {
/* 394 */     return this.categoria;
/*     */   }
/*     */   
/*     */   public void setCategoria(String categoria) {
/* 398 */     this.categoria = categoria;
/*     */   }
/*     */   
/*     */   public Integer getInfobras() {
/* 402 */     return this.infobras;
/*     */   }
/*     */   
/*     */   public void setInfobras(Integer infobras) {
/* 406 */     this.infobras = infobras;
/*     */   }
/*     */   
/*     */   public String getDescription() {
/* 410 */     return this.description;
/*     */   }
/*     */   
/*     */   public void setDescription(String description) {
/* 414 */     this.description = description;
/*     */   }
/*     */   
/*     */   public String getRubroFinanciamiento() {
/* 418 */     return this.rubroFinanciamiento;
/*     */   }
/*     */   
/*     */   public void setRubroFinanciamiento(String rubroFinanciamiento) {
/* 422 */     this.rubroFinanciamiento = rubroFinanciamiento;
/*     */   }
/*     */   
/*     */   public String getCadenaFuncional() {
/* 426 */     return this.cadenaFuncional;
/*     */   }
/*     */   
/*     */   public void setCadenaFuncional(String cadenaFuncional) {
/* 430 */     this.cadenaFuncional = cadenaFuncional;
/*     */   }
/*     */   
/*     */   public String getUnidadFormuladora() {
/* 434 */     return this.unidadFormuladora;
/*     */   }
/*     */   
/*     */   public void setUnidadFormuladora(String unidadFormuladora) {
/* 438 */     this.unidadFormuladora = unidadFormuladora;
/*     */   }
/*     */   
/*     */   public String getUnidadEvaluadora() {
/* 442 */     return this.unidadEvaluadora;
/*     */   }
/*     */   
/*     */   public void setUnidadEvaluadora(String unidadEvaluadora) {
/* 446 */     this.unidadEvaluadora = unidadEvaluadora;
/*     */   }
/*     */   
/*     */   public String getContratista() {
/* 450 */     return this.contratista;
/*     */   }
/*     */   
/*     */   public void setContratista(String contratista) {
/* 454 */     this.contratista = contratista;
/*     */   }
/*     */   
/*     */   public String getRuc() {
/* 458 */     return this.ruc;
/*     */   }
/*     */   
/*     */   public void setRuc(String ruc) {
/* 462 */     this.ruc = ruc;
/*     */   }
/*     */   
/*     */   public String getTipoProceso() {
/* 466 */     return this.tipoProceso;
/*     */   }
/*     */   
/*     */   public void setTipoProceso(String tipoProceso) {
/* 470 */     this.tipoProceso = tipoProceso;
/*     */   }
/*     */   
/*     */   public String getProvider() {
/* 474 */     return this.provider;
/*     */   }
/*     */   
/*     */   public void setProvider(String provider) {
/* 478 */     this.provider = provider;
/*     */   }
/*     */   
/*     */   public String getContract() {
/* 482 */     return this.contract;
/*     */   }
/*     */   
/*     */   public void setContract(String contract) {
/* 486 */     this.contract = contract;
/*     */   }
/*     */   
/*     */   public Integer getLimitDate() {
/* 490 */     return this.limitDate;
/*     */   }
/*     */   
/*     */   public void setLimitDate(Integer limitDate) {
/* 494 */     this.limitDate = limitDate;
/*     */   }
/*     */   
/*     */   public Date getStartDate() {
/* 498 */     return this.startDate;
/*     */   }
/*     */   
/*     */   public void setStartDate(Date starDate) {
/* 502 */     this.startDate = starDate;
/*     */   }
/*     */   
/*     */   public Date getEndDate() {
/* 506 */     return this.endDate;
/*     */   }
/*     */   
/*     */   public void setEndDate(Date endDate) {
/* 510 */     this.endDate = endDate;
/*     */   }
/*     */   
/*     */   public Date getAnnouncementDate() {
/* 514 */     return this.announcementDate;
/*     */   }
/*     */   
/*     */   public void setAnnouncementDate(Date announcementDate) {
/* 518 */     this.announcementDate = announcementDate;
/*     */   }
/*     */   
/*     */   public Double getFileAmount() {
/* 522 */     return this.fileAmount;
/*     */   }
/*     */   
/*     */   public void setFileAmount(Double fileAmount) {
/* 526 */     this.fileAmount = fileAmount;
/*     */   }
/*     */   
/*     */   public Double getSupervisionAmount() {
/* 530 */     return this.supervisionAmount;
/*     */   }
/*     */   
/*     */   public void setSupervisionAmount(Double supervisionAmount) {
/* 534 */     this.supervisionAmount = supervisionAmount;
/*     */   }
/*     */   
/*     */   public Double getMontoEjecucionObra() {
/* 538 */     return this.montoEjecucionObra;
/*     */   }
/*     */   
/*     */   public void setMontoEjecucionObra(Double montoEjecucionObra) {
/* 542 */     this.montoEjecucionObra = montoEjecucionObra;
/*     */   }
/*     */   
/*     */   public String getExtension() {
/* 546 */     return this.extension;
/*     */   }
/*     */   
/*     */   public void setExtension(String extension) {
/* 550 */     this.extension = extension;
/*     */   }
/*     */   
/*     */   public String getInfobrasCode() {
/* 554 */     return this.infobrasCode;
/*     */   }
/*     */   
/*     */   public void setInfobrasCode(String infobrasCode) {
/* 558 */     this.infobrasCode = infobrasCode;
/*     */   }
/*     */   
/*     */   public String getModalidadEjecucion() {
/* 562 */     return this.modalidadEjecucion;
/*     */   }
/*     */   
/*     */   public void setModalidadEjecucion(String modalidadEjecucion) {
/* 566 */     this.modalidadEjecucion = modalidadEjecucion;
/*     */   }
/*     */   
/*     */   public String getEstadoInversion() {
/* 570 */     return this.estadoInversion;
/*     */   }
/*     */   
/*     */   public void setEstadoInversion(String estadoInversion) {
/* 574 */     this.estadoInversion = estadoInversion;
/*     */   }
/*     */   
/*     */   public String getSupervicion() {
/* 578 */     return this.supervicion;
/*     */   }
/*     */   
/*     */   public void setSupervicion(String supervicion) {
/* 582 */     this.supervicion = supervicion;
/*     */   }
/*     */   
/*     */   public String getResidente() {
/* 586 */     return this.residente;
/*     */   }
/*     */   
/*     */   public void setResidente(String residente) {
/* 590 */     this.residente = residente;
/*     */   }
/*     */   
/*     */   public String getCoordinadorObra() {
/* 594 */     return this.coordinadorObra;
/*     */   }
/*     */   
/*     */   public void setCoordinadorObra(String coordinadorObra) {
/* 598 */     this.coordinadorObra = coordinadorObra;
/*     */   }
/*     */   
/*     */   public String getMontoValorizado() {
/* 602 */     return this.montoValorizado;
/*     */   }
/*     */   
/*     */   public void setMontoValorizado(String montoValorizado) {
/* 606 */     this.montoValorizado = montoValorizado;
/*     */   }
/*     */   
/*     */   public String getSaldoValorizar() {
/* 610 */     return this.saldoValorizar;
/*     */   }
/*     */   
/*     */   public void setSaldoValorizar(String saldoValorizar) {
/* 614 */     this.saldoValorizar = saldoValorizar;
/*     */   }
/*     */   
/*     */   public String getResponsable() {
/* 618 */     return this.responsable;
/*     */   }
/*     */   
/*     */   public void setResponsable(String responsable) {
/* 622 */     this.responsable = responsable;
/*     */   }
/*     */   
/*     */   public Integer getActivityId() {
/* 626 */     return this.activityId;
/*     */   }
/*     */   
/*     */   public void setActivityId(Integer activityId) {
/* 630 */     this.activityId = activityId;
/*     */   }
/*     */   
/*     */   public Integer getDispatchId() {
/* 634 */     return this.dispatchId;
/*     */   }
/*     */   
/*     */   public void setDispatchId(Integer dispatchId) {
/* 638 */     this.dispatchId = dispatchId;
/*     */   }
/*     */   
/*     */   public String getInvestmentSituation() {
/* 642 */     return this.investmentSituation;
/*     */   }
/*     */   
/*     */   public void setInvestmentSituation(String investmentSituation) {
/* 646 */     this.investmentSituation = investmentSituation;
/*     */   }
/*     */   
/*     */   public Double getPhysicalAdvance() {
/* 650 */     return this.physicalAdvance;
/*     */   }
/*     */   
/*     */   public void setPhysicalAdvance(Double physicalAdvance) {
/* 654 */     this.physicalAdvance = physicalAdvance;
/*     */   }
/*     */   
/*     */   public Double getScheduledAdvance() {
/* 658 */     return this.scheduledAdvance;
/*     */   }
/*     */   
/*     */   public void setScheduledAdvance(Double scheduledAdvance) {
/* 662 */     this.scheduledAdvance = scheduledAdvance;
/*     */   }
/*     */   
/*     */   public Double getInfobrasPim() {
/* 666 */     return this.infobrasPim;
/*     */   }
/*     */   
/*     */   public String getTipoInversion() {
/* 670 */     return this.tipoInversion;
/*     */   }
/*     */   
/*     */   public void setTipoInversion(String tipoInversion) {
/* 674 */     this.tipoInversion = tipoInversion;
/*     */   }
/*     */   
/*     */   public void setInfobrasPim(Double infobrasPim) {
/* 678 */     this.infobrasPim = infobrasPim;
/*     */   }
/*     */   
/*     */   public Double getUpdatedCost() {
/* 682 */     return this.updatedCost;
/*     */   }
/*     */   
/*     */   public void setUpdatedCost(Double updatedCost) {
/* 686 */     this.updatedCost = updatedCost;
/*     */   }
/*     */   
/*     */   public Double getDevengadoAcumulado() {
/* 690 */     return this.devengadoAcumulado;
/*     */   }
/*     */   
/*     */   public void setDevengadoAcumulado(Double devengadoAcumulado) {
/* 694 */     this.devengadoAcumulado = devengadoAcumulado;
/*     */   }
/*     */   
/*     */   public Double getSaldoDevengar() {
/* 698 */     return this.saldoDevengar;
/*     */   }
/*     */   
/*     */   public void setSaldoDevengar(Double saldoDevengar) {
/* 702 */     this.saldoDevengar = saldoDevengar;
/*     */   }
/*     */   
/*     */   public Double getPia() {
/* 706 */     return this.pia;
/*     */   }
/*     */   
/*     */   public void setPia(Double pia) {
/* 710 */     this.pia = pia;
/*     */   }
/*     */   
/*     */   public Double getPim() {
/* 714 */     return this.pim;
/*     */   }
/*     */   
/*     */   public void setPim(Double pim) {
/* 718 */     this.pim = pim;
/*     */   }
/*     */   
/*     */   public Double getCertification() {
/* 722 */     return this.certification;
/*     */   }
/*     */   
/*     */   public void setCertification(Double certification) {
/* 726 */     this.certification = certification;
/*     */   }
/*     */   
/*     */   public Double getAccrued() {
/* 730 */     return this.accrued;
/*     */   }
/*     */   
/*     */   public void setAccrued(Double accrued) {
/* 734 */     this.accrued = accrued;
/*     */   }
/*     */   
/*     */   public String getComment() {
/* 738 */     return this.comment;
/*     */   }
/*     */   
/*     */   public void setComment(String comment) {
/* 742 */     this.comment = comment;
/*     */   }
/*     */   
/*     */   public Double getM01() {
/* 746 */     return this.m01;
/*     */   }
/*     */   
/*     */   public void setM01(Double m01) {
/* 750 */     this.m01 = m01;
/*     */   }
/*     */   
/*     */   public Double getM02() {
/* 754 */     return this.m02;
/*     */   }
/*     */   
/*     */   public void setM02(Double m02) {
/* 758 */     this.m02 = m02;
/*     */   }
/*     */   
/*     */   public Double getM03() {
/* 762 */     return this.m03;
/*     */   }
/*     */   
/*     */   public void setM03(Double m03) {
/* 766 */     this.m03 = m03;
/*     */   }
/*     */   
/*     */   public Double getM04() {
/* 770 */     return this.m04;
/*     */   }
/*     */   
/*     */   public void setM04(Double m04) {
/* 774 */     this.m04 = m04;
/*     */   }
/*     */   
/*     */   public Double getM05() {
/* 778 */     return this.m05;
/*     */   }
/*     */   
/*     */   public void setM05(Double m05) {
/* 782 */     this.m05 = m05;
/*     */   }
/*     */   
/*     */   public Double getM06() {
/* 786 */     return this.m06;
/*     */   }
/*     */   
/*     */   public void setM06(Double m06) {
/* 790 */     this.m06 = m06;
/*     */   }
/*     */   
/*     */   public Double getM07() {
/* 794 */     return this.m07;
/*     */   }
/*     */   
/*     */   public void setM07(Double m07) {
/* 798 */     this.m07 = m07;
/*     */   }
/*     */   
/*     */   public Double getM08() {
/* 802 */     return this.m08;
/*     */   }
/*     */   
/*     */   public void setM08(Double m08) {
/* 806 */     this.m08 = m08;
/*     */   }
/*     */   
/*     */   public Double getM09() {
/* 810 */     return this.m09;
/*     */   }
/*     */   
/*     */   public void setM09(Double m09) {
/* 814 */     this.m09 = m09;
/*     */   }
/*     */   
/*     */   public Double getM10() {
/* 818 */     return this.m10;
/*     */   }
/*     */   
/*     */   public void setM10(Double m10) {
/* 822 */     this.m10 = m10;
/*     */   }
/*     */   
/*     */   public Double getM11() {
/* 826 */     return this.m11;
/*     */   }
/*     */   
/*     */   public void setM11(Double m11) {
/* 830 */     this.m11 = m11;
/*     */   }
/*     */   
/*     */   public Double getM12() {
/* 834 */     return this.m12;
/*     */   }
/*     */   
/*     */   public void setM12(Double m12) {
/* 838 */     this.m12 = m12;
/*     */   }
/*     */   
/*     */   public Double getTotal() {
/* 842 */     return this.total;
/*     */   }
/*     */   
/*     */   public void setTotal(Double total) {
/* 846 */     this.total = total;
/*     */   }
/*     */   
/*     */   public Double getCurrentProgress() {
/* 850 */     return this.currentProgress;
/*     */   }
/*     */   
/*     */   public void setCurrentProgress(Double currentProgress) {
/* 854 */     this.currentProgress = currentProgress;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 859 */     int hash = 0;
/* 860 */     hash += (this.id != null) ? this.id.hashCode() : 0;
/* 861 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 867 */     if (!(object instanceof gob.regionancash.project.jpa.Project)) {
/* 868 */       return false;
/*     */     }
/* 870 */     gob.regionancash.project.jpa.Project other = (gob.regionancash.project.jpa.Project)object;
/* 871 */     if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
/* 872 */       return false;
/*     */     }
/* 874 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 879 */     return "gob.regionancash.gob.jpa.Project[ id=" + this.id + " ]";
/*     */   }
/*     */   
/*     */   public Date getActualReactivationDate() {
/* 883 */     return this.actualReactivationDate;
/*     */   }
/*     */   
/*     */   public void setActualReactivationDate(Date actualReactivationDate) {
/* 887 */     this.actualReactivationDate = actualReactivationDate;
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/project_web_admin.war!/WEB-INF/classes/gob/regionancash/project/jpa/Project.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */