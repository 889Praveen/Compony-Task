package com.efive.formmaster.formmaster.restcontroller;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.efive.formmaster.formmaster.dto.MasterUserDto;
import com.efive.formmaster.formmaster.entity.Users;
import com.efive.formmaster.formmaster.repository.IndexRepository;
import com.efive.formmaster.formmaster.service.MasterUsersService;
@RestController
@RequestMapping("/api")
public class MasterUsersRestcontroller {
	@Autowired
	private MasterUsersService service;
	@Autowired
	private IndexRepository indexRepository;

	private int getLoggedInUserId() {
		String email = SecurityContextHolder.getContext().getAuthentication().getName();
		Users user = indexRepository.findUserByUsername(email);
		return user != null ? user.getId() : 0;
	}

	@PostMapping("/users")
	public String addUsers(@RequestBody MasterUserDto dto) {
		String fileName = service.saveImage(dto.getImages());
		dto.setImages(fileName);
		String generatedPassword = UUID.randomUUID().toString().substring(0, 8);
		dto.setPassword(generatedPassword);
		dto.setCreated_by(getLoggedInUserId());
		String msg = service.addUser(dto);
		if (msg.equalsIgnoreCase("Success")) {
			
			service.sendPassword(dto, generatedPassword);
			return msg;
		} else {
			return msg;
		}
	}
	
	@PostMapping("/EditUsers")
	public ResponseEntity<String> editUsers(@RequestBody MasterUserDto dto) {
		dto.setUpdated_by(getLoggedInUserId());
		String msg = service.editUserService(dto);
		if (msg.equalsIgnoreCase("Success")) {
			return ResponseEntity.status(HttpStatus.CREATED).body(msg);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(msg);
		}
	}
	@DeleteMapping("/delete/{DeleteUserId}")
	public ResponseEntity<Object> delete(@PathVariable("DeleteUserId") int id) {
		String msg = service.DeleteUserService(id);
		if (msg.equalsIgnoreCase("Success")) {
			return ResponseEntity.noContent().build();
		} else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
	}
	@PostMapping("/search")
	public ResponseEntity<?> SearchUsersRestController(@RequestBody MasterUserDto dto) {
		dto.setCreated_by(getLoggedInUserId());
		return service.SearchUsersService(dto);
	}
	@PostMapping("/display")
	public List<Map<String, Object>> DisplayUserData(MasterUserDto dto) {
		dto.setCreated_by(getLoggedInUserId());
		return service.showUsers(getLoggedInUserId());
	}
	@DeleteMapping("/removeimage/{id}")
	public void removeimage(@PathVariable("id") int id, MasterUserDto dto) {
		service.removeImageServise(id, dto);
	}

	
}