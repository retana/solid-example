package gt.retana.principiosolid;

//"Los objetos de una subclase deben poder reemplazar a los de la superclase sin romper el programa".

class Bird {
    public void fly() {
        System.out.println("Volando...");
    }
}

class Sparrow extends Bird { } // ✅ Puede volar

class Penguin extends Bird { // ❌ Rompe el principio
    @Override
    public void fly() {
        throw new UnsupportedOperationException("No puedo volar");
    }
}

//Analogia: Si un vehículo hereda de “Auto” debe poder comportarse como un auto. No tendría sentido que un “Auto” no pueda moverse.