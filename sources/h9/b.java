package h9;

import android.util.Log;
import com.facebook.spectrum.SpectrumResult;
import com.facebook.spectrum.options.Options;
import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: SpectrumLogcatLogger.java */
/* loaded from: classes2.dex */
public class b extends a {

    /* renamed from: c  reason: collision with root package name */
    private static final AtomicInteger f44366c = new AtomicInteger(1);

    /* renamed from: a  reason: collision with root package name */
    private final int f44367a;

    /* renamed from: b  reason: collision with root package name */
    private final int f44368b;

    public b(int i10) {
        this(i10, 5);
    }

    private static boolean d(int i10) {
        if (i10 >= 2 && i10 <= 7) {
            return true;
        }
        return false;
    }

    @Override // h9.c
    public Object a(Options options, Object obj) {
        int andIncrement = f44366c.getAndIncrement();
        int i10 = this.f44367a;
        Log.println(i10, "SpectrumLogger", "requestid:" + andIncrement + ", options:" + options);
        int i11 = this.f44367a;
        Log.println(i11, "SpectrumLogger", "requestid:" + andIncrement + ", callerContext: " + obj);
        return Integer.valueOf(andIncrement);
    }

    @Override // h9.c
    public void b(Object obj, SpectrumResult spectrumResult) {
        int intValue = ((Integer) i9.a.b(obj)).intValue();
        int i10 = this.f44367a;
        Log.println(i10, "SpectrumLogger", "requestid:" + intValue + ", result: " + spectrumResult);
    }

    @Override // h9.c
    public void c(Object obj, Exception exc) {
        int intValue = ((Integer) i9.a.b(obj)).intValue();
        int i10 = this.f44368b;
        Log.println(i10, "SpectrumLogger", "requestid:" + intValue + ", error:" + exc.getMessage() + '\n' + Log.getStackTraceString(exc));
    }

    public b(int i10, int i11) {
        i9.a.a(d(i10));
        i9.a.a(d(i11));
        this.f44367a = i10;
        this.f44368b = i11;
    }
}
