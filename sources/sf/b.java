package sf;
/* compiled from: FinalText.java */
/* loaded from: classes4.dex */
public class b implements p {

    /* renamed from: a  reason: collision with root package name */
    private String f52396a;

    public b(String str) {
        this.f52396a = str;
    }

    @Override // sf.p
    public void b(o oVar, String str) {
        oVar.c(this, str);
    }

    @Override // sf.p
    public void c(o oVar) {
        oVar.h(this);
    }

    @Override // sf.p
    public String getText() {
        return this.f52396a;
    }

    public String toString() {
        return "[FinalText: [" + getText() + "] d]";
    }
}
