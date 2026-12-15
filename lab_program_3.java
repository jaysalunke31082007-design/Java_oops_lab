abstract class EnergySource
{
    int sourceId;
    String sourceName;
    double energyGenerated;

    EnergySource(int sourceId, String sourceName, double energyGenerated)
    {
        this.sourceId = sourceId;
        this.sourceName = sourceName;
        this.energyGenerated = energyGenerated;
    }

    void display()
    {
        System.out.println("Source ID: " + sourceId);
        System.out.println("Source Name: " + sourceName);
        System.out.println("Energy Generated: " + energyGenerated + " kWh");
    }

    abstract void calculateEfficiency();
}

class SolarEnergy extends EnergySource
{
    SolarEnergy(int sourceId, String sourceName, double energyGenerated)
    {
        super(sourceId, sourceName, energyGenerated);
    }

    void calculateEfficiency()
    {
        double efficiency = (energyGenerated / 5000) * 100;
        System.out.println("Efficiency: " + efficiency + "%");
    }
}

class WindEnergy extends EnergySource
{
    WindEnergy(int sourceId, String sourceName, double energyGenerated)
    {
        super(sourceId, sourceName, energyGenerated);
    }

    void calculateEfficiency()
    {
        double efficiency = (energyGenerated / 8000) * 100;
        System.out.println("Efficiency: " + efficiency + "%");
    }
}

public class lab_program_3
{
    public static void main(String[] args)
    {
        EnergySource e;

        e = new SolarEnergy(101, "Solar Panel", 4000);
        e.display();
        e.calculateEfficiency();

        System.out.println();

        e = new WindEnergy(102, "Wind Turbine", 6000);
        e.display();
        e.calculateEfficiency();
    }
}
