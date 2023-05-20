package session4.factorymethod;

public class DogSchool extends PetSchool {
    @Override
    protected Pet createStudent() {
        return new Dog();
    }
}
