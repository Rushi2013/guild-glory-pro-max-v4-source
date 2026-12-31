package androidx.compose.material3;
/* compiled from: DateInput.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0081@\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0012"}, d2 = {"Landroidx/compose/material3/InputIdentifier;", "", "value", "", "constructor-impl", "(I)I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class InputIdentifier {
    public static final androidx.compose.material3.InputIdentifier.Companion Companion = null;
    private static final int EndDateInput = 0;
    private static final int SingleDateInput = 0;
    private static final int StartDateInput = 0;
    private final int value;

    /* compiled from: DateInput.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\n\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\f"}, d2 = {"Landroidx/compose/material3/InputIdentifier$Companion;", "", "()V", "EndDateInput", "Landroidx/compose/material3/InputIdentifier;", "getEndDateInput-J2x2o4M", "()I", "I", "SingleDateInput", "getSingleDateInput-J2x2o4M", "StartDateInput", "getStartDateInput-J2x2o4M", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getEndDateInput-J2x2o4M  reason: not valid java name */
        public final int m1854getEndDateInputJ2x2o4M() {
                r1 = this;
                int r0 = androidx.compose.material3.InputIdentifier.access$getEndDateInput$cp()
                return r0
        }

        /* renamed from: getSingleDateInput-J2x2o4M  reason: not valid java name */
        public final int m1855getSingleDateInputJ2x2o4M() {
                r1 = this;
                int r0 = androidx.compose.material3.InputIdentifier.access$getSingleDateInput$cp()
                return r0
        }

        /* renamed from: getStartDateInput-J2x2o4M  reason: not valid java name */
        public final int m1856getStartDateInputJ2x2o4M() {
                r1 = this;
                int r0 = androidx.compose.material3.InputIdentifier.access$getStartDateInput$cp()
                return r0
        }
    }

    static {
            androidx.compose.material3.InputIdentifier$Companion r0 = new androidx.compose.material3.InputIdentifier$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.material3.InputIdentifier.Companion = r0
            r0 = 0
            int r0 = m1848constructorimpl(r0)
            androidx.compose.material3.InputIdentifier.SingleDateInput = r0
            r0 = 1
            int r0 = m1848constructorimpl(r0)
            androidx.compose.material3.InputIdentifier.StartDateInput = r0
            r0 = 2
            int r0 = m1848constructorimpl(r0)
            androidx.compose.material3.InputIdentifier.EndDateInput = r0
            return
    }

    private /* synthetic */ InputIdentifier(int r1) {
            r0 = this;
            r0.<init>()
            r0.value = r1
            return
    }

    public static final /* synthetic */ int access$getEndDateInput$cp() {
            int r0 = androidx.compose.material3.InputIdentifier.EndDateInput
            return r0
    }

    public static final /* synthetic */ int access$getSingleDateInput$cp() {
            int r0 = androidx.compose.material3.InputIdentifier.SingleDateInput
            return r0
    }

    public static final /* synthetic */ int access$getStartDateInput$cp() {
            int r0 = androidx.compose.material3.InputIdentifier.StartDateInput
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.material3.InputIdentifier m1847boximpl(int r1) {
            androidx.compose.material3.InputIdentifier r0 = new androidx.compose.material3.InputIdentifier
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static int m1848constructorimpl(int r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m1849equalsimpl(int r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.material3.InputIdentifier
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.material3.InputIdentifier r3 = (androidx.compose.material3.InputIdentifier) r3
            int r3 = r3.m1853unboximpl()
            if (r2 == r3) goto Lf
            return r1
        Lf:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m1850equalsimpl0(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m1851hashCodeimpl(int r0) {
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m1852toStringimpl(int r1) {
            int r0 = androidx.compose.material3.InputIdentifier.SingleDateInput
            boolean r0 = m1850equalsimpl0(r1, r0)
            if (r0 == 0) goto Lb
            java.lang.String r1 = "SingleDateInput"
            goto L23
        Lb:
            int r0 = androidx.compose.material3.InputIdentifier.StartDateInput
            boolean r0 = m1850equalsimpl0(r1, r0)
            if (r0 == 0) goto L16
            java.lang.String r1 = "StartDateInput"
            goto L23
        L16:
            int r0 = androidx.compose.material3.InputIdentifier.EndDateInput
            boolean r1 = m1850equalsimpl0(r1, r0)
            if (r1 == 0) goto L21
            java.lang.String r1 = "EndDateInput"
            goto L23
        L21:
            java.lang.String r1 = "Unknown"
        L23:
            return r1
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.value
            boolean r2 = m1849equalsimpl(r0, r2)
            return r2
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.value
            int r0 = m1851hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.value
            java.lang.String r0 = m1852toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ int m1853unboximpl() {
            r1 = this;
            int r0 = r1.value
            return r0
    }
}
