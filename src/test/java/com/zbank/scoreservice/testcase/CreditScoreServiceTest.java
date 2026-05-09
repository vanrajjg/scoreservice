package com.zbank.scoreservice.testcase;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.zbank.scoreservice.entity.Employment;
import com.zbank.scoreservice.entity.User;
import com.zbank.scoreservice.repository.CardRepository;
import com.zbank.scoreservice.repository.EmploymentRepository;
import com.zbank.scoreservice.repository.UserRepository;
import com.zbank.scoreservice.response.CreditScoreResponse;
import com.zbank.scoreservice.service.CreditScoreService;

@ExtendWith(MockitoExtension.class)
public class CreditScoreServiceTest {

	@InjectMocks
	private CreditScoreService creditScoreService;

	@Mock
	private UserRepository userRepository;

	@Mock
	private EmploymentRepository employmentRepository;

	@Mock
	private CardRepository cardRepository;

	@Test
	void shouldReturnExistingCreditScore() {

		User user = new User();
		user.setCreditScore(400);
		when(userRepository.findById("ABCDE1234F")).thenReturn(Optional.of(user));
		CreditScoreResponse response = creditScoreService.getCreditScore("ABCDE1234F");
		assertEquals(400, response.getCreditScore());
		assertEquals("EXISTING", response.getStatus());
	}

	@Test
	void shouldReturn500WhenSalaryGreaterThan200k() {

		User user = new User();
		user.setCreditScore(0);
		Employment emp = new Employment();
		emp.setMonthlySalary(new BigDecimal("20000")); // 240000 yearly
		when(userRepository.findById("P1")).thenReturn(Optional.of(user));
		when(employmentRepository.findTopByPan("P1")).thenReturn(Optional.of(emp));
		when(cardRepository.countByPan("P1")).thenReturn(0);
		CreditScoreResponse response = creditScoreService.getCreditScore("P1");
		assertEquals(500, response.getCreditScore());
	}

	@Test
	void shouldReturn150WhenSalaryBetween50kAnd200k() {

		User user = new User();
		user.setCreditScore(0);
		Employment emp = new Employment();
		emp.setMonthlySalary(new BigDecimal("10000")); // 120000 yearly
		when(userRepository.findById("P2")).thenReturn(Optional.of(user));
		when(employmentRepository.findTopByPan("P2")).thenReturn(Optional.of(emp));
		when(cardRepository.countByPan("P2")).thenReturn(0);
		CreditScoreResponse response = creditScoreService.getCreditScore("P2");
		assertEquals(150, response.getCreditScore());
	}

	@Test
	void shouldReturn50WhenSalaryBelow50k() {

		User user = new User();
		user.setCreditScore(0);
		Employment emp = new Employment();
		emp.setMonthlySalary(new BigDecimal("3000")); // 36000 yearly
		when(userRepository.findById("P3")).thenReturn(Optional.of(user));
		when(employmentRepository.findTopByPan("P3")).thenReturn(Optional.of(emp));
		when(cardRepository.countByPan("P3")).thenReturn(0);
		CreditScoreResponse response = creditScoreService.getCreditScore("P3");
		assertEquals(50, response.getCreditScore());
	}

	@Test
	void shouldReturn300WhenCardCountIsTwoOrMore() {

		User user = new User();
		user.setCreditScore(0);
		Employment emp = new Employment();
		emp.setMonthlySalary(new BigDecimal("50000")); // high salary but override
		when(userRepository.findById("P4")).thenReturn(Optional.of(user));
		when(employmentRepository.findTopByPan("P4")).thenReturn(Optional.of(emp));
		when(cardRepository.countByPan("P4")).thenReturn(3);
		CreditScoreResponse response = creditScoreService.getCreditScore("P4");
		assertEquals(300, response.getCreditScore());
	}

	@Test
	void shouldThrowExceptionWhenUserNotFound() {

		when(userRepository.findById("INVALID")).thenReturn(Optional.empty());
		RuntimeException ex = assertThrows(RuntimeException.class, () -> creditScoreService.getCreditScore("INVALID"));
		assertEquals("User not found", ex.getMessage());
	}
}
