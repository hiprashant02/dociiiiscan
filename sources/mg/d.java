package mg;

import okhttp3.Response;
/* compiled from: RedirectOptions.java */
/* loaded from: classes4.dex */
public class d {

    /* renamed from: c */
    public static final a f48872c = new c();

    /* renamed from: a */
    private int f48873a;

    /* renamed from: b */
    private a f48874b;

    public d() {
        this(5, f48872c);
    }

    public static /* synthetic */ boolean b(Response response) {
        return true;
    }

    public int c() {
        return this.f48873a;
    }

    public a d() {
        return this.f48874b;
    }

    public d(int i10, a aVar) {
        if (i10 < 0) {
            throw new IllegalArgumentException("Max redirects cannot be negative");
        }
        if (i10 <= 20) {
            this.f48873a = i10;
            this.f48874b = aVar == null ? f48872c : aVar;
            return;
        }
        throw new IllegalArgumentException("Max redirect cannot exceed 20");
    }
}
