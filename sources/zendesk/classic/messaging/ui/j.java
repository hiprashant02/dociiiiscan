package zendesk.classic.messaging.ui;

import zendesk.classic.messaging.MessagingItem;
/* compiled from: EndUserCellMessageState.java */
/* loaded from: classes5.dex */
class j extends g {

    /* renamed from: e  reason: collision with root package name */
    private final String f56493e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(String str, s sVar, MessagingItem.Query.Status status, o oVar, String str2) {
        super(str, sVar, status, oVar);
        this.f56493e = str2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String e() {
        return this.f56493e;
    }

    @Override // zendesk.classic.messaging.ui.g
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        String str = this.f56493e;
        String str2 = ((j) obj).f56493e;
        if (str != null) {
            return str.equals(str2);
        }
        if (str2 == null) {
            return true;
        }
        return false;
    }

    @Override // zendesk.classic.messaging.ui.g
    public int hashCode() {
        int i10;
        int hashCode = super.hashCode() * 31;
        String str = this.f56493e;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        return hashCode + i10;
    }
}
