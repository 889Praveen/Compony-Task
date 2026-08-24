

let questionList = [];
let editIndex = -1;
let editFormId = 0;



/*$('.addformquestion').on('show.bs.modal', function() {

	if (editIndex === -1) {
		resetQuestionModal();
	}
});*/

$('.addformquestion').on('hidden.bs.modal', function() {
	editIndex = -1;
	resetQuestionModal();
});

$(document).ready(function() {
	$('.selectpicker').selectpicker();
	loadQuestionTable();
	resetQuestionModal();
	bindOptionEvents();

	$('.client_add_btn').off('click').on('click', function() {
		$('#Title-text').val("");
		$('#Alias-name').val("");

		$('#active').prop('checked', true);

		$('#module').val('').selectpicker('refresh');
		$('#characteristic').val('').selectpicker('refresh');
		$('#sub_characteristic').val('').selectpicker('refresh');
		$('#recurrence').val('').selectpicker('refresh');
		$('#start_month').val('').selectpicker('refresh');

		$('#compliance-period').val("");
		$('#date_from').val("");
		$('#text_english').val("");
		$('#active').prop('checked', true);

		$('#activeDiv').hide();


		clearValidation();
		editFormId = 0;
		resetMainForm();
		loadAllDropdowns();




		//Form no API
		fetch("/api/formno", {
			method: "POST"
		})

			.then(res => { return res.text() })
			.then(FormNo => {
				$('#form-in').val(FormNo);
			})
			.catch(error => {
				toastr.error("Some Error Please try Again ! ");
			})
	});
});


function bindOptionEvents() {
	$(document).off("click", ".singlechoiceadd").on("click", ".singlechoiceadd", function() {
		addNewOptionRow(".singlechoicetable", "singlechoiceadd");
	});
	$(document).off("click", ".multichoiceadd").on("click", ".multichoiceadd", function() {
		addNewOptionRow(".multichoicetable", "multichoiceadd");
	});
	$(document).off("click", ".singleselectadd").on("click", ".singleselectadd", function() {
		addNewOptionRow(".singleselecttable", "singleselectadd");
	});
	$(document).off("click", ".multiselectadd").on("click", ".multiselectadd", function() {
		addNewOptionRow(".multiselecttable", "multiselectadd");
	});


	$(document).off("click", ".fa-minus-square-o").on("click", ".fa-minus-square-o", function() {
		const tbody = $(this).closest("tbody");
		if (tbody.find("tr").length > 1) {
			$(this).closest("tr").remove();
		} else {
			toastr.error("At least one option is required!");
		}
	});
}

function addNewOptionRow(tableClass, addBtnClass) {
	const newRow = `
            <tr>
                <td class="text-center border-0" width="5%"><i class="fa fa-arrow-right"></i></td>
                <td class="border-0 p-1">
                    <div class="form-group mb-0">
                        <input type="text" class="form-control option-input" placeholder="Enter an answer choice in English">
                    </div>
                </td>
                <td class="text-center border-0 p-0" width="3%">
                    <a href="javascript:void(0)" class="${addBtnClass}"><i class="fa fa-plus-square-o font_20 m-t-5 text-default"></i></a>
                </td>
                <td class="text-center border-0 p-0" width="3%">
                    <a href="javascript:void(0)" class=""><i class="fa fa-minus-square-o font_20 m-t-5 text-danger"></i></a>
                </td>
            </tr>`;
	$(tableClass + " tbody").append(newRow);
}



$(document).on("change", "#answertypeid", function() {
	hideAllAnswerTypeDiv();
	let val = $(this).val();
	if (val == "1") $(".singlechoicedata").show();
	else if (val == "2") $(".multichoicedata").show();
	else if (val == "5") $(".singleselectdata").show();
	else if (val == "6") $(".multiselectdata").show();
	else if (val == "7") $(".hidedatevalidation").show();
	else if (val == "3" || val == "4") $(".hidetextvalidation").show();
});

function hideAllAnswerTypeDiv() {
	$(".singlechoicedata, .multichoicedata, .singleselectdata, .multiselectdata").hide();
	$(".hidetextvalidation, .hidedatevalidation, .showanswershouldbe").hide();
}

