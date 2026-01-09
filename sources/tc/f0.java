package tc;

import android.database.Cursor;
import com.google.firebase.firestore.local.a1;
import java.util.Set;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class f0 implements xc.h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Set f53011a;

    public /* synthetic */ f0(Set set) {
        this.f53011a = set;
    }

    @Override // xc.h
    public final void accept(Object obj) {
        a1.h(this.f53011a, (Cursor) obj);
    }
}
