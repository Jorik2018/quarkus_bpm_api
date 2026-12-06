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
/*     */ import javax.validation.constraints.Size;
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "position")
/*     */ public class Position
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
/*     */   @Size(min = 1, max = 200)
/*     */   @Column(name = "name")
/*     */   private String name;
/*     */   @Size(max = 1)
/*     */   @Column(name = "level")
/*     */   private String level;
/*     */   @Size(max = 6)
/*     */   @Column(name = "cod_pdt")
/*     */   private String codPdt;
/*     */   @Column(name = "nivel")
/*     */   private Integer nivel;
/*     */   @Column(name = "orden_firma")
/*     */   private Integer ordenFirma;
/*     */   @Size(max = 15)
/*     */   @Column(name = "abreviatura")
/*     */   private String acronym;
/*     */   @Size(max = 1)
/*     */   @Column(name = "estado")
/*     */   private boolean status = true;
/*     */   
/*     */   public Position() {}
/*     */   
/*     */   public Position(Integer id) {
/*  50 */     this.id = id;
/*     */   }
/*     */   
/*     */   public Position(Integer id, String name) {
/*  54 */     this.id = id;
/*  55 */     this.name = name;
/*     */   }
/*     */   
/*     */   public Integer getId() {
/*  59 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(Integer id) {
/*  63 */     this.id = id;
/*     */   }
/*     */   
/*     */   public String getName() {
/*  67 */     return this.name;
/*     */   }
/*     */   
/*     */   public void setName(String name) {
/*  71 */     this.name = name;
/*     */   }
/*     */   
/*     */   public String getLevel() {
/*  75 */     return this.level;
/*     */   }
/*     */   
/*     */   public void setLevel(String level) {
/*  79 */     this.level = level;
/*     */   }
/*     */   
/*     */   public String getCodPdt() {
/*  83 */     return this.codPdt;
/*     */   }
/*     */   
/*     */   public void setCodPdt(String codPdt) {
/*  87 */     this.codPdt = codPdt;
/*     */   }
/*     */   
/*     */   public Integer getNivel() {
/*  91 */     return this.nivel;
/*     */   }
/*     */   
/*     */   public void setNivel(Integer nivel) {
/*  95 */     this.nivel = nivel;
/*     */   }
/*     */   
/*     */   public Integer getOrdenFirma() {
/*  99 */     return this.ordenFirma;
/*     */   }
/*     */   
/*     */   public void setOrdenFirma(Integer ordenFirma) {
/* 103 */     this.ordenFirma = ordenFirma;
/*     */   }
/*     */   
/*     */   public String getAcronym() {
/* 107 */     return this.acronym;
/*     */   }
/*     */   
/*     */   public void setAcronym(String acronym) {
/* 111 */     this.acronym = acronym;
/*     */   }
/*     */   
/*     */   public boolean isStatus() {
/* 115 */     return this.status;
/*     */   }
/*     */   
/*     */   public void setStatus(boolean status) {
/* 119 */     this.status = status;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 124 */     int hash = 0;
/* 125 */     hash += (this.id != null) ? this.id.hashCode() : 0;
/* 126 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 132 */     if (!(object instanceof gob.regionancash.project.jpa.Position)) {
/* 133 */       return false;
/*     */     }
/* 135 */     gob.regionancash.project.jpa.Position other = (gob.regionancash.project.jpa.Position)object;
/* 136 */     if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
/* 137 */       return false;
/*     */     }
/* 139 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 144 */     return "gob.regionancash.infrastructure.jpa.Position[ id=" + this.id + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/project_web_admin.war!/WEB-INF/classes/gob/regionancash/project/jpa/Position.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */