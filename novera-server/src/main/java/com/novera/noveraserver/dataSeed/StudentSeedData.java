package com.novera.noveraserver.dataSeed;
import com.novera.noveraserver.common.enums.Gender;
import com.novera.noveraserver.dto.StudentRequest;
import com.novera.noveraserver.model.student.StudentStatus;
import com.novera.noveraserver.repository.StudentRepository;
import com.novera.noveraserver.service.StudentService;
import lombok.RequiredArgsConstructor;
import net.datafaker.Faker;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Scanner;

@Component
@RequiredArgsConstructor
public class StudentSeedData implements CommandLineRunner {
	
	private final StudentRepository studentRepository;
	private final StudentService studentService;
	private final SeedProperties seedProperties;
	
	private final Faker faker = new Faker();
	
	private String response = "no";
	private int limit = 10;
	
	@Override
	public void run(String @NonNull ... args) {
		if (!seedProperties.isStudents()) {
			return;
		}
		int existingCount = studentRepository.findAll().size();
		System.out.println("Current number of students in the database: " + existingCount);
		if (existingCount >= 100) {
			System.out.println("Students already exist. Skipping data seeding.");
			return;
		}
		{
			System.out.println("=================================================");
			System.out.print("Do you want to seed students? (yes/no): ");
			Scanner scanner = new Scanner(System.in);
			response = scanner.nextLine();
			if (!("yes".equalsIgnoreCase(response.trim()) || "y".equalsIgnoreCase(response.trim()))) {
				System.out.println("Data seeding cancelled.");
				return;
			}
			System.out.print("How much fake data to insert (any number):  ");
			limit = scanner.nextInt();
			System.out.println("=================================================");
		}
		
		System.out.println("Creating fake students...");
		for (int i = 1; i <= limit; i++) {
			StudentRequest request = new StudentRequest();
			String firstName = faker.name().firstName();
			String lastName = faker.name().lastName();
			request.setFirstName(firstName);
			request.setLastName(lastName);
			LocalDate dob = LocalDate.now().minusYears(faker.number().numberBetween(10, 20))
											 .minusDays(faker.number().numberBetween(1, 365));
			request.setDateOfBirth(dob);
			request.setGender(faker.selection().oneOf(Gender.MALE, Gender.FEMALE));
			request.setEmail(firstName.toLowerCase() + "." + lastName.toLowerCase() + i + "@gmail.com");
			request.setPhone(faker.number().digits(10));
			request.setGrade(
				faker.selection().oneOf("6", "7", "8", "9", "10", "11", "12"));
			request.setAdmissionDate(LocalDate.now().minusDays(faker.number().numberBetween(30, 1500)));
			request.setStatus(faker.selection().oneOf(StudentStatus.ACTIVE, StudentStatus.INACTIVE));
			studentService.create(request);
			System.out.println("Created Student : " + request.getFirstName() + " " + request.getLastName());
		}
		
		System.out.println("\n✅ Successfully seeded " + limit + " students.");
	}
	
}