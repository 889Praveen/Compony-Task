package com.efive.formmaster.formmaster.restcontroller;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.efive.formmaster.formmaster.dto.FormMasterDto;
import com.efive.formmaster.formmaster.entity.Users;
import com.efive.formmaster.formmaster.repository.IndexRepository;
import com.efive.formmaster.formmaster.service.Form_MasterService;
@RestController
@RequestMapping("/api")
public class Form_MasterRestController {
	@Autowired
	private Form_MasterService service;
	@Autowired
	private IndexRepository indexRepository;

	private int getLoggedInUserId() {
		String email = SecurityContextHolder.getContext().getAuthentication().getName();
		Users user = indexRepository.findUserByUsername(email);
		return user != null ? user.getId() : 0;
	}

	@PostMapping("/FormMasterAdd")
	public ResponseEntity<String> CreateFromAdd(@RequestBody FormMasterDto dto) {
		dto.setCreated_by(getLoggedInUserId());
	 String msg= service.saveForm(dto); 
	System.out.println("Data :::::::::::::::::::::"+msg);
	 if (msg.equalsIgnoreCase("Success")) {
	 return ResponseEntity.status(HttpStatus.CREATED).body(msg);
	 } else { 
		 return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(msg); 
		 }
	}
	@GetMapping("/module")
	public List<Map<String, Object>> getModuleData() {
		return service.ModuleDataServise();
	}
	@GetMapping("/characteristic/{moduleId}")
	public List<Map<String, Object>> getCharacteristicDrop(@PathVariable("moduleId") int moduleId) {
		return service.CharacteristicServise(moduleId);
	}
	@GetMapping("/subcharacteristic/{characteristicId}")
	public List<Map<String, Object>> getSubCharacteristicDrop(@PathVariable("characteristicId") int characteristicId) {
		return service.SubCharacteristicServise(characteristicId);
	}
	@GetMapping("/recurrance")
	public List<Map<String, Object>> getRecurrenceDrop() {
		return service.RecurrenceServise();
	}
	@GetMapping("/startmonth")
	public List<Map<String, Object>> getStartMonthDrop() {
		List<Map<String, Object>> list = service.StartMonthServise();
		return list;
	}
	@PostMapping("/getForms")
    public List<Map<String, Object>> getForm()
    {
    	return service.getFormDataService(getLoggedInUserId());
    }
	
	@PostMapping("/FormMasterUpdate")
	public ResponseEntity<String> updateForm( @RequestBody FormMasterDto dto)
	{
	    dto.setUpdate_by(getLoggedInUserId());
	    String result = service.updateForm(dto);
	    if(result.equalsIgnoreCase("Success"))
	    {
	        return ResponseEntity.ok("Success");
	    }
	    else
	    {
	        return ResponseEntity.badRequest().body("Fail");
	    }
	}
	
	
	@PostMapping("/DeleteForm")
	public ResponseEntity<String> deleteForm(@RequestBody Map<String, Object> request) {
	    int formId = Integer.parseInt(request.get("id").toString());
	    service.deleteForm(formId);
	    return ResponseEntity.ok("Deleted Successfully");
	}
	
	@GetMapping("/forms-Master/{formId}")
	public List<Map<String, Object>> PreviewQuestion(
	        @PathVariable("formId") Integer formId) {
	    return service.getQuestions(formId);
	}
	
	
	@PostMapping("/formno")
	public String  getFormNo()
	{
		return service.FormNoService();
		}
}