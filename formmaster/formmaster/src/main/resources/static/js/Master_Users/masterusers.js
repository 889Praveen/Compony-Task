
let errorSpan = document.getElementById("Error");
DataDispaly();
/*-----------------------------------------------------------------------------Validation-------------------------------------------------------*/
function validetion() {
	let FistName = $('#first_name').val().trim();
	let LastName = $('#last_name').val().trim();
	let email = $('#email').val().trim().trim();
	let contact = $('#contact').val().trim();
	let gender = $('#gender').val();
	let valid_from = $('#valid_from').val();
	let valid_to = $('#valid_to').val();
	let role = $('#role').val();
	let fileInput = $('#file')[0];

	errorSpan.style.display = "none";

	let file = fileInput.files[0];

	if (file) {

	    let fileName = file.name.toLowerCase();

	    let allowedExtensions = [
	        ".jpg", ".jpeg", ".png", ".gif", ".bmp",
	        ".webp", ".svg", ".ico", ".tif", ".tiff", ".avif"
	    ];

	    let isValid = allowedExtensions.some(ext => fileName.endsWith(ext));

	    if (!isValid) {
	        toastr.warning("Please select a valid image file!");
	        return false;
	    }
	}
	
	if (FistName == "") {
		//errorSpan.style.display = "block";
		//	errorSpan.innerHTML = "First Name required !";
		toastr.warning("First Name required !")
		return false;
	}
	if (!/^[A-Za-z ]+$/.test(FistName.trim())) {
		//errorSpan.style.display = "block";
		toastr.warning("First Name only letters allowed !");
		return false;
	}
	if (FistName.length < 3 || FistName.length > 64) {
		//	errorSpan.style.display = "block";
		toastr.warning("First Name minimum 3 and maxmum 64 characters !");
		return false;
	}
	
	if (LastName == "") {
		//	errorSpan.style.display = "block";
		toastr.warning("Last Name required !");
		return false;
	}
	
	if (LastName.length < 3 || LastName.length > 64) {
			//	errorSpan.style.display = "block";
			toastr.warning("LastName minimum 3 and maxmum 64 characters !");
			return false;
		}
	
	if (!/^[A-Za-z ]+$/.test(LastName)) {
		//	errorSpan.style.display = "block";
		toastr.warning("Last Name only letters allowed !");
		return false;
	}
	if (LastName.length < 3) {
		//errorSpan.style.display = "block";
		toastr.warning("Last Name minimum 3 characters !");
		return false;
	}
	if (email == "") {
		//errorSpan.style.display = "block";
		toastr.warning("Email required !");
		return false;
	}
	//let emailPattern = /^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$/;
	let emailPattern = /^[A-Za-z0-9._%+-]+@[A-Za-z0-9-]+(\.[A-Za-z0-9-]+)+$/;
	if (!emailPattern.test(email)) {
		//errorSpan.style.display = "block";
		toastr.warning("Invalid Email Format !");
		return false;
	}
	if (contact == "") {
		//	errorSpan.style.display = "block";
		toastr.warning("Contact Number required !");
		return false;
	}
	if (!/^[0-9]{10}$/.test(contact)) {
		//	errorSpan.style.display = "block";
		toastr.warning("Contact Number must be 10 digits !");
		return false;
	}
	if (gender == "") {
		//	errorSpan.style.display = "block";
		toastr.warning("Please Select Gender !");
		return false;
	}
	if (valid_from == "") {
		//errorSpan.style.display = "block";
		toastr.warning("Valid From required !");
		return false;
	}
	if (valid_to == "") {
		//	errorSpan.style.display = "block";
		toastr.warning("Valid To required !");
		return false;
	}
	let fromParts = valid_from.split("/");
	let toParts = valid_to.split("/");

	let fromDateObj = new Date(fromParts[2], fromParts[1] - 1, fromParts[0]);
	let toDateObj = new Date(toParts[2], toParts[1] - 1, toParts[0]);

	if (fromDateObj >= toDateObj) {
		toastr.warning("From Date must be less than To Date!");
		//errorSpan.style.display = "block";
		return false;
	}
	
	
	if (role == "" || role == 0) {
		//errorSpan.style.display = "block";
		toastr.warning("Please Select Role !");
		return false;
	}
	return true;
}




/*------------------------------------------------------------Add/Edit/Delete Button----------------------------------------------------------------------*/

