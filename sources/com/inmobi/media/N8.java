package com.inmobi.media;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.inmobi.ads.rendering.InMobiAdActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
/* loaded from: classes4.dex */
public final class N8 {
    public static ViewGroup.LayoutParams a(D7 asset, ViewGroup parent) {
        kotlin.jvm.internal.r.g(asset, "asset");
        kotlin.jvm.internal.r.g(parent, "parent");
        E7 e72 = asset.f21388d;
        Point point = e72.f21440a;
        Point point2 = e72.f21442c;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(a(point.x), a(point.y));
        if (parent instanceof J7) {
            I7 i72 = new I7(a(point.x), a(point.y));
            int a10 = a(point2.x);
            int a11 = a(point2.y);
            i72.f21570a = a10;
            i72.f21571b = a11;
            return i72;
        } else if (parent instanceof LinearLayout) {
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(a(point.x), a(point.y));
            layoutParams2.setMargins(a(point2.x), a(point2.y), 0, 0);
            return layoutParams2;
        } else if (parent instanceof AbsListView) {
            return new AbsListView.LayoutParams(a(point.x), a(point.y));
        } else {
            if (parent instanceof FrameLayout) {
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(a(point.x), a(point.y));
                layoutParams3.setMargins(a(point2.x), a(point2.y), 0, 0);
                return layoutParams3;
            }
            HashMap hashMap = C0853d9.f22403c;
            kotlin.jvm.internal.r.f("d9", "access$getTAG$cp(...)");
            return layoutParams;
        }
    }

    public static int a(int i10) {
        int i11;
        return ((((Context) C0853d9.f22405e.get()) instanceof InMobiAdActivity) || (i11 = C0853d9.f22406f) == 0) ? i10 : (int) (((i11 * 1.0d) / C0853d9.f22407g) * i10);
    }

    public static void a(Context context, ImageView imageView) {
        Bitmap createBitmap;
        if (imageView.getDrawable() == null) {
            float f10 = N3.d().f21783c;
            C1083t3 c1083t3 = new C1083t3(context, (byte) 0, null);
            if (Build.VERSION.SDK_INT < 28) {
                c1083t3.layout(0, 0, (int) (a(40) * f10), (int) (a(40) * f10));
                c1083t3.setDrawingCacheEnabled(true);
                c1083t3.buildDrawingCache();
                createBitmap = c1083t3.getDrawingCache();
                kotlin.jvm.internal.r.f(createBitmap, "getDrawingCache(...)");
            } else {
                c1083t3.layout(0, 0, (int) (a(40) * f10), (int) (a(40) * f10));
                createBitmap = Bitmap.createBitmap((int) (a(40) * f10), (int) (a(40) * f10), Bitmap.Config.ARGB_8888);
                kotlin.jvm.internal.r.f(createBitmap, "createBitmap(...)");
                c1083t3.draw(new Canvas(createBitmap));
            }
            imageView.setImageBitmap(createBitmap);
        }
    }

    public static final void a(TextView textView, ArrayList arrayList) {
        HashMap hashMap = C0853d9.f22403c;
        int paintFlags = textView.getPaintFlags();
        Iterator it2 = arrayList.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            String str = (String) it2.next();
            int hashCode = str.hashCode();
            if (hashCode != -1178781136) {
                if (hashCode != -1026963764) {
                    if (hashCode != -891985998) {
                        if (hashCode == 3029637 && str.equals("bold")) {
                            i10 |= 1;
                        }
                    } else if (str.equals("strike")) {
                        paintFlags |= 16;
                    }
                } else if (str.equals("underline")) {
                    paintFlags |= 8;
                }
            } else if (str.equals("italic")) {
                i10 |= 2;
            }
        }
        textView.setTypeface(Typeface.DEFAULT, i10);
        textView.setPaintFlags(paintFlags);
    }

    public static void a(View view, E7 assetStyle) {
        kotlin.jvm.internal.r.g(view, "view");
        kotlin.jvm.internal.r.g(assetStyle, "assetStyle");
        int parseColor = Color.parseColor("#00000000");
        try {
            parseColor = Color.parseColor(assetStyle.a());
        } catch (IllegalArgumentException e10) {
            HashMap hashMap = C0853d9.f22403c;
            kotlin.jvm.internal.r.f("d9", "access$getTAG$cp(...)");
            C1127w5 c1127w5 = C1127w5.f23075a;
            C0846d2 event = new C0846d2(e10);
            kotlin.jvm.internal.r.g(event, "event");
            C1127w5.f23078d.a(event);
        }
        view.setBackgroundColor(parseColor);
        if (kotlin.jvm.internal.r.b("line", assetStyle.f21444e)) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(parseColor);
            if (kotlin.jvm.internal.r.b("curved", assetStyle.f21445f)) {
                gradientDrawable.setCornerRadius(assetStyle.f21447h);
            }
            int parseColor2 = Color.parseColor("#ff000000");
            try {
                String str = assetStyle.f21448i;
                Locale US = Locale.US;
                kotlin.jvm.internal.r.f(US, "US");
                String lowerCase = str.toLowerCase(US);
                kotlin.jvm.internal.r.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                parseColor2 = Color.parseColor(lowerCase);
            } catch (IllegalArgumentException e11) {
                HashMap hashMap2 = C0853d9.f22403c;
                kotlin.jvm.internal.r.f("d9", "access$getTAG$cp(...)");
                C1127w5 c1127w52 = C1127w5.f23075a;
                C0846d2 event2 = new C0846d2(e11);
                kotlin.jvm.internal.r.g(event2, "event");
                C1127w5.f23078d.a(event2);
            }
            gradientDrawable.setStroke(1, parseColor2);
            view.setBackground(gradientDrawable);
        }
    }

    public static final void a(View view) {
        HashMap hashMap = C0853d9.f22403c;
        view.setBackground(null);
    }
}
