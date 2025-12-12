package com.emp.model;
import jakarta.persistence.*;

@Entity
@Table(name = "Compemployees")
public class Employee {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "emp_seq")
	@SequenceGenerator(name = "emp_seq", sequenceName = "EMP_SEQ", allocationSize = 1)
	private Long id;
	    private String name;
	    private String email;
	    private String department;

	    // Getters and Setters
	    public Long getId() { return id; }
	    public void setId(Long id) { this.id = id; }

	    public String getName() { return name; }
	    public void setName(String name) { this.name = name; }

	    public String getEmail() { return email; }
	    public void setEmail(String email) { this.email = email; }

	    public String getDepartment() { return department; }
	    public void setDepartment(String department) { this.department = department; }
	}

