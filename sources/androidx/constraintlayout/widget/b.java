package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
/* compiled from: ConstraintLayoutStates.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f4221a;

    /* renamed from: b  reason: collision with root package name */
    c f4222b;

    /* renamed from: c  reason: collision with root package name */
    int f4223c = -1;

    /* renamed from: d  reason: collision with root package name */
    int f4224d = -1;

    /* renamed from: e  reason: collision with root package name */
    private SparseArray<a> f4225e = new SparseArray<>();

    /* renamed from: f  reason: collision with root package name */
    private SparseArray<c> f4226f = new SparseArray<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ConstraintLayoutStates.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        int f4227a;

        /* renamed from: b  reason: collision with root package name */
        ArrayList<C0042b> f4228b = new ArrayList<>();

        /* renamed from: c  reason: collision with root package name */
        int f4229c;

        /* renamed from: d  reason: collision with root package name */
        c f4230d;

        public a(Context context, XmlPullParser xmlPullParser) {
            this.f4229c = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R$styleable.State);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.State_android_id) {
                    this.f4227a = obtainStyledAttributes.getResourceId(index, this.f4227a);
                } else if (index == R$styleable.State_constraints) {
                    this.f4229c = obtainStyledAttributes.getResourceId(index, this.f4229c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f4229c);
                    context.getResources().getResourceName(this.f4229c);
                    if ("layout".equals(resourceTypeName)) {
                        c cVar = new c();
                        this.f4230d = cVar;
                        cVar.f(context, this.f4229c);
                    }
                }
            }
            obtainStyledAttributes.recycle();
        }

        void a(C0042b c0042b) {
            this.f4228b.add(c0042b);
        }

        public int b(float f10, float f11) {
            for (int i10 = 0; i10 < this.f4228b.size(); i10++) {
                if (this.f4228b.get(i10).a(f10, f11)) {
                    return i10;
                }
            }
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ConstraintLayoutStates.java */
    /* renamed from: androidx.constraintlayout.widget.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0042b {

        /* renamed from: a  reason: collision with root package name */
        float f4231a;

        /* renamed from: b  reason: collision with root package name */
        float f4232b;

        /* renamed from: c  reason: collision with root package name */
        float f4233c;

        /* renamed from: d  reason: collision with root package name */
        float f4234d;

        /* renamed from: e  reason: collision with root package name */
        int f4235e;

        /* renamed from: f  reason: collision with root package name */
        c f4236f;

        public C0042b(Context context, XmlPullParser xmlPullParser) {
            this.f4231a = Float.NaN;
            this.f4232b = Float.NaN;
            this.f4233c = Float.NaN;
            this.f4234d = Float.NaN;
            this.f4235e = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R$styleable.Variant);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.Variant_constraints) {
                    this.f4235e = obtainStyledAttributes.getResourceId(index, this.f4235e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f4235e);
                    context.getResources().getResourceName(this.f4235e);
                    if ("layout".equals(resourceTypeName)) {
                        c cVar = new c();
                        this.f4236f = cVar;
                        cVar.f(context, this.f4235e);
                    }
                } else if (index == R$styleable.Variant_region_heightLessThan) {
                    this.f4234d = obtainStyledAttributes.getDimension(index, this.f4234d);
                } else if (index == R$styleable.Variant_region_heightMoreThan) {
                    this.f4232b = obtainStyledAttributes.getDimension(index, this.f4232b);
                } else if (index == R$styleable.Variant_region_widthLessThan) {
                    this.f4233c = obtainStyledAttributes.getDimension(index, this.f4233c);
                } else if (index == R$styleable.Variant_region_widthMoreThan) {
                    this.f4231a = obtainStyledAttributes.getDimension(index, this.f4231a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            obtainStyledAttributes.recycle();
        }

        boolean a(float f10, float f11) {
            if (!Float.isNaN(this.f4231a) && f10 < this.f4231a) {
                return false;
            }
            if (!Float.isNaN(this.f4232b) && f11 < this.f4232b) {
                return false;
            }
            if (!Float.isNaN(this.f4233c) && f10 > this.f4233c) {
                return false;
            }
            if (!Float.isNaN(this.f4234d) && f11 > this.f4234d) {
                return false;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(Context context, ConstraintLayout constraintLayout, int i10) {
        this.f4221a = constraintLayout;
        a(context, i10);
    }

    private void a(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            int eventType = xml.getEventType();
            a aVar = null;
            while (true) {
                char c10 = 1;
                if (eventType != 1) {
                    if (eventType != 0) {
                        if (eventType != 2) {
                            continue;
                        } else {
                            String name = xml.getName();
                            switch (name.hashCode()) {
                                case -1349929691:
                                    if (name.equals("ConstraintSet")) {
                                        c10 = 4;
                                        break;
                                    }
                                    c10 = 65535;
                                    break;
                                case 80204913:
                                    if (name.equals("State")) {
                                        c10 = 2;
                                        break;
                                    }
                                    c10 = 65535;
                                    break;
                                case 1382829617:
                                    if (name.equals("StateSet")) {
                                        break;
                                    }
                                    c10 = 65535;
                                    break;
                                case 1657696882:
                                    if (name.equals("layoutDescription")) {
                                        c10 = 0;
                                        break;
                                    }
                                    c10 = 65535;
                                    break;
                                case 1901439077:
                                    if (name.equals("Variant")) {
                                        c10 = 3;
                                        break;
                                    }
                                    c10 = 65535;
                                    break;
                                default:
                                    c10 = 65535;
                                    break;
                            }
                            if (c10 != 2) {
                                if (c10 != 3) {
                                    if (c10 != 4) {
                                        continue;
                                    } else {
                                        b(context, xml);
                                        continue;
                                    }
                                } else {
                                    C0042b c0042b = new C0042b(context, xml);
                                    if (aVar != null) {
                                        aVar.a(c0042b);
                                        continue;
                                    } else {
                                        continue;
                                    }
                                }
                            } else {
                                aVar = new a(context, xml);
                                this.f4225e.put(aVar.f4227a, aVar);
                                continue;
                            }
                        }
                    } else {
                        xml.getName();
                        continue;
                    }
                    eventType = xml.next();
                } else {
                    return;
                }
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }

    private void b(Context context, XmlPullParser xmlPullParser) {
        int i10;
        c cVar = new c();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i11 = 0; i11 < attributeCount; i11++) {
            String attributeName = xmlPullParser.getAttributeName(i11);
            String attributeValue = xmlPullParser.getAttributeValue(i11);
            if (attributeName != null && attributeValue != null && "id".equals(attributeName)) {
                if (attributeValue.contains("/")) {
                    i10 = context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName());
                } else {
                    i10 = -1;
                }
                if (i10 == -1) {
                    if (attributeValue.length() > 1) {
                        i10 = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                cVar.o(context, xmlPullParser);
                this.f4226f.put(i10, cVar);
                return;
            }
        }
    }

    public void d(int i10, float f10, float f11) {
        c cVar;
        a aVar;
        int b10;
        c cVar2;
        int i11 = this.f4223c;
        if (i11 == i10) {
            if (i10 == -1) {
                aVar = this.f4225e.valueAt(0);
            } else {
                aVar = this.f4225e.get(i11);
            }
            int i12 = this.f4224d;
            if ((i12 != -1 && aVar.f4228b.get(i12).a(f10, f11)) || this.f4224d == (b10 = aVar.b(f10, f11))) {
                return;
            }
            if (b10 == -1) {
                cVar2 = this.f4222b;
            } else {
                cVar2 = aVar.f4228b.get(b10).f4236f;
            }
            if (b10 != -1) {
                int i13 = aVar.f4228b.get(b10).f4235e;
            }
            if (cVar2 == null) {
                return;
            }
            this.f4224d = b10;
            cVar2.c(this.f4221a);
            return;
        }
        this.f4223c = i10;
        a aVar2 = this.f4225e.get(i10);
        int b11 = aVar2.b(f10, f11);
        if (b11 == -1) {
            cVar = aVar2.f4230d;
        } else {
            cVar = aVar2.f4228b.get(b11).f4236f;
        }
        if (b11 != -1) {
            int i14 = aVar2.f4228b.get(b11).f4235e;
        }
        if (cVar == null) {
            Log.v("ConstraintLayoutStates", "NO Constraint set found ! id=" + i10 + ", dim =" + f10 + ", " + f11);
            return;
        }
        this.f4224d = b11;
        cVar.c(this.f4221a);
    }

    public void c(e eVar) {
    }
}
