/*
setTimeout(() => {
	window.location.href = "/index";
}, 1 * 60 * 1000);*/

let errorSpan = document.getElementById("Error");

DataDisplay();


function createCalegoryvalidetion() {

	let name = document.getElementById("categoryname").value.trim();
	let description = document.getElementById("categorydescription").value.trim();


	if (name === "") {
		errorSpan.innerHTML = "Please Enter Category Name !";
		errorSpan.style.display = "block";
		return false;
	}

	if (name.length < 3 || name.length > 50) {
		errorSpan.innerHTML = "Category Name must be between 3 and 50 characters!";
		errorSpan.style.display = "block";
		return false;
	}

	let nameRegex = /^[A-Za-z ]+$/;
	if (!nameRegex.test(name)) {
		errorSpan.innerHTML = "Category Name must contain only letters and spaces!";
		errorSpan.style.display = "block";
		return false;
	}
	if (description == "") {
		errorSpan.innerHTML = "Please Enter Description!";
		errorSpan.style.display = "block";
		return false;
	}

	if (description.length < 5 || description.length > 200) {
		errorSpan.innerHTML = "Description must be between 5 and 200 characters!";
		errorSpan.style.display = "block";
		return false;
	}


	/*let descRegex = /^[A-Za-z0-9 ,.]+$/;
	if (!descRegex.test(description)) {
		errorSpan.innerHTML = "Description contains invalid characters!";
		errorSpan.style.display = "block";
		return false;
	}*/

	return true;
}




let currentEditId = null;
let EditMode = false;
$('#category_table tbody').on('click', '.edit-btn', function() {

	EditMode = true;
	errorSpan.style.display = "none";
	$('#activeDiv').show();
	let rowData = $('#category_table').DataTable().row($(this).parents('tr')).data();
	currentEditId = rowData.id;
	document.getElementById("categoryname").value = rowData.categoryname;
	document.getElementById("categorydescription").value = rowData.description;
	document.getElementById("active").checked = (rowData.active === "Yes");
});



$('#AddModel').on('click', function() {
	EditMode = false;
	errorSpan.style.display = "none";
	$("#categoryname").val("");
	$("#categorydescription").val("");
	$('#activeDiv').hide();

});


$('#logout').on('click', function(e) {
	e.preventDefault(); //  stop page reload

	fetch("/api/logout", {
		method: "POST"
	})
	.then(res => {
		if (res.ok) {
			window.location.href = "/index"; 
		} else {
			alert("Logout Failed!");
		}
	})
	.catch(err => {
		console.error(err);
		alert("Error during logout!");
	});
});



$('#save-category-btn').on('click', function() {

	errorSpan.style.display = "none";
	let name = $("#categoryname").val().trim();
	let description = $("#categorydescription").val().trim();
	let isActive = $("#active").prop("checked") ? "Yes" : "No";

	if (!createCalegoryvalidetion()) {
		return;
	}

	if (EditMode) {
		updateCategory(currentEditId, name, description, isActive);
	} else {
		createCategory();
	}

});

$('#category_table tbody').on('click', '.delete-btn', function() {
	let rowData = $('#category_table').DataTable().row($(this).parents('tr')).data();

	deleteCategory(rowData.id);

})

/*<------------------------------------------------------------------------------------ Update Data --------------------------------------------------------------------------------------------->*/

function updateCategory(id, name, description, isActive) {

	let updateCategorymaster = {
		categoryid: id,
		active: isActive,
		categoryname: name,
		categorydescription: description
	};

	fetch("/api/updateCat", {
		method: "POST",
		headers: {
			"Content-Type": "application/json"
		},
		body: JSON.stringify(updateCategorymaster)
	})
		.then(updc => {

			if (updc.status == 201) {
				DataDisplay();
				$(".addmodal").modal("hide");
				$.toast({
					heading: 'Success!',
					text: 'Data Update Successfully.',
					position: 'top-right',
					loaderBg: '#5ba035',
					icon: 'success',
					hideAfter: 3000,
					stack: 1
				});

			} 
			else if (updc.status == 401)
			{
				window.location.href = "/index";
			} 
			else 
			{
				alert("Server error");
			}

		})
		.catch(err => {
			alert("excute Catch Block..!");
		});
}

