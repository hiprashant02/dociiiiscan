package z1;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
/* compiled from: TransitionValues.java */
/* loaded from: classes.dex */
public class t {

    /* renamed from: b  reason: collision with root package name */
    public View f55629b;

    /* renamed from: a  reason: collision with root package name */
    public final Map<String, Object> f55628a = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    final ArrayList<m> f55630c = new ArrayList<>();

    @Deprecated
    public t() {
    }

    public boolean equals(Object obj) {
        if (obj instanceof t) {
            t tVar = (t) obj;
            if (this.f55629b == tVar.f55629b && this.f55628a.equals(tVar.f55628a)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        return (this.f55629b.hashCode() * 31) + this.f55628a.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f55629b + "\n") + "    values:";
        for (String str2 : this.f55628a.keySet()) {
            str = str + "    " + str2 + ": " + this.f55628a.get(str2) + "\n";
        }
        return str;
    }

    public t(View view) {
        this.f55629b = view;
    }
}
