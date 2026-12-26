package com.factoryiq;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api/items")
public class ItemController {
 private final ItemService service;
 public ItemController(ItemService service){this.service=service;}
 @GetMapping public Map<String,Object> list(@RequestParam String module,@RequestParam(defaultValue="") String q,
   @RequestParam(defaultValue="") String status,@RequestParam(defaultValue="0") int page){
  var p=service.search(module,q,status,page);
  return Map.of("content",p.getContent(),"totalPages",p.getTotalPages(),"total",p.getTotalElements());
 }
 @GetMapping("/summary") public List<Map<String,Object>> summary(){return service.summary();}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Item create(@Valid @RequestBody ItemDto d){return service.save(null,d);}
 @PutMapping("/{id}") public Item update(@PathVariable Long id,@Valid @RequestBody ItemDto d){return service.save(id,d);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){service.delete(id);}
}
