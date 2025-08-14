package gt.retana.principiosolid;

//"Depender de abstracciones, no de implementaciones concretas".

// ❌ MAL: La clase depende de una implementación específica
class PasswordReminder {
    private MySQLConnection db = new MySQLConnection();
}

// ✅ BIEN: Depende de una abstracción
interface DBConnection {
    void connect();
}

class MySQLConnection implements DBConnection {
    public void connect() { System.out.println("Conectando a MySQL..."); }
}

class PasswordReminder {
    private DBConnection db;
    public PasswordReminder(DBConnection db) {
        this.db = db;
    }
}


//Analogia: Un enchufe debe depender de un estándar (toma eléctrica), no de un electrodoméstico específico.