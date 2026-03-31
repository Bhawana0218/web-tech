package bound;

import java.beans.*;

public class TestBound {
    public static void main(String[] args) {
        BoundExample obj = new BoundExample();

        obj.addPropertyChangeListener(evt ->
            System.out.println("Changed from " + evt.getOldValue() + " to " + evt.getNewValue())
        );

        obj.setName("Bhawana");
        obj.setName("BHawana Bisht");
    }
}