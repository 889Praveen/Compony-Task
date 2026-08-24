
let errorSpan = document.getElementById("Error");

DataDisplay();

function validetion() {
	let subName = $('#subcategoryname').val().trim();
	let subDescription = $('#subdescription').val();
	let selectedText = $('.typecombo option:selected').text();
	let nameRegex = /^[A-Za-z ]{3,50}$/;
	//let descRegex = /^.{5,200}$/;
	let descRegex = /^[A-Za-z0-9\s]{5,200}$/;


	if (selectedText == "") {
		errorSpan.innerHTML = "Category required  !";
		errorSpan.style.display = "block";
		return false;
	}

	if (subName == "") {
		errorSpan.innerHTML = "Subcategory name must be required  !";
		errorSpan.style.display = "block";
		return false;
	}

	let letterRegex = /^[a-zA-Z\s]+$/;

	if (!letterRegex.test(subName)) {
		errorSpan.innerHTML = "Subcategory name must be Content Only Letters !";
		errorSpan.style.display = "block";
		return false;
	}

	if (!nameRegex.test(subName)) {
		errorSpan.innerHTML = "Subcategory name must be 3-50 required !";
		errorSpan.style.display = "block";
		return false;
	}

	if (subName == "") {
		errorSpan.innerHTML = "Subcategory name must be required  !";
		errorSpan.style.display = "block";
		return false;
	}

	if (subDescription.length < 3 || subDescription > 500) {
		errorSpan.innerHTML = "Description must be 5-500 characters *!";
		errorSpan.style.display = "block";
		return false;
	}

	errorSpan.innerHTML = "";
	return true;

}

let EditMode = false;
$('#addmodel').on('click', function() {
	EditMode = false;
	errorSpan.style.display = "none";
	CategoryNameSelect();
	$("#activeDiv").hide();
	$('#subcategoryname').val("");
	$('#subdescription').val("");

});

$(document).on('click', '.editbtn', function() {
	EditMode = true;
	errorSpan.style.display = "none";
	$('#subcategoryname').val("");
	$('#subdescription').val("");

	let rowData = $('#subcategory_table').DataTable().row($(this).parents('tr')).data();

	subCategoryId = rowData.subcategoryid;
	CategoryNameSelect();

	setTimeout(() => {
		$('#categoryDropdown').val(rowData.category.id).selectpicker('refresh');
	}, 100);
	$('#subcategoryname').val(rowData.subcategoryname);
	$('#subdescription').val(rowData.description);
	$("#active").prop("checked", rowData.active === "Yes");

	$("#activeDiv").show();
});



$('#subcategory').on('click', function() {

	let subName = $('#subcategoryname').val();
	let subDescription = $('#subdescription').val();
	let categoryId = $("#categoryDropdown").val();


	if (EditMode) {
		let Active = $("#active").prop("checked") ? "Yes" : "No";
		updateSubCategory(subCategoryId, Active, subName, subDescription);
	}
	else {
		Active = "Yes";
		createSubCategory(subName, subDescription, categoryId, Active);
	}
})

$('#subcategory_table tbody').on('click', '.delete-btn', function() {
	let rowData = $('#subcategory_table').DataTable().row($(this).parents('tr')).data();
	let id = rowData.subcategoryid;
	deleteSubCategory(id);
})



function createSubCategory(subName, subDescription, categoryId, Active) {
	if (validetion()) {
		let data = {
			categoryid: categoryId,
			subcategoryname: subName,
			categoryname: $('.typecombo option:selected').text(),
			description: subDescription,
			active: Active
		};

		fetch("/api/subcategorysave", {
			method: "POST",
			headers: { "Content-Type": "application/json" },
			body: JSON.stringify(data)
		})

			.then(res => {
				if (res.status == 201) {
					errorSpan.style.display = "";
					$('.addmodal').modal("hide");
					$.toast({
						heading: 'Success!',
						text: 'Data Save Successfully.',
						position: 'top-right',
						loaderBg: '#5ba035',
						icon: 'success',
						hideAfter: 3000,
						stack: 1
					});
					DataDisplay();
				}
				else {
					res.text().then(data => {
						errorSpan.innerHTML = data;
						errorSpan.style.display = "block";
					})
				}
			})
	}
}



/*SubCategory  Dropdown in Category Show */
function CategoryNameSelect() {

	fetch("/api/categoryget", {
		method: "POST"
	})
		.then(res => {
			if (res.status == 401) {
				window.location.href = "/index";
				return null;
			}
			return res.json()
		})
		.then(data => {
			let dropdown = $("#categoryDropdown");
			dropdown.empty();
			//    dropdown.append(`<option value="">Select Category</option>`);
			data.forEach(cat => {
				if (cat.active == "Yes") {
					dropdown.append(
						`<option value="${cat.id}">${cat.categoryname}</option>`
					);
				}
			});
			dropdown.selectpicker('refresh');

		});


}