//Add

let tempvar = false;
let EditUserId = null;
let DeleteUserId = null;
$(document).on('click', '.client_add_btn', function() {
	tempvar = false;
	Image = "";

	$('#file').val('');
	$('#first_name').val("");
	$('#last_name').val("");
	$('#email').val('').prop('readonly', false);
	$('#contact').val("");
	$('#gender').val("").selectpicker('refresh');
	$('#valid_from').val("");
	$('#valid_to').val("");
	$('#role').val("").selectpicker('refresh');
	$('#user-preview').attr('src', 'assets/images/users/default_user.png');
	$('#active-div').hide();
	$('#remove-btn').hide();

})

//Edit
$(document).on('click', '.edit-user-btn', function() {
	let table = $('#users_datatable').DataTable();
	let rowData = table.row($(this).closest('tr')).data();
	errorSpan.style.display = "none";

	$('#first_name').val(rowData.first_name);
	$('#last_name').val(rowData.last_name);
	//$('#email').val(rowData.email);
	$('#email').val(rowData.email).prop('readonly', true);
	$('#contact').val(rowData.contact_no);
	$('#gender').val(rowData.gender).selectpicker('refresh');
	$('#valid_from').val(rowData.valid_from);
	$('#valid_to').val(rowData.valid_to);
	$('#role').val(rowData.role_id).selectpicker('refresh');
	$('#active').prop('checked', rowData.active == 1);

	if (rowData.images) {
		$('#user-preview').attr('src', '/images/' + rowData.images);
		Image = "existing:" + rowData.images;
	} else {
		$('#user-preview').attr('src', '/images/default.jpg');
		Image = "";
	}

	tempvar = true;
	EditUserId = rowData.id;
	$("#portfolio_details").hide();
	$("#portfolio_add_detail").show();
	$('#active-div').show();
	$('#remove-btn').show();
})

//Delete
$(document).on('click', '.text-danger', function() {

	let table = $('#users_datatable').DataTable();
	let rowData = table.row($(this).closest('tr')).data();
	DeleteUserId = rowData.id;
	$.confirm({
		title: 'Delete Record..!',
		content: 'Please be sure before deleting record',
		theme: 'material',
		icon: 'fa fa-warning',
		type: 'red',
		buttons: {
			omg: {
				text: 'Delete',
				btnClass: 'btn-red',
			},
			close: function() {
			}
		}
	});
});

$(document).on('click', '.btn-red', function() {
	DeleteUsers();
});

//search
$("#searchbtn").click(function() {
	let name = $('#search-name').val().trim();
	let roleId = $('#search-role').val().trim();
	Search(name, roleId)
	$("#searchcollapse").trigger('click');
});
$(document).on('click', '.show-details-table', function() {

	// Clear search fields
	$('#search-name').val('');
	$('#search-role').val('').selectpicker('refresh');

	// Destroy existing datatable
	if ($.fn.DataTable.isDataTable('#users_datatable')) {
		$('#users_datatable').DataTable().clear().destroy();
	}

	// Reload all data
	DataDispaly();
});

/*------------------------------------------------------------------------- Add,Edit,Delete,Display function --------------------------------------------------------------*/
$('#master-user-save').on('click', function() {
	if (tempvar) {
		UsersEdit();
	}
	else if (!tempvar) {
		UsersAdd();
	}
});

let Image = "";
/*$('#file').on('change', function(event) {
	const file = event.target.files[0];
	if (file) {
		const reader = new FileReader();
		reader.onload = function(e) {
			$('#user-preview').attr('src', e.target.result);
			Image = e.target.result;
		};
		reader.readAsDataURL(file);
	}
});
*/

$('#file').on('change', function (event) {

    const file = event.target.files[0];

    if (!file) return;

    // Allow all image formats
    if (!file.type.startsWith("image/")) {
        toastr.warning("Please select a valid image file!");
        $(this).val('');
        $('#user-preview').attr('src', '/images/default.jpg');
        Image = "";
        return;
    }

    const reader = new FileReader();

    reader.onload = function (e) {
        $('#user-preview').attr('src', e.target.result);
        Image = e.target.result;
    };

    reader.readAsDataURL(file);

});



