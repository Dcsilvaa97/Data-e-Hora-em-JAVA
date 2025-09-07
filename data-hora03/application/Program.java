package application;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;

public class Program {

	public static void main(String[] args) {
		LocalDate d04 = LocalDate.parse("1997-01-02");
		LocalDateTime d05 = LocalDateTime.parse("1997-01-02T15:30:20");
		Instant d06 = Instant.parse("1997-01-02T15:30:20Z");

		
		LocalDate r1 = LocalDate.ofInstant(d06, ZoneId.systemDefault());
		LocalDate r2 = LocalDate.ofInstant(d06,ZoneId.of("Portugal"));
		LocalDateTime r3 = LocalDateTime.ofInstant(d06, ZoneId.systemDefault());
		LocalDateTime r4 = LocalDateTime.ofInstant(d06, ZoneId.of("Portugal"));
		
		System.out.println("D06 = " + r1);
		System.out.println("D06 = " + r2);
		System.out.println("D06 = " + r3);
		System.out.println("D06 = " + r4);
		
		System.out.println("D04 dia"  + d04.getDayOfMonth());
		System.out.println("D04 mês " + d04.getDayOfMonth());
		System.out.println("D04 ano " + d04.getYear());
		
		System.out.println("D05 horas = " + d05.getHour());
		System.out.println("D05 minutes = " + d05.getMinute());
		
	}
	

}
