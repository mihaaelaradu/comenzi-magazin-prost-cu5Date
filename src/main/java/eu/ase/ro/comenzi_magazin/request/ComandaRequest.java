package eu.ase.ro.comenzi_magazin.request;

public class ComandaRequest {
    private Long clientId;
    private String dataOra;
    private String descriere;

    public ComandaRequest() {
    }

    public ComandaRequest(Long clientId, String dataOra, String descriere) {
        this.clientId = clientId;
        this.dataOra = dataOra;
        this.descriere = descriere;
    }

    public Long getClientId() {
        return clientId;
    }

    public String getDataOra() {
        return dataOra;
    }

    public String getDescriere() {
        return descriere;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    public void setDataOra(String dataOra) {
        this.dataOra = dataOra;
    }

    public void setDescriere(String descriere) {
        this.descriere = descriere;
    }
}

