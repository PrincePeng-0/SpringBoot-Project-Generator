package ${config.basePackage}.${module.packagePath}.repository;

import ${config.basePackage}.${module.packagePath}.entity.DemoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DemoRepository extends JpaRepository<DemoEntity, Long> {

    DemoEntity findByName(String name);
}