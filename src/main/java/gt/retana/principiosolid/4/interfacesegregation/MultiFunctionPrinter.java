package gt.retana.principiosolid

//"No forzar a los clientes a depender de interfaces que no usan".

// ❌ MAL: Una interfaz con métodos innecesarios
interface MultiFunctionPrinter {
    void print();
    void scan();
    void fax();
}

class BasicPrinter implements MultiFunctionPrinter {
    public void print() { System.out.println("Imprimiendo..."); }
    public void scan() { throw new UnsupportedOperationException(); }
    public void fax()  { throw new UnsupportedOperationException(); }
}

// ✅ BIEN: Separar en interfaces pequeñas
interface Printer { void print(); }
interface Scanner { void scan(); }


//Analogia: Un teléfono básico no necesita botón de videollamada, solo para llamar. No hay que obligarlo a tener funciones que no usará.