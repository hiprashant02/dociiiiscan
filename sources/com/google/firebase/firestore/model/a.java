package com.google.firebase.firestore.model;

import com.google.firebase.firestore.model.FieldIndex;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AutoValue_FieldIndex.java */
/* loaded from: classes2.dex */
public final class a extends FieldIndex {

    /* renamed from: c  reason: collision with root package name */
    private final int f19098c;

    /* renamed from: d  reason: collision with root package name */
    private final String f19099d;

    /* renamed from: e  reason: collision with root package name */
    private final List<FieldIndex.Segment> f19100e;

    /* renamed from: f  reason: collision with root package name */
    private final FieldIndex.b f19101f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(int i10, String str, List<FieldIndex.Segment> list, FieldIndex.b bVar) {
        this.f19098c = i10;
        if (str != null) {
            this.f19099d = str;
            if (list != null) {
                this.f19100e = list;
                if (bVar != null) {
                    this.f19101f = bVar;
                    return;
                }
                throw new NullPointerException("Null indexState");
            }
            throw new NullPointerException("Null segments");
        }
        throw new NullPointerException("Null collectionGroup");
    }

    @Override // com.google.firebase.firestore.model.FieldIndex
    public String d() {
        return this.f19099d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FieldIndex)) {
            return false;
        }
        FieldIndex fieldIndex = (FieldIndex) obj;
        if (this.f19098c == fieldIndex.f() && this.f19099d.equals(fieldIndex.d()) && this.f19100e.equals(fieldIndex.h()) && this.f19101f.equals(fieldIndex.g())) {
            return true;
        }
        return false;
    }

    @Override // com.google.firebase.firestore.model.FieldIndex
    public int f() {
        return this.f19098c;
    }

    @Override // com.google.firebase.firestore.model.FieldIndex
    public FieldIndex.b g() {
        return this.f19101f;
    }

    @Override // com.google.firebase.firestore.model.FieldIndex
    public List<FieldIndex.Segment> h() {
        return this.f19100e;
    }

    public int hashCode() {
        return ((((((this.f19098c ^ 1000003) * 1000003) ^ this.f19099d.hashCode()) * 1000003) ^ this.f19100e.hashCode()) * 1000003) ^ this.f19101f.hashCode();
    }

    public String toString() {
        return "FieldIndex{indexId=" + this.f19098c + ", collectionGroup=" + this.f19099d + ", segments=" + this.f19100e + ", indexState=" + this.f19101f + "}";
    }
}
