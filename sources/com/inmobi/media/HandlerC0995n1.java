package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.box.androidsdk.content.models.BoxEvent;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
/* renamed from: com.inmobi.media.n1  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class HandlerC0995n1 extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference f22755a;

    /* renamed from: b  reason: collision with root package name */
    public final C0980m1 f22756b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC0995n1(Looper looper, C1053r1 assetStore) {
        super(looper);
        kotlin.jvm.internal.r.g(looper, "looper");
        kotlin.jvm.internal.r.g(assetStore, "assetStore");
        this.f22755a = new WeakReference(assetStore);
        this.f22756b = new C0980m1(this);
    }

    public final void a() {
        try {
            sendEmptyMessage(1);
        } catch (Exception unused) {
            C1053r1 c1053r1 = C1053r1.f22864a;
            kotlin.jvm.internal.r.f("r1", "access$getTAG$p(...)");
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message msg) {
        kotlin.jvm.internal.r.g(msg, "msg");
        try {
        } catch (Exception e10) {
            C1053r1 c1053r1 = C1053r1.f22864a;
            kotlin.jvm.internal.r.f("r1", "access$getTAG$p(...)");
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
        }
        if (!C1053r1.f22876m.get()) {
            return;
        }
        C1053r1 c1053r12 = (C1053r1) this.f22755a.get();
        int i10 = msg.what;
        String str = null;
        C0933j asset = null;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        if (c1053r12 != null) {
                            Object obj = msg.obj;
                            if (obj instanceof C0933j) {
                                asset = (C0933j) obj;
                            }
                            if (asset != null) {
                                C0950k1 a10 = Db.a();
                                a10.getClass();
                                kotlin.jvm.internal.r.g(asset, "asset");
                                a10.a("id = ?", new String[]{String.valueOf(asset.f22590a)});
                            }
                        }
                        a();
                        return;
                    }
                    return;
                }
                a();
                return;
            } else if (c1053r12 != null) {
                Object obj2 = msg.obj;
                if (obj2 instanceof String) {
                    str = (String) obj2;
                }
                if (str == null) {
                    return;
                }
                C0933j b10 = Db.a().b(str);
                if (b10 == null) {
                    a();
                    return;
                } else if (!b10.a()) {
                    AdConfig.AssetCacheConfig assetCacheConfig = C1053r1.f22866c;
                    if (assetCacheConfig != null) {
                        assetCacheConfig.getMaxRetries();
                    }
                    if (b10.f22593d <= 0) {
                        b10.f22601l = (byte) 6;
                        c1053r12.a(b10, (byte) 6);
                        try {
                            Message obtain = Message.obtain();
                            obtain.what = 4;
                            obtain.obj = b10;
                            sendMessage(obtain);
                            return;
                        } catch (Exception unused) {
                            C1053r1 c1053r13 = C1053r1.f22864a;
                            kotlin.jvm.internal.r.f("r1", "access$getTAG$p(...)");
                            return;
                        }
                    } else if (C1033p9.a(false) != null) {
                        c1053r12.a(b10, b10.f22601l);
                        C1053r1.d();
                        return;
                    } else if (C1053r1.a(b10, this.f22756b)) {
                        kotlin.jvm.internal.r.f("r1", "access$getTAG$p(...)");
                        kotlin.jvm.internal.r.f("r1", "access$getTAG$p(...)");
                        return;
                    } else {
                        kotlin.jvm.internal.r.f("r1", "access$getTAG$p(...)");
                        a();
                        return;
                    }
                } else {
                    kotlin.jvm.internal.r.f("r1", "access$getTAG$p(...)");
                    try {
                        sendEmptyMessage(3);
                    } catch (Exception unused2) {
                        C1053r1 c1053r14 = C1053r1.f22864a;
                        kotlin.jvm.internal.r.f("r1", "access$getTAG$p(...)");
                    }
                    c1053r12.a(b10, (byte) -1);
                    return;
                }
            } else {
                return;
            }
        } else if (c1053r12 != null) {
            AdConfig.AssetCacheConfig assetCacheConfig2 = C1053r1.f22866c;
            if (assetCacheConfig2 == null) {
                LinkedHashMap linkedHashMap = K2.f21604a;
                Config a11 = I2.a("ads", Kb.b(), null);
                kotlin.jvm.internal.r.e(a11, "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig");
                assetCacheConfig2 = ((AdConfig) a11).getAssetCacheConfig();
            }
            ArrayList b11 = Db.a().b();
            if (b11.isEmpty()) {
                kotlin.jvm.internal.r.f("r1", "access$getTAG$p(...)");
                C1053r1.d();
                return;
            }
            kotlin.jvm.internal.r.f("r1", "access$getTAG$p(...)");
            C0933j c0933j = (C0933j) b11.get(0);
            Iterator it2 = b11.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                C0933j c0933j2 = (C0933j) it2.next();
                if (!C1053r1.f22874k.containsKey(c0933j.f22591b)) {
                    c0933j = c0933j2;
                    break;
                }
            }
            Message obtain2 = Message.obtain();
            obtain2.what = 1;
            long currentTimeMillis = System.currentTimeMillis() - c0933j.f22594e;
            try {
                if (currentTimeMillis < assetCacheConfig2.getRetryInterval() * 1000) {
                    sendMessageDelayed(obtain2, (assetCacheConfig2.getRetryInterval() * 1000) - currentTimeMillis);
                } else if (C1053r1.f22874k.containsKey(c0933j.f22591b)) {
                    sendMessageDelayed(obtain2, assetCacheConfig2.getRetryInterval() * 1000);
                } else {
                    kotlin.jvm.internal.r.f("r1", "access$getTAG$p(...)");
                    Message obtain3 = Message.obtain();
                    obtain3.what = 2;
                    obtain3.obj = c0933j.f22591b;
                    sendMessage(obtain3);
                }
                return;
            } catch (Exception unused3) {
                C1053r1 c1053r15 = C1053r1.f22864a;
                kotlin.jvm.internal.r.f("r1", "access$getTAG$p(...)");
                return;
            }
        } else {
            return;
        }
        C1053r1 c1053r16 = C1053r1.f22864a;
        kotlin.jvm.internal.r.f("r1", "access$getTAG$p(...)");
        C1127w5 c1127w52 = C1127w5.f23075a;
        C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
    }
}
