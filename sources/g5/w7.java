package g5;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class w7 implements m2.d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z7 f43571a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f43572b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.helper.k3 f43573c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f43574d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ File f43575e;

    public /* synthetic */ w7(z7 z7Var, boolean z10, com.cv.lufick.common.helper.k3 k3Var, AtomicBoolean atomicBoolean, File file) {
        this.f43571a = z7Var;
        this.f43572b = z10;
        this.f43573c = k3Var;
        this.f43574d = atomicBoolean;
        this.f43575e = file;
    }

    @Override // m2.d
    public final Object a(m2.e eVar) {
        Object k10;
        k10 = this.f43571a.k(this.f43572b, this.f43573c, this.f43574d, this.f43575e, eVar);
        return k10;
    }
}
