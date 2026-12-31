package androidx.compose.material3;
/* compiled from: ExpressiveNavigationBar.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0081@\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0012"}, d2 = {"Landroidx/compose/material3/NavigationBarArrangement;", "", "value", "", "constructor-impl", "(I)I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class NavigationBarArrangement {
    private static final int Centered = 0;
    public static final androidx.compose.material3.NavigationBarArrangement.Companion Companion = null;
    private static final int EqualWeight = 0;
    private final int value;

    /* compiled from: ExpressiveNavigationBar.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\n"}, d2 = {"Landroidx/compose/material3/NavigationBarArrangement$Companion;", "", "()V", "Centered", "Landroidx/compose/material3/NavigationBarArrangement;", "getCentered-Ebr7WPU", "()I", "I", "EqualWeight", "getEqualWeight-Ebr7WPU", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getCentered-Ebr7WPU  reason: not valid java name */
        public final int m1936getCenteredEbr7WPU() {
                r1 = this;
                int r0 = androidx.compose.material3.NavigationBarArrangement.access$getCentered$cp()
                return r0
        }

        /* renamed from: getEqualWeight-Ebr7WPU  reason: not valid java name */
        public final int m1937getEqualWeightEbr7WPU() {
                r1 = this;
                int r0 = androidx.compose.material3.NavigationBarArrangement.access$getEqualWeight$cp()
                return r0
        }
    }

    static {
            androidx.compose.material3.NavigationBarArrangement$Companion r0 = new androidx.compose.material3.NavigationBarArrangement$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.material3.NavigationBarArrangement.Companion = r0
            r0 = 0
            int r0 = m1930constructorimpl(r0)
            androidx.compose.material3.NavigationBarArrangement.EqualWeight = r0
            r0 = 1
            int r0 = m1930constructorimpl(r0)
            androidx.compose.material3.NavigationBarArrangement.Centered = r0
            return
    }

    private /* synthetic */ NavigationBarArrangement(int r1) {
            r0 = this;
            r0.<init>()
            r0.value = r1
            return
    }

    public static final /* synthetic */ int access$getCentered$cp() {
            int r0 = androidx.compose.material3.NavigationBarArrangement.Centered
            return r0
    }

    public static final /* synthetic */ int access$getEqualWeight$cp() {
            int r0 = androidx.compose.material3.NavigationBarArrangement.EqualWeight
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.material3.NavigationBarArrangement m1929boximpl(int r1) {
            androidx.compose.material3.NavigationBarArrangement r0 = new androidx.compose.material3.NavigationBarArrangement
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    private static int m1930constructorimpl(int r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m1931equalsimpl(int r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.material3.NavigationBarArrangement
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.material3.NavigationBarArrangement r3 = (androidx.compose.material3.NavigationBarArrangement) r3
            int r3 = r3.m1935unboximpl()
            if (r2 == r3) goto Lf
            return r1
        Lf:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m1932equalsimpl0(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m1933hashCodeimpl(int r0) {
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m1934toStringimpl(int r1) {
            int r0 = androidx.compose.material3.NavigationBarArrangement.EqualWeight
            boolean r0 = m1932equalsimpl0(r1, r0)
            if (r0 == 0) goto Lb
            java.lang.String r1 = "EqualWeight"
            goto L18
        Lb:
            int r0 = androidx.compose.material3.NavigationBarArrangement.Centered
            boolean r1 = m1932equalsimpl0(r1, r0)
            if (r1 == 0) goto L16
            java.lang.String r1 = "Centered"
            goto L18
        L16:
            java.lang.String r1 = "Unknown"
        L18:
            return r1
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.value
            boolean r2 = m1931equalsimpl(r0, r2)
            return r2
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.value
            int r0 = m1933hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.value
            java.lang.String r0 = m1934toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ int m1935unboximpl() {
            r1 = this;
            int r0 = r1.value
            return r0
    }
}
