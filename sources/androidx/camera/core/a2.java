package androidx.camera.core;

import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.i;
/* compiled from: ResolutionInfo.java */
/* loaded from: classes.dex */
public class a2 {

    /* renamed from: a  reason: collision with root package name */
    private final a f2710a;

    /* compiled from: ResolutionInfo.java */
    /* loaded from: classes.dex */
    static abstract class a {

        /* compiled from: ResolutionInfo.java */
        /* renamed from: androidx.camera.core.a2$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        static abstract class AbstractC0030a {
            abstract a a();

            abstract AbstractC0030a b(Rect rect);

            abstract AbstractC0030a c(int i10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract Rect a();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract Size b();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract int c();
    }

    public a2(Size size, Rect rect, int i10) {
        this.f2710a = new i.b().d(size).b(rect).c(i10).a();
    }

    public Size a() {
        return this.f2710a.b();
    }

    public boolean equals(Object obj) {
        return this.f2710a.equals(obj);
    }

    public int hashCode() {
        return this.f2710a.hashCode();
    }

    public String toString() {
        return this.f2710a.toString();
    }
}
