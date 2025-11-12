package desafios;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class ConversorFechaHora {
	private static final DateTimeFormatter FORMATO_ENTRADA = 
			DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
	
	private static final ZoneId ZONA_ORIGEN = ZoneId.of("America/Argentina/Buenos_Aires");
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("---Conversion de fecha y hora---");
		System.out.println("Zona horaria de origen: " +ZONA_ORIGEN);
		System.out.println("Formato de entrada requerido: (YYYY-MM-DD HH:MM): (Ej: 2025-11-11 21:30)");
		
		System.out.print("ingrese la fecha  y hora (YYYY-MM-DD HH:MM):");
		String fechaHoraStr = scanner.nextLine();
		
		System.out.print("Ingrese la zona horaria de destino (Ej: Europa/Londres, America/New York):");
		String zonaDestinoStr = scanner.nextLine();
		
		try {
			LocalDateTime localDateTime = LocalDateTime.parse(fechaHoraStr, FORMATO_ENTRADA);
			
			ZonedDateTime zoneDateTimeOrigen = localDateTime.atZone(ZONA_ORIGEN);
			
			ZoneId zonaDestino = ZoneId.of(zonaDestinoStr);
			
			ZonedDateTime zoneDateTimeDestino = zoneDateTimeOrigen.withZoneSameInstant(zonaDestino);
			
			System.out.println("--------------------");
			System.out.println("Origen("+ZONA_ORIGEN+") : "+zoneDateTimeOrigen.format(FORMATO_ENTRADA));
			System.out.println("Destino(" + zonaDestino+"):"+zoneDateTimeDestino.format(FORMATO_ENTRADA));
			System.out.println("--------------------");
		}catch (java.time.format.DateTimeParseException e) {
			System.err.println("ERROR: formato de fehca y hora invalidos. Por vafor utilize el formato YYYY-MM-DD HH:MM.");
		}catch (java.time.zone.ZoneRulesException e) {
			System.err.println("ERROR: Zona de horaria de destino invalida. Revisa la lista de zonas validas");
		}finally {
			scanner.close();
		}
	}
}
