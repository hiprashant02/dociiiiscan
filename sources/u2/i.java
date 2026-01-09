package u2;

import com.android.volley.ParseError;
import com.ironsource.cc;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;
/* compiled from: JsonObjectRequest.java */
/* loaded from: classes.dex */
public class i extends j<JSONObject> {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public i(int r7, java.lang.String r8, org.json.JSONObject r9, com.android.volley.f.b<org.json.JSONObject> r10, com.android.volley.f.a r11) {
        /*
            r6 = this;
            if (r9 == 0) goto L7
            java.lang.String r9 = r9.toString()
            goto L8
        L7:
            r9 = 0
        L8:
            r3 = r9
            r0 = r6
            r1 = r7
            r2 = r8
            r4 = r10
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u2.i.<init>(int, java.lang.String, org.json.JSONObject, com.android.volley.f$b, com.android.volley.f$a):void");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.android.volley.Request
    public com.android.volley.f<JSONObject> F(t2.d dVar) {
        try {
            return com.android.volley.f.c(new JSONObject(new String(dVar.f52794b, e.g(dVar.f52795c, cc.N))), e.e(dVar));
        } catch (UnsupportedEncodingException e10) {
            return com.android.volley.f.a(new ParseError(e10));
        } catch (JSONException e11) {
            return com.android.volley.f.a(new ParseError(e11));
        }
    }
}
