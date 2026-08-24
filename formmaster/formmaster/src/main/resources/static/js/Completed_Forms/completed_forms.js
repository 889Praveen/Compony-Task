

loaddData();
function loaddData() {

	fetch("/api/completedForms", {
		method: "POST"
	})
		.then(response => response.json())
		.then(data => {
			$('#form_datatable').DataTable({
				destroy: true,
				scrollX: true,
				"bAutoWidth": true,
				paging: true,
				"bLengthChange": false,
				"columnDefs": [{
					"targets": 2,
					"orderable": false
				}],
				data: data,
				columns: [
					{ data: "completed_date" },
					{ data: "form_no" },
					{ data: "form_name" },
					{ data: "first_name" },
					{
						data: "responseid",
						render: function(data, type, row) {
							return `
									                   <button class="btn btn-info btn-sm previewBtn"
									                           data-id="${data}">
									                       <i class="fa fa-eye"></i>
									                   </button>
									               `;
						}
					}
				],
				"pageLength": 10,
				fixedColumns: {
					rightColumns: 1,
					leftColumns: 0
				},
				language: {
					paginate: {
						next: '<i class="fa fa-angle-double-right">',
						previous: '<i class="fa fa-angle-double-left">'
					}
				},
				"dom": '<"top"pif>rt<"clear">'
			});
		})
		.catch(error => {
			console.error(error);
		});

}


$(document).on("click", ".previewBtn", function() {

	let responseId = $(this).data("id");
	fetch("/api/preview/" + responseId)
		.then(res => res.json())
		.then(data => {
			let html = "";
			data.forEach((q, index) => {
				html += `
                    <div class="card mb-2 queshadow">
                        <div class="card-body">
                            <p class="font-weight-700 mb-1">
                                Q${index + 1}: ${q.questionlabel || ''}
                            </p>
                            <p class="mb-1 text-muted">${q.questionname || ''}</p>
                            <p class="mb-0"><strong>Answer:</strong> ${q.answer || '-'}</p>
                        </div>
                    </div>
                `;
			});

			$("#all_question_preview .modal-body").html(html);
			$("#all_question_preview").modal("show");
		})
		.catch(err => {
			console.error(err);
		});

});