$("#savequestion").click(function() {
	let questionLabel = $("#Question_Labe").val().trim();
	let questionName = $("#questionname").val().trim();
	let description = $("#description").val().trim();
	let answerTypeId = $("#answertypeid").val();

//	if (!questionLabel) return toastr.error("Enter Question Label");
	//if (!questionName) return toastr.error("Enter Question Name");
//	if (!answerTypeId) return toastr.error("Select Answer Type");


if (!questionLabel)
    return toastr.error("Enter Question Label");

if (questionLabel.length < 3)
    return toastr.error("Question Label must be at least 3 characters.");

if (questionLabel.length > 100)
    return toastr.error("Question Label cannot exceed 100 characters.");

if (!questionName)
    return toastr.error("Enter Question Name");

if (questionName.length < 3)
    return toastr.error("Question Name must be at least 3 characters.");

if (questionName.length > 100)
    return toastr.error("Question Name cannot exceed 100 characters.");

if (!answerTypeId)
    return toastr.error("Select Answer Type");

	/*let options = [];
	$(".option-input").each(function() {
		let val = $(this).val().trim();
		if (val) options.push({ optiontext: val });
	});*/

	let options = [];
	let tableClass = "";

	switch (parseInt(answerTypeId)) {
		case 1:
			tableClass = ".singlechoicetable";
			break;

		case 2:
			tableClass = ".multichoicetable";
			break;

		case 5:
			tableClass = ".singleselecttable";
			break;

		case 6:
			tableClass = ".multiselecttable";
			break;
	}

	let inputs = $(tableClass + " .option-input");

	if (inputs.length === 1 && inputs.eq(0).val().trim() === "") {
		toastr.error("The last remaining option must have a value.");
		inputs.eq(0).addClass("is-invalid");
		return;
	}


	$(tableClass + " .option-input").each(function() {
		let val = $(this).val().trim();
		if (val) {
			options.push({
				optiontext: val
			});
		}
	});

	let questionObj = {
		questionlabel: questionLabel,
		questionname: questionName,
		description: description,
		answertypeid: parseInt(answerTypeId),
		answertypename: $("#answertypeid option:selected").text(),
		required_answer: $("#reqans").is(":checked") ? 1 : 0,

		validation_answer: $("#validatans").is(":checked") ? 1 : 0,

		validation_type: $("#validationtype").val(),

		options: options
	};

	if (editIndex !== -1) {
		questionList[editIndex] = questionObj;
		editIndex = -1;
	} else {
		questionList.push(questionObj);
	}
	editIndex = -1;
	loadQuestionTable();
	resetQuestionModal();
	$('.addformquestion').modal('hide');
});


$(".save_port_details").off('click').on('click', function() {
	if (editFormId > 0) {
		updateForm();
	} else {
		saveForm();
	}
});

$(document).on('click', '.delete-user-alert', function() {

	let table = $('#form_datatable').DataTable();
	let rowData = table.row($(this).closest('tr')).data();

	let formId = rowData.id;

	$.confirm({
		title: 'Delete Record!',
		content: 'Are you sure you want to delete this record?',
		theme: 'material',
		icon: 'fa fa-warning',
		type: 'red',
		buttons: {
			delete: {
				text: 'Delete',
				btnClass: 'btn-red',
				action: function() {

					fetch('/api/DeleteForm', {
						method: 'POST',
						headers: {
							'Content-Type': 'application/json'
						},
						body: JSON.stringify({
							id: formId
						})
					})
						.then(res => res.text())
						.then(msg => {
							toastr.success(msg);
							loadData();
						})
						.catch(err => {
							console.error(err);
							toastr.error('Delete Failed!');
						});

				}
			},
			cancel: function() { }
		}
	});

});

