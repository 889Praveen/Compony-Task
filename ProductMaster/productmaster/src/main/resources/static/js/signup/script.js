let errorSpan = document.getElementById("Error");

function validateUsername() {

	let username = document.getElementById("username").value.trim();
	let email = document.getElementById("email").value.trim();
	let password = document.getElementById("password").value.trim();
	let cpassword = document.getElementById("cpassword").value.trim();
	let emailpatten = /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/;
	let namePattern = /^[A-Za-z]+$/;
	let passwordpattern = /^[0-9]{6}$/;

	if (username === "") {
		errorSpan.innerHTML = "Username is required *";
		errorSpan.style.display = "block";
		return false;
	}

	if (!namePattern.test(username)) {
		errorSpan.innerHTML = "UserName can only contain letters  *";
		errorSpan.style.display = "block";
		return false;
	}



	if (email === "") {
		errorSpan.innerHTML = "Email required  *";
		errorSpan.style.display = "block";
		return false;
	}

	if (!emailpatten.test(email)) {
		errorSpan.innerHTML = "Invalide Email! Enter Valide Email like abc12@gmail.com*";
		errorSpan.style.display = "block";
		return false;
	}


	if (password === "") {
			errorSpan.innerHTML = "Password required *";
			errorSpan.style.display = "block";
			return false;
		}

		
		if (password.length < 8) {
			errorSpan.innerHTML = "Password must be at least 8 characters";
			errorSpan.style.display = "block";
			return false;
		}

		
		if (password.length > 20) {
			errorSpan.innerHTML = "Password must not exceed 20 characters";
			errorSpan.style.display = "block";
			return false;
		}

	
		if (!/[A-Z]/.test(password)) {
			errorSpan.innerHTML = "At least one uppercase letter required";
			errorSpan.style.display = "block";
			return false;
		}

		
		if (!/[a-z]/.test(password)) {
			errorSpan.innerHTML = "At least one lowercase letter required";
			errorSpan.style.display = "block";
			return false;
		}

		
		if (!/[0-9]/.test(password)) {
			errorSpan.innerHTML = "At least one number required";
			errorSpan.style.display = "block";
			return false;
		}

		
		if (!/[@#$%^&+=!]/.test(password)) {
			errorSpan.innerHTML = "At least one special character required (@#$%^&+=!)";
			errorSpan.style.display = "block";
			return false;
		}

		
		if (password.includes(" ")) {
			errorSpan.innerHTML = "Password should not contain spaces";
			errorSpan.style.display = "block";
			return false;
		}
	/*if (password.length < 6) {
		errorSpan.innerHTML = "Password must be at least 6 characters *";
		errorSpan.style.display = "block";
		return false;
	}*/

	/*if (!passwordpattern.test(password)) {
		errorSpan.innerHTML = "Password only 6 Digit. *";
		errorSpan.style.display = "block";
		return false;
	}*/	if (cpassword === "") {
			errorSpan.innerHTML = "Confirm Password required *";
			errorSpan.style.display = "block";
			return false;
		}


		if (password !== cpassword) {
			errorSpan.innerHTML = "Passwords do not match *";
			errorSpan.style.display = "block";
			return false;
		}

	if (password != cpassword) {
		errorSpan.innerHTML = "Password can not match. *";
		errorSpan.style.display = "block";
		return false;
	}


	errorSpan.style.display = "none";
	return true;
}


function registerUser() {

	if (validateUsername()) {
		let userData = {
			username: document.getElementById("username").value,
			email: document.getElementById("email").value,
			password: document.getElementById("password").value
		};

		fetch("/api/savedata", {
			method: "POST",
			headers: { "Content-Type": "application/json" },
			body: JSON.stringify(userData)
		})


			.then(res => {

				if (res.status == 201) {
					window.location.href = "/index";
				}
				return res.text()

			})
			.then(data => {
				errorSpan.innerHTML = data;
				errorSpan.style.display = "block";

			})


			.catch(err => {
				alert("Error occurred",err.error);
			});

		return false;
	}
}



function cancel() {
	window.location.href = "/index";
}






