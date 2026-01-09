package be;

import com.google.android.gms.common.internal.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import zd.d;
/* compiled from: com.google.android.gms:play-services-mlkit-text-recognition@@19.0.0 */
/* loaded from: classes2.dex */
public class a implements d {

    /* renamed from: c  reason: collision with root package name */
    public static final a f7658c = new C0116a().a();

    /* renamed from: a  reason: collision with root package name */
    final AtomicReference f7659a = new AtomicReference();

    /* renamed from: b  reason: collision with root package name */
    private final Executor f7660b;

    /* compiled from: com.google.android.gms:play-services-mlkit-text-recognition@@19.0.0 */
    /* renamed from: be.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0116a {

        /* renamed from: a  reason: collision with root package name */
        private Executor f7661a;

        public a a() {
            return new a(this.f7661a, null);
        }
    }

    /* synthetic */ a(Executor executor, b bVar) {
        this.f7660b = executor;
    }

    @Override // zd.d
    public final Executor a() {
        return this.f7660b;
    }

    @Override // zd.d
    public final String b() {
        if (true != d()) {
            return "play-services-mlkit-text-recognition";
        }
        return "text-recognition";
    }

    @Override // zd.d
    public final String c() {
        return "taser_tflite_gocrlatin_mbv2_scriptid_aksara_layout_gcn_mobile";
    }

    @Override // zd.d
    public final boolean d() {
        return ae.a.a(this.f7659a, "com.google.mlkit.dynamite.text.latin");
    }

    @Override // zd.d
    public final int e() {
        if (d()) {
            return 24317;
        }
        return 24306;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        return Objects.equal(this.f7660b, ((a) obj).f7660b);
    }

    @Override // zd.d
    public final String f() {
        if (true != d()) {
            return "com.google.android.gms.vision.ocr";
        }
        return "com.google.mlkit.dynamite.text.latin";
    }

    @Override // zd.d
    public final String g() {
        return "en";
    }

    @Override // zd.d
    public final int h() {
        return 1;
    }

    public int hashCode() {
        return Objects.hashCode(this.f7660b);
    }

    @Override // zd.d
    public final String i() {
        return "optional-module-text-latin";
    }
}
