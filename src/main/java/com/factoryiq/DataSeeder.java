package com.factoryiq;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
@Component
public class DataSeeder implements CommandLineRunner {
 private final ItemRepository repo;
 public DataSeeder(ItemRepository repo){this.repo=repo;}
 public void run(String... a){
  if(repo.count()>0) return;
  add("programs","Sensor board NPI","Yellow"); add("production","Work order WO-1001","In progress");
  add("quality","NCR: solder bridge on U4","Open"); add("supply","PO-5001 capacitors","Delayed");
  add("service","RMA-301 power unit","Open"); add("documents","ISO 9001 certificate","Approved");
 }
 private void add(String m,String t,String s){ Item i=new Item(); i.module=m; i.title=t; i.status=s; repo.save(i); }
}
