let excelValid = false;

let excelErrors = [];


// Excel choose event
$(document).on("change", ".excelFileBulk", function () {

    let file = this.files[0];

    if (!file) {
        return;
    }
	let fileName = file.name.toLowerCase();

		   if (!fileName.endsWith(".xlsx") && !fileName.endsWith(".xls")) {

		       toastr.error(
		           "This file is invalid. Please upload a valid Excel sheet."
		       );
		   return;
		   }

    
    validateExcel(file);
	 
});




// Excel Validation

function validateExcel(file) {


    let reader = new FileReader();
    reader.onload = function(e){
    let data = new Uint8Array(e.target.result);
    let workbook = XLSX.read(data,{
            type:"array"
        });



        let sheetName = workbook.SheetNames[0];
        let sheet = workbook.Sheets[sheetName];
        let rows = XLSX.utils.sheet_to_json(sheet);

        excelErrors = [];
        rows.forEach(function(row,index){
        let rowNumber = index + 2;
            // Name

            if(!row.Name || row.Name.toString().trim()==""){

                excelErrors.push({
                    row:rowNumber,
                    cell:"A"+rowNumber,
                    message:"Name is required"
                });

            }
            else if(row.Name.length < 3){

                excelErrors.push({
                    row:rowNumber,
                    cell:"A"+rowNumber,
                    message:"Name minimum 3 characters"
                });

            }




            // Age

            if(!row.Age){


                excelErrors.push({
                    row:rowNumber,
                    cell:"B"+rowNumber,
                    message:"Age is required"
                });


            }
            else if(row.Age < 18 || row.Age > 60){


                excelErrors.push({
                    row:rowNumber,
                    cell:"B"+rowNumber,
                    message:"Age must be between 18-60"
                });


            }





            // Mobile

            let mobile = String(row.Mobile || "");


            if(!mobile){


                excelErrors.push({
                    row:rowNumber,
                    cell:"C"+rowNumber,
                    message:"Mobile is required"
                });


            }
            else if(!/^[0-9]{10}$/.test(mobile)){


                excelErrors.push({
                    row:rowNumber,
                    cell:"C"+rowNumber,
                    message:"Mobile must be 10 digits"
                });


            }




            // Email

            if(!row.Email){


                excelErrors.push({
                    row:rowNumber,
                    cell:"D"+rowNumber,
                    message:"Email is required"
                });


            }
            else if(!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(row.Email)){


                excelErrors.push({
                    row:rowNumber,
                    cell:"D"+rowNumber,
                    message:"Invalid email"
                });


            }





            // Gender

			if(!row.Gender || 
			   (row.Gender.toLowerCase() !== "male" && 
			    row.Gender.toLowerCase() !== "female")) {


			    excelErrors.push({

			        row: rowNumber,
			        cell: "E" + rowNumber,
			        message: "Gender must be Male/Female"

			    });

			}


            // City

            if(!row.City || row.City.trim()==""){


                excelErrors.push({
                    row:rowNumber,
                    cell:"F"+rowNumber,
                    message:"City is required"
                });


            }

            // Salary

            if(!row.Salary || row.Salary<=0){


                excelErrors.push({
                    row:rowNumber,
                    cell:"G"+rowNumber,
                    message:"Salary must be greater than zero"
                });


            }



        });


        if(excelErrors.length>0){

            excelValid=false;
            $(".uploadButton").prop("disabled",true);


            $(".errorButton").show();


            toastr.error(
                excelErrors.length+" validation errors found"
            );

        }
        else{

            excelValid=true;

            $(".uploadButton").prop("disabled",false);

            $(".errorButton").hide();


          /*  toastr.success(
                "Excel validation successful"
            );*/


        }


    };


    reader.readAsArrayBuffer(file);


}

// View Error Button Click

$(document).on("click",".errorButton",function(){

    $("#errorBody").html("");

    excelErrors.forEach(function(error){

        let row = `
        <tr>
            <td>${error.row}</td>

            <td>${error.cell}</td>

            <td>${error.message}</td>

        </tr>


        `;


        $("#errorBody").append(row);



    });



    $("#errorModal").modal("show");


});







// Upload

$(document).on("click",".uploadButton",function(){


    if(!excelValid){


        toastr.error(
            "Fix validation errors first"
        );


        return;

    }




    let file = $(".excelFileBulk")[0].files[0];



    let formData = new FormData();


    formData.append(
        "file",
        file
    );




    $(".loader").show();



    $.ajax({


        url:"/excel/upload",

        type:"POST",

        data:formData,

        processData:false,

        contentType:false,

        dataType:"text",



        success:function(response){

            
            $(".loader").hide();
			
			
			$(".excelFileBulk").val("");



			   excelValid=false;


			   excelErrors=[];



			   $(".errorButton").hide();



			   $(".uploadButton").prop(
			       "disabled",
			       true
			   );


            toastr.success(response);

        },


        error:function(xhr){

            $(".loader").hide();

            toastr.error(xhr.responseText || "Upload failed");

        }


    });



});








// Remove File

$(document).on("click",".uploadFileRemove",function(){



    $(".excelFileBulk").val("");



    excelValid=false;


    excelErrors=[];



    $(".errorButton").hide();



    $(".uploadButton").prop(
        "disabled",
        true
    );



});