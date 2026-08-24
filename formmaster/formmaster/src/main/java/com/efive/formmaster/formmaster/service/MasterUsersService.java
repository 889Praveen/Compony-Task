package com.efive.formmaster.formmaster.service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.Base64;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.efive.formmaster.formmaster.entity.*;
import com.efive.formmaster.formmaster.dto.MasterUserDto;
import com.efive.formmaster.formmaster.repository.MasterUsersRepository;

@Service
public class MasterUsersService {

	@Autowired
	private JavaMailSender mailSender;
	@Autowired
	private MasterUsersRepository repo;
	@Autowired
	private PasswordEncoder passwordEncoder;
	String Errormsg;

	@Transactional
	public String addUser(MasterUserDto dto) {
		
		Optional<Users> userOpt = repo.findByEmail(dto.getEmail().trim());
		if (userOpt.isPresent()) {

		    Users user = userOpt.get();
		    String encodedPassword = passwordEncoder.encode(dto.getPassword());
		    if (user.getActive() == 9) {

		      user.setActive(dto.getActive());
		      user.setRole_id(dto.getRole_id());
		      user.setValid_from(dto.getValid_from());
		      user.setValid_to(dto.getValid_to());
		      user.setContact_no(dto.getContact_no());
		      user.setEmail(dto.getEmail());
		      user.setFirst_name(dto.getFirst_name());
		      user.setGender(dto.getGender());
		      user.setLast_name(dto.getLast_name());
		      user.setPassword(encodedPassword);
		      user.setImages(dto.getImages());
		      
		     Users result=repo.save(user);
		     System.out.println("::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::WFDSF::::::::::::::DFDAS"+result.getActive());
		  	return "Success";
		    }

		    return "Email already exists";
		} else if (validetion(dto)) {
			String encodedPassword = passwordEncoder.encode(dto.getPassword());
			int result = repo.insertUser(dto.getActive(), dto.getRole_id(), dto.getValid_from(), dto.getValid_to(),
					dto.getContact_no().trim(), dto.getEmail().trim().toLowerCase(), dto.getFirst_name().trim(),
					dto.getGender().trim(), dto.getLast_name().trim(), encodedPassword, dto.getImages(),dto.getCreated_by());

			if (result > 0) {
				return "Success";
			} else {
				return "Fail";
			}
		}
		return Errormsg;
	}

	public void sendPassword(MasterUserDto dto, String password) {
		try {
			SimpleMailMessage message = new SimpleMailMessage();
			message.setTo(dto.getEmail());
			message.setSubject("Your Login Credentials");
			message.setText("Hello " + dto.getFirst_name() + " " + dto.getLast_name() + " ,\n\n"
					+ "Your account has been created.\n" + "Email: " + dto.getEmail().trim().toLowerCase() + "\n" + "Password: " + password);
			mailSender.send(message);
		} catch (Exception e) {
			System.out.println("Invalide Email !");
		}
	}


	
	@Transactional
	public String editUserService(MasterUserDto dto) {

	    if (validetion(dto)) {

	        // Purana user record fetch karein (JpaRepository ka built-in findById)
	        Optional<Users> existingOpt = repo.findById(dto.getId());
	        if (existingOpt.isEmpty()) {
	            Errormsg = "User not found";
	            return Errormsg;
	        }
	      //  Users existingUser = existingOpt.get();

	        String fileName = saveImage(dto.getImages());
	        dto.setImages(fileName);

	       
			/*
			 * String passwordToSave = existingUser.getPassword(); String generatedPassword
			 * = null;
			 * 
			 * // Email change hua ya nahi check karein boolean emailChanged =
			 * !existingUser.getEmail().trim().equalsIgnoreCase(dto.getEmail().trim());
			 * 
			 * if (emailChanged) { generatedPassword =
			 * UUID.randomUUID().toString().substring(0, 8); passwordToSave =
			 * passwordEncoder.encode(generatedPassword); }
			 */

	        int msg = repo.edituser(dto.getId(), dto.getActive(), dto.getRole_id(), dto.getValid_from(),
	                dto.getValid_to(), dto.getContact_no().trim(), dto.getEmail().trim().toLowerCase(), dto.getFirst_name().trim(),
	                dto.getGender(), dto.getLast_name().trim(), dto.getImages(), dto.getUpdated_by());

	        if (msg > 0) {
	            return "Success";
	        } else {
	            return "Fail";
	        }
	    }
	    return Errormsg;
	}
	public String DeleteUserService(int id) {

		int result = repo.deleteuserRepo(id);

		if (result > 0) {
			return "Success";
		} else {
			return "Fail";
		}
	}

	public List<Map<String, Object>> showUsers(int adminId) {
		return repo.getUsers(adminId);
	}

	public ResponseEntity<?> SearchUsersService(MasterUserDto dto) {
	
		
		 List<Map<String, Object>> list =
		            repo.SearchUsers(dto.getFirst_name().trim(),
		                             dto.getRole_id(),
		                             dto.getCreated_by());
		return ResponseEntity.ok(list);
	}

	
	
	
	
	public boolean validetion(MasterUserDto dto) {
		
		if (dto.getFirst_name() == null || dto.getFirst_name().trim().isEmpty()) {
			Errormsg = "First name is required";
			return false;
		}
		if (!dto.getFirst_name().trim().matches("[A-Za-z ]+") ) {
			Errormsg = "First name must contain only letters";
			return false;
		}
		if (dto.getFirst_name().trim().length() < 3 || dto.getFirst_name().trim().length()>64){
			Errormsg = "Please enter a first name that is at least 3 characters long (maximum 64) !";
			return false;
		}
		if (dto.getLast_name().trim() == null || dto.getLast_name().trim().isEmpty()) {
			Errormsg = "Last name is required";
			return false;
		}
		if (!dto.getLast_name().matches("[A-Za-z ]+")) {
			Errormsg = "last name must contain only letters";
			return false;
		}
		if (dto.getLast_name().trim().length() < 3 || dto.getLast_name().trim().length()>64) {
			Errormsg = "Please enter a last name that is at least 3 characters long (maximum 64) !";
			return false;
		}
		if (dto.getEmail() == null || dto.getEmail().trim().isEmpty()) {
			Errormsg = "Email is required";
			return false;
		}
		if (!dto.getEmail().trim().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)+$")) {
		    Errormsg = "Invalid email format";
		    return false;
		}
		if (dto.getContact_no() == null || dto.getContact_no().trim().isEmpty()) {
				Errormsg = "Contact number is required";
			return false;
		}
		if (!dto.getContact_no().trim().matches("\\d{10}")) {
			Errormsg = "Contact number must be 10 digits";
			return false;
		}
		if (dto.getGender().trim() == null || dto.getGender().trim().isEmpty()) {
			Errormsg = "Gender is required";
			return false;
		}
		if (dto.getValid_from().trim() == null || dto.getValid_from().trim().isEmpty() || dto.getValid_to().trim() == null
				|| dto.getValid_to().isEmpty()) {
			Errormsg = "Valid From and Valid To required";
			return false;
		}

		String from = dto.getValid_from().trim();
		String to = dto.getValid_to().trim();

		String[] fromParts = from.split("/");
		String[] toParts = to.split("/");

		LocalDate fromDate = LocalDate.of(Integer.parseInt(fromParts[2]), Integer.parseInt(fromParts[1]),
				Integer.parseInt(fromParts[0]));

		LocalDate toDate = LocalDate.of(Integer.parseInt(toParts[2]), Integer.parseInt(toParts[1]),
				Integer.parseInt(toParts[0]));

		if (!fromDate.isBefore(toDate)) {
			Errormsg = "Valid From must be less than Valid To";
			return false;
		}

		if (dto.getRole_id() <= 0) {
			Errormsg = "Role is required";
			return false;
		}
		return true;
	}

	public String saveImage(String base64Image) {
		try {
			if (base64Image == null || base64Image.isEmpty()) {
				return "";
			}
			if (base64Image.startsWith("existing:")) {
				return base64Image.replace("existing:", "");
			}

			String[] parts = base64Image.split(",", 2);
			String metaPart = parts[0];
			String dataPart = parts[1];

			String ext = metaPart.split("/")[1].split(";")[0];
			String fileName = UUID.randomUUID().toString() + "." + ext;

			byte[] imageBytes = Base64.getDecoder().decode(dataPart);

			String uploadDir = System.getProperty("user.dir") + "/src/main/resources/static/images/";
			Path path = Paths.get(uploadDir + fileName);
			Files.createDirectories(path.getParent());
			Files.write(path, imageBytes);

			return fileName;

		} catch (Exception e) {

			return "";
		}
	}

	public void removeImageServise(int id, MasterUserDto dto) {

		repo.removeimageRepo(id);
	}

}