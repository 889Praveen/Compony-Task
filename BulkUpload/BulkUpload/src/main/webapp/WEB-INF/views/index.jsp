<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>

<head>

    <title>Excel Import</title>


    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">


    <!-- Toastr CSS -->
    <link href="https://cdnjs.cloudflare.com/ajax/libs/toastr.js/latest/toastr.min.css"
          rel="stylesheet">



    <style>


        body{

            background:#f5f6fa;

        }


        .upload-card{

            margin-top:40px;

            border:none;

            border-radius:12px;

            box-shadow:0px 4px 15px rgba(0,0,0,0.15);

        }


        .card-header{

            font-size:22px;

            font-weight:bold;

        }



        .loader{

            display:none;

        }



        .required{

            color:red;

        }



    </style>



</head>



<body>



<div class="container">



    <!-- Upload Card -->


    <div class="card upload-card">



        <div class="card-header bg-primary text-white">


            Excel Import


        </div>





        <div class="card-body">



            <div class="row">



                <!-- File Select -->


                <div class="col-md-6">


                    <label class="form-label">


                        Select Excel File

                        <span class="required">*</span>


                    </label>



                    <input type="file"

                           id="excelFile"

                           class="form-control excelFileBulk"

                           accept=".xlsx,.xls">



                </div>





                <!-- Buttons -->


                <div class="col-md-6 d-flex align-items-end">


                    <button

                            type="button"

                            class="btn btn-success me-2 uploadButton"

                            disabled>


                        Upload


                    </button>





                    <button

                            type="button"

                            class="btn btn-danger me-2 uploadFileRemove">


                        Remove


                    </button>





                    <button

                            type="button"

                            class="btn btn-warning errorButton"

                            style="display:none;">


                        View Errors


                    </button>



                </div>




            </div>






            <!-- Loader -->


            <div class="loader text-center mt-4">


                <div class="spinner-border text-primary">


                </div>



                <h5 class="mt-2">


                    Uploading Excel...


                </h5>



            </div>






        </div>


    </div>






    <!-- Upload Summary -->



    <div class="card mt-4 summary-box"

         style="display:none;">



        <div class="card-header bg-success text-white">


            Upload Summary


        </div>





        <div class="card-body">



            <div class="row text-center">



                <div class="col-md-4">


                    <h2 id="totalRecords">

                        0

                    </h2>


                    <b>Total Records</b>


                </div>





                <div class="col-md-4">


                    <h2 class="text-success"

                        id="successRecords">


                        0


                    </h2>


                    <b>Imported</b>


                </div>





                <div class="col-md-4">


                    <h2 class="text-danger"

                        id="failedRecords">


                        0


                    </h2>


                    <b>Failed</b>


                </div>



            </div>


        </div>



    </div>




</div>









<!-- Error Modal -->


<div class="modal fade"

     id="errorModal"

     tabindex="-1">



    <div class="modal-dialog modal-lg">



        <div class="modal-content">





            <div class="modal-header bg-danger text-white">



                <h5 class="modal-title">


                    Excel Validation Errors


                </h5>





                <button type="button"

                        class="btn-close"

                        data-bs-dismiss="modal">

                </button>



            </div>







            <div class="modal-body">





                <table class="table table-bordered table-striped">



                    <thead class="table-dark">


                    <tr>


                        <th width="20%">Row</th>


                        <th width="20%">Cell</th>


                        <th>Error Message</th>


                    </tr>


                    </thead>





                    <tbody id="errorBody">



                    </tbody>





                </table>





            </div>




        </div>



    </div>



</div>










<!-- jQuery -->

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>





<!-- Bootstrap JS -->

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>





<!-- Toastr JS -->

<script src="https://cdnjs.cloudflare.com/ajax/libs/toastr.js/latest/toastr.min.js"></script>





<!-- XLSX Reader -->

<script src="https://cdnjs.cloudflare.com/ajax/libs/xlsx/0.18.5/xlsx.full.min.js"></script>





<!-- Custom JS -->

<script src="${pageContext.request.contextPath}/js/excelUpload.js"></script>



</body>


</html>