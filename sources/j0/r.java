package j0;

import androidx.camera.core.impl.s0;
import androidx.camera.core.impl.w;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.util.UUID;
/* compiled from: VirtualCameraInfo.java */
/* loaded from: classes.dex */
public class r extends s0 {

    /* renamed from: b  reason: collision with root package name */
    private final String f46832b;

    /* renamed from: c  reason: collision with root package name */
    private int f46833c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r(w wVar) {
        super(wVar);
        this.f46832b = "virtual-" + wVar.b() + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + UUID.randomUUID().toString();
    }

    @Override // androidx.camera.core.impl.s0, androidx.camera.core.s
    public int a() {
        return k(0);
    }

    @Override // androidx.camera.core.impl.s0, androidx.camera.core.impl.w
    public String b() {
        return this.f46832b;
    }

    @Override // androidx.camera.core.impl.s0, androidx.camera.core.s
    public int k(int i10) {
        return y.m.u(super.k(i10) - this.f46833c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l(int i10) {
        this.f46833c = i10;
    }
}
