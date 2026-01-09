package com.google.firebase.firestore.model;

import com.google.firestore.v1.Value;
/* loaded from: classes2.dex */
public final class MutableDocument implements h {

    /* renamed from: b  reason: collision with root package name */
    private final k f19092b;

    /* renamed from: c  reason: collision with root package name */
    private DocumentType f19093c;

    /* renamed from: d  reason: collision with root package name */
    private t f19094d;

    /* renamed from: e  reason: collision with root package name */
    private t f19095e;

    /* renamed from: f  reason: collision with root package name */
    private q f19096f;

    /* renamed from: g  reason: collision with root package name */
    private DocumentState f19097g;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public enum DocumentState {
        HAS_LOCAL_MUTATIONS,
        HAS_COMMITTED_MUTATIONS,
        SYNCED
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public enum DocumentType {
        INVALID,
        FOUND_DOCUMENT,
        NO_DOCUMENT,
        UNKNOWN_DOCUMENT
    }

    private MutableDocument(k kVar) {
        this.f19092b = kVar;
        this.f19095e = t.f19126b;
    }

    public static MutableDocument q(k kVar, t tVar, q qVar) {
        return new MutableDocument(kVar).m(tVar, qVar);
    }

    public static MutableDocument r(k kVar) {
        DocumentType documentType = DocumentType.INVALID;
        t tVar = t.f19126b;
        return new MutableDocument(kVar, documentType, tVar, tVar, new q(), DocumentState.SYNCED);
    }

    public static MutableDocument s(k kVar, t tVar) {
        return new MutableDocument(kVar).n(tVar);
    }

    public static MutableDocument t(k kVar, t tVar) {
        return new MutableDocument(kVar).o(tVar);
    }

    @Override // com.google.firebase.firestore.model.h
    public MutableDocument a() {
        return new MutableDocument(this.f19092b, this.f19093c, this.f19094d, this.f19095e, this.f19096f.clone(), this.f19097g);
    }

    @Override // com.google.firebase.firestore.model.h
    public boolean b() {
        return this.f19097g.equals(DocumentState.HAS_COMMITTED_MUTATIONS);
    }

    @Override // com.google.firebase.firestore.model.h
    public boolean c() {
        return this.f19097g.equals(DocumentState.HAS_LOCAL_MUTATIONS);
    }

    @Override // com.google.firebase.firestore.model.h
    public boolean e() {
        if (!c() && !b()) {
            return false;
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MutableDocument.class != obj.getClass()) {
            return false;
        }
        MutableDocument mutableDocument = (MutableDocument) obj;
        if (!this.f19092b.equals(mutableDocument.f19092b) || !this.f19094d.equals(mutableDocument.f19094d) || !this.f19093c.equals(mutableDocument.f19093c) || !this.f19097g.equals(mutableDocument.f19097g)) {
            return false;
        }
        return this.f19096f.equals(mutableDocument.f19096f);
    }

    @Override // com.google.firebase.firestore.model.h
    public boolean g() {
        return this.f19093c.equals(DocumentType.NO_DOCUMENT);
    }

    @Override // com.google.firebase.firestore.model.h
    public q getData() {
        return this.f19096f;
    }

    @Override // com.google.firebase.firestore.model.h
    public k getKey() {
        return this.f19092b;
    }

    @Override // com.google.firebase.firestore.model.h
    public boolean h() {
        return this.f19093c.equals(DocumentType.UNKNOWN_DOCUMENT);
    }

    public int hashCode() {
        return this.f19092b.hashCode();
    }

    @Override // com.google.firebase.firestore.model.h
    public t i() {
        return this.f19094d;
    }

    @Override // com.google.firebase.firestore.model.h
    public boolean j() {
        return this.f19093c.equals(DocumentType.FOUND_DOCUMENT);
    }

    @Override // com.google.firebase.firestore.model.h
    public t k() {
        return this.f19095e;
    }

    @Override // com.google.firebase.firestore.model.h
    public Value l(p pVar) {
        return getData().h(pVar);
    }

    public MutableDocument m(t tVar, q qVar) {
        this.f19094d = tVar;
        this.f19093c = DocumentType.FOUND_DOCUMENT;
        this.f19096f = qVar;
        this.f19097g = DocumentState.SYNCED;
        return this;
    }

    public MutableDocument n(t tVar) {
        this.f19094d = tVar;
        this.f19093c = DocumentType.NO_DOCUMENT;
        this.f19096f = new q();
        this.f19097g = DocumentState.SYNCED;
        return this;
    }

    public MutableDocument o(t tVar) {
        this.f19094d = tVar;
        this.f19093c = DocumentType.UNKNOWN_DOCUMENT;
        this.f19096f = new q();
        this.f19097g = DocumentState.HAS_COMMITTED_MUTATIONS;
        return this;
    }

    public boolean p() {
        return !this.f19093c.equals(DocumentType.INVALID);
    }

    public String toString() {
        return "Document{key=" + this.f19092b + ", version=" + this.f19094d + ", readTime=" + this.f19095e + ", type=" + this.f19093c + ", documentState=" + this.f19097g + ", value=" + this.f19096f + '}';
    }

    public MutableDocument u() {
        this.f19097g = DocumentState.HAS_COMMITTED_MUTATIONS;
        return this;
    }

    public MutableDocument v() {
        this.f19097g = DocumentState.HAS_LOCAL_MUTATIONS;
        this.f19094d = t.f19126b;
        return this;
    }

    public MutableDocument w(t tVar) {
        this.f19095e = tVar;
        return this;
    }

    private MutableDocument(k kVar, DocumentType documentType, t tVar, t tVar2, q qVar, DocumentState documentState) {
        this.f19092b = kVar;
        this.f19094d = tVar;
        this.f19095e = tVar2;
        this.f19093c = documentType;
        this.f19097g = documentState;
        this.f19096f = qVar;
    }
}