function saveForm() {
	if (!validation()) return;

	let dateParts = $("#date_from").val().split("/");
	let formattedDate = dateParts[2] + "-" + dateParts[1] + "-" + dateParts[0];

	let formData = {
		form_no: $("#form-in").val(),
		title_text_english: $("#Title-text").val().trim(),
		alias_name: $("#Alias-name").val().trim(),
		module_id: $("#module").val(),
		characteristic_id: $("#characteristic").val(),
		sub_characteristic_id: $("#sub_characteristic").val(),
		recurrence: $("#recurrence").val(),
		start_month: $("#start_month").val(),
		compliance_period: $("#compliance-period").val(),
		effective_date: formattedDate,
		active: $("#active").is(":checked") ? 1 : 0,
		text_english: $("#text_english").val().trim(),
		created_by: localStorage.getItem("userId"),
		questions: questionList
	};

	fetch("/api/FormMasterAdd", {
		method: "POST",
		headers: { "Content-Type": "application/json" },
		body: JSON.stringify(formData)
	})
		.then(response => {
			if (response.status === 201) {
				clearValidation();
				editFormId = 0;
				$("#portfolio_add_detail").hide();
				$("#portfolio_details").show();
				questionList = [];
				loadQuestionTable();
				loadData();
			} else {
				return response.text().then(msg => {
					if (msg.includes("Title")) {
						$('#Title-text').addClass('is-invalid');
						//	$('#Error1').show().text(msg);
						toastr.error(msg);
					}
					else if (msg.includes("Alias")) {
						$('#Alias-name').addClass('is-invalid');
						//	$('#Error2').show().text(msg);
						toastr.error(msg);
					}
					else if (msg.includes("SubCharacteristic")) {
						$('#sub_characteristic').closest('.bootstrap-select').addClass('is-invalid');
						//	$('#SubCharacteristicError').show().text(msg);
						toastr.error(msg);
					}
					else if (msg.includes("Characteristic")) {
						$('#characteristic').closest('.bootstrap-select').addClass('is-invalid');
						//	$('#CharacteristicError').show().text(msg);
						toastr.error(msg);
					}
					else if (msg.includes("Module")) {
						$('#module').closest('.bootstrap-select').addClass('is-invalid');
						//	$('#ModuleError').show().text(msg);
						toastr.error(msg);
					}
					else if (msg.includes("Recurrence")) {
						$('#recurrence').closest('.bootstrap-select').addClass('is-invalid');
						//	$('#RecurrenceError').show().text(msg);
						toastr.error(msg);
					}
					else if (msg.includes("Start Month")) {
						$('#start_month').closest('.bootstrap-select').addClass('is-invalid');
						//	$('#StartMonthError').show().text(msg);
						toastr.error(msg);
					}
					else if (msg.includes("Compliance")) {
						$('#compliance-period').addClass('is-invalid');
						//	$('#Error3').show().text(msg);
						toastr.error(msg);
					}
					else if (msg.includes("Effective")) {
						$('#date_from').addClass('is-invalid');
						//	$('#Error-Effective').show().text(msg);
						toastr.error(msg);
					}
					else if (msg.includes("Description")) {
						$('#text_english').addClass('is-invalid');
						//	$('#Error5').show().text(msg);
						toastr.error(msg);
					}
					else {
						//	alert(msg);
						toastr.error(msg);
					}
				});
			}
		})
		.catch(err => {
			console.error(err);
			toastr.error("Server Error! Please try again.");
		});
}



function clearValidation() {

	$('.form-control').removeClass('is-invalid');
	$('.bootstrap-select').removeClass('is-invalid');

	$('small').hide().text('');

}

function loadQuestionTable() {
	let tbody = $("#formquestion_datatable tbody");
	tbody.empty();

	if (questionList.length === 0) {
		tbody.append('<tr><td colspan="5" class="text-center">No Questions Added</td></tr>');
		return;
	}

	questionList.forEach((item, i) => {
		let answerTypeName = getAnswerTypeName(item.answertypeid || item.answertypeId);

		let row = `
            <tr>
                <td>Q-${i + 1}</td>
                <td>${item.questionname || ''}</td>
                <td>${answerTypeName}</td>
                <td>${item.required_answer == 1 ? "Yes" : "No"}</td>
                <td class="text-center">
                    <a href="javascript:void(0)" class="text-success edit-question" 
                       data-index="${i}" data-toggle="modal" data-target=".addformquestion">
                        <i class="fa fa-pencil"></i>
                    </a>
                    <a href="javascript:void(0)" class="text-danger delete-question ml-2" 
                       data-index="${i}">
                        <i class="fa fa-trash"></i>
                    </a>
                </td>
            </tr>`;
		tbody.append(row);
	});
}


function getAnswerTypeName(id) {
	if (!id) return 'Unknown';

	const typeId = String(id).trim();

	const types = {
		"1": "Single Choice",
		"2": "Multiple Choice",
		"3": "Single Textbox",
		"4": "Multiline Textbox",
		"5": "Single Select Dropdown",
		"6": "Multi Select Dropdown",
		"7": "Date"
	};

	console.log(`Question ID: ${typeId} → Type: ${types[typeId] || 'Unknown'}`);
	return types[typeId] || 'Unknown';
}



