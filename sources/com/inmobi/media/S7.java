package com.inmobi.media;

import android.os.Build;
import com.inmobi.media.S7;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class S7 extends D7 {

    /* renamed from: x  reason: collision with root package name */
    public final String f21965x;

    /* renamed from: y  reason: collision with root package name */
    public final xj.j f21966y;

    public /* synthetic */ S7(String str, String str2, E7 e72, String str3, String str4, JSONObject jSONObject) {
        this(str, str2, e72, str3, new ArrayList(), str4, jSONObject);
    }

    public static final InterfaceC1112v4 a(S7 s72, String str) {
        s72.getClass();
        if (Build.VERSION.SDK_INT < 28) {
            return new C1126w4(str);
        }
        return new V0(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S7(String assetId, String assetName, E7 assetStyle, final String url, List trackers, final String interactionMode, final JSONObject jSONObject) {
        super(assetId, assetName, "GIF", assetStyle, trackers);
        xj.j a10;
        kotlin.jvm.internal.r.g(assetId, "assetId");
        kotlin.jvm.internal.r.g(assetName, "assetName");
        kotlin.jvm.internal.r.g(assetStyle, "assetStyle");
        kotlin.jvm.internal.r.g(url, "url");
        kotlin.jvm.internal.r.g(trackers, "trackers");
        kotlin.jvm.internal.r.g(interactionMode, "interactionMode");
        this.f21965x = S7.class.getSimpleName();
        a10 = xj.l.a(new R7(this, url));
        this.f21966y = a10;
        Kb.a(new Runnable() { // from class: af.e3
            @Override // java.lang.Runnable
            public final void run() {
                S7.a(url, this, jSONObject, interactionMode);
            }
        });
    }

    public static final void a(String url, S7 this$0, JSONObject jSONObject, String interactionMode) {
        kotlin.jvm.internal.r.g(url, "$url");
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(interactionMode, "$interactionMode");
        C0933j b10 = Db.a().b(url);
        this$0.f21389e = b10 != null ? b10.f22592c : null;
        if (jSONObject != null) {
            kotlin.jvm.internal.r.g(interactionMode, "<set-?>");
            this$0.f21391g = interactionMode;
        }
    }
}
