package g5;

import com.afollestad.materialdialogs.MaterialDialog;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class l9 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s9 f43227a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MaterialDialog f43228b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ d8.c f43229c;

    public /* synthetic */ l9(s9 s9Var, MaterialDialog materialDialog, d8.c cVar) {
        this.f43227a = s9Var;
        this.f43228b = materialDialog;
        this.f43229c = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f43227a.E(this.f43228b, this.f43229c);
    }
}
