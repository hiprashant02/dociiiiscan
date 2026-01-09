package androidx.camera.core;

import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.a2;
/* compiled from: AutoValue_ResolutionInfo_ResolutionInfoInternal.java */
/* loaded from: classes.dex */
final class i extends a2.a {

    /* renamed from: a  reason: collision with root package name */
    private final Size f2814a;

    /* renamed from: b  reason: collision with root package name */
    private final Rect f2815b;

    /* renamed from: c  reason: collision with root package name */
    private final int f2816c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AutoValue_ResolutionInfo_ResolutionInfoInternal.java */
    /* loaded from: classes.dex */
    public static final class b extends a2.a.AbstractC0030a {

        /* renamed from: a  reason: collision with root package name */
        private Size f2817a;

        /* renamed from: b  reason: collision with root package name */
        private Rect f2818b;

        /* renamed from: c  reason: collision with root package name */
        private Integer f2819c;

        @Override // androidx.camera.core.a2.a.AbstractC0030a
        a2.a a() {
            String str = "";
            if (this.f2817a == null) {
                str = " resolution";
            }
            if (this.f2818b == null) {
                str = str + " cropRect";
            }
            if (this.f2819c == null) {
                str = str + " rotationDegrees";
            }
            if (str.isEmpty()) {
                return new i(this.f2817a, this.f2818b, this.f2819c.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // androidx.camera.core.a2.a.AbstractC0030a
        a2.a.AbstractC0030a b(Rect rect) {
            if (rect != null) {
                this.f2818b = rect;
                return this;
            }
            throw new NullPointerException("Null cropRect");
        }

        @Override // androidx.camera.core.a2.a.AbstractC0030a
        a2.a.AbstractC0030a c(int i10) {
            this.f2819c = Integer.valueOf(i10);
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a2.a.AbstractC0030a d(Size size) {
            if (size != null) {
                this.f2817a = size;
                return this;
            }
            throw new NullPointerException("Null resolution");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.camera.core.a2.a
    public Rect a() {
        return this.f2815b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.camera.core.a2.a
    public Size b() {
        return this.f2814a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.camera.core.a2.a
    public int c() {
        return this.f2816c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a2.a)) {
            return false;
        }
        a2.a aVar = (a2.a) obj;
        if (this.f2814a.equals(aVar.b()) && this.f2815b.equals(aVar.a()) && this.f2816c == aVar.c()) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f2814a.hashCode() ^ 1000003) * 1000003) ^ this.f2815b.hashCode()) * 1000003) ^ this.f2816c;
    }

    public String toString() {
        return "ResolutionInfoInternal{resolution=" + this.f2814a + ", cropRect=" + this.f2815b + ", rotationDegrees=" + this.f2816c + "}";
    }

    private i(Size size, Rect rect, int i10) {
        this.f2814a = size;
        this.f2815b = rect;
        this.f2816c = i10;
    }
}
