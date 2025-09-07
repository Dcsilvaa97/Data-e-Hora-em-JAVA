package application;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Locale;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		LocalDate d04 = LocalDate.parse("1997-01-02");
		LocalDateTime d05 = LocalDateTime.parse("1997-01-02T15:30:20");
		Instant d06 = Instant.parse("1997-01-02T15:30:20Z");
		
		LocalDate pastweekLocalDate = d04.minusDays(7);
		LocalDate nextweekLocalDate = d04.plusDays(7);
		System.out.println(pastweekLocalDate);
		System.out.println(nextweekLocalDate);
		
		
		LocalDateTime pastweekLocalDateTime = d05.minusDays(7);
		LocalDateTime nextweekLocalDateTime = d05.plusDays(7);
		
		System.out.println(pastweekLocalDateTime);
		System.out.println(nextweekLocalDateTime);
		
		Instant pastweekLocalDateInstant = d06.minus(7, ChronoUnit.DAYS);
		Instant nextweekLocalDateInstant = d06.plus(7, ChronoUnit.DAYS);
		System.out.println(pastweekLocalDateInstant);
		System.out.println(nextweekLocalDateInstant);
		
		
		Duration t1 = Duration.between(pastweekLocalDateTime, d05);
		System.out.println("T1 = " + t1.toDays());
		Duration t2 = Duration.between(pastweekLocalDate.atTime(0,0), d04.atTime(0,0));
		System.out.println("T2 = " + t2.toDays());
		Duration t3 = Duration.between(pastweekLocalDateInstant, d06);
		System.out.println("T3 = " + t3.toDays());
		Duration t4 = Duration.between(d06, pastweekLocalDateInstant);
		System.out.println("T4 = " + t4.toDays());
		
		
		sc.close();

	}

}
