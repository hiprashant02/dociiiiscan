package com.inmobi.media;

import com.inmobi.commons.core.configs.Config;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class S2 {

    /* renamed from: a  reason: collision with root package name */
    public final Config f21957a;

    /* renamed from: b  reason: collision with root package name */
    public final int f21958b;

    /* renamed from: c  reason: collision with root package name */
    public N2 f21959c;

    public S2(JSONObject jSONObject, Config config) {
        kotlin.jvm.internal.r.g(config, "config");
        this.f21957a = config;
        int i10 = -1;
        this.f21958b = -1;
        if (jSONObject != null) {
            try {
                int i11 = jSONObject.getInt("status");
                if (i11 != 200) {
                    if (i11 != 304) {
                        int i12 = 404;
                        if (i11 != 404) {
                            i12 = 500;
                            if (i11 != 500) {
                            }
                        }
                        i10 = i12;
                    } else {
                        i10 = 304;
                    }
                } else {
                    i10 = 200;
                }
                this.f21958b = i10;
                if (i10 == 200) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("content");
                    C2 c22 = Config.Companion;
                    String type = config.getType();
                    kotlin.jvm.internal.r.d(jSONObject2);
                    String accountId$media_release = config.getAccountId$media_release();
                    long currentTimeMillis = System.currentTimeMillis();
                    c22.getClass();
                    Config a10 = C2.a(type, jSONObject2, accountId$media_release, currentTimeMillis);
                    if (a10 == null) {
                        this.f21959c = new N2((byte) 3, "The received config has failed backend contract.");
                    } else {
                        this.f21957a = a10;
                    }
                    kotlin.jvm.internal.r.f("W2", "access$getTAG$cp(...)");
                    this.f21957a.getType();
                    this.f21957a.isValid();
                    if (!this.f21957a.isValid()) {
                        N2 n22 = new N2((byte) 2, "The received config has failed validation.");
                        kotlin.jvm.internal.r.f("W2", "access$getTAG$cp(...)");
                        this.f21957a.getType();
                        this.f21959c = n22;
                    }
                } else if (i10 == 304) {
                    kotlin.jvm.internal.r.f("W2", "access$getTAG$cp(...)");
                    config.getType();
                } else {
                    N2 n23 = new N2((byte) 1, "Internal error");
                    kotlin.jvm.internal.r.f("W2", "access$getTAG$cp(...)");
                    config.getType();
                    this.f21959c = n23;
                }
            } catch (JSONException e10) {
                String localizedMessage = e10.getLocalizedMessage();
                N2 n24 = new N2((byte) 2, localizedMessage == null ? "Exception in config validation" : localizedMessage);
                this.f21957a.getType();
                this.f21959c = n24;
            }
        }
    }
}
