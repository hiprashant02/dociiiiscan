package h6;

import android.content.res.ColorStateList;
import android.view.View;
import h6.h;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f44267a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ColorStateList f44268b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.model.q f44269c;

    public /* synthetic */ i(View view, ColorStateList colorStateList, com.cv.lufick.common.model.q qVar) {
        this.f44267a = view;
        this.f44268b = colorStateList;
        this.f44269c = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h.b.f(this.f44267a, this.f44268b, this.f44269c);
    }
}
