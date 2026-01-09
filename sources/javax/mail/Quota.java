package javax.mail;
/* loaded from: classes5.dex */
public class Quota {
    public String quotaRoot;
    public Resource[] resources;

    /* loaded from: classes5.dex */
    public static class Resource {
        public long limit;
        public String name;
        public long usage;

        public Resource(String str, long j10, long j11) {
            this.name = str;
            this.usage = j10;
            this.limit = j11;
        }
    }

    public Quota(String str) {
        this.quotaRoot = str;
    }

    public void setResourceLimit(String str, long j10) {
        if (this.resources == null) {
            this.resources = r0;
            Resource[] resourceArr = {new Resource(str, 0L, j10)};
            return;
        }
        int i10 = 0;
        while (true) {
            Resource[] resourceArr2 = this.resources;
            if (i10 >= resourceArr2.length) {
                int length = resourceArr2.length + 1;
                Resource[] resourceArr3 = new Resource[length];
                System.arraycopy(resourceArr2, 0, resourceArr3, 0, resourceArr2.length);
                resourceArr3[length - 1] = new Resource(str, 0L, j10);
                this.resources = resourceArr3;
                return;
            } else if (resourceArr2[i10].name.equalsIgnoreCase(str)) {
                this.resources[i10].limit = j10;
                return;
            } else {
                i10++;
            }
        }
    }
}
