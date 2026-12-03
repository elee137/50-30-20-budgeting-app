public class DataManager implements Savable {

    @Override
    public void save() {
        System.out.println("Saving data...");
    }

    @Override
    public void load() {
        System.out.println("Loading data...");
    }
}
