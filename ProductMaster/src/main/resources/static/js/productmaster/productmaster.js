let errorSpan = document.getElementById("Error");

Display();





function validateForm() {

	let productname = $('.fieldmandatory').val().trim();
	let description = $('.textareasize').val().trim();
	let categoryid = $('#category').val();
	let subid = $('#subcategory').val();
	let price = $('#price').val().trim();
	let manufacturedate = $('#start_date').val().trim();
	let serial = $('#productserialno').val().trim();
	let warranty = $('#textareasize').val().trim();
	let condition = $("input[name='optradio']:checked").val();
	let colours = $("input[name='option1']:checked");
	let discount = $('#discount').val().trim();
	let datefrom = $('#validfrom_date').val().trim();
	let dateto = $('#validto_date').val().trim();
	let image = $('#image').val();



	if (productname === "") {
		errorSpan.innerHTML = "Product Name is required!";
		errorSpan.style.display = "block";
		return false;
	}
	
	if (!/^[a-zA-Z\s]{3,100}$/.test(productname)) {
		errorSpan.innerHTML = "Invalid Product Name (3-100 characters)!";
		errorSpan.style.display = "block";
		return false;
	}


	if (description === "") {
		errorSpan.innerHTML = "Description is required!";
		errorSpan.style.display = "block";
		return false;
	}

	
	if (description.length < 3 || description.length > 500) {
		errorSpan.innerHTML = "Description must be 3 to 500 characters!";
		errorSpan.style.display = "block";
		return false;
	}

	
	

	
	
	
	if (!categoryid || categoryid == 0) {
		errorSpan.innerHTML = "Please select category!";
		errorSpan.style.display = "block";
		return false;
	}


	if (!subid || subid == 0) {
		errorSpan.innerHTML = "Please select subcategory!";
		errorSpan.style.display = "block";
		return false;
	}


	if (price === "") {
		errorSpan.innerHTML = "Price required!";
		errorSpan.style.display = "block";
		return false;
	}
	if (!/^\d+(\.\d{1,2})?$/.test(price)) {
		errorSpan.innerHTML = "Invalid price format!";
		errorSpan.style.display = "block";
		return false;
	}
	if (parseFloat(price) > 5000) {
		errorSpan.innerHTML = "Price cannot be more than 5000!";
		errorSpan.style.display = "block";
		return false;
	}


	if (manufacturedate === "") {
		errorSpan.innerHTML = "Manufacture date required!";
		errorSpan.style.display = "block";
		return false;
	}
	if (!/^\d{2}\/\d{2}\/\d{4}$/.test(manufacturedate)) {
		errorSpan.innerHTML = "Use format DD/MM/YYYY";
		errorSpan.style.display = "block";
		return false;
	}


	if (serial === "") {
		errorSpan.innerHTML = "Serial number required!";
		errorSpan.style.display = "block";
		return false;
	}
	if (!/^\d{1,10}$/.test(serial)) {
		errorSpan.innerHTML = "Product Serial No Only digits allowed (max 10)";
		errorSpan.style.display = "block";
		return false;
	}


	if (warranty === "") {
		errorSpan.innerHTML = "Warranty required!";
		errorSpan.style.display = "block";
		return false;
	}
	
	
	if (!/^[a-zA-Z0-9\s,.-]{5,500}$/.test(warranty)) {
		errorSpan.innerHTML = "Invalid warranty text!";
		errorSpan.style.display = "block";
		return false;
	}

	if (!image) {
		errorSpan.innerHTML = "Please upload image!";
		errorSpan.style.display = "block";
		return false;
	}

	if (!condition) {
		errorSpan.innerHTML = "Please select product condition!";
		errorSpan.style.display = "block";
		return false;
	}


	if (colours.length === 0) {
		errorSpan.innerHTML = "Please select at least one colour!";
		errorSpan.style.display = "block";
		return false;
	}


	if (discount === "") {
		errorSpan.innerHTML = "Discount required!";
		errorSpan.style.display = "block";
		return false;
	}
	if (!/^\d+$/.test(discount)) {
		errorSpan.innerHTML = "Only numbers allowed in discount!";
		errorSpan.style.display = "block";
		return false;
	}
	if (parseInt(discount) > 100) {
		errorSpan.innerHTML = "Discount cannot be more than 100!";
		errorSpan.style.display = "block";
		return false;
	}


	if (datefrom === "") {
		errorSpan.innerHTML = "Select From Date!";
		errorSpan.style.display = "block";
		return false;
	}
	if (!/^\d{2}\/\d{2}\/\d{4}$/.test(datefrom)) {
		errorSpan.innerHTML = "Invalid From Date!";
		return false;
	}

	if (dateto === "") {
		errorSpan.innerHTML = "Select To Date!";
		errorSpan.style.display = "block";
		return false;
	}
	if (!/^\d{2}\/\d{2}\/\d{4}$/.test(dateto)) {
		errorSpan.innerHTML = "Invalid To Date!";
		errorSpan.style.display = "block";
		return false;
	}

	let fromParts = datefrom.split("/");
	let toParts = dateto.split("/");

	let fromDateObj = new Date(fromParts[2], fromParts[1] - 1, fromParts[0]);
	let toDateObj = new Date(toParts[2], toParts[1] - 1, toParts[0]);

	if (fromDateObj >= toDateObj) {
		errorSpan.innerHTML = "From Date must be less than To Date!";
		errorSpan.style.display = "block";
		return false;
	}

	return true;
}



