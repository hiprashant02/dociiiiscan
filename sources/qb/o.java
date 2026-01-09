package qb;

import android.content.Context;
import android.content.IntentFilter;
import java.util.HashSet;
import java.util.Set;
/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes3.dex */
public abstract class o {

    /* renamed from: a  reason: collision with root package name */
    protected final p f51034a;

    /* renamed from: b  reason: collision with root package name */
    private final IntentFilter f51035b;

    /* renamed from: c  reason: collision with root package name */
    private final Context f51036c;

    /* renamed from: d  reason: collision with root package name */
    protected final Set f51037d = new HashSet();

    /* renamed from: e  reason: collision with root package name */
    private volatile boolean f51038e = false;

    /* JADX INFO: Access modifiers changed from: protected */
    public o(p pVar, IntentFilter intentFilter, Context context) {
        this.f51034a = pVar;
        this.f51035b = intentFilter;
        this.f51036c = b0.a(context);
    }
}
