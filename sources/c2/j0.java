package c2;

import java.util.HashSet;
import java.util.Set;
/* compiled from: StartupApiFeature.java */
/* loaded from: classes.dex */
public abstract class j0 {

    /* renamed from: c  reason: collision with root package name */
    private static final Set<j0> f7833c = new HashSet();

    /* renamed from: a  reason: collision with root package name */
    private final String f7834a;

    /* renamed from: b  reason: collision with root package name */
    private final String f7835b;

    /* compiled from: StartupApiFeature.java */
    /* loaded from: classes.dex */
    public static class a extends j0 {
        /* JADX INFO: Access modifiers changed from: package-private */
        public a(String str, String str2) {
            super(str, str2);
        }
    }

    /* compiled from: StartupApiFeature.java */
    /* loaded from: classes.dex */
    public static class b extends j0 {
        /* JADX INFO: Access modifiers changed from: package-private */
        public b(String str, String str2) {
            super(str, str2);
        }
    }

    j0(String str, String str2) {
        this.f7834a = str;
        this.f7835b = str2;
        f7833c.add(this);
    }
}
