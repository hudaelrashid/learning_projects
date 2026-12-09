/**
 * representing a transaction fee configuration returned by the
 * backend lookup API.
 *
 * <p>This class is used by Gson to deserialize the JSON response
 * received from the server. Each record defines a fee range and the
 * corresponding transaction fee. The response is later mapped to a
 * {@link sd.alena.alenapos.data.local.entity.FeesEntity} before being
 * stored in the local Room database.</p>
 */
package sd.alena.alenapos.data.model.lookup;

import com.google.gson.annotations.SerializedName;

public class FeesResponse {

    @SerializedName("FeesID")
    private String feesID;

    @SerializedName("FeesStartLimit")
    private String feesStartLimit;

    @SerializedName("FeesEndLimit")
    private String feesEndLimit;

    @SerializedName("FeesValue")
    private String feesValue;

    public String getFeesID() {
        return feesID;
    }

    public String getFeesStartLimit() {
        return feesStartLimit;
    }

    public String getFeesEndLimit() {
        return feesEndLimit;
    }

    public String getFeesValue() {
        return feesValue;
    }
}
