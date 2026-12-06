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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "project_detail")
/*     */ public class ProjectDetail
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id")
/*     */   private Integer id;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "project_id")
/*     */   private int projectId;
/*     */   @Column(name = "parent_id")
/*     */   private Integer parentId;
/*     */   @Column(name = "description")
/*     */   private String description;
/*     */   @Column(name = "um")
/*     */   private String um;
/*     */   @Column(name = "start_date")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date startDate;
/*     */   @Column(name = "end_date")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date endDate;
/*     */   @Column(name = "executed_end_date")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date executedEndDate;
/*     */   @Column(name = "executed_start_date")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date executedStartDate;
/*     */   @Column(name = "budget")
/*     */   private Double budget;
/*     */   @Column(name = "executed_budget")
/*     */   private Double executedBudget;
/*     */   @Column(name = "quantity")
/*     */   private Double quantity;
/*     */   @Column(name = "type_id")
/*     */   private Integer typeId;
/*     */   @Column(name = "executed")
/*     */   private Boolean executed;
/*     */   @Transient
/*     */   private Object ext;
/*     */   
/*     */   public Date getExecutedStartDate() {
/*  65 */     return this.executedStartDate;
/*     */   }
/*     */   
/*     */   public void setExecutedStartDate(Date executedStartDate) {
/*  69 */     this.executedStartDate = executedStartDate;
/*     */   }
/*     */   
/*     */   public Double getExecutedBudget() {
/*  73 */     return this.executedBudget;
/*     */   }
/*     */   
/*     */   public void setExecutedBudget(Double executedBudget) {
/*  77 */     this.executedBudget = executedBudget;
/*     */   }
/*     */   
/*     */   public String getUm() {
/*  81 */     return this.um;
/*     */   }
/*     */   
/*     */   public void setUm(String um) {
/*  85 */     this.um = um;
/*     */   }
/*     */   
/*     */   public Date getExecutedEndDate() {
/*  89 */     return this.executedEndDate;
/*     */   }
/*     */   
/*     */   public void setExecutedEndDate(Date executedEndDate) {
/*  93 */     this.executedEndDate = executedEndDate;
/*     */   }
/*     */   
/*     */   public Double getQuantity() {
/*  97 */     return this.quantity;
/*     */   }
/*     */   
/*     */   public void setQuantity(Double quantity) {
/* 101 */     this.quantity = quantity;
/*     */   }
/*     */   
/*     */   public Object getExt() {
/* 105 */     return this.ext;
/*     */   }
/*     */   
/*     */   public void setExt(Object ext) {
/* 109 */     this.ext = ext;
/*     */   }
/*     */ 
/*     */   
/*     */   public ProjectDetail() {}
/*     */   
/*     */   public ProjectDetail(Integer id) {
/* 116 */     this.id = id;
/*     */   }
/*     */   
/*     */   public ProjectDetail(Integer id, int projectId) {
/* 120 */     this.id = id;
/* 121 */     this.projectId = projectId;
/*     */   }
/*     */   
/*     */   public Integer getId() {
/* 125 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(Integer id) {
/* 129 */     this.id = id;
/*     */   }
/*     */   
/*     */   public int getProjectId() {
/* 133 */     return this.projectId;
/*     */   }
/*     */   
/*     */   public void setProjectId(int projectId) {
/* 137 */     this.projectId = projectId;
/*     */   }
/*     */   
/*     */   public Integer getParentId() {
/* 141 */     return this.parentId;
/*     */   }
/*     */   
/*     */   public void setParentId(Integer parentId) {
/* 145 */     this.parentId = parentId;
/*     */   }
/*     */   
/*     */   public String getDescription() {
/* 149 */     return this.description;
/*     */   }
/*     */   
/*     */   public void setDescription(String description) {
/* 153 */     this.description = description;
/*     */   }
/*     */   
/*     */   public Date getStartDate() {
/* 157 */     return this.startDate;
/*     */   }
/*     */   
/*     */   public void setStartDate(Date startDate) {
/* 161 */     this.startDate = startDate;
/*     */   }
/*     */   
/*     */   public Date getEndDate() {
/* 165 */     return this.endDate;
/*     */   }
/*     */   
/*     */   public void setEndDate(Date endDate) {
/* 169 */     this.endDate = endDate;
/*     */   }
/*     */   
/*     */   public Double getBudget() {
/* 173 */     return this.budget;
/*     */   }
/*     */   
/*     */   public void setBudget(Double budget) {
/* 177 */     this.budget = budget;
/*     */   }
/*     */   
/*     */   public Integer getTypeId() {
/* 181 */     return this.typeId;
/*     */   }
/*     */   
/*     */   public void setTypeId(Integer typeId) {
/* 185 */     this.typeId = typeId;
/*     */   }
/*     */   
/*     */   public Boolean getExecuted() {
/* 189 */     return this.executed;
/*     */   }
/*     */   
/*     */   public void setExecuted(Boolean executed) {
/* 193 */     this.executed = executed;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 198 */     int hash = 0;
/* 199 */     hash += (this.id != null) ? this.id.hashCode() : 0;
/* 200 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 206 */     if (!(object instanceof gob.regionancash.project.jpa.ProjectDetail)) {
/* 207 */       return false;
/*     */     }
/* 209 */     gob.regionancash.project.jpa.ProjectDetail other = (gob.regionancash.project.jpa.ProjectDetail)object;
/* 210 */     if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
/* 211 */       return false;
/*     */     }
/* 213 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 218 */     return "gob.regionancash.infrastructure.jpa.ProjectDetail[ id=" + this.id + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/project_web_admin.war!/WEB-INF/classes/gob/regionancash/project/jpa/ProjectDetail.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */