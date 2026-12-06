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
/*     */ import javax.persistence.Transient;
/*     */ import javax.validation.constraints.NotNull;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "project_executed")
/*     */ public class ProjectExecuted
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
/*     */   @Column(name = "project_id")
/*     */   private int projectId;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Column(name = "detail_id")
/*     */   private int detailId;
/*     */   @Column(name = "days")
/*     */   private Integer days;
/*     */   @Column(name = "end_date")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date endDate;
/*     */   @Column(name = "quantity")
/*     */   private Double quantity;
/*     */   @Column(name = "progress")
/*     */   private Double progress;
/*     */   @Column(name = "budget")
/*     */   private Double budget;
/*     */   @Column(name = "status")
/*     */   private Boolean status;
/*     */   @Column(name = "registered")
/*     */   @Temporal(TemporalType.TIMESTAMP)
/*     */   private Date registered;
/*     */   @Column(name = "people_id")
/*     */   private Integer peopleId;
/*     */   @Column(name = "scheduled_advance")
/*     */   private Float scheduledAdvance;
/*     */   @Transient
/*     */   private Object ext;
/*     */   
/*     */   public Object getExt() {
/*  63 */     return this.ext;
/*     */   }
/*     */   
/*     */   public void setExt(Object ext) {
/*  67 */     this.ext = ext;
/*     */   }
/*     */   
/*     */   public Float getScheduledAdvance() {
/*  71 */     return this.scheduledAdvance;
/*     */   }
/*     */   
/*     */   public void setScheduledAdvance(Float scheduledAdvance) {
/*  75 */     this.scheduledAdvance = scheduledAdvance;
/*     */   }
/*     */ 
/*     */   
/*     */   public ProjectExecuted() {}
/*     */   
/*     */   public ProjectExecuted(Integer id) {
/*  82 */     this.id = id;
/*     */   }
/*     */   
/*     */   public ProjectExecuted(Integer id, int projectId, int detailId) {
/*  86 */     this.id = id;
/*  87 */     this.projectId = projectId;
/*  88 */     this.detailId = detailId;
/*     */   }
/*     */   
/*     */   public Integer getId() {
/*  92 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(Integer id) {
/*  96 */     this.id = id;
/*     */   }
/*     */   
/*     */   public int getProjectId() {
/* 100 */     return this.projectId;
/*     */   }
/*     */   
/*     */   public void setProjectId(int projectId) {
/* 104 */     this.projectId = projectId;
/*     */   }
/*     */   
/*     */   public int getDetailId() {
/* 108 */     return this.detailId;
/*     */   }
/*     */   
/*     */   public void setDetailId(int detailId) {
/* 112 */     this.detailId = detailId;
/*     */   }
/*     */   
/*     */   public Integer getDays() {
/* 116 */     return this.days;
/*     */   }
/*     */   
/*     */   public void setDays(Integer days) {
/* 120 */     this.days = days;
/*     */   }
/*     */   
/*     */   public Date getEndDate() {
/* 124 */     return this.endDate;
/*     */   }
/*     */   
/*     */   public void setEndDate(Date endDate) {
/* 128 */     this.endDate = endDate;
/*     */   }
/*     */   
/*     */   public Double getQuantity() {
/* 132 */     return this.quantity;
/*     */   }
/*     */   
/*     */   public void setQuantity(Double quantity) {
/* 136 */     this.quantity = quantity;
/*     */   }
/*     */   
/*     */   public Double getProgress() {
/* 140 */     return this.progress;
/*     */   }
/*     */   
/*     */   public void setProgress(Double progress) {
/* 144 */     this.progress = progress;
/*     */   }
/*     */   
/*     */   public Double getBudget() {
/* 148 */     return this.budget;
/*     */   }
/*     */   
/*     */   public void setBudget(Double budget) {
/* 152 */     this.budget = budget;
/*     */   }
/*     */   
/*     */   public Boolean getStatus() {
/* 156 */     return this.status;
/*     */   }
/*     */   
/*     */   public void setStatus(Boolean status) {
/* 160 */     this.status = status;
/*     */   }
/*     */   
/*     */   public Date getRegistered() {
/* 164 */     return this.registered;
/*     */   }
/*     */   
/*     */   public void setRegistered(Date registered) {
/* 168 */     this.registered = registered;
/*     */   }
/*     */   
/*     */   public Integer getPeopleId() {
/* 172 */     return this.peopleId;
/*     */   }
/*     */   
/*     */   public void setPeopleId(Integer peopleId) {
/* 176 */     this.peopleId = peopleId;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 181 */     int hash = 0;
/* 182 */     hash += (this.id != null) ? this.id.hashCode() : 0;
/* 183 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 189 */     if (!(object instanceof gob.regionancash.project.jpa.ProjectExecuted)) {
/* 190 */       return false;
/*     */     }
/* 192 */     gob.regionancash.project.jpa.ProjectExecuted other = (gob.regionancash.project.jpa.ProjectExecuted)object;
/* 193 */     if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
/* 194 */       return false;
/*     */     }
/* 196 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 201 */     return "gob.regionancash.infrastructure.jpa.ProjectExecuted[ id=" + this.id + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/project_web_admin.war!/WEB-INF/classes/gob/regionancash/project/jpa/ProjectExecuted.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */