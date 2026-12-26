package com.factoryiq;
import org.springframework.data.domain.Page;
import java.util.*;
public interface ItemService {
 Page<Item> search(String module,String q,String status,int page);
 Item save(Long id,ItemDto dto);
 void delete(Long id);
 List<Map<String,Object>> summary();
}
