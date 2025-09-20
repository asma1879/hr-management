package com.hrapp.hr_management.xml;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

import java.util.List;

@JacksonXmlRootElement(localName = "employees")
public class EmployeesXml {

	@JacksonXmlProperty(localName = "employee")
	@JacksonXmlElementWrapper(useWrapping = false)
	private List<EmployeeXmlDto> employee;

	public List<EmployeeXmlDto> getEmployee() {
		return employee;
	}

	public void setEmployee(List<EmployeeXmlDto> employee) {
		this.employee = employee;
	}
}
