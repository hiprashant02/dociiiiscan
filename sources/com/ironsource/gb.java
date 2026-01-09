package com.ironsource;

import android.os.Handler;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class gb implements pf {

    /* renamed from: e  reason: collision with root package name */
    private static final int f24479e = 5;

    /* renamed from: f  reason: collision with root package name */
    private static gb f24480f;

    /* renamed from: a  reason: collision with root package name */
    private fb f24481a;

    /* renamed from: b  reason: collision with root package name */
    private final JSONObject f24482b;

    /* renamed from: c  reason: collision with root package name */
    private Thread f24483c;

    /* renamed from: d  reason: collision with root package name */
    private final String f24484d;

    private gb(String str, ig igVar, JSONObject jSONObject) {
        this.f24484d = str;
        this.f24481a = new fb(igVar.a());
        this.f24482b = jSONObject;
        IronSourceStorageUtils.deleteFolder(b());
        IronSourceStorageUtils.makeDir(b());
    }

    public static synchronized gb a(String str, ig igVar, JSONObject jSONObject) {
        gb gbVar;
        synchronized (gb.class) {
            if (f24480f == null) {
                f24480f = new gb(str, igVar, jSONObject);
            }
            gbVar = f24480f;
        }
        return gbVar;
    }

    private String b() {
        return IronSourceStorageUtils.buildAbsolutePathToDirInCache(this.f24484d, d9.D);
    }

    public boolean c() {
        Thread thread = this.f24483c;
        if (thread != null && thread.isAlive()) {
            return true;
        }
        return false;
    }

    public synchronized void d() {
        f24480f = null;
        fb fbVar = this.f24481a;
        if (fbVar != null) {
            fbVar.a();
            this.f24481a = null;
        }
    }

    private Thread b(oh ohVar, String str, int i10, int i11, Handler handler) {
        if (i10 <= 0) {
            i10 = this.f24482b.optInt("connectionTimeout", 5);
        }
        if (i11 <= 0) {
            i11 = this.f24482b.optInt("readTimeout", 5);
        }
        boolean optBoolean = this.f24482b.optBoolean(d9.H, false);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        return a(new db(ohVar, str, (int) timeUnit.toMillis(i10), (int) timeUnit.toMillis(i11), optBoolean, b()), handler);
    }

    public String a() {
        return this.f24484d;
    }

    private Thread a(db dbVar, Handler handler) {
        return new Thread(new qt(dbVar, handler));
    }

    @Override // com.ironsource.pf
    public void a(oh ohVar, String str) {
        int optInt = this.f24482b.optInt("connectionTimeout", 5);
        int optInt2 = this.f24482b.optInt("readTimeout", 5);
        boolean optBoolean = this.f24482b.optBoolean(d9.H, false);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Thread a10 = a(new db(ohVar, str, (int) timeUnit.toMillis(optInt), (int) timeUnit.toMillis(optInt2), optBoolean, b()), this.f24481a);
        this.f24483c = a10;
        a10.start();
    }

    @Override // com.ironsource.pf
    public void a(oh ohVar, String str, int i10, int i11) {
        b(ohVar, str, i10, i11, this.f24481a).start();
    }

    @Override // com.ironsource.pf
    public void a(oh ohVar, String str, int i10, int i11, Handler handler) {
        b(ohVar, str, i10, i11, handler).start();
    }

    @Override // com.ironsource.pf
    public void a(qo qoVar) {
        this.f24481a.a(qoVar);
    }
}
