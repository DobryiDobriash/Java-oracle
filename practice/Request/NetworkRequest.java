public class NetworkRequest extends Request {

    private final String ipAddres;
    private final String location;

    public NetworkRequest(int id, String title,
                           Customer customer, String ipAddres, String location){

        super(id, title, customer);
        this.ipAddres = ipAddres;
        this.location = location;
    }

    @Override
    public String describe(boolean includePhone) {
        return super.describe(includePhone)
                + " | Ip: " + ipAddres
                + " | location: " + location;
    }

}