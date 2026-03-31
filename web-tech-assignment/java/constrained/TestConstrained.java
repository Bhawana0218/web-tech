package constrained;

import java.beans.*;

public class TestConstrained {
    public static void main(String[] args) {
        ConstrainedExample obj = new ConstrainedExample();

        obj.addVetoableChangeListener(evt -> {
            int newAge = (int) evt.getNewValue();
            if (newAge < 18) {
                throw new PropertyVetoException("Age must be >= 18", evt);
            }
        });

        try {
            obj.setAge(20);
            System.out.println("Age set to 20");

            obj.setAge(15); // will fail
        } catch (PropertyVetoException e) {
            System.out.println(e.getMessage());
        }
    }
}