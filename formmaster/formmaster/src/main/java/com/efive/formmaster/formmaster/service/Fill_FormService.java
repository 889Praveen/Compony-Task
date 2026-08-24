package com.efive.formmaster.formmaster.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.efive.formmaster.formmaster.dto.FormAnswerDto;
import com.efive.formmaster.formmaster.dto.FormResponseDto;
import com.efive.formmaster.formmaster.entity.Users;
import com.efive.formmaster.formmaster.repository.Fill_FormRepository;
import com.efive.formmaster.formmaster.repository.FormResponseDetailRepository;
import com.efive.formmaster.formmaster.repository.FormResponseRepository;
import com.efive.formmaster.formmaster.repository.Form_MasterRepository;
import com.efive.formmaster.formmaster.repository.IndexRepository;
import com.efive.formmaster.formmaster.repository.QuestionOptionRepository;

@Service
public class Fill_FormService
{
	
	@Autowired
	private Fill_FormRepository repo;
	@Autowired
	private Form_MasterRepository Form_master_repo;
	@Autowired
    private FormResponseRepository responseRepository;
	@Autowired
    private FormResponseDetailRepository detailRepository;
	@Autowired
	private QuestionOptionRepository optionRepo;
	@Autowired
	private IndexRepository indexRepository;

	
	
/*	
	private int getLoggedInUserId() {
		String email = SecurityContextHolder.getContext().getAuthentication().getName();
		Users user = indexRepository.findUserByUsername(email);
		return user != null ? user.getId() : 0;
	}
	
	public List<Map<String, Object>> getLoadDataService() {
		return repo.getFormDropDownRepository(getLoggedInUserId());
		
	}

	*/
	
	

	private Users getLoggedInUser() {
	    String email = SecurityContextHolder.getContext().getAuthentication().getName();
	    return indexRepository.findUserByUsername(email);
	}

	private int getLoggedInUserId() {
	    Users user = getLoggedInUser();
	    return user != null ? user.getId() : 0;
	}
	public List<Map<String, Object>> getLoadDataService() {
	    int userId = getLoggedInUserId();
	    return repo.getFormDropDownRepository(userId);
	}
	
	
	public void formService(int id) {
		repo.getFromDataInRepository(id);
		
	}
   	
	  public String saveForm(FormResponseDto dto) {

		  Long count = repo.countByFormIdAndUserId(dto.getFormid(), dto.getUserid());
		    if (count != null && count > 0) {
		        return "You have already submitted this form.";
		    }
		  
		  
	        responseRepository.saveResponse(
	                dto.getFormid(),
	                dto.getUserid());

	        Integer responseId =
	                responseRepository.getLastResponseId();

	        for (FormAnswerDto answerDto : dto.getAnswers()) {

	            detailRepository.saveAnswer(
	                    responseId,
	                    answerDto.getQuestionid(),
	                    answerDto.getAnswer());
	        }

	        return "Form Submitted Successfully";
	    }

	  public boolean isAlreadySubmitted(Integer formId, Integer userId) {
		    Long count = repo.countByFormIdAndUserId(formId, userId);
		    return count != null && count > 0;
		}


		public List<Map<String, Object>> getQuestions(Integer formId) {

		    List<Map<String, Object>> questions =
		    		Form_master_repo.getQuestionsByFormId(formId);

		    List<Map<String, Object>> result =
		            new ArrayList<>();

		    for (Map<String, Object> q : questions) {

		        Map<String, Object> newMap =
		                new HashMap<>(q);

		        Integer questionId =
		                ((Number) q.get("questionid"))
		                        .intValue();

		        List<String> options =
		                optionRepo.getOptionsByQuestionId(questionId);

		        newMap.put("options", options);

		        result.add(newMap);
		    }

		    return result;
		}

	
}


