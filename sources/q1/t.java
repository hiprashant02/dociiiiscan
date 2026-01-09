package q1;
/* compiled from: RoomMasterTable.kt */
/* loaded from: classes.dex */
public final class t {

    /* renamed from: a  reason: collision with root package name */
    public static final t f50849a = new t();

    private t() {
    }

    public static final String a(String hash) {
        kotlin.jvm.internal.r.g(hash, "hash");
        return "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + hash + "')";
    }
}
