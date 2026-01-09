package androidx.camera.core.impl;

import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
/* compiled from: QuirkSettings.java */
/* loaded from: classes.dex */
public class r1 {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f3031a;

    /* renamed from: b  reason: collision with root package name */
    private final Set<Class<? extends q1>> f3032b;

    /* renamed from: c  reason: collision with root package name */
    private final Set<Class<? extends q1>> f3033c;

    /* compiled from: QuirkSettings.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private boolean f3034a = true;

        /* renamed from: b  reason: collision with root package name */
        private Set<Class<? extends q1>> f3035b;

        /* renamed from: c  reason: collision with root package name */
        private Set<Class<? extends q1>> f3036c;

        public r1 a() {
            return new r1(this.f3034a, this.f3035b, this.f3036c);
        }

        public b b(Set<Class<? extends q1>> set) {
            this.f3036c = new HashSet(set);
            return this;
        }

        public b c(Set<Class<? extends q1>> set) {
            this.f3035b = new HashSet(set);
            return this;
        }

        public b d(boolean z10) {
            this.f3034a = z10;
            return this;
        }
    }

    public static r1 b() {
        return new b().d(true).a();
    }

    public boolean a(Class<? extends q1> cls, boolean z10) {
        if (this.f3032b.contains(cls)) {
            return true;
        }
        if (this.f3033c.contains(cls)) {
            return false;
        }
        if (this.f3031a && z10) {
            return true;
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof r1)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        r1 r1Var = (r1) obj;
        if (this.f3031a != r1Var.f3031a || !Objects.equals(this.f3032b, r1Var.f3032b) || !Objects.equals(this.f3033c, r1Var.f3033c)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f3031a), this.f3032b, this.f3033c);
    }

    public String toString() {
        return "QuirkSettings{enabledWhenDeviceHasQuirk=" + this.f3031a + ", forceEnabledQuirks=" + this.f3032b + ", forceDisabledQuirks=" + this.f3033c + '}';
    }

    private r1(boolean z10, Set<Class<? extends q1>> set, Set<Class<? extends q1>> set2) {
        this.f3031a = z10;
        this.f3032b = set == null ? Collections.emptySet() : new HashSet<>(set);
        this.f3033c = set2 == null ? Collections.emptySet() : new HashSet<>(set2);
    }
}
