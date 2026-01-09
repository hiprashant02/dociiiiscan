package wf;
/* compiled from: SKUInfoModel.java */
/* loaded from: classes4.dex */
public class f0 {

    /* renamed from: a  reason: collision with root package name */
    public String f54274a;

    /* renamed from: b  reason: collision with root package name */
    public com.android.billingclient.api.f f54275b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f54276c = false;

    /* renamed from: d  reason: collision with root package name */
    public boolean f54277d = false;

    /* renamed from: e  reason: collision with root package name */
    public boolean f54278e = false;

    public f0(String str) {
        this.f54274a = str;
    }

    public long a() {
        com.android.billingclient.api.f fVar = this.f54275b;
        if (fVar != null && fVar.a() != null) {
            return this.f54275b.a().b();
        }
        return 0L;
    }

    public String b() {
        com.android.billingclient.api.f fVar = this.f54275b;
        if (fVar != null && fVar.a() != null) {
            return this.f54275b.a().a();
        }
        return "";
    }
}
