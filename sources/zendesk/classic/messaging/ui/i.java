package zendesk.classic.messaging.ui;

import com.squareup.picasso.Picasso;
import zendesk.classic.messaging.MessagingItem;
/* compiled from: EndUserCellImageState.java */
/* loaded from: classes5.dex */
class i extends h {

    /* renamed from: g  reason: collision with root package name */
    private final Picasso f56492g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(String str, s sVar, MessagingItem.Query.Status status, o oVar, hp.b bVar, MessagingItem.FileQuery.FailureReason failureReason, hp.c cVar, Picasso picasso) {
        super(str, sVar, status, oVar, bVar, failureReason, cVar);
        this.f56492g = picasso;
    }

    @Override // zendesk.classic.messaging.ui.h, zendesk.classic.messaging.ui.g
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        Picasso picasso = this.f56492g;
        Picasso picasso2 = ((i) obj).f56492g;
        if (picasso != null) {
            return picasso.equals(picasso2);
        }
        if (picasso2 == null) {
            return true;
        }
        return false;
    }

    @Override // zendesk.classic.messaging.ui.h, zendesk.classic.messaging.ui.g
    public int hashCode() {
        int i10;
        int hashCode = super.hashCode() * 31;
        Picasso picasso = this.f56492g;
        if (picasso != null) {
            i10 = picasso.hashCode();
        } else {
            i10 = 0;
        }
        return hashCode + i10;
    }
}
