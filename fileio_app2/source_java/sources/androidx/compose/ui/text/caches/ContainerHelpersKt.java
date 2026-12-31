package androidx.compose.ui.text.caches;
/* compiled from: ContainerHelpers.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u001c\u0010\u0006\u001a\u00020\u0007*\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0000\"\u0010\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00038\u0000X\u0081\u0004¢\u0006\u0004\n\u0002\u0010\u0005¨\u0006\n"}, d2 = {"EMPTY_INTS", "", "EMPTY_OBJECTS", "", "", "[Ljava/lang/Object;", "binarySearchInternal", "", "size", "value", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ContainerHelpersKt {
    public static final int[] EMPTY_INTS = null;
    public static final java.lang.Object[] EMPTY_OBJECTS = null;

    static {
            r0 = 0
            int[] r1 = new int[r0]
            androidx.compose.ui.text.caches.ContainerHelpersKt.EMPTY_INTS = r1
            java.lang.Object[] r0 = new java.lang.Object[r0]
            androidx.compose.ui.text.caches.ContainerHelpersKt.EMPTY_OBJECTS = r0
            return
    }

    public static final int binarySearchInternal(int[] r3, int r4, int r5) {
            int r4 = r4 + (-1)
            r0 = 0
        L3:
            if (r0 > r4) goto L16
            int r1 = r0 + r4
            int r1 = r1 >>> 1
            r2 = r3[r1]
            if (r2 >= r5) goto L10
            int r0 = r1 + 1
            goto L3
        L10:
            if (r2 <= r5) goto L15
            int r4 = r1 + (-1)
            goto L3
        L15:
            return r1
        L16:
            int r3 = ~r0
            return r3
    }
}
