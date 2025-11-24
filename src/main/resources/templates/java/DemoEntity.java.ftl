package ${config.basePackage}.${module.packagePath}.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "demo_entity")
public class DemoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", length = 100)
    private String name;

    @Column(name = "description", length = 500)
    private String description;

    @Column(name = "created_time")
    private java.time.LocalDateTime createdTime;
}