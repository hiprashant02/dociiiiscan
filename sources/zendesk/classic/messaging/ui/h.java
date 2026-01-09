package zendesk.classic.messaging.ui;

import zendesk.classic.messaging.MessagingItem;
/* compiled from: EndUserCellFileState.java */
/* loaded from: classes5.dex */
class h extends g {

    /* renamed from: e  reason: collision with root package name */
    private final MessagingItem.FileQuery.FailureReason f56490e;

    /* renamed from: f  reason: collision with root package name */
    private final hp.c f56491f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(String str, s sVar, MessagingItem.Query.Status status, o oVar, hp.b bVar, MessagingItem.FileQuery.FailureReason failureReason, hp.c cVar) {
        super(str, sVar, status, oVar);
        this.f56490e = failureReason;
        this.f56491f = cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public hp.b e() {
        return null;
    }

    @Override // zendesk.classic.messaging.ui.g
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f56490e != hVar.f56490e) {
            return false;
        }
        hp.c cVar = this.f56491f;
        if (cVar != null) {
            return cVar.equals(hVar.f56491f);
        }
        if (hVar.f56491f == null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public hp.c f() {
        return this.f56491f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MessagingItem.FileQuery.FailureReason g() {
        return this.f56490e;
    }

    @Override // zendesk.classic.messaging.ui.g
    public int hashCode() {
        int i10;
        int i11 = 0;
        int hashCode = ((super.hashCode() * 31) + 0) * 31;
        MessagingItem.FileQuery.FailureReason failureReason = this.f56490e;
        if (failureReason != null) {
            i10 = failureReason.hashCode();
        } else {
            i10 = 0;
        }
        int i12 = (hashCode + i10) * 31;
        hp.c cVar = this.f56491f;
        if (cVar != null) {
            i11 = cVar.hashCode();
        }
        return i12 + i11;
    }
}
