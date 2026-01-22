package abstracts;

public abstract class PetDog extends Dog{
	

}
 class LazyPetDog extends PetDog{

	@Override
	void jump() {
		 System.out.println("Pet Dog lazy dog jumping");
		
	}
}

