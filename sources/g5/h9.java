package g5;

import android.graphics.Bitmap;
import com.afollestad.materialdialogs.MaterialDialog;
import java.io.File;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class h9 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s9 f43132a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ File f43133b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Bitmap f43134c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ MaterialDialog f43135d;

    public /* synthetic */ h9(s9 s9Var, File file, Bitmap bitmap, MaterialDialog materialDialog) {
        this.f43132a = s9Var;
        this.f43133b = file;
        this.f43134c = bitmap;
        this.f43135d = materialDialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f43132a.B(this.f43133b, this.f43134c, this.f43135d);
    }
}
