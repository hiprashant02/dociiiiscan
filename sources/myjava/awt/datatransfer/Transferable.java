package myjava.awt.datatransfer;
/* loaded from: classes5.dex */
public interface Transferable {
    Object getTransferData(DataFlavor dataFlavor);

    DataFlavor[] getTransferDataFlavors();

    boolean isDataFlavorSupported(DataFlavor dataFlavor);
}
