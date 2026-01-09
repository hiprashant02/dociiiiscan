package com.ironsource;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.uc;
import java.util.ArrayList;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class wc {

    /* renamed from: a  reason: collision with root package name */
    private final Context f28235a;

    /* renamed from: b  reason: collision with root package name */
    private final gb f28236b;

    /* renamed from: c  reason: collision with root package name */
    private final vc f28237c;

    /* renamed from: d  reason: collision with root package name */
    private final qm f28238d;

    /* renamed from: e  reason: collision with root package name */
    private final of f28239e = nm.S().f();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class a implements qo {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ qo f28240a;

        /* renamed from: com.ironsource.wc$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        class C0423a extends JSONObject {
            C0423a() {
                put("lastReferencedTime", System.currentTimeMillis());
            }
        }

        a(qo qoVar) {
            this.f28240a = qoVar;
        }

        @Override // com.ironsource.qo
        public void a(oh ohVar) {
            this.f28240a.a(ohVar);
            try {
                wc.this.f28238d.a(ohVar.getName(), new C0423a());
            } catch (Exception e10) {
                o9.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
            }
        }

        @Override // com.ironsource.qo
        public void a(oh ohVar, gh ghVar) {
            this.f28240a.a(ohVar, ghVar);
        }
    }

    public wc(Context context, gb gbVar, vc vcVar, qm qmVar) {
        this.f28235a = context;
        this.f28236b = gbVar;
        this.f28237c = vcVar;
        this.f28238d = qmVar;
    }

    public void b(oh ohVar) {
        boolean z10;
        if (!ohVar.exists()) {
            return;
        }
        ArrayList<oh> filesInFolderRecursive = IronSourceStorageUtils.getFilesInFolderRecursive(ohVar);
        if (IronSourceStorageUtils.deleteFolderContentRecursive(ohVar) && ohVar.delete()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            this.f28238d.a(filesInFolderRecursive);
            return;
        }
        throw new Exception("Failed to delete folder");
    }

    public JSONObject c(oh ohVar) {
        if (ohVar.exists()) {
            return IronSourceStorageUtils.buildFilesMapOfDirectory(ohVar, this.f28238d.b());
        }
        throw new Exception("Folder does not exist");
    }

    public long d(oh ohVar) {
        if (ohVar.exists()) {
            return IronSourceStorageUtils.getTotalSizeOfDir(ohVar);
        }
        throw new Exception("Folder does not exist");
    }

    public void a(oh ohVar) {
        if (ohVar.exists()) {
            if (!ohVar.delete()) {
                throw new Exception("Failed to delete file");
            }
            this.f28238d.a(ohVar.getName());
        }
    }

    public void a(oh ohVar, String str, int i10, int i11, qo qoVar) {
        if (TextUtils.isEmpty(str)) {
            throw new Exception(uc.a.f27929a);
        }
        if (this.f28239e.a(this.f28236b.a()) <= 0) {
            throw new Exception(d9.A);
        }
        if (!x8.h(this.f28235a)) {
            throw new Exception(d9.C);
        }
        this.f28237c.a(ohVar.getPath(), new a(qoVar));
        if (!ohVar.exists()) {
            this.f28236b.a(ohVar, str, i10, i11, this.f28237c);
            return;
        }
        Message message = new Message();
        message.obj = ohVar;
        message.what = 1015;
        this.f28237c.sendMessage(message);
    }

    public void a(oh ohVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            throw new Exception("Missing attributes to update");
        }
        if (!ohVar.exists()) {
            throw new Exception("File does not exist");
        }
        if (!this.f28238d.b(ohVar.getName(), jSONObject)) {
            throw new Exception("Failed to update attribute");
        }
    }
}
