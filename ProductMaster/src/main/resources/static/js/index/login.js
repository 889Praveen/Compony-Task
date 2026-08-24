let errorSpan = document.getElementById("Error");


function loginvalidation() {
	//let username = document.getElementById("username").value;
	let email = document.getElementById("email").value.trim();
	let password = document.getElementById("password").value.trim();
	let emailpatten = /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/;

	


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

	
	return true;
}

function loginuser() {


	if (loginvalidation()) {
		let loginData = {
			
			email: document.getElementById("email").value,
			password: document.getElementById("password").value
		};


		fetch("/api/loginuser", {
			method: "POST",
			headers: { "Content-Type": "application/json" },
			body: JSON.stringify(loginData)
		})

			.then(res => {
				if (res.status == 201) {
					
					window.location.href = "/categorymaster";
					
				}
				return res.text();
			})

			.then(data => {
				errorSpan.innerHTML = data;
				errorSpan.style.display = "block";
			})

	}

}
