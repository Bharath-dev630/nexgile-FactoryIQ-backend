package com.factoryiq;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.*;
public interface ItemRepository extends JpaRepository<Item,Long> {
 @Query("select i from Item i where i.module=:m and (:s='' or i.status=:s) and lower(i.title) like lower(concat('%',:q,'%'))")
 Page<Item> search(@Param("m") String m,@Param("q") String q,@Param("s") String s,Pageable p);
 @Query("select i.module, i.status, count(i) from Item i group by i.module, i.status")
 List<Object[]> summary();
}
