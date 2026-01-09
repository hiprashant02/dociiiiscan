package io.michaelrocks.libphonenumber.android;

import java.io.Externalizable;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.ArrayList;
import java.util.List;
/* compiled from: Phonemetadata.java */
/* loaded from: classes5.dex */
public class j implements Externalizable {

    /* renamed from: a  reason: collision with root package name */
    private boolean f46698a;

    /* renamed from: c  reason: collision with root package name */
    private boolean f46700c;

    /* renamed from: f  reason: collision with root package name */
    private boolean f46703f;

    /* renamed from: h  reason: collision with root package name */
    private boolean f46705h;

    /* renamed from: j  reason: collision with root package name */
    private boolean f46707j;

    /* renamed from: b  reason: collision with root package name */
    private String f46699b = "";

    /* renamed from: d  reason: collision with root package name */
    private String f46701d = "";

    /* renamed from: e  reason: collision with root package name */
    private List<String> f46702e = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    private String f46704g = "";

    /* renamed from: i  reason: collision with root package name */
    private boolean f46706i = false;

    /* renamed from: k  reason: collision with root package name */
    private String f46708k = "";

    public String a() {
        return this.f46708k;
    }

    public String b(int i10) {
        return this.f46702e.get(i10);
    }

    public String c() {
        return this.f46704g;
    }

    public boolean d() {
        return this.f46706i;
    }

    public String e() {
        return this.f46699b;
    }

    public boolean f() {
        return this.f46707j;
    }

    public int g() {
        return this.f46702e.size();
    }

    public String getFormat() {
        return this.f46701d;
    }

    public j h(String str) {
        this.f46707j = true;
        this.f46708k = str;
        return this;
    }

    public j i(String str) {
        this.f46700c = true;
        this.f46701d = str;
        return this;
    }

    public j j(String str) {
        this.f46703f = true;
        this.f46704g = str;
        return this;
    }

    public j k(boolean z10) {
        this.f46705h = true;
        this.f46706i = z10;
        return this;
    }

    public j l(String str) {
        this.f46698a = true;
        this.f46699b = str;
        return this;
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) {
        l(objectInput.readUTF());
        i(objectInput.readUTF());
        int readInt = objectInput.readInt();
        for (int i10 = 0; i10 < readInt; i10++) {
            this.f46702e.add(objectInput.readUTF());
        }
        if (objectInput.readBoolean()) {
            j(objectInput.readUTF());
        }
        if (objectInput.readBoolean()) {
            h(objectInput.readUTF());
        }
        k(objectInput.readBoolean());
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) {
        objectOutput.writeUTF(this.f46699b);
        objectOutput.writeUTF(this.f46701d);
        int g10 = g();
        objectOutput.writeInt(g10);
        for (int i10 = 0; i10 < g10; i10++) {
            objectOutput.writeUTF(this.f46702e.get(i10));
        }
        objectOutput.writeBoolean(this.f46703f);
        if (this.f46703f) {
            objectOutput.writeUTF(this.f46704g);
        }
        objectOutput.writeBoolean(this.f46707j);
        if (this.f46707j) {
            objectOutput.writeUTF(this.f46708k);
        }
        objectOutput.writeBoolean(this.f46706i);
    }
}