$(document).on("click", ".edit-question", function() {
	editIndex = $(this).data("index");
	let q = questionList[editIndex];
	resetQuestionModal();

	$("#Question_Labe").val(q.questionlabel);
	$("#questionname").val(q.questionname);
	$("#description").val(q.description);
	$("#answertypeid").val(q.answertypeid).selectpicker('refresh').trigger('change');
	$("#reqans").prop("checked", q.required_answer == 1);

	$("#validatans").prop("checked", q.validation_answer == 1);

	$("#validationtype").val(q.validation_type);

	let tableClass = "", addClass = "";
	switch (parseInt(q.answertypeid)) {
		case 1: tableClass = ".singlechoicetable"; addClass = "singlechoiceadd"; break;
		case 2: tableClass = ".multichoicetable"; addClass = "multichoiceadd"; break;
		case 5: tableClass = ".singleselecttable"; addClass = "singleselectadd"; break;
		case 6: tableClass = ".multiselecttable"; addClass = "multiselectadd"; break;
	}

	if (tableClass && q.options && q.options.length > 0) {
		let tbody = $(tableClass + " tbody");
		tbody.empty();
		q.options.forEach(opt => {
			tbody.append(`
                    <tr>
                        <td class="text-center border-0" width="5%"><i class="fa fa-arrow-right"></i></td>
                        <td class="border-0 p-1"><div class="form-group mb-0"><input type="text" class="form-control option-input" value="${opt.optiontext}"></div></td>
                        <td class="text-center border-0 p-0" width="3%"><a href="javascript:void(0)" class="${addClass}"><i class="fa fa-plus-square-o font_20 m-t-5 text-default"></i></a></td>
                        <td class="text-center border-0 p-0" width="3%"><a href="javascript:void(0)" class=""><i class="fa fa-minus-square-o font_20 m-t-5 text-danger"></i></a></td>
                    </tr>
                `);
		});
	}
});

$(document).on("click", ".delete-question", function() {

	let index = $(this).data("index");

	$.confirm({
		title: 'Delete Question!',
		content: 'Are you sure you want to delete this question?',
		theme: 'material',
		icon: 'fa fa-warning',
		type: 'red',
		buttons: {
			delete: {
				text: 'Delete',
				btnClass: 'btn-red',
				action: function() {

					questionList.splice(index, 1);
					loadQuestionTable();

				}
			},
			cancel: function() {

			}
		}
	});

});



function resetQuestionModal() {

	// editIndex = -1;

	$("#Question_Labe").val("");
	$("#questionname").val("");
	$("#description").val("");

	$("#answertypeid").val("").selectpicker('refresh');

	$("#reqans").prop("checked", false);
	$("#validatans").prop("checked", false);

	$("#validationtype").val("");
	$("#validatans").prop("checked", false);

	hideAllAnswerTypeDiv();

	$(".singlechoicetable tbody").html(getDefaultRow("singlechoiceadd"));
	$(".multichoicetable tbody").html(getDefaultRow("multichoiceadd"));
	$(".singleselecttable tbody").html(getDefaultRow("singleselectadd"));
	$(".multiselecttable tbody").html(getDefaultRow("multiselectadd"));
}


function getDefaultRow(addClass) {
	return `
            <tr>
                <td class="text-center border-0" width="5%"><i class="fa fa-arrow-right"></i></td>
                <td class="border-0 p-1"><div class="form-group mb-0"><input type="text" class="form-control option-input" placeholder="Enter an answer choice in English"></div></td>
                <td class="text-center border-0 p-0" width="3%"><a href="javascript:void(0)" class="${addClass}"><i class="fa fa-plus-square-o font_20 m-t-5 text-default"></i></a></td>
                <td class="text-center border-0 p-0" width="3%"><a href="javascript:void(0)" class=""><i class="fa fa-minus-square-o font_20 m-t-5 text-danger"></i></a></td>
            </tr>`;
}

function resetMainForm() {
	$('#Title-text').val("");
	$('#Alias-name').val("");
	$('#compliance-period').val("");
	$('#date_from').val("");
	$('#text_english').val("");
	questionList = [];
	loadQuestionTable();
}



//<-------------------------------------Edit------------------------------------>



