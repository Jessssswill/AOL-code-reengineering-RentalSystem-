package rental;

// REFACTORED:
//  - Replace Type Code with Enum: gantikan String type
//  - Replace Conditional with Polymorphism: switch statement
//    di calculatePriceByCategory diganti method calculatePrice() yang di-override tiap value enum
public enum ItemCategory {
    ELECTRONICS {
        @Override
        public double calculatePrice(double basePrice, int days) {
            return (basePrice * days) + ELECTRONICS_FEE;
        }
    },
    BOOK {
        @Override
        public double calculatePrice(double basePrice, int days) {
            return (basePrice * days) * BOOK_DISCOUNT;
        }
    },
    GAME {
        @Override
        public double calculatePrice(double basePrice, int days) {
            return (basePrice * days) + (days * GAME_DAILY_FEE);
        }
    },
    MOVIE {
        @Override
        public double calculatePrice(double basePrice, int days) {
            return (basePrice * days) * MOVIE_DISCOUNT;
        }
    },
    OTHER {
        @Override
        public double calculatePrice(double basePrice, int days) {
            return basePrice * days;
        }
    };

    private static final double ELECTRONICS_FEE = 20000;
    private static final double BOOK_DISCOUNT = 0.8;
    private static final double GAME_DAILY_FEE = 5000;
    private static final double MOVIE_DISCOUNT = 0.9;

    public abstract double calculatePrice(double basePrice, int days);
}
