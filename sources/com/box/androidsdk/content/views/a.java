package com.box.androidsdk.content.views;

import com.box.androidsdk.content.d;
import com.box.androidsdk.content.models.BoxRepresentation;
import com.box.androidsdk.content.models.BoxSession;
import com.box.androidsdk.content.views.BoxAvatarView;
import java.io.File;
import java.io.Serializable;
import java.util.HashSet;
import java.util.concurrent.TimeUnit;
/* compiled from: DefaultAvatarController.java */
/* loaded from: classes.dex */
public class a implements BoxAvatarView.b, Serializable {

    /* renamed from: a  reason: collision with root package name */
    protected BoxSession f9453a;

    /* renamed from: b  reason: collision with root package name */
    protected transient d f9454b;

    /* renamed from: c  reason: collision with root package name */
    protected HashSet<String> f9455c = new HashSet<>();

    /* renamed from: d  reason: collision with root package name */
    protected HashSet<String> f9456d = new HashSet<>();

    public a(BoxSession boxSession) {
        this.f9453a = boxSession;
        this.f9454b = new d(boxSession);
    }

    @Override // com.box.androidsdk.content.views.BoxAvatarView.b
    public File a(String str) {
        File d10 = d(str);
        return new File(d10, "avatar_" + str + "." + BoxRepresentation.TYPE_JPG);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void c(File file, int i10) {
        if (file == null || this.f9456d.contains(file.getAbsolutePath())) {
            return;
        }
        long j10 = i10;
        long currentTimeMillis = System.currentTimeMillis() - (j10 * TimeUnit.DAYS.toMillis(j10));
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.getName().startsWith("avatar_") && file2.lastModified() < currentTimeMillis) {
                    file2.delete();
                }
            }
        }
    }

    protected File d(String str) {
        throw null;
    }
}
