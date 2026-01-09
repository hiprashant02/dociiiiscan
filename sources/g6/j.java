package g6;

import com.android.volley.f;
import com.microsoft.identity.client.IAuthenticationResult;
import org.json.JSONObject;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class j implements f.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l f43686a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ IAuthenticationResult f43687b;

    public /* synthetic */ j(l lVar, IAuthenticationResult iAuthenticationResult) {
        this.f43686a = lVar;
        this.f43687b = iAuthenticationResult;
    }

    @Override // com.android.volley.f.b
    public final void a(Object obj) {
        this.f43686a.r(this.f43687b, (JSONObject) obj);
    }
}
