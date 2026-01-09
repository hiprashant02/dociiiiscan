package h0;

import android.graphics.Rect;
import android.util.Size;
import java.util.UUID;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AutoValue_OutConfig.java */
/* loaded from: classes.dex */
public final class b extends e {

    /* renamed from: a  reason: collision with root package name */
    private final UUID f44098a;

    /* renamed from: b  reason: collision with root package name */
    private final int f44099b;

    /* renamed from: c  reason: collision with root package name */
    private final int f44100c;

    /* renamed from: d  reason: collision with root package name */
    private final Rect f44101d;

    /* renamed from: e  reason: collision with root package name */
    private final Size f44102e;

    /* renamed from: f  reason: collision with root package name */
    private final int f44103f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f44104g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f44105h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(UUID uuid, int i10, int i11, Rect rect, Size size, int i12, boolean z10, boolean z11) {
        if (uuid != null) {
            this.f44098a = uuid;
            this.f44099b = i10;
            this.f44100c = i11;
            if (rect != null) {
                this.f44101d = rect;
                if (size != null) {
                    this.f44102e = size;
                    this.f44103f = i12;
                    this.f44104g = z10;
                    this.f44105h = z11;
                    return;
                }
                throw new NullPointerException("Null getSize");
            }
            throw new NullPointerException("Null getCropRect");
        }
        throw new NullPointerException("Null getUuid");
    }

    @Override // h0.e
    public Rect a() {
        return this.f44101d;
    }

    @Override // h0.e
    public int b() {
        return this.f44100c;
    }

    @Override // h0.e
    public int c() {
        return this.f44103f;
    }

    @Override // h0.e
    public Size d() {
        return this.f44102e;
    }

    @Override // h0.e
    public int e() {
        return this.f44099b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f44098a.equals(eVar.f()) && this.f44099b == eVar.e() && this.f44100c == eVar.b() && this.f44101d.equals(eVar.a()) && this.f44102e.equals(eVar.d()) && this.f44103f == eVar.c() && this.f44104g == eVar.g() && this.f44105h == eVar.k()) {
            return true;
        }
        return false;
    }

    @Override // h0.e
    UUID f() {
        return this.f44098a;
    }

    @Override // h0.e
    public boolean g() {
        return this.f44104g;
    }

    public int hashCode() {
        int i10;
        int hashCode = (((((((((((this.f44098a.hashCode() ^ 1000003) * 1000003) ^ this.f44099b) * 1000003) ^ this.f44100c) * 1000003) ^ this.f44101d.hashCode()) * 1000003) ^ this.f44102e.hashCode()) * 1000003) ^ this.f44103f) * 1000003;
        int i11 = 1231;
        if (this.f44104g) {
            i10 = 1231;
        } else {
            i10 = 1237;
        }
        int i12 = (hashCode ^ i10) * 1000003;
        if (!this.f44105h) {
            i11 = 1237;
        }
        return i12 ^ i11;
    }

    @Override // h0.e
    public boolean k() {
        return this.f44105h;
    }

    public String toString() {
        return "OutConfig{getUuid=" + this.f44098a + ", getTargets=" + this.f44099b + ", getFormat=" + this.f44100c + ", getCropRect=" + this.f44101d + ", getSize=" + this.f44102e + ", getRotationDegrees=" + this.f44103f + ", isMirroring=" + this.f44104g + ", shouldRespectInputCropRect=" + this.f44105h + "}";
    }
}
