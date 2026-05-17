package rental;

// REFACTORED:
//  - Replace Type Code with Enum: gantikan String condition
//  - Replace Conditional with Polymorphism: switch statement di processReturn diganti method calculateFee()
public enum ItemCondition {
    GOOD {
        @Override
        public double calculateFee(double pricePerDay) {
            return 0;
        }
    },
    MINOR_DAMAGE {
        @Override
        public double calculateFee(double pricePerDay) {
            return pricePerDay * 2;
        }
    },
    MAJOR_DAMAGE {
        @Override
        public double calculateFee(double pricePerDay) {
            return pricePerDay * 5;
        }
    },
    LOST {
        @Override
        public double calculateFee(double pricePerDay) {
            return pricePerDay * 30;
        }
    };

    public abstract double calculateFee(double pricePerDay);
}
