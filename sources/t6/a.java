package t6;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.cv.lufick.common.helper.p2;
import com.cv.lufick.common.helper.w4;
import java.util.HashMap;
/* compiled from: BaseEditorActivity.java */
/* loaded from: classes2.dex */
public class a extends com.cv.lufick.common.activity.b implements a8.a {

    /* renamed from: a  reason: collision with root package name */
    com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b f52840a = null;

    /* renamed from: b  reason: collision with root package name */
    private to.c f52841b;

    public com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b M(Bundle bundle) {
        if (this.f52840a == null) {
            this.f52840a = new com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b(s());
        }
        return this.f52840a;
    }

    public <ViewClass extends View> ViewClass N(int i10) {
        return (ViewClass) findViewById(i10);
    }

    public void O() {
        try {
            HashMap<Class<? extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.c>, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.c> f10 = w().f();
            if (f10 != null) {
                for (com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.c cVar : f10.values()) {
                    try {
                        if (!s().k(cVar)) {
                            s().r(cVar);
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void P() {
        try {
            HashMap<Class<? extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.c>, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.c> f10 = w().f();
            if (f10 != null) {
                for (com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.c cVar : f10.values()) {
                    if (s().k(cVar)) {
                        s().w(cVar);
                    }
                }
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        s().s();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, androidx.appcompat.app.d, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(p2.g(context, w4.G0()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        M(bundle);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, androidx.fragment.app.j, android.app.Activity
    public void onPause() {
        super.onPause();
        com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar = this.f52840a;
        if (bVar != null) {
            bVar.k();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onStart() {
        O();
        super.onStart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onStop() {
        P();
        super.onStop();
    }

    @Override // a8.a
    public to.c s() {
        if (this.f52841b == null) {
            this.f52841b = to.c.b().b(false).g(false).h(false).a();
        }
        return this.f52841b;
    }

    @Override // a8.a
    public com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b w() {
        com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar = this.f52840a;
        if (bVar != null) {
            return bVar;
        }
        throw new RuntimeException("Called getStateHandler before activity onCreate method");
    }
}
