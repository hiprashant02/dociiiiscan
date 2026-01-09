package g6;

import android.content.Context;
import android.util.Log;
import com.android.volley.f;
import com.ironsource.b9;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
/* compiled from: MSGraphRequestWrapper.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f43674a = "a";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MSGraphRequestWrapper.java */
    /* renamed from: g6.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0546a extends u2.i {

        /* renamed from: u  reason: collision with root package name */
        final /* synthetic */ String f43675u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0546a(int i10, String str, JSONObject jSONObject, f.b bVar, f.a aVar, String str2) {
            super(i10, str, jSONObject, bVar, aVar);
            this.f43675u = str2;
        }

        @Override // com.android.volley.Request
        public Map<String, String> n() {
            HashMap hashMap = new HashMap();
            hashMap.put("Authorization", "Bearer " + this.f43675u);
            return hashMap;
        }
    }

    public static void a(Context context, String str, String str2, f.b<JSONObject> bVar, f.a aVar) {
        Log.d(f43674a, "Starting volley request to graph");
        if (str2 != null && str2.length() != 0) {
            com.android.volley.e a10 = u2.o.a(context);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(b9.h.W, "value");
            } catch (Exception e10) {
                String str3 = f43674a;
                Log.d(str3, "Failed to put parameters: " + e10.toString());
            }
            C0546a c0546a = new C0546a(0, str, jSONObject, bVar, aVar, str2);
            String str4 = f43674a;
            Log.d(str4, "Adding HTTP GET to Queue, Request: " + c0546a.toString());
            c0546a.K(new t2.a(3000, 1, 1.0f));
            a10.a(c0546a);
        }
    }
}
