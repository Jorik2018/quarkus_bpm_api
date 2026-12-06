/*     */ package WEB-INF.classes.org.isobit.process.jpa;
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
/*     */ import javax.validation.constraints.Size;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "tu_task_deetail")
/*     */ public class TaskDetail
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
/*     */   @Size(max = 225)
/*     */   @Column(name = "description")
/*     */   private String description;
/*     */   @Basic(optional = true)
/*     */   @Size(max = 100)
/*     */   @Column(name = "path")
/*     */   private String path;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Column(name = "task_id")
/*     */   private int taskId;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Column(name = "people_id")
/*     */   private int peopleId;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Column(name = "type")
/*     */   private int type;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Column(name = "status")
/*     */   private int status;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Column(name = "create_date")
/*     */   @Temporal(TemporalType.TIMESTAMP)
/*     */   private Date createDate;
/*     */   @Transient
/*     */   private Object ext;
/*     */   
/*     */   public String getPath() {
/*  70 */     return this.path;
/*     */   }
/*     */   
/*     */   public void setPath(String path) {
/*  74 */     this.path = path;
/*     */   }
/*     */   
/*     */   public Object getExt() {
/*  78 */     return this.ext;
/*     */   }
/*     */   
/*     */   public void setExt(Object ext) {
/*  82 */     this.ext = ext;
/*     */   }
/*     */ 
/*     */   
/*     */   public TaskDetail() {}
/*     */   
/*     */   public TaskDetail(Integer id) {
/*  89 */     this.id = id;
/*     */   }
/*     */   
/*     */   public TaskDetail(Integer id, String description, int taskId, int peopleId, int type, int status, Date createDate) {
/*  93 */     this.id = id;
/*  94 */     this.description = description;
/*  95 */     this.taskId = taskId;
/*  96 */     this.peopleId = peopleId;
/*  97 */     this.type = type;
/*  98 */     this.status = status;
/*  99 */     this.createDate = createDate;
/*     */   }
/*     */   
/*     */   public Integer getId() {
/* 103 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(Integer id) {
/* 107 */     this.id = id;
/*     */   }
/*     */   
/*     */   public String getDescription() {
/* 111 */     return this.description;
/*     */   }
/*     */   
/*     */   public void setDescription(String description) {
/* 115 */     this.description = description;
/*     */   }
/*     */   
/*     */   public int getTaskId() {
/* 119 */     return this.taskId;
/*     */   }
/*     */   
/*     */   public void setTaskId(int taskId) {
/* 123 */     this.taskId = taskId;
/*     */   }
/*     */   
/*     */   public int getPeopleId() {
/* 127 */     return this.peopleId;
/*     */   }
/*     */   
/*     */   public void setPeopleId(int peopleId) {
/* 131 */     this.peopleId = peopleId;
/*     */   }
/*     */   
/*     */   public int getType() {
/* 135 */     return this.type;
/*     */   }
/*     */   
/*     */   public void setType(int type) {
/* 139 */     this.type = type;
/*     */   }
/*     */   
/*     */   public int getStatus() {
/* 143 */     return this.status;
/*     */   }
/*     */   
/*     */   public void setStatus(int status) {
/* 147 */     this.status = status;
/*     */   }
/*     */   
/*     */   public Date getCreateDate() {
/* 151 */     return this.createDate;
/*     */   }
/*     */   
/*     */   public void setCreateDate(Date createDate) {
/* 155 */     this.createDate = createDate;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 160 */     int hash = 0;
/* 161 */     hash += (this.id != null) ? this.id.hashCode() : 0;
/* 162 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 168 */     if (!(object instanceof org.isobit.process.jpa.TaskDetail)) {
/* 169 */       return false;
/*     */     }
/* 171 */     org.isobit.process.jpa.TaskDetail other = (org.isobit.process.jpa.TaskDetail)object;
/* 172 */     if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
/* 173 */       return false;
/*     */     }
/* 175 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 180 */     return "gob.regionancash.rh.jpa.TaskDetail[ id=" + this.id + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/project_web_admin.war!/WEB-INF/classes/org/isobit/process/jpa/TaskDetail.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */