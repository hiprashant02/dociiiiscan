package zendesk.support;

import bj.a;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Date;
import java.util.List;
import md.c;
/* loaded from: classes5.dex */
class RawTicketForm {
    private Date createdAt;
    private boolean endUserVisible;

    /* renamed from: id  reason: collision with root package name */
    private long f56694id;
    private boolean inAllBrands;
    private boolean inAllOrganizations;
    @c(AppMeasurementSdk.ConditionalUserProperty.ACTIVE)
    private boolean isActive;
    @c("default")
    private boolean isDefault;
    private String name;
    private int position;
    private String rawDisplayName;
    private String rawName;
    private List<Long> restrictedBrandIds;
    private List<Long> restrictedOrganizationIds;
    private List<Long> ticketFieldIds;
    private Date updatedAt;
    private String url;

    RawTicketForm() {
    }

    public static TicketForm create(RawTicketForm rawTicketForm, List<TicketField> list) {
        return new TicketForm(rawTicketForm.getId(), rawTicketForm.getName(), list);
    }

    long getId() {
        return this.f56694id;
    }

    String getName() {
        return this.name;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<Long> getTicketFieldIds() {
        return a.c(this.ticketFieldIds);
    }
}