/*<------------------------------------------------------------------------------------ Create Category  --------------------------------------------------------------------------------------------->*/

function createCategory() {

	if (createCalegoryvalidetion()) {

		let categoryData = {
			categoryname: document.getElementById("categoryname").value.trim(),
			categorydescription: document.getElementById("categorydescription").value.trim(),
			active: document.getElementById('active').checked ? "Yes" : "No"
		}


		fetch("/api/categorysave", {
			method: "POST",
			headers: { "Content-Type": "application/json" },
			body: JSON.stringify(categoryData)
		})

			.then(res => {

				if (res.status == 201) {

					$(".addmodal").modal("hide");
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

				else if (res.status == 400) {
					return res.text().then(msg => {
						errorSpan.innerHTML = msg;
						errorSpan.style.display = "block";
					});
				}

				else if (res.status == 401) {
					window.location.href = "/index";
				}

			});

	}
}


/*<-------------------------------------------------------------------------------------- Data Display Function ---------------------------------------------------------------------------------->*/


function DataDisplay() {

	fetch("/api/getdata", {
		method: "POST",
		headers: { "Content-Type": "application/json" }
	})
		.then(sess => {
			if (sess.status == 401) {
				window.location.href = "/index";
				return null;
			}
			return sess.json()
		})
	
		.then(data => {

			$('#category_table').DataTable({
				destroy: true,
				data: data,
				scrollX: true,
				scrollY: 295,
				scrollCollapse: true,
				lengthChange: false,
				paging: true,
				scrollX: true,
				fixedColumns: true,
				fixedColumns: {
					rightColumns: 0,
					leftColumns: 0
				},
				"columnDefs": [{
					"targets": [0],
					"orderable": false,
					"width": "2%",
				}],
				pageLength: 15,


				columns: [
					{

						render: function(data, type, row) {

							return `
					                <a class="edit-btn" data-id="${row.id}" data-toggle="modal" data-target=".addmodal" style="margin-right: 10px; ">
					                    <i class="fas fa-edit text-success"></i>
					                </a>
					                <a class="delete-btn" data-id="${row.id}">
					                    <i class="far fa-trash-alt text-danger"></i>
					                </a>`;
						}
					},
					{
						data: "active", render: function(data) {
							let color = data === "Yes" ? "badge-success" : "badge-danger";
							return `<span class="badge ${color}">${data}</span>`;
						}

					},
					{ data: "id" },
					{ data: "categoryname" },
					{ data: "description" }
				],


				dom: "<'row pl-0 pr-1'<'col-xl-9 col-lg-8 col-sm-8'pi><'col-xl-3 col-lg-4 col-sm-4'f>>t",
				language: {
					paginate: {
						next: '<i class="fa fa-angle-double-right"></i>',
						previous: '<i class="fa fa-angle-double-left"></i>'
					}
				}
			});
		});

}

/*<--------------------------------------------------------------------------------------- Delete Users Function ------------------------------------------------------------------------------------->*/

function deleteCategory(userId) {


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

					let deleteId = { categoryid: userId }

					fetch("/api/deletUsers", {
						method: "POST",
						headers: { "Content-Type": "application/json" },
						body: JSON.stringify(deleteId)
					})


						.then(Respon => {
							if (Respon.status == 201) {
								$.alert('Record deleted successfully!');
								DataDisplay();

							} else if (Respon.status == 401) {
								window.location.href = "/index";

							}
						})
						.catch(res =>{
							alert("Delete Category Error !",res);
						})
						{}
				}
			},

			cancel: {
				btnClass: 'btn-secondary btn-min-width',
				action: function() { }
			},

		}
	});


}

/*<------------------------------------------------------------------------------------------  ---------------------------------------------------------------------------------------------->*/
