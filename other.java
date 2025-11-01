import java.util.ArrayList;

public class other{
    public static void main(String[] args){

                Metal gold = new Metal();
                gold.setType(Metal.Type.GOLD);
                gold.setMass(100);
                gold.setPurity(1.0);
        
                Metal tin = new Metal();
                tin.setType(Metal.Type.TIN);
                tin.setMass(50);
                tin.setPurity(0.8);
        
                Metal mix = gold.mixWith(tin);
        

                System.out.println("Original Gold: " + gold);
                System.out.println("Original Tin: " + tin);
                System.out.println("Result of mix: " + mix);
    
    }
}

class Metal{

    private Type type;
    double mass, purity, value;

    public void setPurity(double purity){
        this.purity = purity;
        if((purity < 0.5) || (purity > 1)) {
            throw new IllegalArgumentException("Value must be between 0.5 and 1");
        }
        updateValue();
    }

    public void setMass(double mass) {
        this.mass = mass;
        updateValue();
    }

    public void setType(Type type) {
        this.type = type;
        updateValue();
    }

    private void updateValue() {
        if (type != null && purity > 0 && mass > 0) {
            value = mass * purity * type.getDensity();
        }
    }
    
    ArrayList<String> history = new ArrayList<>();

    enum Type{
        GOLD(48.75),
        LEAD(0.01),
        TIN(0.03);

        final double ppg;

        Type(double ppg){
            this.ppg = ppg;
        }

        public double getDensity(){
            return ppg;
        }
    }

    public double setValue(double mass, double purity, double ppg) {
        value = mass * purity * ppg;
        return value;
    }

    public double getPurity() {
        return purity;
    }

    public double getMass(){
        return mass;
    }

    public Metal mixWith(Metal other) {
        Metal result = new Metal();
    
        if (this.type == other.type) {
            result.type = this.type;
            result.mass = this.mass + other.mass;
            result.purity = 1.0;
        }
        else if ((this.type == Type.LEAD && other.type == Type.TIN) ||
                 (this.type == Type.TIN && other.type == Type.LEAD)) {
            result.type = Type.GOLD;
            result.mass = this.mass + other.mass;
            result.purity = 1.0;
        }
        else if ((this.type == Type.GOLD && 
                 (other.type == Type.TIN || other.type == Type.LEAD)) ||
                 (other.type == Type.GOLD && 
                 (this.type == Type.TIN || this.type == Type.LEAD))) {
            result.type = Type.GOLD;
            result.mass = this.mass + other.mass;
            result.purity = (this.purity + other.purity) / 2;
            if (result.purity < 0.5) {
                result.type = other.type;
                result.purity = 1.0;
            }
        }
        else {
            result.type = this.type;
            result.mass = this.mass + other.mass;
            result.purity = (this.purity + other.purity) / 2;
        }
    
        result.updateValue();
        return result;
    }

    @Override
    public String toString(){
        return "Metal: " + type + ", Mass: " + mass + " grams, Value: " + value;
    }
}