$(document).on("click", ".text-success", function() {
	let table = $('#form_datatable').DataTable();
	let rowData = table.row($(this).closest('tr')).data();

	editFormId = rowData.id;
	$('#form-in').val(rowData.form_no);
	$('#activeDiv').show();
	$('#Title-text').val(rowData.title_text_english || '');
	$('#Alias-name').val(rowData.alias_name || '');
	$('#compliance-period').val(rowData.compliance_period || '');
	$('#text_english').val(rowData.text_english || '');
	$('#active').prop('checked', rowData.active == 1);

	// Effective Date
	if (rowData.effective_date) {
		let dateParts = rowData.effective_date.split('-');
		let formattedDate = `${dateParts[2]}/${dateParts[1]}/${dateParts[0]}`;
		$('#date_from').val(formattedDate);
	} else {
		$('#date_from').val('');
	}

	loadAllDropdowns(() => {
		$('#module').val(rowData.module_id || '').selectpicker('refresh');

		if (rowData.module_id) {
			loadCharacteristic(rowData.module_id, () => {
				$('#characteristic').val(rowData.characteristic_id || '').selectpicker('refresh');

				if (rowData.characteristic_id) {
					loadSubCharacteristic(rowData.characteristic_id, () => {
						$('#sub_characteristic').val(rowData.sub_characteristic_id || '').selectpicker('refresh');
					});
				}
			});
		}

		$('#recurrence').val(rowData.recurrence || '').selectpicker('refresh');
		$('#start_month').val(rowData.start_month || '').selectpicker('refresh');
	});


	let questionsData = [];

	if (rowData.questions) {
		try {
			if (typeof rowData.questions === 'string') {
				questionsData = JSON.parse(rowData.questions);
			} else if (Array.isArray(rowData.questions)) {
				questionsData = rowData.questions;
			}
			console.log(" Successfully parsed questions:", questionsData);
		} catch (e) {
			console.error(" Failed to parse questions JSON:", e);
			questionsData = [];
		}
	}

	questionList = questionsData;
	loadQuestionTable();

	// Show form
	$("#portfolio_details").hide();
	$("#portfolio_add_detail").show();
});
function loadAllDropdowns(callback) {
	Promise.all([
		loadModules(),
		loadRecurrence(),
		loadStartMonth()
	]).then(() => {
		if (callback) callback();
	});
}



function updateForm() {
	if (!validation()) return;

	let dateParts = $("#date_from").val().split("/");
	let formattedDate = dateParts[2] + "-" + dateParts[1] + "-" + dateParts[0];

	let formData = {
		id: editFormId,
		title_text_english: $("#Title-text").val().trim(),
		alias_name: $("#Alias-name").val().trim(),
		module_id: $("#module").val(),
		characteristic_id: $("#characteristic").val(),
		sub_characteristic_id: $("#sub_characteristic").val(),
		recurrence: $("#recurrence").val(),
		start_month: $("#start_month").val(),
		compliance_period: $("#compliance-period").val(),
		effective_date: formattedDate,
		active: $("#active").is(":checked") ? 1 : 0,
		text_english: $("#text_english").val().trim(),
		update_by: localStorage.getItem("userId"),
		questions: questionList
	};

	fetch("/api/FormMasterUpdate", {
		method: "POST",
		headers: { "Content-Type": "application/json" },
		body: JSON.stringify(formData)
	})
		.then(res => {
			if (res.status === 200) {
				clearValidation();
				resetAfterSave();
			}
		})
		.catch(err => {
			console.error(err);
			toastr.error("Update Failed!");
		});
}


function resetAfterSave() {
	editFormId = 0;
	$("#portfolio_add_detail").hide();
	$("#portfolio_details").show();
	questionList = [];
	loadQuestionTable();
	loadData();
}





