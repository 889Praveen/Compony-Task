
profileLoadData();

function profileLoadData()
{
	
	fetch("/api/getprofile")
	.then(res=>{
		return res.json();
	})
	.then(data=>{
		console.log(data);
		         let profile = data[0];
		         $("#first_name").text(profile.first_name);
		         $("#last_name").text(profile.last_name);
		         $("#email").text(profile.email);
				 $("#udemail").text(profile.email);
		         $("#contact_no").text(profile.contact_no);
				 $("#udcontact_no").text(profile.contact_no);
		         $("#role").text(profile.role);
		         $("#valid_from").text(profile.valid_from);
		         $("#valid_to").text(profile.valid_to);
				 if (profile.images) {
				                $('#user-preview').attr('src', '/images/' + profile.images);
				            } else {
				                $('#user-preview').attr('src', '/images/default.jpg');
				            }
				 let gender = "";
				             if (profile.gender == 1) {
				                 gender = "Male";
				             } else if (profile.gender == 2) {
				                 gender = "Female";
				             } else if (profile.gender == 3) {
				                 gender = "Other";
				             }

				             $("#gender").text(gender);
	})
	.catch(error=>{
		alert(error)
	})
}