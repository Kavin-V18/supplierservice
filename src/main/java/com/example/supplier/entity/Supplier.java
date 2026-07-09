package com.example.supplier.entity;

import com.example.supplier.util.ModelAuditListener;
import jakarta.persistence.*;
import jakarta.persistence.Table;
import lombok.*;
import org.hibernate.annotations.*;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;

@Entity
@Table(name="supplier",schema = "public")
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners({AuditingEntityListener.class, ModelAuditListener.class})
@SoftDelete(strategy = SoftDeleteType.ACTIVE)
public class Supplier {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
 private int id;
 @Column(name="supplier_name")
 private String supplierName;
 @Column(name="supplier_code")
 private String supplierCode;
 @Column(name="contact_email")
 private String contactEmail;
 private Integer rating;
 //have to add
 @Column(name="gst_number")
 private String gstNumber;
 @ColumnDefault("true")
 @Column(name="is_active")
 private Boolean active;
 @CreationTimestamp
 @Column(name="created_at")
 private LocalDate createdAt;
 @UpdateTimestamp
 @Column(name="last_modified_at")
 private LocalDate lastModifiedAt;
 @CreatedBy
 @Column(name="created_by")
 private Long createdBy;
 @LastModifiedBy
 @Column(name="last_modified_by")
 private Long lastModifiedBy;
}
