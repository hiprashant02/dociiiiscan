package p2;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import com.afollestad.materialdialogs.GravityEnum;
/* compiled from: ThemeSingleton.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: w  reason: collision with root package name */
    private static c f49980w;

    /* renamed from: a  reason: collision with root package name */
    public boolean f49981a = false;

    /* renamed from: b  reason: collision with root package name */
    public int f49982b = 0;

    /* renamed from: c  reason: collision with root package name */
    public int f49983c = 0;

    /* renamed from: d  reason: collision with root package name */
    public ColorStateList f49984d = null;

    /* renamed from: e  reason: collision with root package name */
    public ColorStateList f49985e = null;

    /* renamed from: f  reason: collision with root package name */
    public ColorStateList f49986f = null;

    /* renamed from: g  reason: collision with root package name */
    public int f49987g = 0;

    /* renamed from: h  reason: collision with root package name */
    public int f49988h = 0;

    /* renamed from: i  reason: collision with root package name */
    public Drawable f49989i = null;

    /* renamed from: j  reason: collision with root package name */
    public int f49990j = 0;

    /* renamed from: k  reason: collision with root package name */
    public int f49991k = 0;

    /* renamed from: l  reason: collision with root package name */
    public ColorStateList f49992l = null;

    /* renamed from: m  reason: collision with root package name */
    public int f49993m = 0;

    /* renamed from: n  reason: collision with root package name */
    public int f49994n = 0;

    /* renamed from: o  reason: collision with root package name */
    public int f49995o = 0;

    /* renamed from: p  reason: collision with root package name */
    public int f49996p = 0;

    /* renamed from: q  reason: collision with root package name */
    public int f49997q = 0;

    /* renamed from: r  reason: collision with root package name */
    public GravityEnum f49998r;

    /* renamed from: s  reason: collision with root package name */
    public GravityEnum f49999s;

    /* renamed from: t  reason: collision with root package name */
    public GravityEnum f50000t;

    /* renamed from: u  reason: collision with root package name */
    public GravityEnum f50001u;

    /* renamed from: v  reason: collision with root package name */
    public GravityEnum f50002v;

    public c() {
        GravityEnum gravityEnum = GravityEnum.START;
        this.f49998r = gravityEnum;
        this.f49999s = gravityEnum;
        this.f50000t = GravityEnum.END;
        this.f50001u = gravityEnum;
        this.f50002v = gravityEnum;
    }

    public static c a() {
        return b(true);
    }

    public static c b(boolean z10) {
        if (f49980w == null && z10) {
            f49980w = new c();
        }
        return f49980w;
    }
}
