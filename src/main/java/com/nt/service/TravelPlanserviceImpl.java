package com.nt.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.appconfigproperties.AppConfigProperties;
import com.nt.constants.TravelPlanConstants;
import com.nt.entity.PlanCategeory;
import com.nt.entity.TravelPlan;
import com.nt.repository.IPlanCategeory;
import com.nt.repository.ITravelPlanREpository;

@Service
public class TravelPlanserviceImpl  implements ITravelPlanService{

    
    
	@Autowired
	ITravelPlanREpository prepo;
	
	@Autowired 
	IPlanCategeory crepo;
	
	private Map<String, String> messages;
	
	
	
	@Autowired
	public TravelPlanserviceImpl(AppConfigProperties props) {
	  messages = props.getMessages();
	}

	@Override
	public String registerTravelPlan(TravelPlan plan) {
	        int idval=prepo.save(plan).getPlan_Id();
		return idval+ messages.get(TravelPlanConstants.SAVE_SUCCESS);
	}

	@Override
	public List<TravelPlan> getAllTravelPlan() {
		
		return prepo.findAll();
	}

	@Override
	public Map<Integer, String> getplanCategeories() {
		List<PlanCategeory> list = crepo.findAll();
		Map<Integer, String> cmap=new HashMap<Integer, String>();
		list.forEach(categeory->{
			cmap.put(categeory.getPlan_id(),categeory.getCategeory_Name());
			
		});
		return cmap;
	}

	@Override
	public TravelPlan Editbyplanid(Integer pid) {
	return	 prepo.findById(pid).orElseThrow(()-> new IllegalArgumentException(messages.get(TravelPlanConstants.FIND_BY_ID_NO_NOT)));
		
	}

	@Override
	public String EditTravelPlan(TravelPlan plan) {
		  Optional<TravelPlan>opt= prepo.findById(plan.getPlan_Id());
		  
		  if(opt.isPresent())
		  {  
			 prepo.save(plan);
			  return plan.getPlan_Id()+messages.get(TravelPlanConstants.FINDBYID_SUCCESS);
		  }
		  else
		  {
			 
		  }
		return plan.getPlan_Id()+messages.get(TravelPlanConstants.FINDBYID_FAILURE);
	}

	@Override
	public String deletetravelplan(Integer pid) {
		   Optional< TravelPlan>opt= prepo.findById(pid);
		   
		   if(opt.isPresent())
		   {
			   prepo.deleteById(pid);
				return pid+messages.get(TravelPlanConstants.DELETE_SUCCESS);
		   }
		      
		   else
		   {
			   return pid+messages.get(TravelPlanConstants.DELETE_FAILURE);
		   }
	
		
		
	}

	@Override
	public String softdeletionTravelplan(Integer id, String status) {
		Optional<TravelPlan>opt= prepo.findById(id);
		if(opt.isPresent())
		{
			TravelPlan plan=opt.get();
			plan.setActiveSw(status);
			prepo.save(plan);
			return id+messages.get(TravelPlanConstants.SOFT_FAILURE);
		}
		return id +messages.get(TravelPlanConstants.SOFT_SUCCESS);
	}

	   

	

}
