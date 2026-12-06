/*     */ package WEB-INF.classes.org.isobit.process.rest;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import javax.xml.bind.annotation.XmlRootElement;
/*     */ import org.isobit.process.jpa.BpmActivity;
/*     */ import org.isobit.process.jpa.BpmRelation;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @XmlRootElement
/*     */ class PostForm
/*     */   implements Serializable
/*     */ {
/*     */   private BpmActivity to;
/*     */   private BpmActivity from;
/*     */   private BpmRelation relation;
/*     */   
/*     */   public BpmActivity getTo() {
/*  98 */     return this.to;
/*     */   }
/*     */   
/*     */   public void setTo(BpmActivity to) {
/* 102 */     this.to = to;
/*     */   }
/*     */   
/*     */   public BpmActivity getFrom() {
/* 106 */     return this.from;
/*     */   }
/*     */   
/*     */   public void setFrom(BpmActivity from) {
/* 110 */     this.from = from;
/*     */   }
/*     */   
/*     */   public BpmRelation getRelation() {
/* 114 */     return this.relation;
/*     */   }
/*     */   
/*     */   public void setRelation(BpmRelation relation) {
/* 118 */     this.relation = relation;
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/project_web_admin.war!/WEB-INF/classes/org/isobit/process/rest/PostForm.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */