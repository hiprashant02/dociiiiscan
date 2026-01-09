package r0;

import com.ironsource.b9;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: KeyCycleOscillator.java */
/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a  reason: collision with root package name */
    private a f51286a;

    /* renamed from: b  reason: collision with root package name */
    private String f51287b;

    /* renamed from: c  reason: collision with root package name */
    private int f51288c = 0;

    /* renamed from: d  reason: collision with root package name */
    private String f51289d = null;

    /* renamed from: e  reason: collision with root package name */
    public int f51290e = 0;

    /* renamed from: f  reason: collision with root package name */
    ArrayList<b> f51291f = new ArrayList<>();

    /* compiled from: KeyCycleOscillator.java */
    /* loaded from: classes.dex */
    static class a {
        public double a(float f10) {
            throw null;
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* loaded from: classes.dex */
    static class b {

        /* renamed from: a  reason: collision with root package name */
        int f51292a;

        /* renamed from: b  reason: collision with root package name */
        float f51293b;
    }

    public float a(float f10) {
        return (float) this.f51286a.a(f10);
    }

    public String toString() {
        String str = this.f51287b;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        Iterator<b> it2 = this.f51291f.iterator();
        while (it2.hasNext()) {
            b next = it2.next();
            str = str + b9.i.f23666d + next.f51292a + " , " + decimalFormat.format(next.f51293b) + "] ";
        }
        return str;
    }
}
