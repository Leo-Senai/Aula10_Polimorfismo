package AnimalPolimorfismo;

public class ObjetoAnimal {
public static void main(String[] args) {
	Lobo lobo=new Lobo("Thor","Masculino","Siberiano");
	lobo.emitirSom();
	
	Leao leao=new Leao("Bufasa","Masculino","Africano");
	leao.emitirSom();
	
	Tigre tigre=new Tigre("Laica","Feminino","Siberiano");
	tigre.emitirSom();
	
	Cachorro cachorro=new Cachorro("Rex","Masculino","Vira-Lata");
	cachorro.emitirSom();
	
	Gato gato=new Gato("Cat","Feminino","Sem raça");
	gato.emitirSom();
}
}
