package zendesk.support;
/* loaded from: classes5.dex */
final class RequestData {
    private final int commentCount;

    /* renamed from: id  reason: collision with root package name */
    private final String f56696id;
    private int readCommentCount;

    private RequestData(String str, int i10, int i11) {
        this.commentCount = i10;
        this.f56696id = str;
        this.readCommentCount = i11;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static RequestData create(Request request) {
        return new RequestData(request.getId(), request.getCommentCount().intValue(), 0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || RequestData.class != obj.getClass()) {
            return false;
        }
        String str = this.f56696id;
        String str2 = ((RequestData) obj).f56696id;
        if (str != null) {
            return str.equals(str2);
        }
        if (str2 == null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getCommentCount() {
        return this.commentCount;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getId() {
        return this.f56696id;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getReadCommentCount() {
        return this.readCommentCount;
    }

    public int hashCode() {
        String str = this.f56696id;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "RequestData{commentCount=" + this.commentCount + "readCommentCount=" + this.readCommentCount + ", id='" + this.f56696id + "'}";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int unreadComments() {
        return this.commentCount - this.readCommentCount;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static RequestData create(String str, int i10, int i11) {
        return new RequestData(str, i10, i11);
    }
}
