package com.nt.mi;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nt.entity.TravelPlan;
import com.nt.service.ITravelPlanService;

@RestController
@RequestMapping("/")
public class TravelPlanController {
	
	 @Autowired
	private ITravelPlanService pservice;
	 
	 @PostMapping("/save")
	 public ResponseEntity<?> Registeredtravelplan(@RequestBody TravelPlan plan)
	 { 
		 
		 try
		 {
			   String registerTravelPlan = pservice.registerTravelPlan(plan); 
			   return new ResponseEntity<String>(registerTravelPlan,HttpStatus.OK);
		 }
		 catch(Exception e)
		 {
			 e.printStackTrace();
			 return new ResponseEntity<String>(HttpStatus.INTERNAL_SERVER_ERROR);
		 }
	 }
		 
		 @GetMapping("/all")
		 public ResponseEntity<?> fetchAllTravelplan()
		 {
			 try
			 {
				  List<TravelPlan> allTravelPlan = pservice.getAllTravelPlan();
				   return new ResponseEntity<List<TravelPlan>>(allTravelPlan,HttpStatus.OK);
	   
			 }
			 catch(Exception e)
			 {
				 e.printStackTrace() ;
				 return new ResponseEntity<String>(HttpStatus.INTERNAL_SERVER_ERROR);
			 }
		 }
		 
		 @GetMapping("/get")
		 public ResponseEntity<?>getPlanCategeories()
		 {
			 try
			 {
				 Map<Integer, String> getplanCategeories = pservice.getplanCategeories();
				 return new ResponseEntity<Map<Integer, String>>(getplanCategeories,HttpStatus.OK);
			 }
		 
		 catch(Exception e)
		 {
			 e.printStackTrace() ;
			 return new ResponseEntity<String>(HttpStatus.INTERNAL_SERVER_ERROR);
		 }
			 
			 
		 }
		 
		 @PutMapping("/edit/{plan}")
		public ResponseEntity<String> edittravelplan(@RequestBody TravelPlan plan)
		{
			try
			{
				 String editTravelPlan = pservice.EditTravelPlan(plan);
				 return new ResponseEntity<String>(editTravelPlan,HttpStatus.OK);
			}
			catch(Exception e)
			{
				e.printStackTrace();
				 return new ResponseEntity<String>(HttpStatus.INTERNAL_SERVER_ERROR);
			}
		}
		 
		 
		 @DeleteMapping("/delete/{planid}")
		 public ResponseEntity<?> deleteTravelplan(@RequestParam Integer planid)
		 {
			
			 try {
				   String del=pservice.deletetravelplan(planid);
				return new ResponseEntity<>(del,HttpStatus.OK);   
				   
			 }
			 catch(Exception e)
				{
					e.printStackTrace();
					 return new ResponseEntity<String>(HttpStatus.INTERNAL_SERVER_ERROR);
				}
		 }
		 
		 
		
}
	 
	


