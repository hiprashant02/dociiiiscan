package l6;

import android.text.SpannableString;
import com.cv.lufick.common.app_enums.BSMenu;
/* compiled from: BSDataModel.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public BSMenu f48275a;

    /* renamed from: b  reason: collision with root package name */
    public String f48276b;

    /* renamed from: c  reason: collision with root package name */
    public SpannableString f48277c;

    /* renamed from: d  reason: collision with root package name */
    public String f48278d;

    /* renamed from: e  reason: collision with root package name */
    public dh.c f48279e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f48280f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f48281g;

    /* renamed from: h  reason: collision with root package name */
    int f48282h;

    public c(BSMenu bSMenu, String str, dh.c cVar) {
        this.f48280f = false;
        this.f48281g = false;
        this.f48275a = bSMenu;
        this.f48276b = str;
        this.f48279e = cVar;
    }

    public c(BSMenu bSMenu, String str, int i10) {
        this.f48280f = false;
        this.f48281g = false;
        this.f48275a = bSMenu;
        this.f48276b = str;
        this.f48282h = i10;
    }

    public c(BSMenu bSMenu, String str, dh.c cVar, boolean z10) {
        this.f48281g = false;
        this.f48275a = bSMenu;
        this.f48276b = str;
        this.f48279e = cVar;
        this.f48280f = z10;
    }

    public c(BSMenu bSMenu, String str, String str2, dh.c cVar, boolean z10) {
        this.f48281g = false;
        this.f48275a = bSMenu;
        this.f48276b = str;
        this.f48278d = str2;
        this.f48279e = cVar;
        this.f48280f = z10;
    }

    public c(BSMenu bSMenu, SpannableString spannableString, String str, dh.c cVar, boolean z10) {
        this.f48281g = false;
        this.f48275a = bSMenu;
        this.f48277c = spannableString;
        this.f48278d = str;
        this.f48279e = cVar;
        this.f48280f = z10;
    }

    public c(BSMenu bSMenu, SpannableString spannableString, dh.c cVar, boolean z10) {
        this.f48281g = false;
        this.f48275a = bSMenu;
        this.f48277c = spannableString;
        this.f48279e = cVar;
        this.f48280f = z10;
    }
}
