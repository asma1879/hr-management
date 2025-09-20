package com.hrapp.hr_management.service;

import org.springframework.stereotype.Service;

import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.hrapp.hr_management.model.Employee;
import com.hrapp.hr_management.repository.EmployeeRepository;
import com.hrapp.hr_management.xml.EmployeesXml;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

	private final EmployeeRepository repo;

	public EmployeeService(EmployeeRepository repo) {
		this.repo = repo;
	}

	public List<Employee> listAll() {
		return repo.findAll();
	}

	public Optional<Employee> findById(Long id) {
		return repo.findById(id);
	}

	public Employee save(Employee e) {
		return repo.save(e);
	}

	public void delete(Long id) {
		repo.deleteById(id);
	}

	public List<Employee> searchByName(String q) {
		return repo.findByFirstnameContainingIgnoreCaseOrLastnameContainingIgnoreCase(q, q);
	}

	public int importFromXml(MultipartFile file) throws IOException {
		XmlMapper xmlMapper = new XmlMapper();
		EmployeesXml employeesXml = xmlMapper.readValue(file.getInputStream(), EmployeesXml.class);
		if (employeesXml.getEmployee() == null)
			return 0;
		List<Employee> entities = employeesXml.getEmployee().stream()
			    .map(dto -> new Employee(
			        null,
			        dto.getFirstname(),
			        dto.getLastname(),
			        dto.getTitle(),
			        dto.getDivision(),
			        dto.getBuilding(),
			        dto.getRoom()
			    ))
			    .collect(Collectors.toList());

		repo.saveAll(entities);
		return entities.size();
	}
}