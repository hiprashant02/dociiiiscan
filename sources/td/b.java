package td;

import com.google.android.gms.common.internal.Objects;
import java.util.concurrent.Executor;
/* compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.2.0 */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private final int f53048a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f53049b;

    /* renamed from: c  reason: collision with root package name */
    private final Executor f53050c;

    /* compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.2.0 */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private int f53051a = 0;

        /* renamed from: b  reason: collision with root package name */
        private boolean f53052b;

        /* renamed from: c  reason: collision with root package name */
        private Executor f53053c;

        public b a() {
            return new b(this.f53051a, this.f53052b, this.f53053c, null);
        }
    }

    /* synthetic */ b(int i10, boolean z10, Executor executor, d dVar) {
        this.f53048a = i10;
        this.f53049b = z10;
        this.f53050c = executor;
    }

    public final int a() {
        return this.f53048a;
    }

    public final Executor b() {
        return this.f53050c;
    }

    public final boolean c() {
        return this.f53049b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f53048a == bVar.f53048a && this.f53049b == bVar.f53049b && Objects.equal(this.f53050c, bVar.f53050c)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.f53048a), Boolean.valueOf(this.f53049b), this.f53050c);
    }
}
