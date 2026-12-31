package androidx.compose.ui.focus;
/* compiled from: FocusDirection.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/focus/FocusDirection;", "", "value", "", "constructor-impl", "(I)I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FocusDirection {
    public static final androidx.compose.ui.focus.FocusDirection.Companion Companion = null;
    private static final int Down = 0;
    private static final int Enter = 0;
    private static final int Exit = 0;
    private static final int Left = 0;
    private static final int Next = 0;
    private static final int Previous = 0;
    private static final int Right = 0;
    private static final int Up = 0;
    private final int value;

    /* compiled from: FocusDirection.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R$\u0010\b\u001a\u00020\u00048GX\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u0007\u0012\u0004\b\t\u0010\u0002\u001a\u0004\b\n\u0010\u0006R$\u0010\u000b\u001a\u00020\u00048GX\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u0007\u0012\u0004\b\f\u0010\u0002\u001a\u0004\b\r\u0010\u0006R\u0019\u0010\u000e\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000f\u0010\u0006R\u0019\u0010\u0010\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0011\u0010\u0006R\u0019\u0010\u0012\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0013\u0010\u0006R\u0019\u0010\u0014\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0015\u0010\u0006R\u0019\u0010\u0016\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0017\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/focus/FocusDirection$Companion;", "", "()V", "Down", "Landroidx/compose/ui/focus/FocusDirection;", "getDown-dhqQ-8s", "()I", "I", "Enter", "getEnter-dhqQ-8s$annotations", "getEnter-dhqQ-8s", "Exit", "getExit-dhqQ-8s$annotations", "getExit-dhqQ-8s", "Left", "getLeft-dhqQ-8s", "Next", "getNext-dhqQ-8s", "Previous", "getPrevious-dhqQ-8s", "Right", "getRight-dhqQ-8s", "Up", "getUp-dhqQ-8s", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getEnter-dhqQ-8s$annotations  reason: not valid java name */
        public static /* synthetic */ void m3515getEnterdhqQ8s$annotations() {
                return
        }

        /* renamed from: getExit-dhqQ-8s$annotations  reason: not valid java name */
        public static /* synthetic */ void m3516getExitdhqQ8s$annotations() {
                return
        }

        /* renamed from: getDown-dhqQ-8s  reason: not valid java name */
        public final int m3517getDowndhqQ8s() {
                r1 = this;
                int r0 = androidx.compose.ui.focus.FocusDirection.access$getDown$cp()
                return r0
        }

        /* renamed from: getEnter-dhqQ-8s  reason: not valid java name */
        public final int m3518getEnterdhqQ8s() {
                r1 = this;
                int r0 = androidx.compose.ui.focus.FocusDirection.access$getEnter$cp()
                return r0
        }

        /* renamed from: getExit-dhqQ-8s  reason: not valid java name */
        public final int m3519getExitdhqQ8s() {
                r1 = this;
                int r0 = androidx.compose.ui.focus.FocusDirection.access$getExit$cp()
                return r0
        }

        /* renamed from: getLeft-dhqQ-8s  reason: not valid java name */
        public final int m3520getLeftdhqQ8s() {
                r1 = this;
                int r0 = androidx.compose.ui.focus.FocusDirection.access$getLeft$cp()
                return r0
        }

        /* renamed from: getNext-dhqQ-8s  reason: not valid java name */
        public final int m3521getNextdhqQ8s() {
                r1 = this;
                int r0 = androidx.compose.ui.focus.FocusDirection.access$getNext$cp()
                return r0
        }

        /* renamed from: getPrevious-dhqQ-8s  reason: not valid java name */
        public final int m3522getPreviousdhqQ8s() {
                r1 = this;
                int r0 = androidx.compose.ui.focus.FocusDirection.access$getPrevious$cp()
                return r0
        }

        /* renamed from: getRight-dhqQ-8s  reason: not valid java name */
        public final int m3523getRightdhqQ8s() {
                r1 = this;
                int r0 = androidx.compose.ui.focus.FocusDirection.access$getRight$cp()
                return r0
        }

        /* renamed from: getUp-dhqQ-8s  reason: not valid java name */
        public final int m3524getUpdhqQ8s() {
                r1 = this;
                int r0 = androidx.compose.ui.focus.FocusDirection.access$getUp$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.focus.FocusDirection$Companion r0 = new androidx.compose.ui.focus.FocusDirection$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.focus.FocusDirection.Companion = r0
            r0 = 1
            int r0 = m3509constructorimpl(r0)
            androidx.compose.ui.focus.FocusDirection.Next = r0
            r0 = 2
            int r0 = m3509constructorimpl(r0)
            androidx.compose.ui.focus.FocusDirection.Previous = r0
            r0 = 3
            int r0 = m3509constructorimpl(r0)
            androidx.compose.ui.focus.FocusDirection.Left = r0
            r0 = 4
            int r0 = m3509constructorimpl(r0)
            androidx.compose.ui.focus.FocusDirection.Right = r0
            r0 = 5
            int r0 = m3509constructorimpl(r0)
            androidx.compose.ui.focus.FocusDirection.Up = r0
            r0 = 6
            int r0 = m3509constructorimpl(r0)
            androidx.compose.ui.focus.FocusDirection.Down = r0
            r0 = 7
            int r0 = m3509constructorimpl(r0)
            androidx.compose.ui.focus.FocusDirection.Enter = r0
            r0 = 8
            int r0 = m3509constructorimpl(r0)
            androidx.compose.ui.focus.FocusDirection.Exit = r0
            return
    }

    private /* synthetic */ FocusDirection(int r1) {
            r0 = this;
            r0.<init>()
            r0.value = r1
            return
    }

    public static final /* synthetic */ int access$getDown$cp() {
            int r0 = androidx.compose.ui.focus.FocusDirection.Down
            return r0
    }

    public static final /* synthetic */ int access$getEnter$cp() {
            int r0 = androidx.compose.ui.focus.FocusDirection.Enter
            return r0
    }

    public static final /* synthetic */ int access$getExit$cp() {
            int r0 = androidx.compose.ui.focus.FocusDirection.Exit
            return r0
    }

    public static final /* synthetic */ int access$getLeft$cp() {
            int r0 = androidx.compose.ui.focus.FocusDirection.Left
            return r0
    }

    public static final /* synthetic */ int access$getNext$cp() {
            int r0 = androidx.compose.ui.focus.FocusDirection.Next
            return r0
    }

    public static final /* synthetic */ int access$getPrevious$cp() {
            int r0 = androidx.compose.ui.focus.FocusDirection.Previous
            return r0
    }

    public static final /* synthetic */ int access$getRight$cp() {
            int r0 = androidx.compose.ui.focus.FocusDirection.Right
            return r0
    }

    public static final /* synthetic */ int access$getUp$cp() {
            int r0 = androidx.compose.ui.focus.FocusDirection.Up
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.focus.FocusDirection m3508boximpl(int r1) {
            androidx.compose.ui.focus.FocusDirection r0 = new androidx.compose.ui.focus.FocusDirection
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static int m3509constructorimpl(int r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m3510equalsimpl(int r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.ui.focus.FocusDirection
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.focus.FocusDirection r3 = (androidx.compose.ui.focus.FocusDirection) r3
            int r3 = r3.m3514unboximpl()
            if (r2 == r3) goto Lf
            return r1
        Lf:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m3511equalsimpl0(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m3512hashCodeimpl(int r0) {
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m3513toStringimpl(int r1) {
            int r0 = androidx.compose.ui.focus.FocusDirection.Next
            boolean r0 = m3511equalsimpl0(r1, r0)
            if (r0 == 0) goto Lb
            java.lang.String r1 = "Next"
            goto L5a
        Lb:
            int r0 = androidx.compose.ui.focus.FocusDirection.Previous
            boolean r0 = m3511equalsimpl0(r1, r0)
            if (r0 == 0) goto L16
            java.lang.String r1 = "Previous"
            goto L5a
        L16:
            int r0 = androidx.compose.ui.focus.FocusDirection.Left
            boolean r0 = m3511equalsimpl0(r1, r0)
            if (r0 == 0) goto L21
            java.lang.String r1 = "Left"
            goto L5a
        L21:
            int r0 = androidx.compose.ui.focus.FocusDirection.Right
            boolean r0 = m3511equalsimpl0(r1, r0)
            if (r0 == 0) goto L2c
            java.lang.String r1 = "Right"
            goto L5a
        L2c:
            int r0 = androidx.compose.ui.focus.FocusDirection.Up
            boolean r0 = m3511equalsimpl0(r1, r0)
            if (r0 == 0) goto L37
            java.lang.String r1 = "Up"
            goto L5a
        L37:
            int r0 = androidx.compose.ui.focus.FocusDirection.Down
            boolean r0 = m3511equalsimpl0(r1, r0)
            if (r0 == 0) goto L42
            java.lang.String r1 = "Down"
            goto L5a
        L42:
            int r0 = androidx.compose.ui.focus.FocusDirection.Enter
            boolean r0 = m3511equalsimpl0(r1, r0)
            if (r0 == 0) goto L4d
            java.lang.String r1 = "Enter"
            goto L5a
        L4d:
            int r0 = androidx.compose.ui.focus.FocusDirection.Exit
            boolean r1 = m3511equalsimpl0(r1, r0)
            if (r1 == 0) goto L58
            java.lang.String r1 = "Exit"
            goto L5a
        L58:
            java.lang.String r1 = "Invalid FocusDirection"
        L5a:
            return r1
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.value
            boolean r2 = m3510equalsimpl(r0, r2)
            return r2
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.value
            int r0 = m3512hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.value
            java.lang.String r0 = m3513toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ int m3514unboximpl() {
            r1 = this;
            int r0 = r1.value
            return r0
    }
}
