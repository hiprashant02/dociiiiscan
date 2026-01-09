package androidx.camera.core.impl;

import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
/* compiled from: CameraRepository.java */
/* loaded from: classes.dex */
public final class a0 {

    /* renamed from: a  reason: collision with root package name */
    private final Object f2867a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, CameraInternal> f2868b = new LinkedHashMap();

    /* renamed from: c  reason: collision with root package name */
    private final Set<CameraInternal> f2869c = new HashSet();

    public LinkedHashSet<CameraInternal> a() {
        LinkedHashSet<CameraInternal> linkedHashSet;
        synchronized (this.f2867a) {
            linkedHashSet = new LinkedHashSet<>(this.f2868b.values());
        }
        return linkedHashSet;
    }

    public void b(v vVar) {
        synchronized (this.f2867a) {
            try {
                try {
                    for (String str : vVar.b()) {
                        androidx.camera.core.n1.a("CameraRepository", "Added camera: " + str);
                        this.f2868b.put(str, vVar.a(str));
                    }
                } catch (CameraUnavailableException e10) {
                    throw new InitializationException(e10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
