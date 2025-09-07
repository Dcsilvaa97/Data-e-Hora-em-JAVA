package application;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		DateTimeFormatter fmt1 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		DateTimeFormatter fmt2 = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
		Scanner sc = new Scanner(System.in);
		LocalDate d01 = LocalDate.now();
		LocalDateTime d02 = LocalDateTime.now();
		Instant d03 = Instant.now();
		
		LocalDate d04 = LocalDate.parse("1997-01-02");
		LocalDateTime d05 = LocalDateTime.parse("1997-01-02T15:30:20");
		Instant d06 = Instant.parse("1997-01-02T15:30:20Z");
		Instant d07 = Instant.parse("1997-01-02T15:30:20-03:00");
		LocalDate d08 = LocalDate.parse("02/01/1997" , fmt1);
		LocalDateTime d09 = LocalDateTime.parse("02/01/1997 02:30" , fmt2);
		LocalDate d010 = LocalDate.of(1997, 01, 02)	;
		LocalDateTime d011 = LocalDateTime.of(1997, 01, 02, 07, 30);
		
		
		
		System.out.println("d01 = " + d01);
		System.out.println("d02 = " + d02);
		System.out.println("d03 = " + d03);
		System.out.println("d04 = " + d04);
		System.out.println("d05 = " + d05);
		System.out.println("d06 = " + d06);
		System.out.println("d07 = " + d07);
		System.out.println("d08 = " + d08);
		System.out.println("d09 = " + d09);
		System.out.println("d010 = " + d010);
		System.out.println("d011 = " + d011);
		
		sc.close();

	}

}