function UsersAdd() {
	
	if (!validetion()) { return; }
	let data = {
		active: 1,
		images: Image,
		first_name: $('#first_name').val().trim(),
		last_name: $('#last_name').val().trim(),
		email: $('#email').val().trim(),
		contact_no: $('#contact').val().trim(),
		gender: $('#gender').val().trim(),
		valid_from: $('#valid_from').val().trim(),
		valid_to: $('#valid_to').val().trim(),
		role_id: $('#role').val().trim()
	};

	fetch("/api/users", {
		method: "POST",
		headers: { "Content-Type": "application/json" },
		body: JSON.stringify(data)
	})
		.then(Respons => { return Respons.text() })
		.then(data => {
			if (data == "Success") {
				DataDispaly();
				$("#portfolio_details").show();
				$("#portfolio_add_detail").hide();
				errorSpan.style.display = "none";
				toastr.success("User account created successfully.");
			}
			else {
				//errorSpan.style.display = "block";
				toastr.error(data);
			}
		})
		.catch(error => {
			toastr.error("An unexpected error occurred. Please reload the page and try again.", error);
		})
}

function UsersEdit() {

	if (!validetion()) { return; }
	let data = {
		active: $('#active').is(':checked') ? 1 : 0,
		images: Image,
		id: EditUserId,
		first_name: $('#first_name').val(),
		last_name: $('#last_name').val(),
		email: $('#email').val(),
		contact_no: $('#contact').val(),
		gender: $('#gender').val(),
		valid_from: $('#valid_from').val(),
		valid_to: $('#valid_to').val(),
		role_id: $('#role').val(),
		updated_by: localStorage.getItem("userId")
	};

	fetch("/api/EditUsers", {
		method: "POST",
		headers: { "Content-Type": "application/json" },
		body: JSON.stringify(data)
	})
		.then(data => {
			if (data.status == 201) {
				DataDispaly();
				errorSpan.style.display = "none";
				$("#portfolio_details").show();
				$("#portfolio_add_detail").hide();
			} else if (data.status == 400) {
				return data.text().then(res => {
					//errorSpan.style.display = "block";
				     toastr.error(res);
				})
			}
		})
		.catch(res => { toastr.error("Some Error Please Try Again !", res.error) })
}

//Delete Users
function DeleteUsers() {



	fetch(`/api/delete/${DeleteUserId}`, {
		method: "DELETE"
	})
		.then(res => {
			if (res.status == 204) {
				DataDispaly();
			}
			else if (res.status == 404) {
				showToast("User Not Found!", "error");
			}
			else {
				showToast("Some Error In Delete Process!", "error");
			}
		})

		.catch(res => {
		showToast("Some Error In Delete Proccess Please Try Again !", res.error);
		})

}

//Serch
function Search(name, role) {

	if ($.fn.DataTable.isDataTable('#users_datatable')) {
		$('#users_datatable').DataTable().clear().destroy();
	}

	let data = {
		first_name: name,
		role_id: role
	};
	
	fetch("/api/search", {
		method: "POST",
		headers: { "Content-Type": "application/json" },
		body: JSON.stringify(data)
	})
		.then(res => res.json())
		.then(data => {

			$('#users_datatable').DataTable({
				destroy: true,
				scrollX: true,
				"bAutoWidth": true,
				paging: true,
				data: data,
				"bLengthChange": false,
				"columnDefs": [{
					"targets": [8],
					"orderable": false
				}],
				"pageLength": 10,
				fixedColumns: {
					rightColumns: 1,
					leftColumns: 0
				},
				columns: [
					{
						data: null,

						render: function(data, type, row) {

							let imagePath = row.images
								? `/images/${row.images}`
								: '/images/default.jpg';

							return `
							<td class="text-center">
                            <h2 class="table-avatar">
							<a href="javascript:void(0)" data-toggle="popover" data-trigger="hover" data-html="true"
							  data-placement="right" data-title="<img src='${imagePath}'
																			 width='150'
																			 height='150'
																			 class='border_radius6'>
																   ">

							<img src="${imagePath}" alt="User Image" class="img-radius avatar"
																		 style="
																			width:40px;
																			height:40px;
																			border-radius:50%;
																			object-fit:cover;
							 "></a><span>${row.first_name} ${row.last_name}</span>
							</h2>
						</td>`;
						}
					},
					{ data: "email" },
					{ data: "contact_no" },
					{ data: "valid_from" },
					{ data: "valid_to" },
					{ data: "gender", render: function(data) { return data == 1 ? "Male" : "Female"; } },
					{ data: "role" },
					{ data: "active", render: function(data) { return data > 0 ? "Yes" : "No"; } },
					{
						render: function(data, type, row) {
							return `
							        <a href="javascript:void(0)"
							           class="text-success fa-size edit-user-btn"
							           data-toggle="tooltip"
							           data-placement="bottom"
							           data-original-title="Edit">

							           <i class="fa fa-pencil"></i>
							        </a>
							        <span class="delete-user-alert">
							            <a href="javascript:void(0)"
							               class="text-danger fa-size"
							               data-toggle="tooltip"
							               data-placement="bottom"
							               data-original-title="Delete">
							               <i class="fa fa-trash"></i>
							            </a>
							        </span>`;
						}
					}
				],
				language: {
					paginate: {
						next: '<i class="fa fa-angle-double-right">',
						previous: '<i class="fa fa-angle-double-left">'
					}
				},
				"dom": '<"top"pif>rt<"clear">'
			});


		})
}

