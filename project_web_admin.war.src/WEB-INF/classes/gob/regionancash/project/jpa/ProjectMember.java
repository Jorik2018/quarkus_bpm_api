/*     */ package WEB-INF.classes.gob.regionancash.project.jpa;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import javax.persistence.Basic;
/*     */ import javax.persistence.Column;
/*     */ import javax.persistence.Entity;
/*     */ import javax.persistence.GeneratedValue;
/*     */ import javax.persistence.GenerationType;
/*     */ import javax.persistence.Id;
/*     */ import javax.persistence.Table;
/*     */ import javax.validation.constraints.NotNull;
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "project_member")
/*     */ public class ProjectMember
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
/*     */   private long peopleId;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Column(name = "project_id")
/*     */   private int projectId;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Column(name = "position_id")
/*     */   private int positionId;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Column(name = "status")
/*     */   private boolean status;
/*     */   
/*     */   public ProjectMember() {}
/*     */   
/*     */   public ProjectMember(Integer id) {
/*  44 */     this.id = id;
/*     */   }
/*     */   
/*     */   public int getProjectId() {
/*  48 */     return this.projectId;
/*     */   }
/*     */   
/*     */   public void setProjectId(int projectId) {
/*  52 */     this.projectId = projectId;
/*     */   }
/*     */   
/*     */   public Integer getId() {
/*  56 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(Integer id) {
/*  60 */     this.id = id;
/*     */   }
/*     */   
/*     */   public long getPeopleId() {
/*  64 */     return this.peopleId;
/*     */   }
/*     */   
/*     */   public void setPeopleId(long peopleId) {
/*  68 */     this.peopleId = peopleId;
/*     */   }
/*     */   
/*     */   public boolean getStatus() {
/*  72 */     return this.status;
/*     */   }
/*     */   
/*     */   public void setStatus(boolean status) {
/*  76 */     this.status = status;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/*  81 */     int hash = 0;
/*  82 */     hash += (this.id != null) ? this.id.hashCode() : 0;
/*  83 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/*  89 */     if (!(object instanceof gob.regionancash.project.jpa.ProjectMember)) {
/*  90 */       return false;
/*     */     }
/*  92 */     gob.regionancash.project.jpa.ProjectMember other = (gob.regionancash.project.jpa.ProjectMember)object;
/*  93 */     if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
/*  94 */       return false;
/*     */     }
/*  96 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 101 */     return "gob.regionancash.infrastructure.jpa.ProjectMember[ id=" + this.id + " ]";
/*     */   }
/*     */   
/*     */   public int getPositionId() {
/* 105 */     return this.positionId;
/*     */   }
/*     */   
/*     */   public void setPositionId(int positionId) {
/* 109 */     this.positionId = positionId;
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/project_web_admin.war!/WEB-INF/classes/gob/regionancash/project/jpa/ProjectMember.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */