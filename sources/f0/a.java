package f0;

import androidx.concurrent.futures.c;
import f0.t;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AutoValue_DefaultSurfaceProcessor_PendingSnapshot.java */
/* loaded from: classes.dex */
public final class a extends t.b {

    /* renamed from: a  reason: collision with root package name */
    private final int f42327a;

    /* renamed from: b  reason: collision with root package name */
    private final int f42328b;

    /* renamed from: c  reason: collision with root package name */
    private final c.a<Void> f42329c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(int i10, int i11, c.a<Void> aVar) {
        this.f42327a = i10;
        this.f42328b = i11;
        if (aVar != null) {
            this.f42329c = aVar;
            return;
        }
        throw new NullPointerException("Null completer");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // f0.t.b
    public c.a<Void> a() {
        return this.f42329c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // f0.t.b
    public int b() {
        return this.f42327a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // f0.t.b
    public int c() {
        return this.f42328b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t.b)) {
            return false;
        }
        t.b bVar = (t.b) obj;
        if (this.f42327a == bVar.b() && this.f42328b == bVar.c() && this.f42329c.equals(bVar.a())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f42327a ^ 1000003) * 1000003) ^ this.f42328b) * 1000003) ^ this.f42329c.hashCode();
    }

    public String toString() {
        return "PendingSnapshot{jpegQuality=" + this.f42327a + ", rotationDegrees=" + this.f42328b + ", completer=" + this.f42329c + "}";
    }
}
