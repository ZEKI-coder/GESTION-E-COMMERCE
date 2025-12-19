package entity;

public class Client {

    private int id;
    private String nom;
    private String prenom;
    private String whatsapp;
    private String telephone;

    // ✅ Constructeur vide (obligatoire)
    public Client() {
    }

    // ✅ Constructeur complet
    public Client(int id, String nom, String prenom,
                  String whatsapp, String telephone) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.whatsapp = whatsapp;
        this.telephone = telephone;
    }

    // ===== GETTERS & SETTERS =====

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getWhatsapp() {
        return whatsapp;
    }

    public void setWhatsapp(String whatsapp) {
        this.whatsapp = whatsapp;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }
}
