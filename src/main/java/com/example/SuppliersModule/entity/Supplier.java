package com.example.SuppliersModule.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDate;

@Entity
@Table(name="supplier",schema = "public")
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Supplier {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
 private int id;
 private String supplier_name;
 private String supplier_code;
 private String contact_email;
 private int rating;
 //have to add
 private String gst_number;
 @ColumnDefault("true")
 private boolean is_active;
 @CreationTimestamp
 private LocalDate created_at;
 @UpdateTimestamp
 private LocalDate last_modified_at;
 private String Created_by;
 private String last_modified_by;
}
