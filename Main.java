import java.util.Scanner;

// 1. Product Interfaces (Abstract Products)
interface Chair {
    void sitOn();
}

interface Sofa {
    void lieOn();
}

// 2. Modern Style Implementation
class ModernChair implements Chair {
    @Override
    public void sitOn() { System.out.println("Te has sentado en una silla moderna y minimalista."); }
}

class ModernSofa implements Sofa {
    @Override
    public void lieOn() { System.out.println("Te has acostado en un sofa moderno de cuero."); }
}

// 3. Victorian Style Implementation
class VictorianChair implements Chair {
    @Override
    public void sitOn() { System.out.println("Te has sentado en una silla victoriana antigua tallada a mano."); }
}

class VictorianSofa implements Sofa {
    @Override
    public void lieOn() { System.out.println("Te has acostado en un sofa victoriano de terciopelo."); }
}

// 4. Abstract Factory Interface
interface FurnitureFactory {
    Chair createChair();
    Sofa createSofa();
}

// 5. Concrete Factories
class ModernFactory implements FurnitureFactory {
    @Override
    public Chair createChair() { return new ModernChair(); }
    @Override
    public Sofa createSofa() { return new ModernSofa(); }
}

class VictorianFactory implements FurnitureFactory {
    @Override
    public Chair createChair() { return new VictorianChair(); }
    @Override
    public Sofa createSofa() { return new VictorianSofa(); }
}

// 6. Main Class with Interactive Menu
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        FurnitureFactory factory = null;
        
        System.out.println("=== BIENVENIDO A LA FABRICA DE MUEBLES (Abstract Factory) ===");
        System.out.println("Seleccione el estilo de muebles que desea fabricar:");
        System.out.println("1. Estilo Moderno");
        System.out.println("2. Estilo Victoriano");
        System.out.print("Opcion: ");
        
        int choice = scanner.nextInt();

        // Aplicamos el patron segun la eleccion del usuario
        if (choice == 1) {
            factory = new ModernFactory();
            System.out.println("\n--- Creando linea de produccion Moderna ---");
        } else if (choice == 2) {
            factory = new VictorianFactory();
            System.out.println("\n--- Creando linea de produccion Victoriana ---");
        } else {
            System.out.println("Opcion no valida. Saliendo del programa.");
            scanner.close();
            return;
        }

        // El cliente usa la fabrica sin saber exactamente que clase concreta es
        Chair myChair = factory.createChair();
        Sofa mySofa = factory.createSofa();

        // Probar los productos creados
        System.out.println("\nAcciones disponibles:");
        myChair.sitOn();
        mySofa.lieOn();
        
        System.out.println("\n¡Gracias por usar nuestro sistema de fabrica!");
        scanner.close();
    }
}