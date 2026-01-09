package pa;

import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import pa.m0;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class m implements m0.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f50130a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LogEventDropped.Reason f50131b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f50132c;

    public /* synthetic */ m(String str, LogEventDropped.Reason reason, long j10) {
        this.f50130a = str;
        this.f50131b = reason;
        this.f50132c = j10;
    }

    @Override // pa.m0.b
    public final Object apply(Object obj) {
        Object S1;
        S1 = m0.S1(this.f50130a, this.f50131b, this.f50132c, (SQLiteDatabase) obj);
        return S1;
    }
}
