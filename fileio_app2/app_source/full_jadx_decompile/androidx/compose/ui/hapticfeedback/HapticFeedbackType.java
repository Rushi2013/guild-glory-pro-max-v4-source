package androidx.compose.ui.hapticfeedback;
/* compiled from: HapticFeedbackType.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/hapticfeedback/HapticFeedbackType;", "", "value", "", "constructor-impl", "(I)I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class HapticFeedbackType {
    public static final androidx.compose.ui.hapticfeedback.HapticFeedbackType.Companion Companion = null;
    private final int value;

    /* compiled from: HapticFeedbackType.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\nR\u0017\u0010\u0003\u001a\u00020\u00048Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00048Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/hapticfeedback/HapticFeedbackType$Companion;", "", "()V", "LongPress", "Landroidx/compose/ui/hapticfeedback/HapticFeedbackType;", "getLongPress-5zf0vsI", "()I", "TextHandleMove", "getTextHandleMove-5zf0vsI", "values", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getLongPress-5zf0vsI  reason: not valid java name */
        public final int m4575getLongPress5zf0vsI() {
                r1 = this;
                androidx.compose.ui.hapticfeedback.PlatformHapticFeedbackType r0 = androidx.compose.ui.hapticfeedback.PlatformHapticFeedbackType.INSTANCE
                int r0 = r0.m4577getLongPress5zf0vsI()
                return r0
        }

        /* renamed from: getTextHandleMove-5zf0vsI  reason: not valid java name */
        public final int m4576getTextHandleMove5zf0vsI() {
                r1 = this;
                androidx.compose.ui.hapticfeedback.PlatformHapticFeedbackType r0 = androidx.compose.ui.hapticfeedback.PlatformHapticFeedbackType.INSTANCE
                int r0 = r0.m4578getTextHandleMove5zf0vsI()
                return r0
        }

        public final java.util.List<androidx.compose.ui.hapticfeedback.HapticFeedbackType> values() {
                r3 = this;
                r0 = 2
                androidx.compose.ui.hapticfeedback.HapticFeedbackType[] r0 = new androidx.compose.ui.hapticfeedback.HapticFeedbackType[r0]
                int r1 = r3.m4575getLongPress5zf0vsI()
                androidx.compose.ui.hapticfeedback.HapticFeedbackType r1 = androidx.compose.ui.hapticfeedback.HapticFeedbackType.m4568boximpl(r1)
                r2 = 0
                r0[r2] = r1
                int r1 = r3.m4576getTextHandleMove5zf0vsI()
                androidx.compose.ui.hapticfeedback.HapticFeedbackType r1 = androidx.compose.ui.hapticfeedback.HapticFeedbackType.m4568boximpl(r1)
                r2 = 1
                r0[r2] = r1
                java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
                return r0
        }
    }

    static {
            androidx.compose.ui.hapticfeedback.HapticFeedbackType$Companion r0 = new androidx.compose.ui.hapticfeedback.HapticFeedbackType$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.hapticfeedback.HapticFeedbackType.Companion = r0
            return
    }

    private /* synthetic */ HapticFeedbackType(int r1) {
            r0 = this;
            r0.<init>()
            r0.value = r1
            return
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.hapticfeedback.HapticFeedbackType m4568boximpl(int r1) {
            androidx.compose.ui.hapticfeedback.HapticFeedbackType r0 = new androidx.compose.ui.hapticfeedback.HapticFeedbackType
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static int m4569constructorimpl(int r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m4570equalsimpl(int r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.ui.hapticfeedback.HapticFeedbackType
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.hapticfeedback.HapticFeedbackType r3 = (androidx.compose.ui.hapticfeedback.HapticFeedbackType) r3
            int r3 = r3.m4574unboximpl()
            if (r2 == r3) goto Lf
            return r1
        Lf:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m4571equalsimpl0(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m4572hashCodeimpl(int r0) {
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m4573toStringimpl(int r2) {
            androidx.compose.ui.hapticfeedback.HapticFeedbackType$Companion r0 = androidx.compose.ui.hapticfeedback.HapticFeedbackType.Companion
            int r1 = r0.m4575getLongPress5zf0vsI()
            boolean r1 = m4571equalsimpl0(r2, r1)
            if (r1 == 0) goto Lf
            java.lang.String r2 = "LongPress"
            goto L1e
        Lf:
            int r0 = r0.m4576getTextHandleMove5zf0vsI()
            boolean r2 = m4571equalsimpl0(r2, r0)
            if (r2 == 0) goto L1c
            java.lang.String r2 = "TextHandleMove"
            goto L1e
        L1c:
            java.lang.String r2 = "Invalid"
        L1e:
            return r2
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.value
            boolean r2 = m4570equalsimpl(r0, r2)
            return r2
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.value
            int r0 = m4572hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.value
            java.lang.String r0 = m4573toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ int m4574unboximpl() {
            r1 = this;
            int r0 = r1.value
            return r0
    }
}
