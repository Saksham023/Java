package Lec55;

import java.util.Comparator;

public class CarCOmparaterPrice implements Comparator<Cars>{

	@Override
	public int compare(Cars o1, Cars o2) {
		return o2.price-o1.price;
	}

}
