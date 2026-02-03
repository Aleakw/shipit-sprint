import java.util.ArrayList;
import java.util.List;

public class ParcelBox<T extends Parcel> {

    private int maxWeight;
    private int currentWeight = 0;
    private List<T> parcels = new ArrayList<>();

    public ParcelBox(int maxWeight) {
        this.maxWeight = maxWeight;
    }

    public boolean addParcel(T parcel) {
        int newWeight = currentWeight + parcel.getWeight();

        if (newWeight > maxWeight) {
            System.out.println("Превышен максимальный вес коробки");
            return false;
        }

        parcels.add(parcel);
        currentWeight = newWeight;
        return true;
    }

    public List<T> getAllParcels() {
        return parcels;
    }
}
