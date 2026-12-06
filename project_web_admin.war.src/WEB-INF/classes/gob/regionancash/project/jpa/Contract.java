/*     */ package WEB-INF.classes.gob.regionancash.project.jpa;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.Date;
/*     */ import javax.persistence.Basic;
/*     */ import javax.persistence.Column;
/*     */ import javax.persistence.Entity;
/*     */ import javax.persistence.GeneratedValue;
/*     */ import javax.persistence.GenerationType;
/*     */ import javax.persistence.Id;
/*     */ import javax.persistence.Table;
/*     */ import javax.persistence.Temporal;
/*     */ import javax.persistence.TemporalType;
/*     */ import javax.validation.constraints.NotNull;
/*     */ import javax.validation.constraints.Size;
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
/*     */ @Entity
/*     */ @Table(name = "contract")
/*     */ public class Contract
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id")
/*     */   private Integer id;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Column(name = "people_id")
/*     */   private int peopleId;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Column(name = "fecha_ini")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechaIni;
/*     */   @Column(name = "fecha_fin")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechaFin;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Column(name = "company_id")
/*     */   private int companyId;
/*     */   @Column(name = "dependency_id")
/*     */   private Integer dependencyId;
/*     */   
/*     */   public Contract(Integer id) {
/*  66 */     this.id = id; } @Column(name = "position_id") private Integer positionId; @Size(max = 6) @Column(name = "province_id") private String provinceId; @Basic(optional = false) @NotNull @Column(name = "status") private boolean status; @Basic(optional = false) @NotNull @Column(name = "active") private boolean active; @Column(name = "employee_id")
/*     */   private Integer employeeId; @Size(max = 50)
/*     */   @Column(name = "dependency")
/*     */   private String dependency; @Column(name = "charge")
/*  70 */   private Boolean charge; public Contract() {} public Integer getId() { return this.id; }
/*     */ 
/*     */   
/*     */   public void setId(Integer id) {
/*  74 */     this.id = id;
/*     */   }
/*     */   
/*     */   public int getPeopleId() {
/*  78 */     return this.peopleId;
/*     */   }
/*     */   
/*     */   public void setPeopleId(int peopleId) {
/*  82 */     this.peopleId = peopleId;
/*     */   }
/*     */   
/*     */   public Date getFechaIni() {
/*  86 */     return this.fechaIni;
/*     */   }
/*     */   
/*     */   public void setFechaIni(Date fechaIni) {
/*  90 */     this.fechaIni = fechaIni;
/*     */   }
/*     */   
/*     */   public Date getFechaFin() {
/*  94 */     return this.fechaFin;
/*     */   }
/*     */   
/*     */   public void setFechaFin(Date fechaFin) {
/*  98 */     this.fechaFin = fechaFin;
/*     */   }
/*     */   
/*     */   public int getCompanyId() {
/* 102 */     return this.companyId;
/*     */   }
/*     */   
/*     */   public void setCompanyId(int companyId) {
/* 106 */     this.companyId = companyId;
/*     */   }
/*     */   
/*     */   public Integer getDependencyId() {
/* 110 */     return this.dependencyId;
/*     */   }
/*     */   
/*     */   public void setDependencyId(Integer dependencyId) {
/* 114 */     this.dependencyId = dependencyId;
/*     */   }
/*     */   
/*     */   public Integer getPositionId() {
/* 118 */     return this.positionId;
/*     */   }
/*     */   
/*     */   public void setPositionId(Integer positionId) {
/* 122 */     this.positionId = positionId;
/*     */   }
/*     */   
/*     */   public boolean isActive() {
/* 126 */     return this.active;
/*     */   }
/*     */   
/*     */   public void setActive(boolean active) {
/* 130 */     this.active = active;
/*     */   }
/*     */   
/*     */   public String getProvinceId() {
/* 134 */     return this.provinceId;
/*     */   }
/*     */   
/*     */   public void setProvinceId(String provinceId) {
/* 138 */     this.provinceId = provinceId;
/*     */   }
/*     */   
/*     */   public boolean getStatus() {
/* 142 */     return this.status;
/*     */   }
/*     */   
/*     */   public void setStatus(boolean status) {
/* 146 */     this.status = status;
/*     */   }
/*     */   
/*     */   public Integer getEmployeeId() {
/* 150 */     return this.employeeId;
/*     */   }
/*     */   
/*     */   public void setEmployeeId(Integer employeeId) {
/* 154 */     this.employeeId = employeeId;
/*     */   }
/*     */   
/*     */   public String getDependency() {
/* 158 */     return this.dependency;
/*     */   }
/*     */   
/*     */   public void setDependency(String dependency) {
/* 162 */     this.dependency = dependency;
/*     */   }
/*     */   
/*     */   public Boolean getCharge() {
/* 166 */     return this.charge;
/*     */   }
/*     */   
/*     */   public void setCharge(Boolean charge) {
/* 170 */     this.charge = charge;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 175 */     int hash = 0;
/* 176 */     hash += (this.id != null) ? this.id.hashCode() : 0;
/* 177 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 183 */     if (!(object instanceof gob.regionancash.project.jpa.Contract)) {
/* 184 */       return false;
/*     */     }
/* 186 */     gob.regionancash.project.jpa.Contract other = (gob.regionancash.project.jpa.Contract)object;
/* 187 */     if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
/* 188 */       return false;
/*     */     }
/* 190 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 195 */     return "gob.regionancash.rh.jpa.Contract[ id=" + this.id + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/project_web_admin.war!/WEB-INF/classes/gob/regionancash/project/jpa/Contract.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */