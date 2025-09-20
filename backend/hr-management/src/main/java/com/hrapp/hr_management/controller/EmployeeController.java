package com.hrapp.hr_management.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.hrapp.hr_management.model.Employee;
import com.hrapp.hr_management.service.EmployeeService;

import java.io.IOException;
import java.util.List;
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

	private final EmployeeService service;

	public EmployeeController(EmployeeService service) {
		this.service = service;
	}

	@GetMapping
	public List<Employee> list() {
		return service.listAll();
	}

	@GetMapping("/{id}")
	public ResponseEntity<Employee> getById(@PathVariable Long id) {
		return service.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	@PostMapping
	public Employee create(@RequestBody Employee employee) {
		employee.setId(null);
		return service.save(employee);
	}



	@PutMapping("/{id}")
	public ResponseEntity<Employee> update(@PathVariable Long id, @RequestBody Employee updated) {
	    return service.findById(id).map(existing -> {
	        existing.setFirstname(updated.getFirstname());
	        existing.setLastname(updated.getLastname());
	        existing.setTitle(updated.getTitle());
	        existing.setDivision(updated.getDivision());
	        existing.setBuilding(updated.getBuilding());
	        existing.setRoom(updated.getRoom());
	        return ResponseEntity.ok(service.save(existing));
	    }).orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		if (service.findById(id).isPresent()) {
			service.delete(id);
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.notFound().build();
	}

	@PostMapping("/import")
	public ResponseEntity<String> importXml(@RequestParam("file") MultipartFile file) throws IOException {
		int count = service.importFromXml(file);
		return ResponseEntity.ok("Imported " + count + " records");
	}

	@GetMapping("/search")
	public List<Employee> search(@RequestParam("q") String q) {
		return service.searchByName(q);
	}
}
