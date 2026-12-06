/*     */ package WEB-INF.classes.gob.regionancash.project.jr;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.Date;
/*     */ import javax.persistence.Basic;
/*     */ import javax.persistence.Column;
/*     */ import javax.persistence.Entity;
/*     */ import javax.persistence.GeneratedValue;
/*     */ import javax.persistence.GenerationType;
/*     */ import javax.persistence.Id;
/*     */ import javax.persistence.NamedQueries;
/*     */ import javax.persistence.NamedQuery;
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
/*     */ @Entity
/*     */ @Table(name = "project_comment")
/*     */ @NamedQueries({@NamedQuery(name = "ProjectComment.findAll", query = "SELECT p FROM ProjectComment p")})
/*     */ public class ProjectComment
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id")
/*     */   private Integer id;
/*     */   @Size(max = 350)
/*     */   @Column(name = "comment")
/*     */   private String comment;
/*     */   @Column(name = "project_id")
/*     */   private Integer projectId;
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
/*     */   public ProjectComment() {}
/*     */   
/*     */   public ProjectComment(Integer id) {
/*  59 */     this.id = id;
/*     */   }
/*     */   
/*     */   public ProjectComment(Integer id, short canceled) {
/*  63 */     this.id = id;
/*  64 */     this.canceled = canceled;
/*     */   }
/*     */   
/*     */   public Integer getId() {
/*  68 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(Integer id) {
/*  72 */     this.id = id;
/*     */   }
/*     */   
/*     */   public String getComment() {
/*  76 */     return this.comment;
/*     */   }
/*     */   
/*     */   public void setComment(String comment) {
/*  80 */     this.comment = comment;
/*     */   }
/*     */   
/*     */   public Integer getProjectId() {
/*  84 */     return this.projectId;
/*     */   }
/*     */   
/*     */   public void setProjectId(Integer projectId) {
/*  88 */     this.projectId = projectId;
/*     */   }
/*     */   
/*     */   public Date getUpdated() {
/*  92 */     return this.updated;
/*     */   }
/*     */   
/*     */   public void setUpdated(Date updated) {
/*  96 */     this.updated = updated;
/*     */   }
/*     */   
/*     */   public Integer getUser() {
/* 100 */     return this.user;
/*     */   }
/*     */   
/*     */   public void setUser(Integer user) {
/* 104 */     this.user = user;
/*     */   }
/*     */   
/*     */   public short getCanceled() {
/* 108 */     return this.canceled;
/*     */   }
/*     */   
/*     */   public void setCanceled(short canceled) {
/* 112 */     this.canceled = canceled;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 117 */     int hash = 0;
/* 118 */     hash += (this.id != null) ? this.id.hashCode() : 0;
/* 119 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 125 */     if (!(object instanceof gob.regionancash.project.jr.ProjectComment)) {
/* 126 */       return false;
/*     */     }
/* 128 */     gob.regionancash.project.jr.ProjectComment other = (gob.regionancash.project.jr.ProjectComment)object;
/* 129 */     if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
/* 130 */       return false;
/*     */     }
/* 132 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 137 */     return "gob.regionancash.project.jr.ProjectComment[ id=" + this.id + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/project_web_admin.war!/WEB-INF/classes/gob/regionancash/project/jr/ProjectComment.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */