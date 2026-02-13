public class SOLID {
}
// EJERCICIO SRP
class Libro {
    private String titulo;
    private String autor;
}
class guardarArchivo{
    public void guardarEnArchivo(Libro libro) {
        // Guarda en archivo
    }
}
class imprimirEnConsola{
    public void imprimir(){
        System.out.println(titulo + " - " + autor);
    }
}
class enviarPorEmail{
    public void enviarPorEmail(String destinatario) {
        // Envía email
    }
}

// EJERCICIO OCP

interface Notificacion{
    void enviar (String mensaje);
}
class NotificacionSMS implements Notificacion{
    public void enviar(String mensaje){
        System.out.println("Enviando SMS" + mensaje);
    }
}
class NotificacionEMAIL implements Notificacion{
    public void enviar(String mensaje){
        System.out.println("Enviando EMAIL" + mensaje);
    }
}
class NotificacionWhatsapp implements Notificacion{
    public void enviar(String mensaje){
        System.out.println("Enviando Whatsapp" + mensaje);
    }
}
class NotificacionPush implements Notificacion{
    public void enviar(String mensaje){
        System.out.println("Enviando Notificacion Push" + mensaje);
    }
}

// EJERCICIO LSP

class Aves {
    public void comer() {
        System.out.println("Comiendo...");
    }
}
interface Voladores {
    void volar();
}

class Aguila extends Ave implements Volador {
    @Override
    public void volar() {
        System.out.println("Volando alto...");
    }
}

class Pinguino extends Aves {
    public void comer() {
        System.out.println("El pinguino esta comiendo...");
    }
}

// EJERCICIO ISP

interface Vehiculo {
    void arrancar();
    void detener();
}
interface Volador {
    void volar();
}
interface Navegable{
    void navegar();
}

interface Conducible {
    void conducir();
}

class CarroNuevo implements Vehiculo{
    public void arrancar(){};
    public void detener(){};
}

class Pajaro implements Volador {
    @Override
    public void volar() {
    }
}
class Conductor implements Conducible {
    @Override
    public void conducir(){
    }
}
class Barco implements Navegable {
    @Override
    public void navegar() {
    }
}

// EJERCICIO DIP

interface ReporteService {
    void crear();
}

class PDFGenerator implements ReporteGenerator {

    @Override
    public void crear() {
        System.out.println("Generando PDF...");
    }
}

class ExcelGenerator implements ReporteGenerator {

    @Override
    public void crear() {
        System.out.println("Generando Excel...");
    }
}
class WordGenerator implements ReporteGenerator {

    @Override
    public void crear() {
        System.out.println("Generando Word...");
    }
}

class ReporteServices {

    private ReporteGenerator generador;

    public ReporteServices(ReporteGenerator generador) {
        this.generador = generador;
    }

    public void generar() {
        generador.crear();
    }
}