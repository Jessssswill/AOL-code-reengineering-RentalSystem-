package customer;

// REFACTORED:
//  - Replace Type Code with Enum: gantikan String memberStatus
//  - Replace Conditional with Polymorphism: switch statement diskon
//    sekarang jadi method applyDiscount() di tiap enum value
public enum MemberStatus {
    REGULAR {
        @Override
        public double applyDiscount(double total) {
            return total;
        }
    },
    SILVER {
        @Override
        public double applyDiscount(double total) {
            return total - (total * 0.05);
        }
    },
    GOLD {
        @Override
        public double applyDiscount(double total) {
            return total - (total * 0.10);
        }
    },
    PLATINUM {
        @Override
        public double applyDiscount(double total) {
            return total - (total * 0.15);
        }
    };

    public abstract double applyDiscount(double total);

    public boolean isVip() {
        return this == GOLD || this == PLATINUM;
    }
}
