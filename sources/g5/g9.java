package g5;

import com.afollestad.materialdialogs.MaterialDialog;
import java.io.File;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class g9 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s9 f43101a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ File f43102b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ MaterialDialog f43103c;

    public /* synthetic */ g9(s9 s9Var, File file, MaterialDialog materialDialog) {
        this.f43101a = s9Var;
        this.f43102b = file;
        this.f43103c = materialDialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f43101a.D(this.f43102b, this.f43103c);
    }
}