function validation() {
	$('.form-control').removeClass('is-invalid');
	$('.bootstrap-select').removeClass('is-invalid');
	$('small').hide().text('');

	let data = {
		form_no: $('#form-in').val().trim(),
		title_text_english: $('#Title-text').val().trim(),
		alias_name: $('#Alias-name').val().trim(),
		active: $('#active').is(':checked') ? 1 : 0,
		module_id: $('#module').val(),
		characteristic_id: $('#characteristic').val(),
		sub_characteristic_id: $('#sub_characteristic').val(),
		recurrence: $('#recurrence').val(),
		start_month: $('#start_month').val(),
		compliance_period: $('#compliance-period').val().trim(),
		effective_date: $('#date_from').val(),
		text_english: $('#text_english').val().trim()
	};

	let titlePattern = /^[A-Za-z ]+$/;
	let aliasPattern = /^[A-Za-z ]+$/;
	let numberPattern = /^[0-9]+$/;

	if (data.title_text_english == "") {
		$('#Title-text').addClass('is-invalid');
		//$('#Error1').show().text("Title Text required!");
		toastr.error("Title Text required!");
		return false;
	}
	if (data.title_text_english.length < 3 || data.title_text_english.length > 100) {
		$('#Title-text').addClass('is-invalid');
		//	$('#Error1').show().text("Title Text must be between 3 and 100 characters!");
		toastr.error("Title Text must be between 3 and 100 characters!");
		return false;
	}
	if (!titlePattern.test(data.title_text_english)) {
		$('#Title-text').addClass('is-invalid');
		//	$('#Error1').show().text("Title Text only letters allowed!");
		toastr.error("Title Text only letters allowed!")
		return false;
	}
	if (data.alias_name == "") {
		$('#Alias-name').addClass('is-invalid');
		//	$('#Error2').show().text("Alias Name required!");
		toastr.error("Alias Name required!")
		return false;
	}
	if (data.alias_name.length < 3 || data.alias_name.length > 50) {
		$('#Alias-name').addClass('is-invalid');
		//	$('#Error2').show().text("Alias Name must be between 3 and 50 characters!");
		toastr.error("Alias Name must be between 3 and 50 characters!")
		return false;
	}
	if (!aliasPattern.test(data.alias_name)) {
		$('#Alias-name').addClass('is-invalid');
		//	$('#Error2').show().text("Alias Name only letters allowed!");
		toastr.error("Alias Name only letters allowed!");
		return false;
	}
	if (data.module_id == "" || data.module_id <= 0) {
		$('#module').closest('.bootstrap-select').addClass('is-invalid');
		//$('#ModuleError').show().text("Please Select Module!");
		toastr.error("Please Select Module!");
		return false;
	}
	if (data.characteristic_id == "" || data.characteristic_id <= 0) {
		$('#characteristic').closest('.bootstrap-select').addClass('is-invalid');
		//$('#CharacteristicError').show().text("Please Select Characteristic!");
		toastr.error("Please Select Characteristic!");
		return false;
	}
	if (data.sub_characteristic_id == "" || data.sub_characteristic_id <= 0) {
		$('#sub_characteristic').closest('.bootstrap-select').addClass('is-invalid');
		//$('#SubCharacteristicError').show().text("Please Select SubCharacteristic!");
		toastr.error("Please Select SubCharacteristic!");
		return false;
	}
	if (data.recurrence == "") {
		$('#recurrence').closest('.bootstrap-select').addClass('is-invalid');
		//	$('#RecurrenceError').show().text("Please Select Recurrence!");
		toastr.error("Please Select Recurrence!");
		return false;
	}
	if (data.start_month == "") {
		$('#start_month').closest('.bootstrap-select').addClass('is-invalid');
		//	$('#StartMonthError').show().text("Please Select Start Month!");
		toastr.error("Please Select Start Month!");
		return false;
	}
	if (data.compliance_period == "") {
		$('#compliance-period').addClass('is-invalid');
		//	$('#Error3').show().text("Compliance Period required!");
		toastr.error("Compliance Period required!");
		return false;
	}
	if (!numberPattern.test(data.compliance_period)) {
		$('#compliance-period').addClass('is-invalid');
		//	$('#Error3').show().text("Only numbers allowed!");
		toastr.error("Only numbers allowed!");
		return false;
	}
	let period = parseInt(data.compliance_period);
	if (period < 1 || period > 12) {
		$('#compliance-period').addClass('is-invalid');
		//	$('#Error3').show().text("Compliance Period must be between 1 to 12!");
		toastr.error("Compliance Period must be between 1 to 12!");
		return false;
	}
	if (data.effective_date == "") {
		$('#date_from').addClass('is-invalid');
		//$('#Error-Effective').show().text("Effective Date required!");
		toastr.error("Effective Date required!");
		return false;
	}
	if (data.text_english == "") {
		$('#text_english').addClass('is-invalid');
		//$('#Error5').show().text("Description required!");
		toastr.error("Description required!");
		return false;
	}
	if (data.text_english.length < 3 || data.text_english.length > 255) {
		$('#text_english').addClass('is-invalid');
		//	$('#Error5').show().text("Description must be between 3 and 255 characters!");
		toastr.error("Description must be between 3 and 255 characters!");
		return false;
	}

	if (!questionList || questionList.length === 0) {
		//alert("Please add at least one question.");
		toastr.error("Please add at least one question.");
		return false;
	}
	return true;
}

// Load Modules
function loadModules() {
	return fetch("/api/module")
		.then(res => res.json())
		.then(data => {
			let option = `<option value="">Select</option>`;
			data.forEach(item => {
				option += `<option value="${item.id}">${item.module_name}</option>`;
			});
			$("#module").html(option).selectpicker('refresh');
			return true;
		});
}

// Load Recurrence
function loadRecurrence() {
	return fetch("/api/recurrance")
		.then(res => res.json())
		.then(data => {
			let option = `<option value="">Select</option>`;
			data.forEach(item => {
				option += `<option value="${item.recurranceid}">${item.recurrancename}</option>`;
			});
			$("#recurrence").html(option).selectpicker('refresh');
			return true;
		});
}

