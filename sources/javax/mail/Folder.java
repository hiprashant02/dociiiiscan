package javax.mail;

import java.util.Vector;
import javax.mail.Flags;
import javax.mail.event.ConnectionEvent;
import javax.mail.event.ConnectionListener;
import javax.mail.event.FolderEvent;
import javax.mail.event.FolderListener;
import javax.mail.event.MailEvent;
import javax.mail.event.MessageChangedEvent;
import javax.mail.event.MessageChangedListener;
import javax.mail.event.MessageCountEvent;
import javax.mail.event.MessageCountListener;
import javax.mail.search.SearchTerm;
/* loaded from: classes5.dex */
public abstract class Folder {
    public static final int HOLDS_FOLDERS = 2;
    public static final int HOLDS_MESSAGES = 1;
    public static final int READ_ONLY = 1;
    public static final int READ_WRITE = 2;

    /* renamed from: q  reason: collision with root package name */
    private EventQueue f47093q;
    protected Store store;
    protected int mode = -1;
    private volatile Vector connectionListeners = null;
    private volatile Vector folderListeners = null;
    private volatile Vector messageCountListeners = null;
    private volatile Vector messageChangedListeners = null;
    private Object qLock = new Object();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static class TerminatorEvent extends MailEvent {
        private static final long serialVersionUID = 3765761925441296565L;

        TerminatorEvent() {
            super(new Object());
        }

        @Override // javax.mail.event.MailEvent
        public void dispatch(Object obj) {
            Thread.currentThread().interrupt();
        }
    }

    protected Folder(Store store) {
        this.store = store;
    }

    private void queueEvent(MailEvent mailEvent, Vector vector) {
        synchronized (this.qLock) {
            if (this.f47093q == null) {
                this.f47093q = new EventQueue();
            }
        }
        this.f47093q.enqueue(mailEvent, (Vector) vector.clone());
    }

    private void terminateQueue() {
        synchronized (this.qLock) {
            if (this.f47093q != null) {
                Vector vector = new Vector();
                vector.setSize(1);
                this.f47093q.enqueue(new TerminatorEvent(), vector);
                this.f47093q = null;
            }
        }
    }

    public synchronized void addConnectionListener(ConnectionListener connectionListener) {
        if (this.connectionListeners == null) {
            this.connectionListeners = new Vector();
        }
        this.connectionListeners.addElement(connectionListener);
    }

    public synchronized void addFolderListener(FolderListener folderListener) {
        if (this.folderListeners == null) {
            this.folderListeners = new Vector();
        }
        this.folderListeners.addElement(folderListener);
    }

    public synchronized void addMessageChangedListener(MessageChangedListener messageChangedListener) {
        if (this.messageChangedListeners == null) {
            this.messageChangedListeners = new Vector();
        }
        this.messageChangedListeners.addElement(messageChangedListener);
    }

    public synchronized void addMessageCountListener(MessageCountListener messageCountListener) {
        if (this.messageCountListeners == null) {
            this.messageCountListeners = new Vector();
        }
        this.messageCountListeners.addElement(messageCountListener);
    }

    public abstract void appendMessages(Message[] messageArr);

    public abstract void close(boolean z10);

    public void copyMessages(Message[] messageArr, Folder folder) {
        if (folder.exists()) {
            folder.appendMessages(messageArr);
            return;
        }
        throw new FolderNotFoundException(String.valueOf(folder.getFullName()) + " does not exist", folder);
    }

    public abstract boolean create(int i10);

    public abstract boolean delete(boolean z10);

    public abstract boolean exists();

    public abstract Message[] expunge();

    protected void finalize() {
        super.finalize();
        terminateQueue();
    }

    public synchronized int getDeletedMessageCount() {
        if (!isOpen()) {
            return -1;
        }
        int messageCount = getMessageCount();
        int i10 = 0;
        for (int i11 = 1; i11 <= messageCount; i11++) {
            try {
                if (getMessage(i11).isSet(Flags.Flag.DELETED)) {
                    i10++;
                }
            } catch (MessageRemovedException unused) {
            }
        }
        return i10;
    }

    public abstract Folder getFolder(String str);

    public abstract String getFullName();

    public abstract Message getMessage(int i10);

    public abstract int getMessageCount();

    public synchronized Message[] getMessages(int i10, int i11) {
        Message[] messageArr;
        messageArr = new Message[(i11 - i10) + 1];
        for (int i12 = i10; i12 <= i11; i12++) {
            messageArr[i12 - i10] = getMessage(i12);
        }
        return messageArr;
    }

    public int getMode() {
        if (isOpen()) {
            return this.mode;
        }
        throw new IllegalStateException("Folder not open");
    }

    public abstract String getName();

    public synchronized int getNewMessageCount() {
        if (!isOpen()) {
            return -1;
        }
        int messageCount = getMessageCount();
        int i10 = 0;
        for (int i11 = 1; i11 <= messageCount; i11++) {
            try {
                if (getMessage(i11).isSet(Flags.Flag.RECENT)) {
                    i10++;
                }
            } catch (MessageRemovedException unused) {
            }
        }
        return i10;
    }

    public abstract Folder getParent();

    public abstract Flags getPermanentFlags();

    public abstract char getSeparator();

    public Store getStore() {
        return this.store;
    }

    public abstract int getType();

    public URLName getURLName() {
        URLName uRLName = getStore().getURLName();
        String fullName = getFullName();
        StringBuffer stringBuffer = new StringBuffer();
        getSeparator();
        if (fullName != null) {
            stringBuffer.append(fullName);
        }
        return new URLName(uRLName.getProtocol(), uRLName.getHost(), uRLName.getPort(), stringBuffer.toString(), uRLName.getUsername(), null);
    }

