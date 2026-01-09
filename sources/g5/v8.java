package g5;

import android.app.Activity;
import com.cv.lufick.common.enums.OurAppEnum;
import g5.x8;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class v8 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f2 f43553a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Activity f43554b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ OurAppEnum f43555c;

    public /* synthetic */ v8(f2 f2Var, Activity activity, OurAppEnum ourAppEnum) {
        this.f43553a = f2Var;
        this.f43554b = activity;
        this.f43555c = ourAppEnum;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x8.a.a(this.f43553a, this.f43554b, this.f43555c);
    }
}
