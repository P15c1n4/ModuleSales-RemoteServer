package space.dev_sys.script.model.response;

public class InternalJsonModel {
    //CODE SEND TO CLIENT
    String v1;

    //PUNISH SEND TO CLIENT
    int v2;

    public InternalJsonModel(String v1, int v2) {
        this.v1 = v1;
        this.v2 = v2;
    }

    public String getV1() {
        return v1;
    }

    public void setV1(String v1) {
        this.v1 = v1;
    }

    public int getV2() {
        return v2;
    }

    public void setV2(int v2) {
        this.v2 = v2;
    }
}
