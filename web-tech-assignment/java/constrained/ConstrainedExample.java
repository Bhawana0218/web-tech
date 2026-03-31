package constrained;

import java.beans.*;

public class ConstrainedExample {
    private int age;
    private VetoableChangeSupport support = new VetoableChangeSupport(this);

    public void addVetoableChangeListener(VetoableChangeListener listener) {
        support.addVetoableChangeListener(listener);
    }

    public void setAge(int newAge) throws PropertyVetoException {
        support.fireVetoableChange("age", this.age, newAge);
        this.age = newAge;
    }
}