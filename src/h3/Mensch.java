package h3;

public class Mensch {
    
    public String name; 
    public int gebJahr; 
    public int alter;
    
  
    public void setName(String neuerName){
        this.name = neuerName;
    }

    public void setGebJahr(int gebJahr){
        this.gebJahr = gebJahr;
    }
    
    
    public void setAlter(){
        if (this.gebJahr > 0 && this.gebJahr <= 2025) {
            this.alter = 2025 - this.gebJahr;
        } else {
            this.alter = 0; // Ungültiges Jahr
        }
    }
    
    public String getName(){
        return this.name;
    }
    
    public int getAlter(){
        return this.alter;
    }

    public int getGebJahr(){
        return this.gebJahr;
    }
}
