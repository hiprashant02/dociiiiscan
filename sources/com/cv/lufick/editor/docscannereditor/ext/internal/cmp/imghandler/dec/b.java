package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.dec;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.LongSparseArray;
import android.util.TypedValue;
import com.cv.lufick.common.helper.c;
import com.cv.lufick.common.helper.r2;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.DrawableBitmapState;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.MainAbstractDecoder;
import java.lang.reflect.Field;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;
/* compiled from: OtherVecDecoder.java */
/* loaded from: classes2.dex */
public class b extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.extra.b {

    /* renamed from: k  reason: collision with root package name */
    private static float f14562k;

    /* renamed from: l  reason: collision with root package name */
    private static int f14563l;

    /* renamed from: m  reason: collision with root package name */
    private static Lock f14564m;

    /* renamed from: n  reason: collision with root package name */
    private static Field f14565n;

    /* renamed from: o  reason: collision with root package name */
    private static Field f14566o;

    /* renamed from: j  reason: collision with root package name */
    private Drawable f14567j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OtherVecDecoder.java */
    /* renamed from: com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.dec.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C0293b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f14569a;

        static {
            int[] iArr = new int[MainAbstractDecoder.SOURCE.values().length];
            f14569a = iArr;
            try {
                iArr[MainAbstractDecoder.SOURCE.RESOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14569a[MainAbstractDecoder.SOURCE.URI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    static {
        float f10 = c.e().getDisplayMetrics().density;
        f14562k = f10;
        f14563l = (int) Math.ceil(16384.0f * f10 * f10);
        f14564m = new ReentrantLock();
        f14565n = null;
        f14566o = null;
    }

    public b(Resources resources, int i10) {
        super(resources, i10);
    }

    private void v(int i10) {
        boolean z10;
        int i11;
        Object obj;
        TypedValue typedValue = new TypedValue();
        k().getValue(i10, typedValue, true);
        int i12 = typedValue.type;
        if (i12 >= 28 && i12 <= 31) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i11 = typedValue.data;
        } else {
            i11 = typedValue.data | (typedValue.assetCookie << 32);
        }
        long j10 = i11;
        Drawable.ConstantState constantState = g.a.b(c.d(), i10).getConstantState();
        try {
            Field declaredField = Resources.class.getDeclaredField("sPreloadedDrawables");
            declaredField.setAccessible(true);
            Object obj2 = declaredField.get(null);
            if (obj2 instanceof LongSparseArray[]) {
                for (LongSparseArray longSparseArray : (LongSparseArray[]) obj2) {
                    longSparseArray.append(j10, constantState);
                }
            } else if (!(obj2 instanceof LongSparseArray)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Field type not found");
                if (obj2 != null) {
                    obj = obj2.getClass();
                } else {
                    obj = "null";
                }
                sb2.append(obj);
                throw new Exception(sb2.toString());
            } else {
                ((LongSparseArray) obj2).append(j10, constantState);
            }
        } catch (Exception e10) {
            r2.k("ImageSource", "Unable to intercept VectorDrawable...");
            o6.a.h(e10);
        }
        r2.k("ImageSource", "Intercepted");
    }

    private void w(XmlPullParser xmlPullParser) {
        if (xmlPullParser != null) {
            try {
                int eventType = xmlPullParser.getEventType();
                while (eventType != 1) {
                    if (eventType == 2) {
                        String name = xmlPullParser.getName();
                        r2.k("XML", "Start tag ", name);
                        if (name.equals("item")) {
                            for (int i10 = 0; i10 < xmlPullParser.getAttributeCount(); i10++) {
                                String attributeName = xmlPullParser.getAttributeName(i10);
                                r2.k("XML", "attribute", attributeName, xmlPullParser.getAttributeValue(i10));
                                if (attributeName.equals("drawable")) {
                                    v(Integer.parseInt(xmlPullParser.getAttributeValue(i10).substring(1)));
                                }
                            }
                        }
                    }
                    eventType = xmlPullParser.next();
                }
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.MainAbstractDecoder
    protected f7.a b() {
        Drawable g10 = g();
        if (g10 == null) {
            return f7.a.f42535d;
        }
        return new f7.a(g10.getIntrinsicWidth(), g10.getIntrinsicHeight());
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.MainAbstractDecoder
    public Drawable g() {
        Drawable drawable = this.f14567j;
        f14564m.lock();
        if (drawable == null) {
            int i10 = C0293b.f14569a[this.f14551a.ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    try {
                        XmlPullParserFactory newInstance = XmlPullParserFactory.newInstance();
                        newInstance.setNamespaceAware(true);
                        XmlPullParser newPullParser = newInstance.newPullParser();
                        newPullParser.setInput(h(), null);
                        drawable = Drawable.createFromXmlInner(k(), newPullParser, null);
                    } catch (Exception e10) {
                        o6.a.h(e10);
                    }
                }
            } else {
                try {
                    drawable = g.a.b(c.d(), this.f14552b);
                } catch (Exception unused) {
                    w(k().getXml(this.f14552b));
                    drawable = g.a.b(c.d(), this.f14552b);
                }
            }
            if (drawable == null) {
                drawable = new a();
            }
            this.f14567j = drawable;
        }
        f14564m.unlock();
        return drawable;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.MainAbstractDecoder
    public boolean n() {
        return g().isStateful();
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.MainAbstractDecoder
    public void p() {
        this.f14567j = null;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.extra.b
    protected Bitmap t(int i10, int i11, RectF rectF, DrawableBitmapState drawableBitmapState) {
        Bitmap createBitmap;
        Canvas canvas;
        Drawable g10 = g();
        if (g10 == null) {
            return null;
        }
        if (rectF != null) {
            createBitmap = Bitmap.createBitmap((int) Math.ceil(rectF.width()), (int) Math.ceil(rectF.height()), Bitmap.Config.ARGB_8888);
            canvas = new Canvas(createBitmap);
            canvas.translate(-rectF.left, -rectF.top);
        } else {
            createBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
            canvas = new Canvas(createBitmap);
        }
        f14564m.lock();
        g10.setBounds(0, 0, i10, i11);
        if (drawableBitmapState != null) {
            g10.setState(drawableBitmapState.stateList);
        }
        g10.setFilterBitmap(true);
        g10.draw(canvas);
        if (i10 * i11 > f14563l) {
            u(g10);
        }
        f14564m.unlock();
        canvas.setBitmap(null);
        return createBitmap;
    }

    public b(Resources resources, Uri uri) {
        super(resources, uri);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OtherVecDecoder.java */
    /* loaded from: classes2.dex */
    public class a extends Drawable {
        a() {
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -2;
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i10) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
        }
    }

    public void u(Drawable drawable) {
    }
}
