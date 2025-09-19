package Classes;
public class Client {

    private String client_name;
    private String client_id;

    public Client(String client_name, String client_id) {
        this.client_name = client_name;
        this.client_id = client_id;
    }

    public String getClient_name() {
        return client_name;
    }

    public void setClient_name(String client_name) {
        this.client_name = client_name;
    }

    public String getClient_id() {
        return client_id;
    }

    public void setClient_id(String client_id) {
        this.client_id = client_id;
    }

    @Override
    public String toString() {
        return "\nName= " + client_name + "\nId= " + client_id+"\n";
    }

    
}
