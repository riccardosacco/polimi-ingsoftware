package session4.factorymethod;

public class CatSchool extends PetSchool {
    @Override
    protected Pet createStudent() {
        return new Cat();
    }
}