function updateSubCategory(subCategoryId, Active, subName, subDescription) {

	let updateSubCategoryData = {
		subcategoryid: subCategoryId,
		categoryid: $("#categoryDropdown").val(),
		active: Active,
		subcategoryname: subName,
		categoryname: $('.typecombo option:selected').text(),
		description: subDescription
	}

	fetch("/api/updateSubCat", {
		method: "POST",
		headers: {
			"Content-Type": "application/json"
		},
		body: JSON.stringify(updateSubCategoryData)
	})
		.then(updc => {

			if (updc.status == 201) {
				DataDisplay();

				$(".addmodal").modal("hide");
				errorSpan.style.display = "";

				$.toast({
					heading: 'Success!',
					text: 'Data Update Successfully.',
					position: 'top-right',
					loaderBg: '#5ba035',
					icon: 'success',
					hideAfter: 3000,
					stack: 1
				});
			} else {
				updc.text().then(data => {
					errorSpan.innerHTML = data;
					errorSpan.style.display = "block";
				})
			}

		})
		.catch(err => {
			alert("Error ..!",err);
		});
}

/*Display Data */

function DataDisplay() {
	fetch("/api/subcategorydisplay", {
		method: 'POST',
		headers: { "Content-Type": "application/json" }
	})
		.then(res => {
			if (res.status == 401) {
				window.location.href = "/index";
				return null;
			}
			return res.json()
		})
		.then(data => {

			$('#subcategory_table').DataTable({
				destroy: true,
				scrollResize: true,
				scrollX: true,
				data: data,
				scrollY: 295,
				scrollCollapse: true,
				paging: true,
				lengthChange: false,
				scrollX: true,
				"bAutoWidth": true,
				paging: true,
				"bLengthChange": true,
				fixedColumns: true,
				"columnDefs": [{
					"targets": [0],
					"orderable": false,
					"width": "2%",
				}],
				"pageLength": 15,

				columns: [

					{
						data: null,
						render: function(row) {
							return `<span data-toggle="modal" data-target=".addmodal"> <a class="  editbtn "
															data-toggle="tooltip" data-placement="bottom"
															data-original-title="Edit" href="javascript:void(0);"> <i
																class="fas fa-edit m-r-5 text-success"></i>
														</a>
														
													</span> <a class=" delete-btn " data-toggle="tooltip"
														data-placement="bottom" data-original-title="Delete"
														href="javascript:void(0);"> <i
															class="far fa-trash-alt  text-danger"></i>
													</a>`;
						}
					},
					{
						data: "active",
						render: function(data) {
							let color = data === "Yes" ? "badge-success" : "badge-danger";
							return `<span class="badge ${color}">${data}</span>`;
						}
					},

					{ data: "subcategoryid" },

					{ data: "category.categoryname" },

					{ data: "subcategoryname" },

					{ data: "description" }

				],

				fixedColumns: {
					rightColumns: 0,
					leftColumns: 0
				},
				language: {
					paginate: {
						next: '<i class="fa fa-angle-double-right">',
						previous: '<i class="fa fa-angle-double-left">'
					}
				},
				dom:
					"<'row pl-0 pr-1'<'col-xl-9 col-lg-8 col-sm-8'pi><'col-xl-3 col-lg-4 col-sm-4'f>>" +
					"<'row pl-1 pr-1'<'col-xl-12 col-lg-12 col-sm-12'tr>>"

			});
		})
		.catch(res =>{
			alert("Subcategory Display Error !",res)
		})
		
}





function deleteSubCategory(subId) {


	$.confirm({
		title: 'Record will be permenantly deleted !',
		content: 'You wont be able to undo the action.',
		theme: 'material',
		// icon: 'fas fa-exclamation-triangle',
		type: 'red',
		buttons: {
			delete: {
				btnClass: 'btn-danger btn-min-width',
				action: function() {

					let deleteId = { subcategoryid: subId }

					fetch("/api/deletesub", {
						method: "POST",
						headers: { "Content-Type": "application/json" },
						body: JSON.stringify(deleteId)
					})


						.then(Respon => {
							if (Respon.status == 201) {
								DataDisplay();
								$.alert('Record deleted successfully!');
							}
							else {
								alert("Some Error For Delete SubCategory !");
							}
						})

				}
			},
			cancel: {
				btnClass: 'btn-secondary btn-min-width',
				action: function() { }
			},

		}
	});

}


