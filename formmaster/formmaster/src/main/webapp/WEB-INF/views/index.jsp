
<!DOCTYPE html>
<html lang="en">

<head>
<title>Log In</title>
<meta charset='utf-8' />
<meta name='viewport' content='width=device-width, initial-scale=1.0'>
<meta http-equiv='Cache-Control'
	content='no-cache, no-store, must-revalidate' />
<meta http-equiv='X-UA-Compatible' content='IE=edge' />
<meta http-equiv='Pragma' content='no-cache'>

<link rel="shortcut icon" href="assets/images/favicon.png">
<link href="assets/css/icons.css" rel="stylesheet" type="text/css" />
<link href="assets/css/style.css" rel="stylesheet" type="text/css" />
<script src="assets/custom/plugins/theme/mytheme.js"></script>
<link href="assets/custom/plugins/theme/mytheme.css" rel="stylesheet"
	type="text/css" />
<link href="assets/css/bootstrap.min.css" rel="stylesheet"
	type="text/css" />
<!-- <link href="assets/plugins/bootstrap-select/css/bootstrap-select.min.css" rel="stylesheet" type="text/css" /> -->
<link rel="stylesheet" type="text/css" href="assets/login/login.css">

<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/toastr.js/latest/toastr.min.css">

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script
	src="https://cdnjs.cloudflare.com/ajax/libs/toastr.js/latest/toastr.min.js"></script>

<!-- Toastr CSS -->
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/toastr.js/latest/toastr.min.css">

<!-- jQuery -->
<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>

<!-- Toastr JS -->
<script src="https://cdnjs.cloudflare.com/ajax/libs/toastr.js/latest/toastr.min.js"></script>

</head>
<body>
	<div class="wrapper fadeInDown">
		<div id="formContent">
			<div class="fadeIn first">
				<img src="assets/images/e5logo.png" id="icon" alt="User Icon" />
			</div>
			<form name="loginForm" id="loginForm" class="loginforms">
				<input type="text" id="login" class="fadeIn second" name="username"
					placeholder="Enter Your Email "> <input type="password"
					id="password" class="fadeIn third" name="login"
					placeholder="Password" style="margin-left: 6%;"> <i
					class="fa fa-eye field-icon"></i>

				<!-- <div class="row">
                    <div class="col-md-12">
                        <select class="selectpicker" data-style="lineheight12 bg-transfer" style="width: 100%; margin: 5px; margin-left: 3%;">
                            <option selected="selected" value="">Select Module</option>
                            <option value="1">ENcheck</option>
                            <option value="2">GreenCheck</option>
                            <option value="3">HAScheck</option>
                            <option value="4">INDcheck</option>
                            <option value="5">REScheck</option>
                        </select>
                    </div>
                </div> -->

				<!-- <div class="checkbox checkbox-custom pull-left chkbox">
                    <input id="remember" type="checkbox">
                    <label for="remember">
                        Remember me
                    </label>
                </div> -->
				<div class="text-right">
					<a href="#" id="forgotPassword" class="text-dark forpw"
						data-toggle="modal"> Forgot your password? </a>
				</div>

				<div id="msg" class="errormsg mt-0" style="display: none;">
					<span class="errors">Incorrect Login details!</span>
				</div>
				<!-- <button type="submit" class="submit-form-button fadeIn fourth">
    Login
