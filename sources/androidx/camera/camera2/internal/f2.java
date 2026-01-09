package androidx.camera.camera2.internal;

import java.util.HashMap;
import java.util.Map;
/* compiled from: Camera2EncoderProfilesProvider.java */
/* loaded from: classes.dex */
public class f2 implements androidx.camera.core.impl.p0 {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f2252a;

    /* renamed from: b  reason: collision with root package name */
    private final String f2253b;

    /* renamed from: c  reason: collision with root package name */
    private final int f2254c;

    /* renamed from: d  reason: collision with root package name */
    private final Map<Integer, Object> f2255d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    private final androidx.camera.core.impl.v1 f2256e;

    public f2(String str, androidx.camera.core.impl.v1 v1Var) {
        boolean z10;
        int i10;
        this.f2253b = str;
        try {
            i10 = Integer.parseInt(str);
            z10 = true;
        } catch (NumberFormatException unused) {
            androidx.camera.core.n1.l("Camera2EncoderProfilesProvider", "Camera id is not an integer: " + str + ", unable to create Camera2EncoderProfilesProvider");
            z10 = false;
            i10 = -1;
        }
        this.f2252a = z10;
        this.f2254c = i10;
        this.f2256e = v1Var;
    }
}
