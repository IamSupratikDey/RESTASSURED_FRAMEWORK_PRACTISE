package com.api.payloads;

public class EmployeeDetails {

    private String employee_name;
    private String employee_designation;
    private String employee_salary;

    public EmployeeDetails (String employee_name, String employee_designation, String employee_salary )
    {
       this.employee_name = employee_name;
       this.employee_designation = employee_designation;
       this.employee_salary = employee_salary;
    }

    public String getEmployee_name()
    {
        return  employee_name;
    }

    public void setEmployee_name(String name)
    {
        this.employee_name = name;
    }



}
