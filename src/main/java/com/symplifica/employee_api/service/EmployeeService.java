package com.symplifica.employee_api.service;

import com.symplifica.employee_api.dto.employee.EmployeeRequestDto;
import com.symplifica.employee_api.dto.employee.EmployeeResponseDto;
import com.symplifica.employee_api.mapper.EmployeeMapper;
import com.symplifica.employee_api.model.Employee;
import com.symplifica.employee_api.repository.EmployeeRepository;
import com.symplifica.employee_api.service.api.OpenStreetMapClient;
import com.symplifica.employee_api.service.api.OpenStreetMapResponse;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRespository;
    private final EmployeeMapper employeeMapper;
    private final OpenStreetMapClient openStreet;

    public EmployeeService(EmployeeRepository employeeRepo, EmployeeMapper mapper, OpenStreetMapClient openStreet) {
        this.employeeRespository = employeeRepo;
        this.employeeMapper = mapper;
        this.openStreet = openStreet;
    }

    // Get all employees
    public List<EmployeeResponseDto> getEmployees() {
        List<Employee> employees = employeeRespository.findAll();

        return employees.stream()
                .map(employee -> mapToResponseDto(employee,null))
                .collect(Collectors.toList());
    }

    // Get employee by id
    public EmployeeResponseDto getEmployeeById(Long id) {
        Employee employeeSelected = employeeRespository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        return mapToResponseDto(employeeSelected, employeeSelected.getCity());
    }

    // Create employee
    public EmployeeResponseDto addEmployee(EmployeeRequestDto employeeToCreate) {
        Employee employeeToEntity = mapToEntity(employeeToCreate);

        return mapToResponseDto(employeeRespository.save(employeeToEntity), null);
    }

    // Update employee
    public EmployeeResponseDto updateEmployee(Long id, EmployeeRequestDto employeeToUpdate) {

        Employee employeeSelected = employeeRespository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));


        employeeSelected.setEmployeeFirstName(employeeToUpdate.getFirstName());
        employeeSelected.setEmployeeSecondName(employeeToUpdate.getSecondName());
        employeeSelected.setEmployeeFirstLastName(employeeToUpdate.getFirstLastName());
        employeeSelected.setEmployeeSecondLastName(employeeToUpdate.getSecondLastName());
        employeeSelected.setEmail(employeeToUpdate.getEmail());
        employeeSelected.setCity(employeeToUpdate.getCity());

        employeeRespository.save(employeeSelected);

        return mapToResponseDto(employeeSelected, null);
    }

    // Delete employee
    public void deleteEmployee(Long id) {
        employeeRespository.deleteById(id);
    }


    // DTOs
    private EmployeeResponseDto mapToResponseDto(Employee employeeToDto, String city) {
        EmployeeResponseDto dto = employeeMapper.toDto(employeeToDto);

        // Requets API
        if(city != null) {
            try {
                List<OpenStreetMapResponse> coords = openStreet.requestOpenStreetMap(employeeToDto.getCity().toLowerCase());
                if (coords != null) {
                    dto.setLat(coords.getFirst().lat());
                    dto.setLon(coords.getFirst().lon());
                }
            } catch (Exception e) {
                dto.setLat(null);
                dto.setLon(null);
            }
        }

        return dto;
    }

    private Employee mapToEntity(EmployeeRequestDto dto) {
        Employee employee = new Employee();

        employee.setEmployeeFirstName(dto.getFirstName());
        employee.setEmployeeSecondName(dto.getSecondName());
        employee.setEmployeeFirstLastName(dto.getFirstLastName());
        employee.setEmployeeSecondLastName(dto.getSecondLastName());
        employee.setEmail(dto.getEmail());
        employee.setCity(dto.getCity());

        return employee;
    }
}