package androidx.compose.material3;
/* compiled from: Scaffold.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0012"}, d2 = {"Landroidx/compose/material3/FabPosition;", "", "value", "", "constructor-impl", "(I)I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FabPosition {
    private static final int Center = 0;
    public static final androidx.compose.material3.FabPosition.Companion Companion = null;
    private static final int End = 0;
    private static final int EndOverlay = 0;
    private static final int Start = 0;
    private final int value;

    /* compiled from: Scaffold.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\n\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006R\u0019\u0010\f\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\r\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u000e"}, d2 = {"Landroidx/compose/material3/FabPosition$Companion;", "", "()V", "Center", "Landroidx/compose/material3/FabPosition;", "getCenter-ERTFSPs", "()I", "I", "End", "getEnd-ERTFSPs", "EndOverlay", "getEndOverlay-ERTFSPs", "Start", "getStart-ERTFSPs", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        /* renamed from: getCenter-ERTFSPs  reason: not valid java name */
        public final int m1784getCenterERTFSPs() {
                r1 = this;
                int r0 = androidx.compose.material3.FabPosition.access$getCenter$cp()
                return r0
        }

        /* renamed from: getEnd-ERTFSPs  reason: not valid java name */
        public final int m1785getEndERTFSPs() {
                r1 = this;
                int r0 = androidx.compose.material3.FabPosition.access$getEnd$cp()
                return r0
        }

        /* renamed from: getEndOverlay-ERTFSPs  reason: not valid java name */
        public final int m1786getEndOverlayERTFSPs() {
                r1 = this;
                int r0 = androidx.compose.material3.FabPosition.access$getEndOverlay$cp()
                return r0
        }

        /* renamed from: getStart-ERTFSPs  reason: not valid java name */
        public final int m1787getStartERTFSPs() {
                r1 = this;
                int r0 = androidx.compose.material3.FabPosition.access$getStart$cp()
                return r0
        }
    }

    static {
            androidx.compose.material3.FabPosition$Companion r0 = new androidx.compose.material3.FabPosition$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.material3.FabPosition.Companion = r0
            r0 = 0
            int r0 = m1778constructorimpl(r0)
            androidx.compose.material3.FabPosition.Start = r0
            r0 = 1
            int r0 = m1778constructorimpl(r0)
            androidx.compose.material3.FabPosition.Center = r0
            r0 = 2
            int r0 = m1778constructorimpl(r0)
            androidx.compose.material3.FabPosition.End = r0
            r0 = 3
            int r0 = m1778constructorimpl(r0)
            androidx.compose.material3.FabPosition.EndOverlay = r0
            return
    }

    private /* synthetic */ FabPosition(int r1) {
            r0 = this;
            r0.<init>()
            r0.value = r1
            return
    }

    public static final /* synthetic */ int access$getCenter$cp() {
            int r0 = androidx.compose.material3.FabPosition.Center
            return r0
    }

    public static final /* synthetic */ int access$getEnd$cp() {
            int r0 = androidx.compose.material3.FabPosition.End
            return r0
    }

    public static final /* synthetic */ int access$getEndOverlay$cp() {
            int r0 = androidx.compose.material3.FabPosition.EndOverlay
            return r0
    }

    public static final /* synthetic */ int access$getStart$cp() {
            int r0 = androidx.compose.material3.FabPosition.Start
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.material3.FabPosition m1777boximpl(int r1) {
            androidx.compose.material3.FabPosition r0 = new androidx.compose.material3.FabPosition
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static int m1778constructorimpl(int r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m1779equalsimpl(int r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.material3.FabPosition
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.material3.FabPosition r3 = (androidx.compose.material3.FabPosition) r3
            int r3 = r3.m1783unboximpl()
            if (r2 == r3) goto Lf
            return r1
        Lf:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m1780equalsimpl0(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m1781hashCodeimpl(int r0) {
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m1782toStringimpl(int r1) {
            int r0 = androidx.compose.material3.FabPosition.Start
            boolean r0 = m1780equalsimpl0(r1, r0)
            if (r0 == 0) goto Lb
            java.lang.String r1 = "FabPosition.Start"
            goto L23
        Lb:
            int r0 = androidx.compose.material3.FabPosition.Center
            boolean r0 = m1780equalsimpl0(r1, r0)
            if (r0 == 0) goto L16
            java.lang.String r1 = "FabPosition.Center"
            goto L23
        L16:
            int r0 = androidx.compose.material3.FabPosition.End
            boolean r1 = m1780equalsimpl0(r1, r0)
            if (r1 == 0) goto L21
            java.lang.String r1 = "FabPosition.End"
            goto L23
        L21:
            java.lang.String r1 = "FabPosition.EndOverlay"
        L23:
            return r1
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.value
            boolean r2 = m1779equalsimpl(r0, r2)
            return r2
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.value
            int r0 = m1781hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.value
            java.lang.String r0 = m1782toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ int m1783unboximpl() {
            r1 = this;
            int r0 = r1.value
            return r0
    }
}
