package principal;

import iphone.AparelhoIphone;
import iphone.Navegador;
import iphone.ReprodutorMusical;

public class Iphone implements ReprodutorMusical, AparelhoIphone, Navegador{

	private String versao;

	public Iphone(String versao) {
		super();
		this.versao = versao;
	}
	
	public void tocarMusica() {
		
		System.out.println("Florence the Maquine ");
		
	}
	
	public void pulaMusica() {
		
		System.out.println("Pulando Musica");
	}

	@Override
	public void exibirPagina(String url) {
		
		System.out.println("A pagina é " + url);
		
	}

	@Override
	public void atualizarPagina() {
		
		System.out.println("Pagina Atualizada");
		
	}

	@Override
	public void ligar(int numero) {
		
		System.out.println("Estou ligando "+ numero);
		
	}

	@Override
	public void atender() {
		
		System.out.println("Atender?");
		
	}
	
	public static void main(String[]args) {
		
		Iphone iphone = new Iphone("Iphone 17");
		
		
		iphone.atualizarPagina();
		iphone.tocarMusica();
	}
	
}