// Load Start Month
function loadStartMonth() {
	return fetch("/api/startmonth")
		.then(res => res.json())
		.then(data => {
			let option = `<option value="">Select</option>`;
			data.forEach(item => {
				option += `<option value="${item.monthid}">${item.monthname}</option>`;
			});
			$("#start_month").html(option).selectpicker('refresh');
			return true;
		});
}
function loadCharacteristic(moduleId, callback) {
	if (!moduleId) return;
	fetch("/api/characteristic/" + moduleId)
		.then(res => res.json())
		.then(data => {
			let option = `<option value="">Select</option>`;
			data.forEach(item => {
				option += `<option value="${item.id}">${item.characteristic_name}</option>`;
			});
			$("#characteristic").html(option).selectpicker('refresh');
			if (callback) callback();
		});
}

function loadSubCharacteristic(charId, callback) {
	if (!charId) return;
	fetch("/api/subcharacteristic/" + charId)
		.then(res => res.json())
		.then(data => {
			let option = `<option value="">Select</option>`;
			data.forEach(item => {
				option += `<option value="${item.id}">${item.sub_characteristic_name}</option>`;
			});
			$("#sub_characteristic").html(option).selectpicker('refresh');
			if (callback) callback();
		});
}

$(document).on("change", "#module", function() {

	let moduleId = $(this).val();
	if (moduleId == "") {
		$("#characteristic").html(`<option value="">Select</option>`);
		$("#sub_characteristic").html(`<option value="">Select</option>`);
		$('.selectpicker').selectpicker('refresh');
		return;
	}
	fetch("/api/characteristic/" + moduleId)
		.then(res => res.json())
		.then(data => {
			let option = `<option value="">Select</option>`;
			data.map(item => { option += `<option value="${item.id}">${item.characteristic_name}</option>`; });
			$("#characteristic").html(option);
			$("#sub_characteristic").html(`<option value="">Select</option>`);
			$('.selectpicker').selectpicker('refresh');
		});

});

$(document).on("change", "#characteristic", function() {

	let characteristicId = $(this).val();
	if (characteristicId == "") {
		$("#sub_characteristic").html(`<option value="">Select</option>`);
		$('.selectpicker').selectpicker('refresh');
		return;
	}
	fetch("/api/subcharacteristic/" + characteristicId)
		.then(res => res.json())
		.then(data => {
			let option = `<option value="">Select</option>`;
			data.map(item => { option += `<option value="${item.id}">${item.sub_characteristic_name}</option>`; });
			$("#sub_characteristic").html(option);
			$('.selectpicker').selectpicker('refresh');
		});

});

loadData();

function loadData() {
	///let data = {
	//created_by: localStorage.getItem("userId")
	//	};
	fetch("/api/getForms", {
		method: "POST"
	})
		.then(res => res.json())
		.then(data => {
			$('#form_datatable').DataTable({
				destroy: true,
				scrollX: true,
				data: data,
				"bAutoWidth": true,
				paging: true,
				"bLengthChange": false,
				"columnDefs": [{
					"targets": 3,
					"orderable": false
				}],


				fixedColumns: {
					rightColumns: 1,
					leftColumns: 0
				},

				columns: [
					{ data: "form_no" },
					{ data: "title_text_english" },
					{
						data: "active",
						render: function(data, type, row) {
							return data == 1 ? "Yes" : "No";
						}
					},
					{
						data: null,
						className: "text-center",
						render: function(data, type, row) {
							return `
							<a href="javascript:void(0)"
																					data-toggle="tooltip" data-placement="bottom" title=""
																					data-original-title="Edit"
																					class="text-success fa-size"><i
																						class="fa fa-pencil"></i></a> <span data-toggle="modal"
																					data-target="#all_question_preview">
																					<a href="javascript:void(0)" data-toggle="tooltip"
																						data-placement="bottom" title=""
																						data-original-title="Preview" class="text-info fa-size"  onclick="loadQuestionPreview('${row.id}')"><i
																							class="fa fa-eye"></i></a></span> <span class="delete-user-alert"><a
																						href="javascript:void(0)" class="text-danger fa-size"
																						data-toggle="tooltip" data-placement="bottom"
																						data-original-title="Delete"><i class="fa fa-trash"></i></a></span>
                            `;
						}
					}
				],

				scrollX: true,
				paging: true,
				pageLength: 10,

				language: {
					paginate: {
						next: '<i class="fa fa-angle-double-right">',
						previous: '<i class="fa fa-angle-double-left">'
					}
				},
				"dom": '<"top"pif>rt<"clear">'
			});

		});
}


