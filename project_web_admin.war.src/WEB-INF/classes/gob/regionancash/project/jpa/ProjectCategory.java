/*    */ package WEB-INF.classes.gob.regionancash.project.jpa;
/*    */ 
/*    */ import java.io.Serializable;
/*    */ import javax.persistence.Basic;
/*    */ import javax.persistence.Column;
/*    */ import javax.persistence.Entity;
/*    */ import javax.persistence.GeneratedValue;
/*    */ import javax.persistence.GenerationType;
/*    */ import javax.persistence.Id;
/*    */ import javax.persistence.Table;
/*    */ import javax.validation.constraints.Size;
/*    */ 
/*    */ @Entity
/*    */ @Table(name = "project_category")
/*    */ public class ProjectCategory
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
/*    */   @Column(name = "category_id")
/*    */   private Integer categoryId;
/*    */   @Size(max = 200)
/*    */   @Column(name = "description")
/*    */   private String description;
/*    */   
/*    */   public ProjectCategory() {}
/*    */   
/*    */   public ProjectCategory(Integer id) {
/* 35 */     this.id = id;
/*    */   }
/*    */   
/*    */   public Integer getId() {
/* 39 */     return this.id;
/*    */   }
/*    */   
/*    */   public void setId(Integer id) {
/* 43 */     this.id = id;
/*    */   }
/*    */   
/*    */   public Integer getProjectId() {
/* 47 */     return this.projectId;
/*    */   }
/*    */   
/*    */   public void setProjectId(Integer projectId) {
/* 51 */     this.projectId = projectId;
/*    */   }
/*    */   
/*    */   public Integer getCategoryId() {
/* 55 */     return this.categoryId;
/*    */   }
/*    */   
/*    */   public void setCategoryId(Integer categoryId) {
/* 59 */     this.categoryId = categoryId;
/*    */   }
/*    */   
/*    */   public String getDescription() {
/* 63 */     return this.description;
/*    */   }
/*    */   
/*    */   public void setDescription(String description) {
/* 67 */     this.description = description;
/*    */   }
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 72 */     int hash = 0;
/* 73 */     hash += (this.id != null) ? this.id.hashCode() : 0;
/* 74 */     return hash;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean equals(Object object) {
/* 80 */     if (!(object instanceof gob.regionancash.project.jpa.ProjectCategory)) {
/* 81 */       return false;
/*    */     }
/* 83 */     gob.regionancash.project.jpa.ProjectCategory other = (gob.regionancash.project.jpa.ProjectCategory)object;
/* 84 */     if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
/* 85 */       return false;
/*    */     }
/* 87 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 92 */     return "gob.regionancash.infrastructure.jpa.ProjectCategory[ id=" + this.id + " ]";
/*    */   }
/*    */ }


/* Location:              /Users/ealarcop/Downloads/project_web_admin.war!/WEB-INF/classes/gob/regionancash/project/jpa/ProjectCategory.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */