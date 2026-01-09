package com.lowagie.text;

import com.ironsource.b9;
import java.util.ArrayList;
/* compiled from: Meta.java */
/* loaded from: classes4.dex */
public class b0 implements j {

    /* renamed from: a  reason: collision with root package name */
    private int f28839a;

    /* renamed from: b  reason: collision with root package name */
    private StringBuffer f28840b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b0(int i10, String str) {
        this.f28839a = i10;
        this.f28840b = new StringBuffer(str);
    }

    public String a() {
        return this.f28840b.toString();
    }

    @Override // com.lowagie.text.j
    public boolean d() {
        return false;
    }

    @Override // com.lowagie.text.j
    public boolean e(k kVar) {
        try {
            return kVar.f(this);
        } catch (DocumentException unused) {
            return false;
        }
    }

    public String f() {
        switch (this.f28839a) {
            case 1:
                return b9.h.D0;
            case 2:
                return "subject";
            case 3:
                return "keywords";
            case 4:
                return "author";
            case 5:
                return "producer";
            case 6:
                return "creationdate";
            default:
                return "unknown";
        }
    }

    @Override // com.lowagie.text.j
    public boolean g() {
        return false;
    }

    @Override // com.lowagie.text.j
    public ArrayList<j> h() {
        return new ArrayList<>();
    }

    @Override // com.lowagie.text.j
    public int type() {
        return this.f28839a;
    }
}
