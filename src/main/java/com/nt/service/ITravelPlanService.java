package com.nt.service;

import java.util.List;
import java.util.Map;

import com.nt.entity.TravelPlan;

public interface ITravelPlanService {
	
	public String registerTravelPlan( TravelPlan plan); //save
	
	public List<TravelPlan> getAllTravelPlan(); //fetch all
	
    public Map<Integer, String> getplanCategeories();//for Select operation
    
    public TravelPlan Editbyplanid(Integer pid); //Edit Operation(Existing record)
    
    public String EditTravelPlan(TravelPlan plan);// Edit opt
    
    public String deletetravelplan(Integer pid); //for deletion  hard deletion
    
    public String softdeletionTravelplan(Integer id, String status);
    
    
    
    
	 
	
	
	
	
	

}
