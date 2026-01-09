package io.michaelrocks.libphonenumber.android;

import java.io.Externalizable;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.ArrayList;
import java.util.List;
/* compiled from: Phonemetadata.java */
/* loaded from: classes5.dex */
public class m implements Externalizable {

    /* renamed from: a  reason: collision with root package name */
    private boolean f46746a;

    /* renamed from: e  reason: collision with root package name */
    private boolean f46750e;

    /* renamed from: b  reason: collision with root package name */
    private String f46747b = "";

    /* renamed from: c  reason: collision with root package name */
    private List<Integer> f46748c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private List<Integer> f46749d = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private String f46751f = "";

    public String a() {
        return this.f46751f;
    }

    public String b() {
        return this.f46747b;
    }

    public int c(int i10) {
        return this.f46748c.get(i10).intValue();
    }

    public int d() {
        return this.f46748c.size();
    }

    public List<Integer> e() {
        return this.f46748c;
    }

    public int f() {
        return this.f46749d.size();
    }

    public List<Integer> g() {
        return this.f46749d;
    }

    public boolean h() {
        return this.f46750e;
    }

    public m i(String str) {
        this.f46750e = true;
        this.f46751f = str;
        return this;
    }

    public m j(String str) {
        this.f46746a = true;
        this.f46747b = str;
        return this;
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) {
        if (objectInput.readBoolean()) {
            j(objectInput.readUTF());
        }
        int readInt = objectInput.readInt();
        for (int i10 = 0; i10 < readInt; i10++) {
            this.f46748c.add(Integer.valueOf(objectInput.readInt()));
        }
        int readInt2 = objectInput.readInt();
        for (int i11 = 0; i11 < readInt2; i11++) {
            this.f46749d.add(Integer.valueOf(objectInput.readInt()));
        }
        if (objectInput.readBoolean()) {
            i(objectInput.readUTF());
        }
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) {
        objectOutput.writeBoolean(this.f46746a);
        if (this.f46746a) {
            objectOutput.writeUTF(this.f46747b);
        }
        int d10 = d();
        objectOutput.writeInt(d10);
        for (int i10 = 0; i10 < d10; i10++) {
            objectOutput.writeInt(this.f46748c.get(i10).intValue());
        }
        int f10 = f();
        objectOutput.writeInt(f10);
        for (int i11 = 0; i11 < f10; i11++) {
            objectOutput.writeInt(this.f46749d.get(i11).intValue());
        }
        objectOutput.writeBoolean(this.f46750e);
        if (this.f46750e) {
            objectOutput.writeUTF(this.f46751f);
        }
    }
}
