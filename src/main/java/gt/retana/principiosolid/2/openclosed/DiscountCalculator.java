package gt.retana.principiosolid.openclosed;

//"Abierto para extensión, cerrado para modificación".

// ❌ MAL: Si agrego un nuevo tipo de descuento, debo modificar esta clase
class DiscountCalculator {
    public double calculate(double amount, String type) {
        if ("CHRISTMAS".equals(type)) return amount * 0.9;
        if ("BLACKFRIDAY".equals(type)) return amount * 0.7;
        return amount;
    }
}

// ✅ BIEN: Uso polimorfismo para extender sin modificar
interface Discount {
    double apply(double amount);
}

class ChristmasDiscount implements Discount {
    public double apply(double amount) { return amount * 0.9; }
}

class BlackFridayDiscount implements Discount {
    public double apply(double amount) { return amount * 0.7; }
}


//Analogia: Una consola de videojuegos permite agregar nuevos juegos (extender) sin tener que modificar el hardware interno.