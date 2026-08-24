package com.efive.formmaster.formmaster.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.efive.formmaster.formmaster.dto.FormMasterDto;
import com.efive.formmaster.formmaster.dto.FormQuestionDto;
import com.efive.formmaster.formmaster.dto.OptionDto;
import com.efive.formmaster.formmaster.repository.FormQuestionRepository;
import com.efive.formmaster.formmaster.repository.Form_MasterRepository;
import com.efive.formmaster.formmaster.repository.QuestionOptionRepository;

import jakarta.transaction.Transactional;

@Service
public class Form_MasterService {

	@Autowired
	private Form_MasterRepository repo;
	@Autowired
	private FormQuestionRepository questionRepo;
	@Autowired
	private QuestionOptionRepository optionRepo;

	@Transactional
	public String saveForm(FormMasterDto dto) {
		try {

			String lastFormNo = repo.getLastFormNo();
			String newFormNo;

			if (lastFormNo == null || lastFormNo.isEmpty()) {
				newFormNo = "FORM-001";
			} else {
				String numberPart = lastFormNo.replace("FORM-", "").replace("F0RM-", "");
				int number = Integer.parseInt(numberPart);
				number++;
				newFormNo = String.format("FORM-%03d", number);
			}

			dto.setForm_no(newFormNo);
			int compliancePeriod = Integer.parseInt(dto.getCompliance_period());
			int result = repo.InsertForm(dto.getForm_no(), dto.getTitle_text_english(), dto.getAlias_name(),
					dto.getActive(), dto.getModule_id(), dto.getCharacteristic_id(), dto.getSub_characteristic_id(),
					dto.getRecurrence(), dto.getStart_month(), compliancePeriod, dto.getEffective_date(),
					dto.getText_english(), dto.getCreated_by());

			if (result != 1) {
				return "Form insert failed";
			}

			Integer formId = repo.getLastFormId();
			if (dto.getQuestions() != null && !dto.getQuestions().isEmpty()) {
				for (FormQuestionDto qdto : dto.getQuestions()) {
					questionRepo.insertQuestion(
					        formId,
					        qdto.getQuestionlabel(),
					        qdto.getQuestionname(),
					        qdto.getDescription(),
					        qdto.getAnswertypeid(),
					        qdto.getValidation_type(),
					        qdto.getValidation_answer(),
					        qdto.getRequired_answer()
					        
					);

					Integer questionId = questionRepo.getLastQuestionId();
					System.out.println("QuestionId :: " + questionId);
					if (qdto.getOptions() != null && !qdto.getOptions().isEmpty()) {
						System.out.println("Options :: " + qdto.getOptions());
						for (OptionDto odto : qdto.getOptions()) {
							System.out.println("Option Text :: " + odto.getOptiontext());
							optionRepo.InsertOption(questionId, odto.getOptiontext());
						}
					}
				}
			}

			return "Success";

		} catch (Exception e) {
			e.printStackTrace();
			return "Error: " + e.getMessage();
		}
	}

	
	@Transactional
	public String updateForm(FormMasterDto dto) {

	    try {

	        // 1. Update Form
	        int formUpdate = repo.updateForm(
	                dto.getId(),
	                dto.getTitle_text_english(),
	                dto.getAlias_name(),
	                dto.getModule_id(),
	                dto.getCharacteristic_id(),
	                dto.getSub_characteristic_id(),
	                dto.getRecurrence(),
	                dto.getStart_month(),
	                dto.getCompliance_period(),
	                dto.getEffective_date(),
	                dto.getText_english(),
	                dto.getActive(),
	                dto.getUpdate_by()
	        );

	        if (formUpdate != 1) {
	            return "Form update failed";
	        }

	        Integer formId = dto.getId();

	        // 2. Delete Old Options
	        optionRepo.deleteOptionsByFormId(formId);

	        // 3. Delete Old Questions
	        questionRepo.deleteQuestionsByFormId(formId);

	        // 4. Insert New Questions
	        if (dto.getQuestions() != null && !dto.getQuestions().isEmpty()) {

	            for (FormQuestionDto qdto : dto.getQuestions()) {

	                questionRepo.insertQuestion(
	                        formId,
	                        qdto.getQuestionlabel(),
	                        qdto.getQuestionname(),
	                        qdto.getDescription(),
	                        qdto.getAnswertypeid(),
	                        qdto.getValidation_type(),
	                        qdto.getValidation_answer(),
	                        qdto.getRequired_answer()
	                );

	                Integer questionId = questionRepo.getLastQuestionId();

	                // 5. Insert New Options
	                if (qdto.getOptions() != null && !qdto.getOptions().isEmpty()) {

	                    for (OptionDto odto : qdto.getOptions()) {

	                        optionRepo.InsertOption(
	                                questionId,
	                                odto.getOptiontext()
	                        );
	                    }
	                }
	            }
	        }

	        return "Success";

	    } catch (Exception e) {

	        e.printStackTrace();
	        return "Error : " + e.getMessage();
	    }
	}
	
	
	
