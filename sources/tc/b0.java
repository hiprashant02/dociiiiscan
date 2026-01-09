package tc;

import android.database.Cursor;
import java.util.Map;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class b0 implements xc.h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.google.firebase.firestore.local.c0 f52996a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int[] f52997b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String[] f52998c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String[] f52999d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ xc.g f53000e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Map f53001f;

    public /* synthetic */ b0(com.google.firebase.firestore.local.c0 c0Var, int[] iArr, String[] strArr, String[] strArr2, xc.g gVar, Map map) {
        this.f52996a = c0Var;
        this.f52997b = iArr;
        this.f52998c = strArr;
        this.f52999d = strArr2;
        this.f53000e = gVar;
        this.f53001f = map;
    }

    @Override // xc.h
    public final void accept(Object obj) {
        this.f52996a.p(this.f52997b, this.f52998c, this.f52999d, this.f53000e, this.f53001f, (Cursor) obj);
    }
}
