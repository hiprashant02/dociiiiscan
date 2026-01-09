package com.google.firebase.remoteconfig.internal;

import android.content.Context;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
/* compiled from: ConfigStorageClient.java */
/* loaded from: classes2.dex */
public class s {

    /* renamed from: c  reason: collision with root package name */
    private static final Map<String, s> f19827c = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    private final Context f19828a;

    /* renamed from: b  reason: collision with root package name */
    private final String f19829b;

    private s(Context context, String str) {
        this.f19828a = context;
        this.f19829b = str;
    }

    public static synchronized s c(Context context, String str) {
        s sVar;
        synchronized (s.class) {
            Map<String, s> map = f19827c;
            if (!map.containsKey(str)) {
                map.put(str, new s(context, str));
            }
            sVar = map.get(str);
        }
        return sVar;
    }

    public synchronized Void a() {
        this.f19828a.deleteFile(this.f19829b);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String b() {
        return this.f19829b;
    }

    public synchronized g d() {
        FileInputStream fileInputStream;
        Throwable th2;
        try {
            fileInputStream = this.f19828a.openFileInput(this.f19829b);
            try {
                int available = fileInputStream.available();
                byte[] bArr = new byte[available];
                fileInputStream.read(bArr, 0, available);
                g b10 = g.b(new JSONObject(new String(bArr, "UTF-8")));
                fileInputStream.close();
                return b10;
            } catch (FileNotFoundException | JSONException unused) {
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                return null;
            } catch (Throwable th3) {
                th2 = th3;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                throw th2;
            }
        } catch (FileNotFoundException | JSONException unused2) {
            fileInputStream = null;
        } catch (Throwable th4) {
            fileInputStream = null;
            th2 = th4;
        }
    }

    public synchronized Void e(g gVar) {
        FileOutputStream openFileOutput = this.f19828a.openFileOutput(this.f19829b, 0);
        openFileOutput.write(gVar.toString().getBytes("UTF-8"));
        openFileOutput.close();
        return null;
    }
}
