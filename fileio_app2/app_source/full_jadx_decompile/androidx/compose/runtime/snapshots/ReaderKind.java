package androidx.compose.runtime.snapshots;
/* compiled from: StateObjectImpl.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0081@\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u0005J\u001b\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001b"}, d2 = {"Landroidx/compose/runtime/snapshots/ReaderKind;", "", "mask", "", "constructor-impl", "(I)I", "getMask", "()I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "isReadIn", "reader", "isReadIn-h_f27i8", "(II)Z", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "withReadIn", "withReadIn-3QSx2Dw", "(II)I", "Companion", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ReaderKind {
    public static final androidx.compose.runtime.snapshots.ReaderKind.Companion Companion = null;
    private final int mask;

    /* compiled from: StateObjectImpl.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0018\u0010\u0003\u001a\u00020\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\u00020\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0018\u0010\t\u001a\u00020\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\n\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u000b"}, d2 = {"Landroidx/compose/runtime/snapshots/ReaderKind$Companion;", "", "()V", "Composition", "Landroidx/compose/runtime/snapshots/ReaderKind;", "getComposition-6f8NoZ8", "()I", "SnapshotFlow", "getSnapshotFlow-6f8NoZ8", "SnapshotStateObserver", "getSnapshotStateObserver-6f8NoZ8", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getComposition-6f8NoZ8  reason: not valid java name */
        public final int m3440getComposition6f8NoZ8() {
                r1 = this;
                r0 = 1
                int r0 = androidx.compose.runtime.snapshots.ReaderKind.m3431constructorimpl(r0)
                return r0
        }

        /* renamed from: getSnapshotFlow-6f8NoZ8  reason: not valid java name */
        public final int m3441getSnapshotFlow6f8NoZ8() {
                r1 = this;
                r0 = 4
                int r0 = androidx.compose.runtime.snapshots.ReaderKind.m3431constructorimpl(r0)
                return r0
        }

        /* renamed from: getSnapshotStateObserver-6f8NoZ8  reason: not valid java name */
        public final int m3442getSnapshotStateObserver6f8NoZ8() {
                r1 = this;
                r0 = 2
                int r0 = androidx.compose.runtime.snapshots.ReaderKind.m3431constructorimpl(r0)
                return r0
        }
    }

    static {
            androidx.compose.runtime.snapshots.ReaderKind$Companion r0 = new androidx.compose.runtime.snapshots.ReaderKind$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.runtime.snapshots.ReaderKind.Companion = r0
            return
    }

    private /* synthetic */ ReaderKind(int r1) {
            r0 = this;
            r0.<init>()
            r0.mask = r1
            return
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.runtime.snapshots.ReaderKind m3430boximpl(int r1) {
            androidx.compose.runtime.snapshots.ReaderKind r0 = new androidx.compose.runtime.snapshots.ReaderKind
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static int m3431constructorimpl(int r0) {
            return r0
    }

    /* renamed from: constructor-impl$default  reason: not valid java name */
    public static /* synthetic */ int m3432constructorimpl$default(int r0, int r1, kotlin.jvm.internal.DefaultConstructorMarker r2) {
            r1 = r1 & 1
            if (r1 == 0) goto L5
            r0 = 0
        L5:
            int r0 = m3431constructorimpl(r0)
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m3433equalsimpl(int r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.runtime.snapshots.ReaderKind
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.runtime.snapshots.ReaderKind r3 = (androidx.compose.runtime.snapshots.ReaderKind) r3
            int r3 = r3.m3439unboximpl()
            if (r2 == r3) goto Lf
            return r1
        Lf:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m3434equalsimpl0(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m3435hashCodeimpl(int r0) {
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    /* renamed from: isReadIn-h_f27i8  reason: not valid java name */
    public static final boolean m3436isReadInh_f27i8(int r0, int r1) {
            r0 = r0 & r1
            if (r0 == 0) goto L5
            r0 = 1
            goto L6
        L5:
            r0 = 0
        L6:
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m3437toStringimpl(int r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ReaderKind(mask="
            r0.<init>(r1)
            java.lang.StringBuilder r2 = r0.append(r2)
            r0 = 41
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            return r2
    }

    /* renamed from: withReadIn-3QSx2Dw  reason: not valid java name */
    public static final int m3438withReadIn3QSx2Dw(int r0, int r1) {
            r0 = r0 | r1
            int r0 = m3431constructorimpl(r0)
            return r0
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.mask
            boolean r2 = m3433equalsimpl(r0, r2)
            return r2
    }

    public final int getMask() {
            r1 = this;
            int r0 = r1.mask
            return r0
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.mask
            int r0 = m3435hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.mask
            java.lang.String r0 = m3437toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ int m3439unboximpl() {
            r1 = this;
            int r0 = r1.mask
            return r0
    }
}
