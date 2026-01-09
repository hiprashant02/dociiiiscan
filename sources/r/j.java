package r;

import android.hardware.camera2.params.InputConfiguration;
import android.os.Build;
import java.util.Objects;
/* compiled from: InputConfigurationCompat.java */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    private final c f51263a;

    /* compiled from: InputConfigurationCompat.java */
    /* loaded from: classes.dex */
    private static class a implements c {

        /* renamed from: a  reason: collision with root package name */
        private final InputConfiguration f51264a;

        a(Object obj) {
            this.f51264a = (InputConfiguration) obj;
        }

        @Override // r.j.c
        public Object b() {
            return this.f51264a;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            return Objects.equals(this.f51264a, ((c) obj).b());
        }

        public int hashCode() {
            return this.f51264a.hashCode();
        }

        public String toString() {
            return this.f51264a.toString();
        }
    }

    /* compiled from: InputConfigurationCompat.java */
    /* loaded from: classes.dex */
    private static final class b extends a {
        b(Object obj) {
            super(obj);
        }
    }

    /* compiled from: InputConfigurationCompat.java */
    /* loaded from: classes.dex */
    private interface c {
        Object b();
    }

    private j(c cVar) {
        this.f51263a = cVar;
    }

    public static j b(Object obj) {
        if (obj == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return new j(new b(obj));
        }
        return new j(new a(obj));
    }

    public Object a() {
        return this.f51263a.b();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        return this.f51263a.equals(((j) obj).f51263a);
    }

    public int hashCode() {
        return this.f51263a.hashCode();
    }

    public String toString() {
        return this.f51263a.toString();
    }
}
