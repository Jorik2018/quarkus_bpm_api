/*    */ package WEB-INF.classes.gob.regionancash.infrastructure.jpa;
/*    */ 
/*    */ import java.io.Serializable;
/*    */ import javax.persistence.Basic;
/*    */ import javax.persistence.Column;
/*    */ import javax.persistence.Entity;
/*    */ import javax.persistence.GeneratedValue;
/*    */ import javax.persistence.GenerationType;
/*    */ import javax.persistence.Id;
/*    */ import javax.persistence.Table;
/*    */ import javax.validation.constraints.NotNull;
/*    */ import javax.validation.constraints.Size;
/*    */ import javax.xml.bind.annotation.XmlRootElement;
/*    */ 
/*    */ @Entity
/*    */ @Table(name = "infrastructure_type")
/*    */ @XmlRootElement
/*    */ public class InfrastructureType
/*    */   implements Serializable
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   @Id
/*    */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*    */   @Basic(optional = false)
/*    */   @Column(name = "id")
/*    */   private Integer id;
/*    */   @Basic(optional = false)
/*    */   @NotNull
/*    */   @Size(min = 1, max = 100)
/*    */   @Column(name = "name")
/*    */   private String name;
/*    */   
/*    */   public InfrastructureType() {}
/*    */   
/*    */   public InfrastructureType(Integer id) {
/* 36 */     this.id = id;
/*    */   }
/*    */   
/*    */   public InfrastructureType(Integer id, String name) {
/* 40 */     this.id = id;
/* 41 */     this.name = name;
/*    */   }
/*    */   
/*    */   public Integer getId() {
/* 45 */     return this.id;
/*    */   }
/*    */   
/*    */   public void setId(Integer id) {
/* 49 */     this.id = id;
/*    */   }
/*    */   
/*    */   public String getName() {
/* 53 */     return this.name;
/*    */   }
/*    */   
/*    */   public void setName(String name) {
/* 57 */     this.name = name;
/*    */   }
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 62 */     int hash = 0;
/* 63 */     hash += (this.id != null) ? this.id.hashCode() : 0;
/* 64 */     return hash;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean equals(Object object) {
/* 70 */     if (!(object instanceof gob.regionancash.infrastructure.jpa.InfrastructureType)) {
/* 71 */       return false;
/*    */     }
/* 73 */     gob.regionancash.infrastructure.jpa.InfrastructureType other = (gob.regionancash.infrastructure.jpa.InfrastructureType)object;
/* 74 */     if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
/* 75 */       return false;
/*    */     }
/* 77 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 82 */     return this.name;
/*    */   }
/*    */ }


/* Location:              /Users/ealarcop/Downloads/project_web_admin.war!/WEB-INF/classes/gob/regionancash/infrastructure/jpa/InfrastructureType.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */