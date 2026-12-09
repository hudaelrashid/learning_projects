
package sd.alena.alenapos.data.model.lookup;

import com.google.gson.annotations.SerializedName;

public class GetLookupsRequest {

    @SerializedName("MainJsonChoice")
    private String mainJsonChoice;

    @SerializedName("TerminalID")
    private String terminalID;

    public GetLookupsRequest(String terminalID) {

        this.mainJsonChoice = "GetLookups";
        this.terminalID = terminalID;
    }
}