	String ErrorMsg = "";

	public List<Map<String, Object>> ModuleDataServise() {
		return repo.getModuleName();
	}

	public List<Map<String, Object>> CharacteristicServise(int moduleId) {
		return repo.getCharacteristic(moduleId);
	}

	public List<Map<String, Object>> SubCharacteristicServise(int characteristicId) {
		return repo.getSubCharacteristic(characteristicId);
	}

	public List<Map<String, Object>> RecurrenceServise() {
		return repo.getRecurrence();
	}

	public List<Map<String, Object>> StartMonthServise() {
		return repo.getStartMonth();
	}

	public List<Map<String, Object>> getFormDataService(int adminId) {
      return  repo.getFromDataInRepository(adminId);
	}

	
	
	
	public boolean validation(FormMasterDto dto) {
		if (dto.getForm_no() == null || dto.getForm_no().trim().isEmpty()) {
			ErrorMsg = "Form No required !";
			return false;
		}

		if (dto.getTitle_text_english() == null || dto.getTitle_text_english().trim().isEmpty()) {
			ErrorMsg = "Title Text required !";
			return false;
		}

		if (dto.getTitle_text_english().trim().length() < 3 || dto.getTitle_text_english().trim().length() > 100) {
			ErrorMsg = "Title Text English must be between 3 and 100 characters!";
			return false;
		}

		String titlePattern = "^[A-Za-z ]+$";
		if (!dto.getTitle_text_english().trim().matches(titlePattern)) {
			ErrorMsg = "Title Text Only letters are allowed!";
			return false;
		}

		if (dto.getAlias_name() == null || dto.getAlias_name().trim().isEmpty()) {
			ErrorMsg = "Alias Name required !";
			return false;
		}

		if (dto.getAlias_name().trim().length() < 3 || dto.getAlias_name().trim().length() > 50) {
			ErrorMsg = "Alias Name must be between 3 and 64 characters!";
			return false;
		}

		String aliasPattern = "^[A-Za-z ]+$";
		if (!dto.getAlias_name().trim().matches(aliasPattern)) {
			ErrorMsg = "Alias Name Only letters are allowed !";
			return false;
		}

		if (dto.getModule_id() <= 0) {
			ErrorMsg = "Please Select Module!";
			return false;
		}

		if (dto.getCharacteristic_id() <= 0) {
			ErrorMsg = "Please Select Characteristic!";
			return false;
		}

		if (dto.getSub_characteristic_id() <= 0) {
			ErrorMsg = "Please Select SubCharacteristic!";
			return false;
		}

		if (dto.getRecurrence() == null || dto.getRecurrence().trim().isEmpty()) {
			ErrorMsg = "Please Select Recurrence!";
			return false;
		}

		if (dto.getStart_month() == null || dto.getStart_month().trim().isEmpty()) {
			ErrorMsg = "Please Select Start Month!";
			return false;
		}

		if (dto.getCompliance_period() == null || dto.getCompliance_period().trim().isEmpty()) {
			ErrorMsg = "Compliance Period required!";
			return false;
		}

		if (!dto.getCompliance_period().matches("^[0-9]+$")) {
			ErrorMsg = "Compliance period only number allowed !";
			return false;
		}

		int period = Integer.parseInt(dto.getCompliance_period());
		if (period < 1 || period > 12) {
			ErrorMsg = "Compliance Period must be between 1 to 12!";
			return false;
		}

		if (dto.getEffective_date() == null) {
			ErrorMsg = "Effective Date is required!";
			return false;
		}

		if (dto.getText_english() == null || dto.getText_english().trim().isEmpty()) {
			ErrorMsg = "Description required!";
			return false;
		}

		if (dto.getText_english().trim().length() < 3 || dto.getText_english().trim().length() > 255) {
			ErrorMsg = "Description length must be between 3 and 255!";
			return false;
		}
		return true;
	}


	@Transactional
	public String deleteForm(int formId) {

	    repo.deleteQuestionOptions(formId);
	    repo.deleteQuestions(formId);
	    repo.deleteForm(formId);

	    return "Deleted Successfully";
	}



	public List<Map<String, Object>> getQuestions(Integer formId) {

	    List<Map<String, Object>> questions =
	            repo.getQuestionsByFormId(formId);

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


	public String FormNoService() {
		String lastFormNo = repo.getLastFormNo();
		String newFormNo;

		if (lastFormNo == null || lastFormNo.isEmpty()) {
			newFormNo = "FORM-001";
		} else {
			String numberPart = lastFormNo.replace("FORM-", "").replace("F0RM-", "");
			int number = Integer.parseInt(numberPart);
			number++;
			newFormNo = String.format("FORM-%03d", number);
		}
		return newFormNo;
	}

}