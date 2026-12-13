package ua.edu.ucu.apps.flowerstore.store;

import java.util.ArrayList;
import java.util.List;

/** A bucket of flower packs. */
public class FlowerBucket implements Item {
    private final List<FlowerPack> packs = new ArrayList<>();

    public void add(FlowerPack pack) {
        packs.add(pack);
    }

    public List<FlowerPack> getPacks() {
        return List.copyOf(packs);
    }

    @Override
    public double getPrice() {
        double price = 0;
        for (FlowerPack pack : packs) {
            price += pack.getPrice();
        }
        return price;
    }

    @Override
    public String getDescription() {
        return "Flower bucket";
    }
}
