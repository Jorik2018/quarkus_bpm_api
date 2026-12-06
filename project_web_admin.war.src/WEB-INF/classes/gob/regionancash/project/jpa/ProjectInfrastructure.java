/*    */ package WEB-INF.classes.gob.regionancash.project.jpa;
/*    */ 
/*    */ import gob.regionancash.infrastructure.jpa.Infrastructure;
/*    */ import java.io.Serializable;
/*    */ import javax.persistence.Basic;
/*    */ import javax.persistence.Column;
/*    */ import javax.persistence.Entity;
/*    */ import javax.persistence.GeneratedValue;
/*    */ import javax.persistence.GenerationType;
/*    */ import javax.persistence.Id;
/*    */ import javax.persistence.JoinColumn;
/*    */ import javax.persistence.ManyToOne;
/*    */ import javax.persistence.Table;
/*    */ 
/*    */ @Entity
/*    */ @Table(name = "project_infrastructure")
/*    */ public class ProjectInfrastructure
/*    */   implements Serializable
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   @Id
/*    */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*    */   @Basic(optional = false)
/*    */   @Column(name = "id")
/*    */   private Integer id;
/*    */   @Column(name = "project_id")
/*    */   private Integer projectId;
/*    */   @Column(name = "infrastructure_id")
/*    */   private Integer infrastructureId;
/*    */   @JoinColumn(name = "infrastructure_id", referencedColumnName = "id", insertable = false, updatable = false)
/*    */   @ManyToOne(optional = false)
/*    */   private Infrastructure infrastructure;
/*    */   
/*    */   public ProjectInfrastructure() {}
/*    */   
/*    */   public ProjectInfrastructure(Integer id) {
/* 37 */     this.id = id;
/*    */   }
/*    */   
/*    */   public Infrastructure getInfrastructure() {
/* 41 */     return this.infrastructure;
/*    */   }
/*    */   
/*    */   public void setInfrastructure(Infrastructure infrastructure) {
/* 45 */     this.infrastructure = infrastructure;
/*    */   }
/*    */   
/*    */   public Integer getId() {
/* 49 */     return this.id;
/*    */   }
/*    */   
/*    */   public void setId(Integer id) {
/* 53 */     this.id = id;
/*    */   }
/*    */   
/*    */   public Integer getProjectId() {
/* 57 */     return this.projectId;
/*    */   }
/*    */   
/*    */   public void setProjectId(Integer projectId) {
/* 61 */     this.projectId = projectId;
/*    */   }
/*    */   
/*    */   public Integer getInfrastructureId() {
/* 65 */     return this.infrastructureId;
/*    */   }
/*    */   
/*    */   public void setInfrastructureId(Integer infrastructureId) {
/* 69 */     this.infrastructureId = infrastructureId;
/*    */   }
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 74 */     int hash = 0;
/* 75 */     hash += (this.id != null) ? this.id.hashCode() : 0;
/* 76 */     return hash;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean equals(Object object) {
/* 82 */     if (!(object instanceof gob.regionancash.project.jpa.ProjectInfrastructure)) {
/* 83 */       return false;
/*    */     }
/* 85 */     gob.regionancash.project.jpa.ProjectInfrastructure other = (gob.regionancash.project.jpa.ProjectInfrastructure)object;
/* 86 */     if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
/* 87 */       return false;
/*    */     }
/* 89 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 94 */     return "gob.regionancash.infrastructure.jpa.ProjectInfrastructure[ id=" + this.id + " ]";
/*    */   }
/*    */ }


/* Location:              /Users/ealarcop/Downloads/project_web_admin.war!/WEB-INF/classes/gob/regionancash/project/jpa/ProjectInfrastructure.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */