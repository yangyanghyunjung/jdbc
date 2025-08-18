package dev.syntax.step02;

import dev.syntax.model.Employee;
import dev.syntax.model.Unit;

// 금융팀 사원만 필터링 EmployeeFilter 구현체
public class MSFilter implements EmployeeFilter{

	@Override
	public boolean filterEmployee(Employee employee) {
		
		return employee.getUnit() == Unit.MS;
	}

	
}