    public synchronized int getUnreadMessageCount() {
        if (!isOpen()) {
            return -1;
        }
        int messageCount = getMessageCount();
        int i10 = 0;
        for (int i11 = 1; i11 <= messageCount; i11++) {
            try {
                if (!getMessage(i11).isSet(Flags.Flag.SEEN)) {
                    i10++;
                }
            } catch (MessageRemovedException unused) {
            }
        }
        return i10;
    }

    public abstract boolean hasNewMessages();

    public abstract boolean isOpen();

    public boolean isSubscribed() {
        return true;
    }

    public Folder[] list() {
        return list("%");
    }

    public abstract Folder[] list(String str);

    public Folder[] listSubscribed(String str) {
        return list(str);
    }

    protected void notifyConnectionListeners(int i10) {
        if (this.connectionListeners != null) {
            queueEvent(new ConnectionEvent(this, i10), this.connectionListeners);
        }
        if (i10 == 3) {
            terminateQueue();
        }
    }

    protected void notifyFolderListeners(int i10) {
        if (this.folderListeners != null) {
            queueEvent(new FolderEvent(this, this, i10), this.folderListeners);
        }
        this.store.notifyFolderListeners(i10, this);
    }

    protected void notifyFolderRenamedListeners(Folder folder) {
        if (this.folderListeners != null) {
            queueEvent(new FolderEvent(this, this, folder, 3), this.folderListeners);
        }
        this.store.notifyFolderRenamedListeners(this, folder);
    }

    protected void notifyMessageAddedListeners(Message[] messageArr) {
        if (this.messageCountListeners == null) {
            return;
        }
        queueEvent(new MessageCountEvent(this, 1, false, messageArr), this.messageCountListeners);
    }

    protected void notifyMessageChangedListeners(int i10, Message message) {
        if (this.messageChangedListeners == null) {
            return;
        }
        queueEvent(new MessageChangedEvent(this, i10, message), this.messageChangedListeners);
    }

    protected void notifyMessageRemovedListeners(boolean z10, Message[] messageArr) {
        if (this.messageCountListeners == null) {
            return;
        }
        queueEvent(new MessageCountEvent(this, 2, z10, messageArr), this.messageCountListeners);
    }

    public abstract void open(int i10);

    public synchronized void removeConnectionListener(ConnectionListener connectionListener) {
        if (this.connectionListeners != null) {
            this.connectionListeners.removeElement(connectionListener);
        }
    }

    public synchronized void removeFolderListener(FolderListener folderListener) {
        if (this.folderListeners != null) {
            this.folderListeners.removeElement(folderListener);
        }
    }

    public synchronized void removeMessageChangedListener(MessageChangedListener messageChangedListener) {
        if (this.messageChangedListeners != null) {
            this.messageChangedListeners.removeElement(messageChangedListener);
        }
    }

    public synchronized void removeMessageCountListener(MessageCountListener messageCountListener) {
        if (this.messageCountListeners != null) {
            this.messageCountListeners.removeElement(messageCountListener);
        }
    }

    public abstract boolean renameTo(Folder folder);

    public Message[] search(SearchTerm searchTerm) {
        return search(searchTerm, getMessages());
    }

    public synchronized void setFlags(Message[] messageArr, Flags flags, boolean z10) {
        for (Message message : messageArr) {
            try {
                message.setFlags(flags, z10);
            } catch (MessageRemovedException unused) {
            }
        }
    }

    public void setSubscribed(boolean z10) {
        throw new MethodNotSupportedException();
    }

    public String toString() {
        String fullName = getFullName();
        if (fullName != null) {
            return fullName;
        }
        return super.toString();
    }

    public Folder[] listSubscribed() {
        return listSubscribed("%");
    }

    public Message[] search(SearchTerm searchTerm, Message[] messageArr) {
        Vector vector = new Vector();
        for (int i10 = 0; i10 < messageArr.length; i10++) {
            try {
                if (messageArr[i10].match(searchTerm)) {
                    vector.addElement(messageArr[i10]);
                }
            } catch (MessageRemovedException unused) {
            }
        }
        Message[] messageArr2 = new Message[vector.size()];
        vector.copyInto(messageArr2);
        return messageArr2;
    }

    public synchronized Message[] getMessages(int[] iArr) {
        Message[] messageArr;
        int length = iArr.length;
        messageArr = new Message[length];
        for (int i10 = 0; i10 < length; i10++) {
            messageArr[i10] = getMessage(iArr[i10]);
        }
        return messageArr;
    }

    public synchronized void setFlags(int i10, int i11, Flags flags, boolean z10) {
        while (i10 <= i11) {
            try {
                getMessage(i10).setFlags(flags, z10);
            } catch (MessageRemovedException unused) {
            }
            i10++;
        }
    }

    public synchronized void setFlags(int[] iArr, Flags flags, boolean z10) {
        for (int i10 : iArr) {
            try {
                getMessage(i10).setFlags(flags, z10);
            } catch (MessageRemovedException unused) {
            }
        }
    }

    public synchronized Message[] getMessages() {
        Message[] messageArr;
        if (isOpen()) {
            int messageCount = getMessageCount();
            messageArr = new Message[messageCount];
            for (int i10 = 1; i10 <= messageCount; i10++) {
                messageArr[i10 - 1] = getMessage(i10);
            }
        } else {
            throw new IllegalStateException("Folder not open");
        }
        return messageArr;
    }

    public void fetch(Message[] messageArr, FetchProfile fetchProfile) {
    }
}
