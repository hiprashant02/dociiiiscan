package com.ironsource;

import com.ironsource.sdk.utils.IronSourceStorageUtils;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class qm {

    /* renamed from: a  reason: collision with root package name */
    private String f26877a;

    public qm(String str) {
        this.f26877a = str;
    }

    private oh a() {
        oh ohVar = new oh(this.f26877a, "metadata.json");
        if (!ohVar.exists()) {
            a(ohVar);
        }
        return ohVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized JSONObject b() {
        return new JSONObject(IronSourceStorageUtils.readFile(a()));
    }

    private void a(oh ohVar) {
        IronSourceStorageUtils.saveFile(new JSONObject().toString().getBytes(), ohVar.getPath());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized boolean b(String str, JSONObject jSONObject) {
        JSONObject b10;
        b10 = b();
        JSONObject optJSONObject = b10.optJSONObject(str);
        if (optJSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                optJSONObject.putOpt(next, jSONObject.opt(next));
            }
        } else {
            b10.putOpt(str, jSONObject);
        }
        return a(b10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized boolean a(String str) {
        JSONObject b10 = b();
        if (b10.has(str)) {
            b10.remove(str);
            return a(b10);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized boolean a(String str, JSONObject jSONObject) {
        JSONObject b10;
        b10 = b();
        b10.put(str, jSONObject);
        return a(b10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(ArrayList<oh> arrayList) {
        Iterator<oh> it2 = arrayList.iterator();
        boolean z10 = true;
        while (it2.hasNext()) {
            if (!a(it2.next().getName())) {
                z10 = false;
            }
        }
        return z10;
    }

    private boolean a(JSONObject jSONObject) {
        return IronSourceStorageUtils.saveFile(jSONObject.toString().getBytes(), a().getPath()) != 0;
    }
}
