package String;

public class Method {

	public static void main(String[] args) {
		
		String s="Software Developer";
		
		
		System.out.println(s.length());
		System.out.println("-------------------------------");
		System.out.println(s.toLowerCase());
		System.out.println("-------------------------------");
		System.out.println(s.toUpperCase());
		System.out.println("-------------------------------");
		System.out.println(s.startsWith("soft"));
		System.out.println(s.startsWith("Soft"));
		System.out.println("-------------------------------");
		System.out.println(s.endsWith("Loper"));
		System.out.println(s.endsWith("loper"));
		System.out.println("-------------------------------");
		System.out.println(s.contains("dev"));
		System.out.println(s.contains("Dev"));
		System.out.println("-------------------------------");
		System.out.println(s.concat(" in SDS"));
		System.out.println("-------------------------------");
		System.out.println(s.charAt(2));
		System.out.println("-------------------------------");
		System.out.println(s.indexOf('S'));
		System.out.println(s.indexOf('D'));
		System.out.println(s.indexOf('e'));
		System.out.println("-------------------------------");
		
		String a="java";
		String b="Java";
		String c="java";
		
		System.out.println(a.equals(b));
		System.out.println(a.equals(c));
		
		System.out.println(a.equalsIgnoreCase(b));
		
		System.out.println("-------------------------------");
		
		String x="Developer Dinga";
		System.out.println(x.substring(4));
		System.out.println(x.substring(2,15));
		
		
		
		
		
		
		System.out.println("-------------------------------");
		System.out.println("-------------------------------");
		System.out.println("-------------------------------");
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
}
