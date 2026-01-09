package zendesk.support;

import bj.a;
import java.util.List;
/* loaded from: classes5.dex */
public class TicketForm {

    /* renamed from: id  reason: collision with root package name */
    private long f56702id;
    private String name;
    private List<TicketField> ticketFields;

    public TicketForm(long j10, String str, List<TicketField> list) {
        this.f56702id = j10;
        this.name = str;
        this.ticketFields = a.c(list);
    }

    public long getId() {
        return this.f56702id;
    }

    public String getName() {
        return this.name;
    }

    public List<TicketField> getTicketFields() {
        return a.c(this.ticketFields);
    }
}
