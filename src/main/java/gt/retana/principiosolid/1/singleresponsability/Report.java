package gt.retana.principiosolid.singleresponsability;

//"Una clase debe tener una sola razón para cambiar".
// ❌ MAL: La clase hace demasiado (gestiona datos y los guarda)
class Report {
    String content;

    public void generateReport() {
        content = "Reporte generado...";
    }

    public void saveToFile() {
        System.out.println("Guardando reporte en archivo...");
    }
}

// BIEN: Separar responsabilidades
class Report {
    String content;
    public void generateReport() {
        content = "Reporte generado...";
    }
}

class ReportSaver {
    public void saveToFile(Report report) {
        System.out.println("Guardando reporte en archivo...");
    }
}


//Analogia: Un chef cocina la comida y un mesero la sirve. Si el chef también atiende mesas, se distrae y baja la calidad.