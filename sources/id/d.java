package id;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
/* compiled from: GlobalLibraryVersionRegistrar.java */
/* loaded from: classes2.dex */
public class d {

    /* renamed from: b  reason: collision with root package name */
    private static volatile d f45159b;

    /* renamed from: a  reason: collision with root package name */
    private final Set<f> f45160a = new HashSet();

    d() {
    }

    public static d a() {
        d dVar = f45159b;
        if (dVar == null) {
            synchronized (d.class) {
                dVar = f45159b;
                if (dVar == null) {
                    dVar = new d();
                    f45159b = dVar;
                }
            }
        }
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Set<f> b() {
        Set<f> unmodifiableSet;
        synchronized (this.f45160a) {
            unmodifiableSet = Collections.unmodifiableSet(this.f45160a);
        }
        return unmodifiableSet;
    }
}
