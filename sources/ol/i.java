package ol;
/* loaded from: classes5.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    private String f49668a;

    /* renamed from: b  reason: collision with root package name */
    private int f49669b = 0;

    public i(String str) {
        this.f49668a = str;
    }

    public boolean a() {
        if (this.f49669b != -1) {
            return true;
        }
        return false;
    }

    public String b() {
        int i10 = this.f49669b;
        if (i10 == -1) {
            return null;
        }
        int indexOf = this.f49668a.indexOf(46, i10);
        if (indexOf == -1) {
            String substring = this.f49668a.substring(this.f49669b);
            this.f49669b = -1;
            return substring;
        }
        String substring2 = this.f49668a.substring(this.f49669b, indexOf);
        this.f49669b = indexOf + 1;
        return substring2;
    }
}
