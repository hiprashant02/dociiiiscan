package x2;

import android.content.Context;
import com.box.androidsdk.content.g;
import com.box.androidsdk.content.models.BoxDownload;
import com.box.androidsdk.content.views.BoxAvatarView;
import java.io.File;
/* compiled from: OfflineAvatarController.java */
/* loaded from: classes.dex */
public class a extends com.box.androidsdk.content.views.a {

    /* renamed from: e  reason: collision with root package name */
    final Context f54619e;

    public a(Context context) {
        super(null);
        this.f54619e = context.getApplicationContext();
    }

    @Override // com.box.androidsdk.content.views.BoxAvatarView.b
    public g<BoxDownload> b(String str, BoxAvatarView boxAvatarView) {
        return null;
    }

    @Override // com.box.androidsdk.content.views.a
    protected File d(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f54619e.getFilesDir().getAbsolutePath());
        String str2 = File.separator;
        sb2.append(str2);
        sb2.append(str);
        sb2.append(str2);
        sb2.append("avatar");
        File file = new File(sb2.toString());
        c(file, 30);
        return file;
    }
}
