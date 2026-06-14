package eu.ase.ro.comenzi_magazin.response;

public class ComandaResponse {
    private Long id;
    private String numeClient;
    private String descriere;
    private String dataOra;


    public ComandaResponse() {
    }

    public ComandaResponse(Long id, String numeClient, String descriere, String dataOra) {
        this.id = id;
        this.numeClient = numeClient;
        this.descriere = descriere;
        this.dataOra = dataOra;
    }

    public Long getId() {
        return id;
    }

    public String getNumeClient() {
        return numeClient;
    }

    public String getDescriere() {
        return descriere;
    }

    public String getDataOra() {
        return dataOra;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNumeClient(String numeClient) {
        this.numeClient = numeClient;
    }

    public void setDescriere(String descriere) {
        this.descriere = descriere;
    }

    public void setDataOra(String dataOra) {
        this.dataOra = dataOra;
    }

    @Override
    public String toString() {
        return "ComandaResponse{" +
                "id=" + id +
                ", numeClient='" + numeClient + '\'' +
                ", descriere='" + descriere + '\'' +
                ", dataOra='" + dataOra + '\'' +
                '}';
    }
}
