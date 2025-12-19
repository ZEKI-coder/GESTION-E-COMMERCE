package entity;

public class Admin {

    private int id;
    private String nom;
    private String telephone;
    private String password;

    public Admin() {}

    public Admin(int id, String nom, String telephone, String password) {
        this.id = id;
        this.nom = nom;
        this.telephone = telephone;
        this.password = password;
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
