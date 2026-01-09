package r4;

import com.afollestad.materialdialogs.MaterialDialog;
import com.android.volley.f;
import com.cv.docscanner.activity.FAQActivity;
import org.json.JSONObject;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class p implements f.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FAQActivity f51541a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MaterialDialog f51542b;

    public /* synthetic */ p(FAQActivity fAQActivity, MaterialDialog materialDialog) {
        this.f51541a = fAQActivity;
        this.f51542b = materialDialog;
    }

    @Override // com.android.volley.f.b
    public final void a(Object obj) {
        this.f51541a.Y(this.f51542b, (JSONObject) obj);
    }
}
