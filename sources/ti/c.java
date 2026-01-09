package ti;

import ti.a;
/* compiled from: Feature.java */
/* loaded from: classes5.dex */
public abstract class c<T extends ti.a<T>> {

    /* renamed from: a  reason: collision with root package name */
    protected final String f53074a;

    /* compiled from: Feature.java */
    /* loaded from: classes5.dex */
    public static class a<T extends ti.a<T>> extends c<T> {

        /* renamed from: b  reason: collision with root package name */
        private final si.b f53075b;

        public a(String str, int i10, int i11, int i12) {
            super(str);
            this.f53075b = new si.b(i10, i11, i12);
        }

        @Override // ti.c
        protected String a() {
            return String.format("%s requires YubiKey %s or later", this.f53074a, this.f53075b);
        }

        @Override // ti.c
        public boolean b(si.b bVar) {
            if (bVar.f52487a != 0 && bVar.compareTo(this.f53075b) < 0) {
                return false;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public c(String str) {
        this.f53074a = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String a() {
        return String.format("%s is not supported by this YubiKey", this.f53074a);
    }

    public abstract boolean b(si.b bVar);
}
