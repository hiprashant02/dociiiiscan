package pm;
/* loaded from: classes5.dex */
public class w extends z {
    public w() {
        super(3);
    }

    public Object clone() {
        return new w();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof w)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 3;
    }

    @Override // oo.i
    public boolean n(Object obj) {
        if (obj instanceof x) {
            return true;
        }
        return false;
    }
}
