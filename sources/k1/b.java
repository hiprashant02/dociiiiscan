package k1;

import android.app.Application;
import android.content.Context;
/* compiled from: MultiDexApplication.java */
/* loaded from: classes.dex */
public class b extends Application {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        a.l(this);
    }
}
