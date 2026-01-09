package g5;

import java.io.File;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class v7 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z7 f43550a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f43551b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ File f43552c;

    public /* synthetic */ v7(z7 z7Var, String str, File file) {
        this.f43550a = z7Var;
        this.f43551b = str;
        this.f43552c = file;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return z7.d(this.f43550a, this.f43551b, this.f43552c);
    }
}
