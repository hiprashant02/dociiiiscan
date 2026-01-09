package zendesk.classic.messaging.ui;

import zendesk.classic.messaging.MessagingItem;
/* compiled from: EndUserCellBaseState.java */
/* loaded from: classes5.dex */
abstract class g {

    /* renamed from: a  reason: collision with root package name */
    private final String f56486a;

    /* renamed from: b  reason: collision with root package name */
    private final s f56487b;

    /* renamed from: c  reason: collision with root package name */
    private final MessagingItem.Query.Status f56488c;

    /* renamed from: d  reason: collision with root package name */
    private final o f56489d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(String str, s sVar, MessagingItem.Query.Status status, o oVar) {
        this.f56486a = str;
        this.f56487b = sVar;
        this.f56488c = status;
        this.f56489d = oVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String a() {
        return this.f56486a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public o b() {
        return this.f56489d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public s c() {
        return this.f56487b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MessagingItem.Query.Status d() {
        return this.f56488c;
    }

    public boolean equals(Object obj) {
        boolean z10;
        boolean z11;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        String str = this.f56486a;
        if (str == null ? gVar.f56486a != null : !str.equals(gVar.f56486a)) {
            return false;
        }
        s sVar = this.f56487b;
        if (sVar == null ? gVar.f56487b != null : !sVar.equals(gVar.f56487b)) {
            return false;
        }
        if (this.f56488c != gVar.f56488c) {
            return false;
        }
        if (this.f56489d != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (gVar.f56489d == null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z10 == z11) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i10;
        int i11;
        int i12;
        String str = this.f56486a;
        int i13 = 0;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        int i14 = i10 * 31;
        s sVar = this.f56487b;
        if (sVar != null) {
            i11 = sVar.hashCode();
        } else {
            i11 = 0;
        }
        int i15 = (i14 + i11) * 31;
        MessagingItem.Query.Status status = this.f56488c;
        if (status != null) {
            i12 = status.hashCode();
        } else {
            i12 = 0;
        }
        int i16 = (i15 + i12) * 31;
        o oVar = this.f56489d;
        if (oVar != null) {
            i13 = oVar.hashCode();
        }
        return i16 + i13;
    }
}