CategorySelect();
/*Productmasterpage Dropdown in Category Show */
function CategorySelect() {

	fetch("/api/categoryget", {
		method: "POST"
	})
		.then(res => res.json())
		.then(data => {
			let dropdown = $("#category");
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

$('#category').on('change', function() {
	let selectedId = $(this).val();
	subCategorySelect(selectedId);
});

/*subCategory DropDown in ProductMasster*/
function subCategorySelect(cid) {

	fetch("/api/subcategorydisplay", {
		method: "POST"
	})
		.then(res => res.json())
		.then(data => {
			let dropdown = $("#subcategory");
			dropdown.empty();
	
			data.forEach(sub => {
				if (sub.active == "Yes" && sub.category.id == cid) {
					dropdown.append(`<option value="${sub.subcategoryid}">${sub.subcategoryname}</option>`);
				}
			});
			dropdown.selectpicker('refresh');

		});
}

/*----------------------------------------------------------------------------------------------------------------------------------------------------*/
let EditModel = false;
let editProductId = null;
$('#AddModel').on('click', function() {
	editProductId = null;
	EditModel = false;
	$('.fieldmandatory').val("");
	$('.textareasize').val("");
	$('#start_date').val("");
	$('#productserialno').val("");
	$('#price').val("");
	$('#discount').val("");

	$('#category,#subcategory').val('').selectpicker('refresh');
	$("input[name='optradio']").prop('checked', false);
	$("input[name='option1']").prop('checked', false);
	$("#active").prop("checked", true);

	$('.fileinput').fileinput('clear');


	$('.fileinput-filename').text('');
	$('#activeDiv').hide();

});

/*----------------------------------------------------------------------------------------------------------------------------------------------------*/

$(document).on('click', '.editbtn', function() {

	EditModel = true;
	errorSpan.style.display = "none";

	let rowData = $('#product_table').DataTable().row($(this).parents('tr')).data();
	editProductId = rowData.productid;
	$('.fieldmandatory').val(rowData.productname);
	$('.textareasize').val(rowData.description);
	$('#start_date').val(rowData.manufacturedate);
	$('#productserialno').val(rowData.productserialno);
	$('#price').val(rowData.price);
	$('#textareasize').val(rowData.warrantyandsupport);
	$('#category').val(rowData.categoryid).selectpicker('refresh');
	subCategorySelect(rowData.categoryid);
	setTimeout(() => {$('#subcategory').val(rowData.subid).selectpicker('refresh');}, 400);
	
	$("input[name='optradio']").prop('checked', false);
	$("input[name='optradio']").filter(function() {
		return $(this).next("label").text().trim() === rowData.productcondition;
	}).prop('checked', true);

	let colours = [];
	if (rowData.pcolourid) {
		colours = rowData.pcolourid.split(",");
	}

	$("input[name='option1']").each(function() {
		$(this).prop('checked', colours.includes($(this).val()));
	});

	if (rowData.images) {
		$('#image').attr('src', '/images/' + rowData.images);
		$('.fileinput-filename').text(rowData.images);
	}

	$('#discount').val(rowData.discount);
	$('#validfrom_date').val(rowData.datefrom);
	$('#validto_date').val(rowData.dateto)

	$("#active").prop("checked", rowData.active === "Yes");
	$('#activeDiv').show();
})

/*----------------------------------------------------------------------------------------------------------------------------------------------------*/


$('#productsave').on('click', function() {

	errorSpan.style.display = "none";

	let data = {
		productid: editProductId,
		productname: $('.fieldmandatory').val(),
		description: $('.textareasize').val(),
		category: $("#category option:selected").text(),
		categoryid: $('#category').val(),
		subcategory: $("#subcategory option:selected").text(),
		subid: $('#subcategory').val(),
		price: $('#price').val(),
		manufacturedate: $('#start_date').val(),
		productserialno: $('#productserialno').val(),
		warrantyandsupport: $('#textareasize').val(),
		productcondition: $("input[name='optradio']:checked").next("label").text(),
		pcdid: $("input[name='optradio']:checked").val(),
		productcolourids: $("input[name='option1']:checked").map(function() { return $(this).val(); }).get().join(","),
		discount: $('#discount').val(),
		datefrom: $('#validfrom_date').val(),
		dateto: $('#validto_date').val(),
		active: $("#active").prop("checked") ? "Yes" : "No"
	}

	
	
	
	if (EditModel) {
		let fileInput = document.getElementById("image");

		if (fileInput.files.length > 0) {
			uploadImage().then(fileName => {
				data.images = fileName;
				update(data);
			});
		} else {
			data.images = $('.fileinput-filename').text().trim();
			update(data);
		}
	} else {

		let fileInput = document.getElementById("image");
		let existingImage = $('.fileinput-filename').text().trim();

		if (fileInput.files.length > 0) {
			uploadImage().then(fileName => {
				data.images = fileName;
				createdproductmaster(data);
			});
		} else {
			
			data.images = existingImage;
			createdproductmaster(data);
		}
	}

})

/*----------------------------------------------------------------------------------------------------------------------------------------------------*/
$(document).on('click', '.deletealert', function() {
	let rowData = $('#product_table').DataTable().row($(this).parents('tr')).data();
	let productId = rowData.productid;

	deleteproduct(productId);
});
/*-----------------------------------------------------------------------------------------------------------------------------------------------------*/
function createdproductmaster(data) {

	fetch("/api/createproduct", {
		method: 'POST',
		headers: { "Content-Type": "application/json" },
		body: JSON.stringify(data)
	})


		.then(data => {
			if (data.status == 201) {
				errorSpan.style.display = "none";
				Display();
				$('.modal').modal("hide");
				$.toast({
					heading: 'Success!',
					text: 'Data Save Successfully.',
					position: 'top-right',
					loaderBg: '#5ba035',
					icon: 'success',
					hideAfter: 3000,
					stack: 1
				});
			}
			else {
				Display();
				data.text().then(msg => {
					errorSpan.innerHTML = msg;
					errorSpan.style.display = "block";
				})

			}
		})
}

/*----------------------------------------------------------------------------------------------------------------------------------------------------*/

function update(data) {
	fetch("/api/update", {
		method: "POST",
		headers: { "Content-Type": "application/json" },
		body: JSON.stringify(data)
	})

		.then(res => {
			if (res.status == 201) {
				Display();
				$('.modal').modal("hide");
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
				res.text().then(msg => {
					errorSpan.innerHTML = msg;
					errorSpan.style.display = "block";
				})

			}
		})
}


/*----------------------------------------------------------------------------------------------------------------------------------------------------*/

function Display() {


	fetch("/api/display", {
		method: "POST",

	})

		.then(res => {
			if(res.status==401){
				window.location.href = "/index";
				return null; 
			}
			 return res.json() 
		 })
		.then(data => {

			$('#product_table tbody').empty();
			$('#product_table').DataTable({
				destroy: true,
				scrollResize: true,
				scrollX: true,
				// scrollY: 100,
				data: data,
				destroy: true,
				data: data,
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

				fixedColumns: {
					rightColumns: 0,
					leftColumns: 0
				},


				columns: [
					{
						data: null,
						render: function(row) {
							return `												<span data-toggle="modal" data-target=".addmodal">
												                <a class="editbtn" data-toggle="tooltip" data-placement="bottom" data-original-title="Edit"
												                  href="javascript:void(0);">
												                  <i class="fas fa-edit m-r-5 text-success"></i>
												                </a>
												              </span>

												              <a class=" deletealert " data-toggle="tooltip" data-placement="bottom" data-original-title="Delete"
												                href="javascript:void(0);">
												                <i class="far fa-trash-alt  text-danger"></i>
												              </a>`;
						}
					},

					{
						data: "active",
						render: d => d === "Yes"
							? '<span class="badge badge-success">Yes</span>'
							: '<span class="badge badge-danger">No</span>'
					},

					{
						data: "images",
						render: function(data) {
							return `<img src="/images/${data}" width="50"/>`;
						}
					},

					{ data: "productid" },
					{ data: "productname" },
					{ data: "description" },
					{ data: "category"     },
					{ data: "warrantyandsupport"},
					{ data: "price", render: d => d + " INR" },
					{ data: "discount", render: d => d + " %" }
				
				],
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
		.catch()
}

/*----------------------------------------------------------------------------------------------------------------------------------------------------*/

function uploadImage() {
	let fileInput = document.getElementById("image");
	let file = fileInput.files[0];

	if (fileInput.files.length === 0) {
		errorSpan.innerHTML = "Please Select Image* !!";
		errorSpan.style.display = "block";
		return;
	}

	let formData = new FormData();
	formData.append("image", file);

	return fetch("/api/upload", {
		method: "POST",
		body: formData
	})

		.then(res => res.text())
		.then(fileName => {

			return fileName;
		});
}

/*---------------------------------------------------------------------------------------------------------------------------------------------------*/


function deleteproduct(id) {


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
					fetch("/api/delete/" + id, {
						method: "POST"
					})


						.then(res => {
							if (res.status == 201) {
								$.alert('Record deleted successfully!');
								Display();
							}
						})

						.catch(ex => {
							alert("Server Error!");
							errorSpan.innerHTML = "Server Error: '" + ex + "' !";
							errorSpan.style.display = "block";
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