</button> -->
				<a href="#" class="submit-form-button fadeIn fourth" id="btnLogin">
					Login </a>


			</form>
		</div>
	</div>

	<!-- Reset Password Modal -->
	<div class="modal fade" id="resetPasswordModal" tabindex="-1"
		role="dialog" aria-labelledby="resetPasswordLabel" aria-hidden="true">
		<div class="modal-dialog modal-dialog-centered" role="document">
			<div class="modal-content">

				<div class="modal-header">
					<h5 class="modal-title" id="resetPasswordLabel">Reset Password</h5>
					<button type="button" class="close" data-dismiss="modal"
						aria-label="Close">
						<span>&times;</span>
					</button>
				</div>

				<div class="modal-body">

					<!-- Email -->
					<div class="form-group">
						<label>Email Address</label> <input type="email"
							class="form-control" id="resetEmail"
							placeholder="Enter your registered email">
					</div>

					<!-- New Password -->
					<div class="form-group">
						<label>New Password</label> <input type="password"
							class="form-control" id="newPassword"
							placeholder="Enter new password">
					</div>

					<!-- Repeat Password -->
					<div class="form-group">
						<label>Repeat Password</label> <input type="password"
							class="form-control" id="repeatPassword"
							placeholder="Re-enter new password">
					</div>

					<!-- Message -->
					<div id="resetMsg" class="text-danger" style="display: none;"></div>

				</div>

				<div class="modal-footer">
					<button type="button" class="btn btn-secondary"
						data-dismiss="modal">Cancel</button>

					<button type="button" class="btn btn-primary" id="btnResetPassword">
						Reset Password</button>
				</div>

			</div>
		</div>
	</div>
	<script src="assets/js/jquery.min.js"></script>
	<script src="assets/js/popper.min.js"></script>
	<script src="assets/js/bootstrap.min.js"></script>
	<!-- <script src="assets/plugins/bootstrap-select/js/bootstrap-select.js"></script> -->
	<script
		src="assets/custom/plugins/showpassword/hideShowPassword.min.js"></script>
	<script src="assets/login/main.js"></script>

	<script>

document.getElementById("btnLogin").addEventListener("click", function (e) {
    e.preventDefault();
    document.getElementById("loginForm").requestSubmit();
});

    $('#login').focus();
    $(document).keypress(function(e){
      if(e.which == 13) {
            document.getElementById('loginForm').requestSubmit();
        }
    });

    $('#password + .fa').on('click', function() {
        $(this).toggleClass('fa-eye-slash').toggleClass('fa-eye');
        $('#password').togglePassword();
    });

    document.getElementById('loginForm').addEventListener('submit', function (e) {
        e.preventDefault();

        var username = document.getElementById('login').value.trim();
        var password = document.getElementById('password').value.trim();

        if(username=="")
        	{
        	   toastr.error("Please Enter Email !");
        	   return;
        	}
        if(password=="")
        	{
        	   toastr.error("Please Enter Password !");
        	   return ;
        	}
        
        fetch('/auth/login', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ username: username, password: password })
        })
        .then(function (response) {
            if (!response.ok) {
            	
                return response.json().then(function (err) {
                    throw new Error(err.error || 'Login failed');
                });
            }
           
            return response.json();
        })
        .then(function (data) {
        	//toastr.success("Login Successful");
         localStorage.setItem("username", data.role === 'ADMIN' ? 'admin' : 'client');
           localStorage.setItem("displayName", data.firstName);
    if (data.role === 'ADMIN') {
        window.location.href = '/master_form';
    } else if (data.role === 'CLIENT') {
        window.location.href = '/fill_forms';
    } else {
        window.location.href = '/';
    }
})
        .catch(function (error) {
        	
            toastr.error(error.message);
            document.getElementById('msg').style.display = 'block';
        });
    });
    
    
    
    
    toastr.options = {
    	    "closeButton": true,
    	    "progressBar": true,
    	    "positionClass": "toast-top-right",
    	    "timeOut": "3000",
    	    "extendedTimeOut": "1000",
    	    "preventDuplicates": true
    	};
    
   

        $('#forgotPassword').click(function (e) {
            e.preventDefault();
            $('#resetPasswordModal').modal('show');
            
        });
        
        $("#btnResetPassword").click(function () {

        	
        	  let email= $("#resetEmail").val();
              let newPassword= $("#newPassword").val();
              let confirmPassword= $("#repeatPassword").val()
        	
        	if (email === "") {
        	    toastr.warning("Please enter your email.");
        	    return;
        	}
        	
        	
        	
            var data = {
                email: $("#resetEmail").val(),
                newPassword: $("#newPassword").val(),
                confirmPassword: $("#repeatPassword").val()
            };

            fetch("/api/reset-password", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(data)
            })
            .then(response => {
                if (response.status === 200) {
                    return response.text().then(result => {
                        //alert(result);
                        toastr.success(result);
                        $("#resetPasswordModal").modal("hide");
                    });
                } else {
                    return response.text().then(result => {
                       // alert(result);
                    	toastr.warning(result);
                    });
                }
            })
            .catch(error => {
                alert("Something went wrong.");
                console.log(error);
            });

        });
</script>
</body>
</html>