//Display Users
function DataDispaly() {
	if ($.fn.DataTable.isDataTable('#users_datatable')) {
		$('#users_datatable').DataTable().clear().destroy();
	}
	
	fetch("/api/display", {
		method: "POST"
	})
		.then(res => {
			return res.json();
		})
		.then(data => {
			$('#users_datatable').DataTable({
				destroy: true,
				scrollX: true,
				"bAutoWidth": true,
				paging: true,
				data: data,
				"bLengthChange": false,
				"columnDefs": [{
					"targets": [8],
					"orderable": false
				}],
				"pageLength": 10,
				fixedColumns: {
					rightColumns: 1,
					leftColumns: 0
				},
				columns: [
					{
						data: null,

						render: function(data, type, row) {

							let imagePath = row.images
								? `/images/${row.images}`
								: '/images/default.jpg';

							return `

							<td class="text-center">

								<h2 class="table-avatar">

									<a href="javascript:void(0)"
									   data-toggle="popover"
									   data-trigger="hover"
									   data-html="true"
									   data-placement="right"

									   data-title="
											<img src='${imagePath}'
												 width='150'
												 height='150'
												 class='border_radius6'>
									   ">

										<img src="${imagePath}"
											 alt="User Image"
											 class="img-radius avatar"
											 style="
												width:40px;
												height:40px;
												border-radius:50%;
												object-fit:cover;
											 "> </a>
									<span>
										${row.first_name} ${row.last_name}
									</span>

								</h2>

							</td>	`;
						}
					},
					{ data: "email" },
					{ data: "contact_no" },
					{ data: "valid_from" },
					{ data: "valid_to" },
					{ data: "gender", render: function(data) { return data == 1 ? "Male" : "Female"; } },
					{ data: "role" },
					{ data: "active", render: function(data) { return data > 0 ? "Yes" : "No"; } },
					{
						render: function(data, type, row) {
							return `
					        <a href="javascript:void(0)"
					           class="text-success fa-size edit-user-btn"
					           data-toggle="tooltip"
					           data-placement="bottom"
					           data-original-title="Edit">

					           <i class="fa fa-pencil"></i>
					        </a>
					        <span class="delete-user-alert">
					            <a href="javascript:void(0)"
					               class="text-danger fa-size"
					               data-toggle="tooltip"
					               data-placement="bottom"
					               data-original-title="Delete">
					               <i class="fa fa-trash"></i>
					            </a>
					        </span>`;
						}
					}
				],
				language: {
					paginate: {
						next: '<i class="fa fa-angle-double-right">',
						previous: '<i class="fa fa-angle-double-left">'
					}
				},
				"dom": '<"top"pif>rt<"clear">'
			});
		})
}

/*-------------------------------------------------------------------------Image Show Add Time after Select ---------------------------------------------------------*/

$('#file').on('change', function(event) {
	const file = event.target.files[0];
	if (file) {
		const reader = new FileReader();
		reader.onload = function(e) {
			$('#user-preview').attr('src', e.target.result);
		};
		reader.readAsDataURL(file);
	}
});

$('.fa-trash').parent().on('click', function() {

	$('#file').val('');
	Image = "existing:default.jpg";
	$('#user-preview').attr('src', '/images/default.jpg');

	fetch(`/api/removeimage/${EditUserId}`, {
		method: "DELETE"
	})

});


