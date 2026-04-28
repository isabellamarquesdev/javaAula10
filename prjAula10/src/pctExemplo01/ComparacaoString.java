package pctExemplo01;

public class ComparacaoString {

	public static void main(String[] args) {
		
		String frase = "Aprendendo Java";
		System.out.println(frase.contains("Java"));
		System.out.println(frase.startsWith("Aprendendo "));
		System.out.println(frase.endsWith("Java"));
		
		String txt = "Por favor localize onde a palavra 'localize' ocorre!";
				
				System.out.println(txt.indexOf("localize"));
				String firstname= "Jhon";
				String lastname = "Wick";
				System.out.println(firstname +" "+ lastname);
				System.out.println(firstname.concat(lastname));
				
				String nome = "Isabella";
				
				for (int i = 0; i<nome.length();i++)  {
					System.out.println(nome.charAt (1));
				}
	}

}
