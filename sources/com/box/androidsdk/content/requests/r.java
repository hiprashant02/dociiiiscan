package com.box.androidsdk.content.requests;

import com.box.androidsdk.content.models.BoxObject;
import java.util.ArrayList;
/* compiled from: BoxResponseBatch.java */
/* loaded from: classes.dex */
public class r extends BoxObject {

    /* renamed from: a  reason: collision with root package name */
    protected ArrayList<q> f9434a = new ArrayList<>();

    public void a(q qVar) {
        this.f9434a.add(qVar);
    }

    public ArrayList<q> b() {
        return this.f9434a;
    }
}
