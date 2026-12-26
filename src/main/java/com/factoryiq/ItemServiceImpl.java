package com.factoryiq;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;
@Service
public class ItemServiceImpl implements ItemService {
 private final ItemRepository repo;
 public ItemServiceImpl(ItemRepository repo){this.repo=repo;}
 public Page<Item> search(String m,String q,String s,int page){
  return repo.search(m,q,s,PageRequest.of(Math.max(page,0),8,Sort.by("id").descending()));
 }
 private Item find(Long id){
  return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Record not found"));
 }
 public Item save(Long id,ItemDto d){
  Item i=id==null?new Item():find(id);
  i.module=d.module(); i.title=d.title().trim(); i.status=d.status(); i.owner=d.owner();
  i.site=d.site(); i.dueDate=d.dueDate(); i.details=d.details();
  return repo.save(i);
 }
 public void delete(Long id){ repo.delete(find(id)); }
 public List<Map<String,Object>> summary(){
  return repo.summary().stream().map(r->Map.of("module",r[0],"status",r[1],"count",r[2])).toList();
 }
}
