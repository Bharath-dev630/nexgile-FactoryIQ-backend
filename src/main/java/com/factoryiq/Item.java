package com.factoryiq;
import jakarta.persistence.*;
@Entity @Table(name="items")
public class Item {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @Column(nullable=false) public String module;
 @Column(nullable=false) public String title;
 @Column(nullable=false) public String status;
 public String owner, site, dueDate;
 @Column(length=2000) public String details;
}
