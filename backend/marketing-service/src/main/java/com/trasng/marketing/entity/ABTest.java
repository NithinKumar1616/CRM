package com.trasng.marketing.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
@Table(name = "ab_tests")
public class ABTest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private Integer variantAConversions;
    private Integer variantBConversions;
    private LocalDateTime createdAt = LocalDateTime.now();
    public ABTest() {}
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Integer getVariantAConversions() { return variantAConversions; }
    public void setVariantAConversions(Integer variantAConversions) { this.variantAConversions = variantAConversions; }
    public Integer getVariantBConversions() { return variantBConversions; }
    public void setVariantBConversions(Integer variantBConversions) { this.variantBConversions = variantBConversions; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}




