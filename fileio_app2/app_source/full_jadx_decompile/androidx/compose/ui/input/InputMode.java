package androidx.compose.ui.input;
/* compiled from: InputModeManager.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/input/InputMode;", "", "value", "", "constructor-impl", "(I)I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class InputMode {
    public static final androidx.compose.ui.input.InputMode.Companion Companion = null;
    private static final int Keyboard = 0;
    private static final int Touch = 0;
    private final int value;

    /* compiled from: InputModeManager.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\n"}, d2 = {"Landroidx/compose/ui/input/InputMode$Companion;", "", "()V", "Keyboard", "Landroidx/compose/ui/input/InputMode;", "getKeyboard-aOaMEAU", "()I", "I", "Touch", "getTouch-aOaMEAU", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getKeyboard-aOaMEAU  reason: not valid java name */
        public final int m4586getKeyboardaOaMEAU() {
                r1 = this;
                int r0 = androidx.compose.ui.input.InputMode.access$getKeyboard$cp()
                return r0
        }

        /* renamed from: getTouch-aOaMEAU  reason: not valid java name */
        public final int m4587getTouchaOaMEAU() {
                r1 = this;
                int r0 = androidx.compose.ui.input.InputMode.access$getTouch$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.input.InputMode$Companion r0 = new androidx.compose.ui.input.InputMode$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.input.InputMode.Companion = r0
            r0 = 1
            int r0 = m4580constructorimpl(r0)
            androidx.compose.ui.input.InputMode.Touch = r0
            r0 = 2
            int r0 = m4580constructorimpl(r0)
            androidx.compose.ui.input.InputMode.Keyboard = r0
            return
    }

    private /* synthetic */ InputMode(int r1) {
            r0 = this;
            r0.<init>()
            r0.value = r1
            return
    }

    public static final /* synthetic */ int access$getKeyboard$cp() {
            int r0 = androidx.compose.ui.input.InputMode.Keyboard
            return r0
    }

    public static final /* synthetic */ int access$getTouch$cp() {
            int r0 = androidx.compose.ui.input.InputMode.Touch
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.input.InputMode m4579boximpl(int r1) {
            androidx.compose.ui.input.InputMode r0 = new androidx.compose.ui.input.InputMode
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static int m4580constructorimpl(int r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m4581equalsimpl(int r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.ui.input.InputMode
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.input.InputMode r3 = (androidx.compose.ui.input.InputMode) r3
            int r3 = r3.m4585unboximpl()
            if (r2 == r3) goto Lf
            return r1
        Lf:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m4582equalsimpl0(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m4583hashCodeimpl(int r0) {
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m4584toStringimpl(int r1) {
            int r0 = androidx.compose.ui.input.InputMode.Touch
            boolean r0 = m4582equalsimpl0(r1, r0)
            if (r0 == 0) goto Lb
            java.lang.String r1 = "Touch"
            goto L18
        Lb:
            int r0 = androidx.compose.ui.input.InputMode.Keyboard
            boolean r1 = m4582equalsimpl0(r1, r0)
            if (r1 == 0) goto L16
            java.lang.String r1 = "Keyboard"
            goto L18
        L16:
            java.lang.String r1 = "Error"
        L18:
            return r1
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.value
            boolean r2 = m4581equalsimpl(r0, r2)
            return r2
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.value
            int r0 = m4583hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.value
            java.lang.String r0 = m4584toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ int m4585unboximpl() {
            r1 = this;
            int r0 = r1.value
            return r0
    }
}
