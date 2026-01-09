package mg;

import okhttp3.Request;
import okhttp3.Response;
/* compiled from: RetryOptions.java */
/* loaded from: classes4.dex */
public class f {

    /* renamed from: d  reason: collision with root package name */
    public static final b f48875d = new e();

    /* renamed from: a  reason: collision with root package name */
    private b f48876a;

    /* renamed from: b  reason: collision with root package name */
    private int f48877b;

    /* renamed from: c  reason: collision with root package name */
    private long f48878c;

    public f() {
        this(f48875d, 3, 3L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean c(long j10, int i10, Request request, Response response) {
        return true;
    }

    public long b() {
        return this.f48878c;
    }

    public int d() {
        return this.f48877b;
    }

    public b e() {
        return this.f48876a;
    }

    public f(b bVar, int i10, long j10) {
        if (j10 > 180) {
            throw new IllegalArgumentException("Delay cannot exceed 180");
        }
        if (j10 < 0) {
            throw new IllegalArgumentException("Delay cannot be negative");
        }
        if (i10 > 10) {
            throw new IllegalArgumentException("Max retries cannot exceed 10");
        }
        if (i10 >= 0) {
            this.f48876a = bVar == null ? f48875d : bVar;
            this.f48877b = i10;
            this.f48878c = j10;
            return;
        }
        throw new IllegalArgumentException("Max retries cannot be negative");
    }
}
