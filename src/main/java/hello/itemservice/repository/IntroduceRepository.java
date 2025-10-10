package hello.itemservice.repository;

import hello.itemservice.entity.IntroduceBody;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IntroduceRepository extends JpaRepository<IntroduceBody,Long> {

}