function loadQuestionPreview(formId) {

	$.ajax({
		url: '/api/forms-Master/' + formId,
		type: 'GET',

		success: function(response) {

			let html = '';

			if (!response || response.length === 0) {

				$('#questionPreviewBody').html(`
                    <div class="alert alert-info text-center">
                        No Questions Found
                    </div>
                `);

				return;
			}

			response.forEach((q, index) => {

				let type = parseInt(q.answertypeid);

				html += `
                <div class="card mb-2 queshadow">
                    <div class="card-body">

                        <div class="row">
                            <div class="col-md-1">
                                <b>Q : ${index + 1}</b>
                            </div>

                            <div class="col-md-11">

                                <p class="font-weight-bold mb-1">
                                    ${q.questionlabel || ''}
                                </p>

                                <p class="mb-1">
                                    ${q.questionname || ''}
                                </p>

                                <small class="text-muted">
                                    ${q.description || ''}
                                </small>

                                <div class="mt-3">
                `;

				// Single Choice
				if (type === 1) {

					q.options.forEach((option, i) => {

						html += `
                        <div class="custom-control custom-radio mb-2">

                            <input type="radio"
                                   class="custom-control-input"
                                   id="radio_${q.questionid}_${i}"
                                   name="radio_${q.questionid}"
                                   data-questionid="${q.questionid}"
                                   value="${option}" disabled>

                            <label class="custom-control-label"
                                   for="radio_${q.questionid}_${i}">
                                   ${option}
                            </label>

                        </div>
                        `;
					});
				}

				// Multiple Choice
				else if (type === 2) {

					q.options.forEach((option, i) => {

						html += `
                        <div class="custom-control custom-checkbox mb-2">

                            <input type="checkbox"
                                   class="custom-control-input"
                                   id="check_${q.questionid}_${i}"
                                   data-questionid="${q.questionid}"
                                   value="${option}" disabled>

                            <label class="custom-control-label"
                                   for="check_${q.questionid}_${i}">
                                   ${option}
                            </label>

                        </div>
                        `;
					});
				}

				// Single Textbox
				else if (type === 3) {

					html += `
                    <input type="text"
                           class="form-control answer-text"
                           data-questionid="${q.questionid}"
                           placeholder="Enter Your Answer" readonly>
                    `;
				}

				// Multiline Textbox
				else if (type === 4) {

					html += `
                    <textarea
                        class="form-control answer-textarea"
                        rows="4"
                        data-questionid="${q.questionid}"
                        placeholder="Enter Your Answer" readonly></textarea>
                    `;
				}

				// Single Select Dropdown
				else if (type === 5) {

					html += `
                    <select class="form-control answer-select"
                            data-questionid="${q.questionid}" disabled>

                        <option value="">
                            Select
                        </option>
                    `;

					q.options.forEach(option => {

						html += `
                        <option value="${option}" >
                            ${option}
                        </option>
                        `;
					});

					html += `</select>`;
				}

				// Multi Select Dropdown
				else if (type === 6) {

					html += `
                    <select class="selectpicker form-control answer-multiselect"
                            multiple
                            data-questionid="${q.questionid}"
                            data-actions-box="true"
                            data-live-search="true"
                            title="Select" disabled>
                    `;

					q.options.forEach(opt => {

						let optionText = opt.optiontext || opt;

						html += `
                        <option value="${optionText}" >
                            ${optionText}
                        </option>
                        `;
					});

					html += `</select>`;
				}

				// Date
				else if (type === 7) {

					html += `
					<input type="date"
					       class="form-control answer-date"
					       data-questionid="${q.questionid}"
					       style="width:180px;" disabled>
					`;
				}

				html += `
                                </div>

                            </div>
                        </div>

                    </div>
                </div>
                `;
			});

			$('#questionPreviewBody').html(html);

			$('.selectpicker').selectpicker();
			$('.selectpicker').selectpicker('refresh');
		},

		error: function() {

			$('#questionPreviewBody').html(`
                <div class="alert alert-danger">
                    Failed To Load Questions
                </div>
            `);
		}
	});
}

$(document).on('click', '.previewBtn', function() {

	let formId = $('#formId').val();

	loadQuestionPreview(formId);

	$('#all_question_preview').modal('show');
});











//<===================================================================================================================>
