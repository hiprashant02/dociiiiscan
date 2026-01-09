package f;

import android.content.Context;
import android.content.Intent;
import f.a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import ok.g;
import xj.o;
import xj.u;
import yj.l0;
import yj.m0;
import yj.n;
import yj.z;
/* compiled from: ActivityResultContracts.kt */
/* loaded from: classes.dex */
public final class d extends f.a<String[], Map<String, Boolean>> {

    /* renamed from: a  reason: collision with root package name */
    public static final a f42324a = new a(null);

    /* compiled from: ActivityResultContracts.kt */
    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(j jVar) {
            this();
        }

        public final Intent a(String[] input) {
            r.g(input, "input");
            Intent putExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", input);
            r.f(putExtra, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
            return putExtra;
        }
    }

    @Override // f.a
    /* renamed from: d */
    public Intent a(Context context, String[] input) {
        r.g(context, "context");
        r.g(input, "input");
        return f42324a.a(input);
    }

    @Override // f.a
    /* renamed from: e */
    public a.C0525a<Map<String, Boolean>> b(Context context, String[] input) {
        boolean z10;
        int d10;
        int b10;
        boolean z11;
        Map g10;
        r.g(context, "context");
        r.g(input, "input");
        boolean z12 = true;
        if (input.length == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            g10 = m0.g();
            return new a.C0525a<>(g10);
        }
        int length = input.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                break;
            }
            if (androidx.core.content.b.checkSelfPermission(context, input[i10]) == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!z11) {
                z12 = false;
                break;
            }
            i10++;
        }
        if (z12) {
            d10 = l0.d(input.length);
            b10 = g.b(d10, 16);
            LinkedHashMap linkedHashMap = new LinkedHashMap(b10);
            for (String str : input) {
                o a10 = u.a(str, Boolean.TRUE);
                linkedHashMap.put(a10.c(), a10.d());
            }
            return new a.C0525a<>(linkedHashMap);
        }
        return null;
    }

    @Override // f.a
    /* renamed from: f */
    public Map<String, Boolean> c(int i10, Intent intent) {
        Map<String, Boolean> g10;
        List v10;
        List n02;
        Map<String, Boolean> r10;
        boolean z10;
        Map<String, Boolean> g11;
        Map<String, Boolean> g12;
        if (i10 != -1) {
            g12 = m0.g();
            return g12;
        } else if (intent == null) {
            g11 = m0.g();
            return g11;
        } else {
            String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
            if (intArrayExtra == null || stringArrayExtra == null) {
                g10 = m0.g();
                return g10;
            }
            ArrayList arrayList = new ArrayList(intArrayExtra.length);
            for (int i11 : intArrayExtra) {
                if (i11 == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                arrayList.add(Boolean.valueOf(z10));
            }
            v10 = n.v(stringArrayExtra);
            n02 = z.n0(v10, arrayList);
            r10 = m0.r(n02);
            return r10;
        }
    }
}
