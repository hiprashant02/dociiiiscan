package c4;

import android.text.TextUtils;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private int f7896a;

    /* renamed from: b  reason: collision with root package name */
    private int f7897b;

    /* renamed from: c  reason: collision with root package name */
    private long f7898c;

    /* renamed from: d  reason: collision with root package name */
    private double f7899d;

    /* renamed from: e  reason: collision with root package name */
    private String f7900e;

    /* renamed from: f  reason: collision with root package name */
    private String f7901f;

    /* renamed from: g  reason: collision with root package name */
    private String f7902g;

    /* renamed from: h  reason: collision with root package name */
    private String f7903h;

    /* renamed from: i  reason: collision with root package name */
    private String f7904i;

    /* renamed from: j  reason: collision with root package name */
    private String f7905j;

    /* renamed from: k  reason: collision with root package name */
    private double f7906k;

    /* renamed from: l  reason: collision with root package name */
    private int f7907l;

    /* renamed from: m  reason: collision with root package name */
    private int f7908m;

    /* renamed from: n  reason: collision with root package name */
    private float f7909n = -1.0f;

    /* renamed from: o  reason: collision with root package name */
    private int f7910o = 0;

    /* renamed from: p  reason: collision with root package name */
    private int f7911p = 0;

    /* renamed from: q  reason: collision with root package name */
    private int f7912q = 0;

    /* renamed from: r  reason: collision with root package name */
    private int f7913r = 0;

    /* renamed from: s  reason: collision with root package name */
    private int f7914s = 307200;

    /* renamed from: t  reason: collision with root package name */
    private int f7915t = 1;

    public void A(int i10) {
        this.f7910o = i10;
    }

    public String B() {
        return this.f7902g;
    }

    public int C() {
        if (this.f7914s < 0) {
            this.f7914s = 307200;
        }
        long j10 = this.f7898c;
        if (this.f7914s > j10) {
            this.f7914s = (int) j10;
        }
        return this.f7914s;
    }

    public int D() {
        return this.f7915t;
    }

    public int E() {
        return this.f7912q;
    }

    public int F() {
        return this.f7911p;
    }

    public int G() {
        return this.f7896a;
    }

    public void H(int i10) {
        this.f7896a = i10;
    }

    public void I(String str) {
        this.f7901f = str;
    }

    public int J() {
        return this.f7910o;
    }

    public String K() {
        return this.f7904i;
    }

    public int L() {
        return this.f7897b;
    }

    public void M(int i10) {
        this.f7897b = i10;
    }

    public void N(String str) {
        this.f7902g = str;
    }

    public String a() {
        return this.f7903h;
    }

    public JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cover_height", G());
            jSONObject.put("cover_url", c());
            jSONObject.put("cover_width", L());
            jSONObject.put("endcard", a());
            jSONObject.put("file_hash", y());
            jSONObject.put("resolution", n());
            jSONObject.put("size", p());
            jSONObject.put("video_duration", h());
            jSONObject.put("video_url", B());
            jSONObject.put("playable_download_url", K());
            jSONObject.put("if_playable_loading_show", J());
            jSONObject.put("remove_loading_page_type", F());
            jSONObject.put("fallback_endcard_judge", s());
            jSONObject.put("video_preload_size", C());
            jSONObject.put("reward_video_cached_type", E());
            jSONObject.put("execute_cached_type", e());
            jSONObject.put("endcard_render", k());
            jSONObject.put("replay_time", D());
            jSONObject.put("play_speed_ratio", z());
            if (f() > 0.0d) {
                jSONObject.put("start", f());
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public String c() {
        return this.f7901f;
    }

    public void d(int i10) {
        this.f7915t = Math.min(4, Math.max(1, i10));
    }

    public int e() {
        return this.f7913r;
    }

    public double f() {
        return this.f7906k;
    }

    public void g(int i10) {
        this.f7913r = i10;
    }

    public double h() {
        return this.f7899d;
    }

    public void i(int i10) {
        this.f7912q = i10;
    }

    public void j(String str) {
        this.f7905j = str;
    }

    public int k() {
        return this.f7908m;
    }

    public void l(int i10) {
        this.f7908m = i10;
    }

    public void m(String str) {
        this.f7903h = str;
    }

    public String n() {
        return this.f7900e;
    }

    public void o(int i10) {
        this.f7911p = i10;
    }

    public long p() {
        return this.f7898c;
    }

    public void q(int i10) {
        this.f7914s = i10;
    }

    public void r(String str) {
        this.f7904i = str;
    }

    public int s() {
        return this.f7907l;
    }

    public void t(double d10) {
        this.f7899d = d10;
    }

    public void u(int i10) {
        this.f7907l = i10;
    }

    public void v(long j10) {
        this.f7898c = j10;
    }

    public void w(String str) {
        this.f7900e = str;
    }

    public boolean x() {
        if (this.f7912q == 0) {
            return true;
        }
        return false;
    }

    public String y() {
        if (TextUtils.isEmpty(this.f7905j)) {
            this.f7905j = w3.b.a(this.f7902g);
        }
        return this.f7905j;
    }

    public float z() {
        return this.f7909n;
    }
}
