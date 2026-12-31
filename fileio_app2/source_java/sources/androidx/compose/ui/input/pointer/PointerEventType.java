package androidx.compose.ui.input.pointer;
/* compiled from: PointerEvent.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerEventType;", "", "value", "", "constructor-impl", "(I)I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PointerEventType {
    public static final androidx.compose.ui.input.pointer.PointerEventType.Companion Companion = null;
    private static final int Enter = 0;
    private static final int Exit = 0;
    private static final int Move = 0;
    private static final int Press = 0;
    private static final int Release = 0;
    private static final int Scroll = 0;
    private static final int Unknown = 0;
    private final int value;

    /* compiled from: PointerEvent.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\n\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006R\u0019\u0010\f\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\r\u0010\u0006R\u0019\u0010\u000e\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000f\u0010\u0006R\u0019\u0010\u0010\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0011\u0010\u0006R\u0019\u0010\u0012\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0013\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerEventType$Companion;", "", "()V", "Enter", "Landroidx/compose/ui/input/pointer/PointerEventType;", "getEnter-7fucELk", "()I", "I", "Exit", "getExit-7fucELk", "Move", "getMove-7fucELk", "Press", "getPress-7fucELk", "Release", "getRelease-7fucELk", "Scroll", "getScroll-7fucELk", "Unknown", "getUnknown-7fucELk", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getEnter-7fucELk  reason: not valid java name */
        public final int m4999getEnter7fucELk() {
                r1 = this;
                int r0 = androidx.compose.ui.input.pointer.PointerEventType.access$getEnter$cp()
                return r0
        }

        /* renamed from: getExit-7fucELk  reason: not valid java name */
        public final int m5000getExit7fucELk() {
                r1 = this;
                int r0 = androidx.compose.ui.input.pointer.PointerEventType.access$getExit$cp()
                return r0
        }

        /* renamed from: getMove-7fucELk  reason: not valid java name */
        public final int m5001getMove7fucELk() {
                r1 = this;
                int r0 = androidx.compose.ui.input.pointer.PointerEventType.access$getMove$cp()
                return r0
        }

        /* renamed from: getPress-7fucELk  reason: not valid java name */
        public final int m5002getPress7fucELk() {
                r1 = this;
                int r0 = androidx.compose.ui.input.pointer.PointerEventType.access$getPress$cp()
                return r0
        }

        /* renamed from: getRelease-7fucELk  reason: not valid java name */
        public final int m5003getRelease7fucELk() {
                r1 = this;
                int r0 = androidx.compose.ui.input.pointer.PointerEventType.access$getRelease$cp()
                return r0
        }

        /* renamed from: getScroll-7fucELk  reason: not valid java name */
        public final int m5004getScroll7fucELk() {
                r1 = this;
                int r0 = androidx.compose.ui.input.pointer.PointerEventType.access$getScroll$cp()
                return r0
        }

        /* renamed from: getUnknown-7fucELk  reason: not valid java name */
        public final int m5005getUnknown7fucELk() {
                r1 = this;
                int r0 = androidx.compose.ui.input.pointer.PointerEventType.access$getUnknown$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.input.pointer.PointerEventType$Companion r0 = new androidx.compose.ui.input.pointer.PointerEventType$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.input.pointer.PointerEventType.Companion = r0
            r0 = 0
            int r0 = m4993constructorimpl(r0)
            androidx.compose.ui.input.pointer.PointerEventType.Unknown = r0
            r0 = 1
            int r0 = m4993constructorimpl(r0)
            androidx.compose.ui.input.pointer.PointerEventType.Press = r0
            r0 = 2
            int r0 = m4993constructorimpl(r0)
            androidx.compose.ui.input.pointer.PointerEventType.Release = r0
            r0 = 3
            int r0 = m4993constructorimpl(r0)
            androidx.compose.ui.input.pointer.PointerEventType.Move = r0
            r0 = 4
            int r0 = m4993constructorimpl(r0)
            androidx.compose.ui.input.pointer.PointerEventType.Enter = r0
            r0 = 5
            int r0 = m4993constructorimpl(r0)
            androidx.compose.ui.input.pointer.PointerEventType.Exit = r0
            r0 = 6
            int r0 = m4993constructorimpl(r0)
            androidx.compose.ui.input.pointer.PointerEventType.Scroll = r0
            return
    }

    private /* synthetic */ PointerEventType(int r1) {
            r0 = this;
            r0.<init>()
            r0.value = r1
            return
    }

    public static final /* synthetic */ int access$getEnter$cp() {
            int r0 = androidx.compose.ui.input.pointer.PointerEventType.Enter
            return r0
    }

    public static final /* synthetic */ int access$getExit$cp() {
            int r0 = androidx.compose.ui.input.pointer.PointerEventType.Exit
            return r0
    }

    public static final /* synthetic */ int access$getMove$cp() {
            int r0 = androidx.compose.ui.input.pointer.PointerEventType.Move
            return r0
    }

    public static final /* synthetic */ int access$getPress$cp() {
            int r0 = androidx.compose.ui.input.pointer.PointerEventType.Press
            return r0
    }

    public static final /* synthetic */ int access$getRelease$cp() {
            int r0 = androidx.compose.ui.input.pointer.PointerEventType.Release
            return r0
    }

    public static final /* synthetic */ int access$getScroll$cp() {
            int r0 = androidx.compose.ui.input.pointer.PointerEventType.Scroll
            return r0
    }

    public static final /* synthetic */ int access$getUnknown$cp() {
            int r0 = androidx.compose.ui.input.pointer.PointerEventType.Unknown
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.input.pointer.PointerEventType m4992boximpl(int r1) {
            androidx.compose.ui.input.pointer.PointerEventType r0 = new androidx.compose.ui.input.pointer.PointerEventType
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    private static int m4993constructorimpl(int r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m4994equalsimpl(int r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.ui.input.pointer.PointerEventType
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.input.pointer.PointerEventType r3 = (androidx.compose.ui.input.pointer.PointerEventType) r3
            int r3 = r3.m4998unboximpl()
            if (r2 == r3) goto Lf
            return r1
        Lf:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m4995equalsimpl0(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m4996hashCodeimpl(int r0) {
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m4997toStringimpl(int r1) {
            int r0 = androidx.compose.ui.input.pointer.PointerEventType.Press
            boolean r0 = m4995equalsimpl0(r1, r0)
            if (r0 == 0) goto Lb
            java.lang.String r1 = "Press"
            goto L44
        Lb:
            int r0 = androidx.compose.ui.input.pointer.PointerEventType.Release
            boolean r0 = m4995equalsimpl0(r1, r0)
            if (r0 == 0) goto L16
            java.lang.String r1 = "Release"
            goto L44
        L16:
            int r0 = androidx.compose.ui.input.pointer.PointerEventType.Move
            boolean r0 = m4995equalsimpl0(r1, r0)
            if (r0 == 0) goto L21
            java.lang.String r1 = "Move"
            goto L44
        L21:
            int r0 = androidx.compose.ui.input.pointer.PointerEventType.Enter
            boolean r0 = m4995equalsimpl0(r1, r0)
            if (r0 == 0) goto L2c
            java.lang.String r1 = "Enter"
            goto L44
        L2c:
            int r0 = androidx.compose.ui.input.pointer.PointerEventType.Exit
            boolean r0 = m4995equalsimpl0(r1, r0)
            if (r0 == 0) goto L37
            java.lang.String r1 = "Exit"
            goto L44
        L37:
            int r0 = androidx.compose.ui.input.pointer.PointerEventType.Scroll
            boolean r1 = m4995equalsimpl0(r1, r0)
            if (r1 == 0) goto L42
            java.lang.String r1 = "Scroll"
            goto L44
        L42:
            java.lang.String r1 = "Unknown"
        L44:
            return r1
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.value
            boolean r2 = m4994equalsimpl(r0, r2)
            return r2
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.value
            int r0 = m4996hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.value
            java.lang.String r0 = m4997toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ int m4998unboximpl() {
            r1 = this;
            int r0 = r1.value
            return r0
    }
}
