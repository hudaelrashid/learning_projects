/**
 * Service Item Model
 *
 * Represents a bill payment service displayed in the application.
 *
 * This model contains the service information required to display
 * a service item in the bill payment screen.
 *
 * Responsibilities:
 * - Store service title.
 * - Store service icon resource.
 * - Store service background color.
 * - Identify the service category using Service Type enum.
 *
 * Supported service types:
 * - Electricity
 * - Telecom
 * - Government services
 * - University payments
 * - Education services
 * - Transport services
 * - General services
 * - Fuel payments
 */

package sd.alena.alenapos.ui.payment.billpayment;

public class ServiceItem {

    public enum Type {
        ELECTRICITY,
        TELECOM,
        GOVERNMENT,
        UNIVERSITY,
        EDUCATION,
        TRANSPORT,
        SERVICES,
        FUEL
    }

    private final String title;
    private final int iconRes;
    private final int backgroundColor;
    private final Type type;

    public ServiceItem(String title, int iconRes, int backgroundColor, Type type) {
        this.title = title;
        this.iconRes = iconRes;
        this.backgroundColor = backgroundColor;
        this.type = type;
    }

    public String getTitle() {
        return title;
    }

    public int getIconRes() {
        return iconRes;
    }

    public int getBackgroundColor() {
        return backgroundColor;
    }

    public Type getType() {
        return type;
    }
}
