package javax.mail;

import javax.mail.FetchProfile;
/* loaded from: classes5.dex */
public interface UIDFolder {
    public static final long LASTUID = -1;

    /* loaded from: classes5.dex */
    public static class FetchProfileItem extends FetchProfile.Item {
        public static final FetchProfileItem UID = new FetchProfileItem("UID");

        protected FetchProfileItem(String str) {
            super(str);
        }
    }

    Message getMessageByUID(long j10);

    Message[] getMessagesByUID(long j10, long j11);

    Message[] getMessagesByUID(long[] jArr);

    long getUID(Message message);

    long getUIDValidity();
}
