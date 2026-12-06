/*     */ package WEB-INF.classes.gob.regionancash.project.dto;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.math.BigDecimal;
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
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "project_month")
/*     */ public class ProjectMonth
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id")
/*     */   private Integer id;
/*     */   @Column(name = "project_id")
/*     */   private Integer projectId;
/*     */   @Column(name = "month")
/*     */   private Integer month;
/*     */   @Column(name = "goal")
/*     */   private BigDecimal goal;
/*     */   @Column(name = "programmed")
/*     */   private BigDecimal programmed;
/*     */   @Column(name = "executed")
/*     */   private BigDecimal executed;
/*     */   @Column(name = "updated")
/*     */   @Temporal(TemporalType.TIMESTAMP)
/*     */   private Date updated;
/*     */   @Column(name = "user_")
/*     */   private Integer user;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Column(name = "canceled")
/*     */   private short canceled;
/*     */   
/*     */   public ProjectMonth() {}
/*     */   
/*     */   public ProjectMonth(Integer id) {
/*  52 */     this.id = id;
/*     */   }
/*     */   
/*     */   public ProjectMonth(Integer id, short canceled) {
/*  56 */     this.id = id;
/*  57 */     this.canceled = canceled;
/*     */   }
/*     */   
/*     */   public Integer getId() {
/*  61 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(Integer id) {
/*  65 */     this.id = id;
/*     */   }
/*     */   
/*     */   public Integer getProjectId() {
/*  69 */     return this.projectId;
/*     */   }
/*     */   
/*     */   public void setProjectId(Integer projectId) {
/*  73 */     this.projectId = projectId;
/*     */   }
/*     */   
/*     */   public Integer getMonth() {
/*  77 */     return this.month;
/*     */   }
/*     */   
/*     */   public void setMonth(Integer month) {
/*  81 */     this.month = month;
/*     */   }
/*     */   
/*     */   public BigDecimal getGoal() {
/*  85 */     return this.goal;
/*     */   }
/*     */   
/*     */   public void setGoal(BigDecimal goal) {
/*  89 */     this.goal = goal;
/*     */   }
/*     */   
/*     */   public BigDecimal getProgrammed() {
/*  93 */     return this.programmed;
/*     */   }
/*     */   
/*     */   public void setProgrammed(BigDecimal programmed) {
/*  97 */     this.programmed = programmed;
/*     */   }
/*     */   
/*     */   public BigDecimal getExecuted() {
/* 101 */     return this.executed;
/*     */   }
/*     */   
/*     */   public void setExecuted(BigDecimal executed) {
/* 105 */     this.executed = executed;
/*     */   }
/*     */   
/*     */   public Date getUpdated() {
/* 109 */     return this.updated;
/*     */   }
/*     */   
/*     */   public void setUpdated(Date updated) {
/* 113 */     this.updated = updated;
/*     */   }
/*     */   
/*     */   public Integer getUser() {
/* 117 */     return this.user;
/*     */   }
/*     */   
/*     */   public void setUser(Integer user) {
/* 121 */     this.user = user;
/*     */   }
/*     */   
/*     */   public short getCanceled() {
/* 125 */     return this.canceled;
/*     */   }
/*     */   
/*     */   public void setCanceled(short canceled) {
/* 129 */     this.canceled = canceled;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 134 */     int hash = 0;
/* 135 */     hash += (this.id != null) ? this.id.hashCode() : 0;
/* 136 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 142 */     if (!(object instanceof gob.regionancash.project.dto.ProjectMonth)) {
/* 143 */       return false;
/*     */     }
/* 145 */     gob.regionancash.project.dto.ProjectMonth other = (gob.regionancash.project.dto.ProjectMonth)object;
/* 146 */     if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
/* 147 */       return false;
/*     */     }
/* 149 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 154 */     return "gob.regionancash.project.jr.ProjectMonth[ id=" + this.id + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/project_web_admin.war!/WEB-INF/classes/gob/regionancash/project/dto/ProjectMonth.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */