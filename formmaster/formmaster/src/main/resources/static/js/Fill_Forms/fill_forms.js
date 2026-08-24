loadData();

$('#fill-form-cansel').on('click', function() {
	
	$('.showformfill').hide();
	
})


function loadData() {

	fetch("/api/CreateFormData", {
		method: "POST"
	})
		.then(data => data.json())
		.then(res => {
			let html = '<option value="">Select</option>';
			res.forEach(item => {
				html += `				<option value="${item.id}"
				                  data-title="${item.title_text_english}"
				                  data-description="${item.text_english}">
				              ${item.title_text_english}
				          </option>`;
			});

			$("#formNameDropdown").html(html);
			$('.selectpicker').selectpicker('refresh');
		})
		.catch(error => {
			toastr.warning(error);
		});
}



let formQuestions = [];
function getValidationRegex(validationType) {
	switch (String(validationType)) {
		case "1": return /^[A-Za-z ]*$/;      // Only Character (letters + space)
		case "2": return /^[A-Za-z]*$/;       // Only Alphabet (letters, no space)
		case "3": return /^[A-Za-z0-9]*$/;    // Alphabet & Number
		default: return null;
	}
}

function getValidationMessage(validationType) {
	switch (String(validationType)) {
		case "1": return "Only letters and spaces are allowed";
		case "2": return "Only letters are allowed (no spaces)";
		case "3": return "Only letters and numbers are allowed";
		default: return "";
	}
}

$("#searchbtn").click(function() {

	let formId = $("#formNameDropdown").val();

	if (!formId) {
		$('.showformfill').hide();
		toastr.warning("Please select Form Name");
		return;
	}

	let selectedOption = $("#formNameDropdown option:selected");
	$("#formTitle").text(selectedOption.data("title"));
	$("#formDescription").text(selectedOption.data("description"));

	// Step 1: Check if already submitted
	fetch("/api/checkSubmitForm/" + formId)
		.then(res => {
			if (!res.ok) {
				return res.text().then(msg => { throw new Error(msg); });
			}
			return res.json();
		})
		.then(() => {
			fetch("/api/fill-form/" + formId)
				.then(res => res.json())
				.then(data => {
					formQuestions = data;
					console.log(data);

					let html = "";

					data.forEach((q, index) => {

						html += `
				
	            <div class="card mb-2 queshadow">
	                <div class="card-body">
	                    <div class="row pl-2 pr-2">
	                        <div class="col-xl-1 col-lg-1 col-sm-2 col-xs-12 colmspadding">
	                            <span class="question">Q : ${index + 1}</span>
	                        </div>

	                        <div class="col-xl-11 col-lg-11 col-sm-10 col-xs-12 colmspadding">
	                            <div class="form-group mb-0 text-justify">
	                                <p class="font-weight-700 mb-1 text-justify">
	                                    ${q.required_answer == 1 ? '<span class="text-danger">*</span> ' : ''}${q.questionlabel || ''}
	                                </p>
	                                <p class="mb-1">${q.questionname || ''}</p>
	                                ${q.description ? `<small class="text-muted">${q.description}</small>` : ''}
	                            </div>

	                            <div class="form-group mb-0">
	                                <div class="row pl-2 pr-2">
	            `;

						// Radio
						if (q.answertypeid == 1) {

							q.options.forEach((option, i) => {

								html += `
	                    <div class="col-xl-3 col-lg-3 col-sm-3 col-xs-12 colmspadding">
	                        <div class="custom-control custom-radio">
	                            <input type="radio"
	                                   id="radio_${q.questionid}_${i}"
	                                   name="radio_${q.questionid}"
									   value="${option}"
	                                   class="custom-control-input">

	                            <label class="custom-control-label font-weight-300 m-t-5"
	                                   for="radio_${q.questionid}_${i}">
	                                ${option}
	                            </label>
	                        </div>
	                    </div>`;
							});
						}

						// Checkbox
						else if (q.answertypeid == 2) {

							q.options.forEach((option, i) => {

								html += `
	                    <div class="col-xl-3 col-lg-3 col-sm-3 col-xs-12 colmspadding">
	                        <div class="custom-control custom-checkbox displayblock">
	                            <input type="checkbox"
	                                   id="check_${q.questionid}_${i}"
									   value="${option}"
									   name="check_${q.questionid}"
	                                   class="custom-control-input">

	                            <label class="custom-control-label font-weight-300 m-t-5"
	                                   for="check_${q.questionid}_${i}">
	                                ${option}
	                            </label>
	                        </div>
	                    </div>`;
							});
						}

						// Textbox
						else if (q.answertypeid == 3) {

							html += `
							                <div class="col-xl-7 col-lg-12 col-sm-12 col-xs-12 colmspadding">
							                    <input type="text"
												id="txt_${q.questionid}"
							                           class="form-control validated-input"
							                           data-vtype="${q.validation_answer == 1 ? (q.validation_type || 0) : 0}"
							                           placeholder="Enter Your Answer">
							                    <small class="text-danger validation-error" id="err_txt_${q.questionid}" style="display:none;"></small>
							                </div>`;
						}

						else if (q.answertypeid == 4) {

							html += `
							                <div class="col-xl-7 col-lg-12 col-sm-12 col-xs-12 colmspadding">
							                    <textarea class="form-control textareasize validated-input"
												id="textarea_${q.questionid}"
							                              data-vtype="${q.validation_answer == 1 ? (q.validation_type || 0) : 0}"
							                              placeholder="Enter Your Answer"></textarea>
							                    <small class="text-danger validation-error" id="err_textarea_${q.questionid}" style="display:none;"></small>
							                </div>`;
						}
						// Dropdown
						else if (q.answertypeid == 5) {

							html += `
	                <div class="col-xl-4 col-lg-12 col-sm-12 col-xs-12 colmspadding">
	                    <select id="dropdown_${q.questionid}" class="selectpicker" data-style="lineheight12 bg-transfer" data-live-search="true">
	                        <option value="" selected="selected">Select</option>`;

							q.options.forEach(option => {
								html += `<option>${option}</option>`;
							});

							html += `
	                    </select>
	                </div>`;
						}

						// Multi Select
						else if (q.answertypeid == 6) {

							html += `
	                <div class="col-xl-4 col-lg-12 col-sm-12 col-xs-12 colmspadding">
	                    <select id="multi_${q.questionid}" class="selectpicker"
	                            multiple
	                            data-selected-text-format="count"
	                            data-style="lineheight12 bg-transfer"
	                            data-actions-box="true">`;

							q.options.forEach(option => {
								html += `<option>${option}</option>`;
							});

							html += `
	                    </select>
	                </div>`;
						}

						// Date
						else if (q.answertypeid == 7) {

							html += `
	                <div class="col-xl-2 col-lg-12 col-sm-12 col-xs-12 colmspadding">
	                    <div class="input-group date">
	                        <input type="text"
							id="date_${q.questionid}"
	                               class="form-control qa-date-input"
	                               placeholder="dd/mm/yyyy">
	                        <span class="input-group-addon inputgroups">
	                            <i class="mdi mdi-calendar"></i>
	                        </span>
	                    </div>
	                </div>`;
						}

						html += `
	                                </div>
	                            </div>
	                        </div>
	                    </div>
	                </div>
	            </div>`;
					});

					$("#questionsContainer").html(html);

					$('.selectpicker').selectpicker();
					$('.selectpicker').selectpicker('refresh');

					$('.qa-date-input').closest('div').datepicker({
						autoclose: true,
						todayHighlight: true,
						format: "dd/mm/yyyy",
						clearBtn: true
					});

					$('.showformfill').slideDown();
				})
				.catch(err => {
				toastr.warning(err);
				});
		})
		.catch(err => {
			$('.showformfill').hide();
			toastr.warning("Your are Already From Submited..!");
		});
});
function validateForm() {

	let isValid = true;
	for (let q of formQuestions) {
		let answer = "";
		if (q.answertypeid == 1) {
			answer = $(`input[name='radio_${q.questionid}']:checked`).val() || "";
		}
		else if (q.answertypeid == 2) {
			let selected = [];
			$(`input[name='check_${q.questionid}']:checked`).each(function() {
				selected.push($(this).val());
			});
			answer = selected.join(",");
		}
		else if (q.answertypeid == 3) {
			answer = $(`#txt_${q.questionid}`).val().trim();
			if (q.validation_answer == 1 && answer !== "") {
				let regex = getValidationRegex(q.validation_type);
				if (regex && !regex.test(answer)) {
					toastr.warning(`Question "${q.questionlabel}" - ${getValidationMessage(q.validation_type)}`);
					isValid = false;
					break;
				}
			}
		}
		else if (q.answertypeid == 4) {
			answer = $(`#textarea_${q.questionid}`).val().trim();

			if (q.validation_answer == 1 && answer !== "") {
				let regex = getValidationRegex(q.validation_type);
				if (regex && !regex.test(answer)) {
					toastr.warning(`Question "${q.questionlabel}" - ${getValidationMessage(q.validation_type)}`);
					isValid = false;
					break;
				}
			}
		}
		else if (q.answertypeid == 5) {
			answer = $(`#dropdown_${q.questionid}`).val() || "";
		}
		else if (q.answertypeid == 6) {
			let selected = $(`#multi_${q.questionid}`).val();
			answer = selected ? selected.join(",") : "";
		}
		else if (q.answertypeid == 7) {
			answer = $(`#date_${q.questionid}`).val() || "";
		}

		// Required Validation
		if (q.required_answer == 1 && answer === "") {

			toastr.warning(`Question ${q.questionlabel} is required`);

			isValid = false;
			break;
		}
	}

	return isValid;
}

