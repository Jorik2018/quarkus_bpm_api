/*     */ package WEB-INF.classes.gob.regionancash.infrastructure.jpa;
/*     */ 
/*     */ import gob.regionancash.infrastructure.jpa.InfrastructureType;
/*     */ import java.io.Serializable;
/*     */ import java.util.Date;
/*     */ import javax.persistence.Basic;
/*     */ import javax.persistence.Column;
/*     */ import javax.persistence.Entity;
/*     */ import javax.persistence.GeneratedValue;
/*     */ import javax.persistence.GenerationType;
/*     */ import javax.persistence.Id;
/*     */ import javax.persistence.JoinColumn;
/*     */ import javax.persistence.ManyToOne;
/*     */ import javax.persistence.Table;
/*     */ import javax.persistence.Temporal;
/*     */ import javax.persistence.TemporalType;
/*     */ import javax.persistence.Transient;
/*     */ import javax.validation.constraints.NotNull;
/*     */ import javax.validation.constraints.Size;
/*     */ import javax.xml.bind.annotation.XmlRootElement;
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "infrastructure")
/*     */ @XmlRootElement
/*     */ public class Infrastructure
/*     */   implements Serializable {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id")
/*     */   private Integer id;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Size(min = 2, max = 6)
/*     */   @Column(name = "district_id")
/*     */   private String districtId;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Size(min = 1, max = 100)
/*     */   @Column(name = "name")
/*     */   private String name;
/*     */   @JoinColumn(name = "infrastructure_type_id", referencedColumnName = "id")
/*     */   @ManyToOne(optional = false)
/*     */   private InfrastructureType infrastructureType;
/*     */   @Size(max = 100)
/*     */   @Column(name = "address")
/*     */   private String address;
/*     */   @Column(name = "code")
/*     */   private String code;
/*     */   @Column(name = "page_id")
/*     */   private Integer pageId;
/*     */   @Column(name = "lon")
/*     */   private Double lon;
/*     */   @Column(name = "lat")
/*     */   private Double lat;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Column(name = "fecha_reg")
/*     */   @Temporal(TemporalType.TIMESTAMP)
/*     */   private Date fechaReg;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Column(name = "user_id")
/*     */   private int userId;
/*     */   @Transient
/*     */   private Object ext;
/*     */   
/*     */   public String getCode() {
/*  70 */     return this.code;
/*     */   }
/*     */   
/*     */   public void setCode(String code) {
/*  74 */     this.code = code;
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
/*     */   public Infrastructure() {}
/*     */   
/*     */   public Infrastructure(Integer id) {
/*  89 */     this.id = id;
/*     */   }
/*     */   
/*     */   public Integer getId() {
/*  93 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(Integer id) {
/*  97 */     this.id = id;
/*     */   }
/*     */   
/*     */   public String getDistrictId() {
/* 101 */     return this.districtId;
/*     */   }
/*     */   
/*     */   public void setDistrictId(String districtId) {
/* 105 */     this.districtId = districtId;
/*     */   }
/*     */   
/*     */   public String getName() {
/* 109 */     return this.name;
/*     */   }
/*     */   
/*     */   public void setName(String name) {
/* 113 */     this.name = name;
/*     */   }
/*     */   
/*     */   public InfrastructureType getInfrastructureType() {
/* 117 */     return this.infrastructureType;
/*     */   }
/*     */   
/*     */   public void setInfrastructureType(InfrastructureType infrastructureType) {
/* 121 */     this.infrastructureType = infrastructureType;
/*     */   }
/*     */   
/*     */   public String getAddress() {
/* 125 */     return this.address;
/*     */   }
/*     */   
/*     */   public void setAddress(String address) {
/* 129 */     this.address = address;
/*     */   }
/*     */   
/*     */   public Integer getPageId() {
/* 133 */     return this.pageId;
/*     */   }
/*     */   
/*     */   public void setPageId(Integer pageId) {
/* 137 */     this.pageId = pageId;
/*     */   }
/*     */ 
/*     */   
/*     */   public Double getLat() {
/* 142 */     return this.lat;
/*     */   }
/*     */   
/*     */   public void setLat(Double lat) {
/* 146 */     this.lat = lat;
/*     */   }
/*     */   
/*     */   public Date getFechaReg() {
/* 150 */     return this.fechaReg;
/*     */   }
/*     */   
/*     */   public void setFechaReg(Date fechaReg) {
/* 154 */     this.fechaReg = fechaReg;
/*     */   }
/*     */   
/*     */   public int getUserId() {
/* 158 */     return this.userId;
/*     */   }
/*     */   
/*     */   public Double getLon() {
/* 162 */     return this.lon;
/*     */   }
/*     */   
/*     */   public void setLon(Double lon) {
/* 166 */     this.lon = lon;
/*     */   }
/*     */   
/*     */   public void setUserId(int userId) {
/* 170 */     this.userId = userId;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 175 */     int hash = 0;
/* 176 */     hash += (this.id != null) ? this.id.hashCode() : 0;
/* 177 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 183 */     if (!(object instanceof gob.regionancash.infrastructure.jpa.Infrastructure)) {
/* 184 */       return false;
/*     */     }
/* 186 */     gob.regionancash.infrastructure.jpa.Infrastructure other = (gob.regionancash.infrastructure.jpa.Infrastructure)object;
/* 187 */     if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
/* 188 */       return false;
/*     */     }
/* 190 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 195 */     return "gob.regionancash.coresec.jpa.Infrastructure[ id=" + this.id + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/project_web_admin.war!/WEB-INF/classes/gob/regionancash/infrastructure/jpa/Infrastructure.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */