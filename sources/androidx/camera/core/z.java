package androidx.camera.core;

import androidx.camera.core.impl.h0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
/* compiled from: CaptureBundles.java */
/* loaded from: classes.dex */
public final class z {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CaptureBundles.java */
    /* loaded from: classes.dex */
    public static final class a implements androidx.camera.core.impl.f0 {

        /* renamed from: a  reason: collision with root package name */
        final List<androidx.camera.core.impl.h0> f3406a;

        a(List<androidx.camera.core.impl.h0> list) {
            if (list != null && !list.isEmpty()) {
                this.f3406a = Collections.unmodifiableList(new ArrayList(list));
                return;
            }
            throw new IllegalArgumentException("Cannot set an empty CaptureStage list.");
        }

        @Override // androidx.camera.core.impl.f0
        public List<androidx.camera.core.impl.h0> a() {
            return this.f3406a;
        }
    }

    static androidx.camera.core.impl.f0 a(androidx.camera.core.impl.h0... h0VarArr) {
        return new a(Arrays.asList(h0VarArr));
    }

    public static androidx.camera.core.impl.f0 b() {
        return a(new h0.a());
    }
}