function getAnswers() {

	let answers = [];

	formQuestions.forEach(q => {

		let answer = "";

		if (q.answertypeid == 1) {
			answer = $(`input[name='radio_${q.questionid}']:checked`).val() || "";
		}
		else if (q.answertypeid == 2) {

			let selected = [];

			$(`input[name='check_${q.questionid}']:checked`).each(function() {
				selected.push($(this).val());
			});

			answer = selected.join(",");
		}
		else if (q.answertypeid == 3) {
			answer = $(`#txt_${q.questionid}`).val() || "";
		}
		else if (q.answertypeid == 4) {
			answer = $(`#textarea_${q.questionid}`).val() || "";
		}
		else if (q.answertypeid == 5) {
			answer = $(`#dropdown_${q.questionid}`).val() || "";
		}
		else if (q.answertypeid == 6) {

			let selected = $(`#multi_${q.questionid}`).val();

			answer = selected ? selected.join(",") : "";
		}
		else if (q.answertypeid == 7) {
			answer = $(`#date_${q.questionid}`).val() || "";
		}

		answers.push({
			questionid: q.questionid,
			answer: answer
		});

	});

	return answers;
}
$('#fill-froms-save').on('click', function() {

	if (!validateForm()) {
		return;
	}

	let request = {
		formid: $("#formNameDropdown").val(),
		answers: getAnswers()
	};

	fetch("/api/AnswarsSave", {
		method: "POST",
		headers: {
			"Content-Type": "application/json"
		},
		body: JSON.stringify(request)
	})
		.then(res => res.text())
		.then(data => {
			$('.showformfill').hide();
			loadData();
			//alert(data);
			toastr.success(data);
		})
		.catch(err => {
		toastr.warning(err);
		});

});

$(document).on('click', '.show-details-table', function() {

	$('#formNameDropdown').val('');

	$('.selectpicker').selectpicker('refresh');

	$('.showformfill').hide();

});







