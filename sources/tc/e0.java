package tc;

import android.database.Cursor;
import com.google.firebase.firestore.local.a1;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class e0 implements xc.h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Boolean[] f53009a;

    public /* synthetic */ e0(Boolean[] boolArr) {
        this.f53009a = boolArr;
    }

    @Override // xc.h
    public final void accept(Object obj) {
        a1.i(this.f53009a, (Cursor) obj);
    }
}
