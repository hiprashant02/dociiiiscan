package c6;
/* compiled from: DropboxClientFactory.java */
/* loaded from: classes2.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private s8.a f7937a;

    public s8.a a() {
        s8.a aVar = this.f7937a;
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalStateException("Client not initialized.");
    }

    public void b(String str) {
        if (this.f7937a == null) {
            this.f7937a = new s8.a(n8.e.e("examples-v2-demo").a(), str);
        }
    }
}
