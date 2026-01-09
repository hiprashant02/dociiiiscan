package com.ironsource.sdk.controller;

import com.ironsource.gh;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.o9;
import com.ironsource.oh;
import com.ironsource.qo;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sk;
import com.ironsource.tk;
import com.ironsource.uc;
import com.ironsource.uk;
import com.ironsource.wc;
import org.json.JSONObject;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes4.dex */
public class j {

    /* renamed from: a  reason: collision with root package name */
    private final String f27294a;

    /* renamed from: b  reason: collision with root package name */
    private final wc f27295b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class a implements qo {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ uk f27296a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ tk f27297b;

        a(uk ukVar, tk tkVar) {
            this.f27296a = ukVar;
            this.f27297b = tkVar;
        }

        @Override // com.ironsource.qo
        public void a(oh ohVar) {
            try {
                uk ukVar = this.f27296a;
                tk tkVar = this.f27297b;
                ukVar.b(tkVar, j.this.a(tkVar, ohVar.a()));
            } catch (Exception e10) {
                o9.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
            }
        }

        @Override // com.ironsource.qo
        public void a(oh ohVar, gh ghVar) {
            try {
                uk ukVar = this.f27296a;
                tk tkVar = this.f27297b;
                ukVar.a(tkVar, j.this.a(tkVar, ghVar.b()));
            } catch (Exception e10) {
                o9.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(String str, wc wcVar) {
        this.f27294a = str;
        this.f27295b = wcVar;
    }

    private oh a(JSONObject jSONObject, String str) {
        if (jSONObject.has(uc.c.f27946d)) {
            return new oh(IronSourceStorageUtils.buildAbsolutePathToDirInCache(str, jSONObject.getString(uc.c.f27946d)));
        }
        throw new Exception(uc.a.f27930b);
    }

    private oh b(JSONObject jSONObject, String str) {
        if (jSONObject.has(uc.c.f27945c) && jSONObject.has(uc.c.f27944b)) {
            String string = jSONObject.getString(uc.c.f27945c);
            return new oh(IronSourceStorageUtils.buildAbsolutePathToDirInCache(str, string), jSONObject.getString(uc.c.f27944b));
        }
        throw new Exception(uc.a.f27929a);
    }

    private qo a(tk tkVar, uk ukVar) {
        return new a(ukVar, tkVar);
    }

    private JSONObject a(tk tkVar, long j10) {
        try {
            return tkVar.e().put("result", j10);
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            return new JSONObject();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject a(tk tkVar, String str) {
        try {
            return tkVar.e().put("errMsg", str);
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            return new JSONObject();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject a(tk tkVar, JSONObject jSONObject) {
        try {
            return tkVar.e().put("result", jSONObject);
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            return new JSONObject();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(JSONObject jSONObject, sk skVar) {
        char c10;
        JSONObject a10;
        JSONObject jSONObject2;
        tk tkVar = new tk(jSONObject);
        uk ukVar = new uk(skVar);
        try {
            String b10 = tkVar.b();
            JSONObject c11 = tkVar.c();
            oh b11 = b(c11, this.f27294a);
            IronSourceStorageUtils.ensurePathSafety(b11, this.f27294a);
            switch (b10.hashCode()) {
                case -2073025383:
                    if (b10.equals(uc.b.f27937a)) {
                        c10 = 0;
                        break;
                    }
                    c10 = 65535;
                    break;
                case -1137024519:
                    if (b10.equals(uc.b.f27939c)) {
                        c10 = 2;
                        break;
                    }
                    c10 = 65535;
                    break;
                case -318115535:
                    if (b10.equals(uc.b.f27941e)) {
                        c10 = 4;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 537556755:
                    if (b10.equals(uc.b.f27942f)) {
                        c10 = 5;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 1764172231:
                    if (b10.equals(uc.b.f27938b)) {
                        c10 = 1;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 1953259713:
                    if (b10.equals(uc.b.f27940d)) {
                        c10 = 3;
                        break;
                    }
                    c10 = 65535;
                    break;
                default:
                    c10 = 65535;
                    break;
            }
            if (c10 == 0) {
                this.f27295b.a(b11, c11.optString(uc.c.f27943a), c11.optInt("connectionTimeout"), c11.optInt("readTimeout"), a(tkVar, ukVar));
                return;
            }
            if (c10 == 1) {
                this.f27295b.a(b11);
                a10 = b11.a();
            } else if (c10 == 2) {
                this.f27295b.b(b11);
                a10 = b11.a();
            } else if (c10 == 3) {
                a10 = this.f27295b.c(b11);
            } else if (c10 == 4) {
                jSONObject2 = a(tkVar, this.f27295b.d(b11));
                ukVar.b(tkVar, jSONObject2);
            } else if (c10 != 5) {
                return;
            } else {
                this.f27295b.a(b11, c11.optJSONObject(uc.c.f27949g));
                a10 = b11.a();
            }
            jSONObject2 = a(tkVar, a10);
            ukVar.b(tkVar, jSONObject2);
        } catch (Exception e10) {
            o9.d().a(e10);
            ukVar.a(tkVar, a(tkVar, e10.getMessage()));
        }
    }
}
