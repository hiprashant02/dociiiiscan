package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes4.dex */
public class kh implements df {

    /* renamed from: a  reason: collision with root package name */
    private static Map<String, Object> f25044a = new HashMap();

    /* loaded from: classes4.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        String f25045a;

        /* renamed from: b  reason: collision with root package name */
        String f25046b;

        /* renamed from: c  reason: collision with root package name */
        String f25047c;

        /* renamed from: d  reason: collision with root package name */
        Context f25048d;

        /* renamed from: e  reason: collision with root package name */
        String f25049e;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b a(Context context) {
            this.f25048d = context;
            return this;
        }

        b b(String str) {
            this.f25047c = str;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public b c(String str) {
            this.f25045a = str;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public b d(String str) {
            this.f25049e = str;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public b a(String str) {
            this.f25046b = str;
            return this;
        }

        public kh a() {
            return new kh(this);
        }
    }

    private kh(b bVar) {
        a(bVar);
        a(bVar.f25048d);
    }

    public static void b(String str) {
        f25044a.put(cc.f23833f, SDKUtils.encodeString(str));
    }

    @Override // com.ironsource.df
    public Map<String, Object> a() {
        return f25044a;
    }

    private void a(Context context) {
        f25044a.put(cc.f23832e, y8.b(context));
        f25044a.put(cc.f23833f, y8.d(context));
    }

    private void a(b bVar) {
        Context context = bVar.f25048d;
        za b10 = za.b(context);
        f25044a.put(cc.f23837j, SDKUtils.encodeString(b10.e()));
        f25044a.put(cc.f23838k, SDKUtils.encodeString(b10.f()));
        f25044a.put(cc.f23839l, Integer.valueOf(b10.a()));
        f25044a.put(cc.f23840m, SDKUtils.encodeString(b10.d()));
        f25044a.put(cc.f23841n, SDKUtils.encodeString(b10.c()));
        f25044a.put(cc.f23831d, SDKUtils.encodeString(context.getPackageName()));
        f25044a.put(cc.f23834g, SDKUtils.encodeString(bVar.f25046b));
        f25044a.put("sessionid", SDKUtils.encodeString(bVar.f25045a));
        f25044a.put(cc.f23829b, SDKUtils.encodeString(SDKUtils.getSDKVersion()));
        f25044a.put(cc.f23842o, cc.f23847t);
        f25044a.put("origin", cc.f23844q);
        if (TextUtils.isEmpty(bVar.f25049e)) {
            return;
        }
        f25044a.put(cc.f23836i, SDKUtils.encodeString(bVar.f25049e));
    }

    public static void a(String str) {
        f25044a.put(cc.f23832e, SDKUtils.encodeString(str));
    }
}
