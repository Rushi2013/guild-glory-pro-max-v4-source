package androidx.compose.ui.node;
/* compiled from: MyersDiff.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0083@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007H\u0086\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0014\u0010\tJ \u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007H\u0086\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u001e"}, d2 = {"Landroidx/compose/ui/node/CenteredArray;", "", "data", "", "constructor-impl", "([I)[I", "mid", "", "getMid-impl", "([I)I", "equals", "", "other", "equals-impl", "([ILjava/lang/Object;)Z", "get", "index", "get-impl", "([II)I", "hashCode", "hashCode-impl", "set", "", "value", "set-impl", "([III)V", "toString", "", "toString-impl", "([I)Ljava/lang/String;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class CenteredArray {
    private final int[] data;

    private /* synthetic */ CenteredArray(int[] r1) {
            r0 = this;
            r0.<init>()
            r0.data = r1
            return
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.node.CenteredArray m5283boximpl(int[] r1) {
            androidx.compose.ui.node.CenteredArray r0 = new androidx.compose.ui.node.CenteredArray
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static int[] m5284constructorimpl(int[] r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m5285equalsimpl(int[] r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.ui.node.CenteredArray
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.node.CenteredArray r3 = (androidx.compose.ui.node.CenteredArray) r3
            int[] r3 = r3.m5292unboximpl()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L13
            return r1
        L13:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m5286equalsimpl0(int[] r0, int[] r1) {
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            return r0
    }

    /* renamed from: get-impl  reason: not valid java name */
    public static final int m5287getimpl(int[] r1, int r2) {
            int r0 = m5288getMidimpl(r1)
            int r2 = r2 + r0
            r1 = r1[r2]
            return r1
    }

    /* renamed from: getMid-impl  reason: not valid java name */
    private static final int m5288getMidimpl(int[] r0) {
            int r0 = r0.length
            int r0 = r0 / 2
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m5289hashCodeimpl(int[] r0) {
            int r0 = java.util.Arrays.hashCode(r0)
            return r0
    }

    /* renamed from: set-impl  reason: not valid java name */
    public static final void m5290setimpl(int[] r1, int r2, int r3) {
            int r0 = m5288getMidimpl(r1)
            int r2 = r2 + r0
            r1[r2] = r3
            return
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m5291toStringimpl(int[] r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CenteredArray(data="
            r0.<init>(r1)
            java.lang.String r2 = java.util.Arrays.toString(r2)
            java.lang.StringBuilder r2 = r0.append(r2)
            r0 = 41
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            return r2
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            int[] r0 = r1.data
            boolean r2 = m5285equalsimpl(r0, r2)
            return r2
    }

    public int hashCode() {
            r1 = this;
            int[] r0 = r1.data
            int r0 = m5289hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            int[] r0 = r1.data
            java.lang.String r0 = m5291toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ int[] m5292unboximpl() {
            r1 = this;
            int[] r0 = r1.data
            return r0
    }
}
