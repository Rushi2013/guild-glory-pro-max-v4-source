package androidx.compose.ui.input.pointer;
/* compiled from: PointerEvent.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerType;", "", "value", "", "constructor-impl", "(I)I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PointerType {
    public static final androidx.compose.ui.input.pointer.PointerType.Companion Companion = null;
    private static final int Eraser = 0;
    private static final int Mouse = 0;
    private static final int Stylus = 0;
    private static final int Touch = 0;
    private static final int Unknown = 0;
    private final int value;

    /* compiled from: PointerEvent.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\n\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006R\u0019\u0010\f\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\r\u0010\u0006R\u0019\u0010\u000e\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000f\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerType$Companion;", "", "()V", "Eraser", "Landroidx/compose/ui/input/pointer/PointerType;", "getEraser-T8wyACA", "()I", "I", "Mouse", "getMouse-T8wyACA", "Stylus", "getStylus-T8wyACA", "Touch", "getTouch-T8wyACA", "Unknown", "getUnknown-T8wyACA", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getEraser-T8wyACA  reason: not valid java name */
        public final int m5122getEraserT8wyACA() {
                r1 = this;
                int r0 = androidx.compose.ui.input.pointer.PointerType.access$getEraser$cp()
                return r0
        }

        /* renamed from: getMouse-T8wyACA  reason: not valid java name */
        public final int m5123getMouseT8wyACA() {
                r1 = this;
                int r0 = androidx.compose.ui.input.pointer.PointerType.access$getMouse$cp()
                return r0
        }

        /* renamed from: getStylus-T8wyACA  reason: not valid java name */
        public final int m5124getStylusT8wyACA() {
                r1 = this;
                int r0 = androidx.compose.ui.input.pointer.PointerType.access$getStylus$cp()
                return r0
        }

        /* renamed from: getTouch-T8wyACA  reason: not valid java name */
        public final int m5125getTouchT8wyACA() {
                r1 = this;
                int r0 = androidx.compose.ui.input.pointer.PointerType.access$getTouch$cp()
                return r0
        }

        /* renamed from: getUnknown-T8wyACA  reason: not valid java name */
        public final int m5126getUnknownT8wyACA() {
                r1 = this;
                int r0 = androidx.compose.ui.input.pointer.PointerType.access$getUnknown$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.input.pointer.PointerType$Companion r0 = new androidx.compose.ui.input.pointer.PointerType$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.input.pointer.PointerType.Companion = r0
            r0 = 0
            int r0 = m5116constructorimpl(r0)
            androidx.compose.ui.input.pointer.PointerType.Unknown = r0
            r0 = 1
            int r0 = m5116constructorimpl(r0)
            androidx.compose.ui.input.pointer.PointerType.Touch = r0
            r0 = 2
            int r0 = m5116constructorimpl(r0)
            androidx.compose.ui.input.pointer.PointerType.Mouse = r0
            r0 = 3
            int r0 = m5116constructorimpl(r0)
            androidx.compose.ui.input.pointer.PointerType.Stylus = r0
            r0 = 4
            int r0 = m5116constructorimpl(r0)
            androidx.compose.ui.input.pointer.PointerType.Eraser = r0
            return
    }

    private /* synthetic */ PointerType(int r1) {
            r0 = this;
            r0.<init>()
            r0.value = r1
            return
    }

    public static final /* synthetic */ int access$getEraser$cp() {
            int r0 = androidx.compose.ui.input.pointer.PointerType.Eraser
            return r0
    }

    public static final /* synthetic */ int access$getMouse$cp() {
            int r0 = androidx.compose.ui.input.pointer.PointerType.Mouse
            return r0
    }

    public static final /* synthetic */ int access$getStylus$cp() {
            int r0 = androidx.compose.ui.input.pointer.PointerType.Stylus
            return r0
    }

    public static final /* synthetic */ int access$getTouch$cp() {
            int r0 = androidx.compose.ui.input.pointer.PointerType.Touch
            return r0
    }

    public static final /* synthetic */ int access$getUnknown$cp() {
            int r0 = androidx.compose.ui.input.pointer.PointerType.Unknown
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.input.pointer.PointerType m5115boximpl(int r1) {
            androidx.compose.ui.input.pointer.PointerType r0 = new androidx.compose.ui.input.pointer.PointerType
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    private static int m5116constructorimpl(int r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m5117equalsimpl(int r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.ui.input.pointer.PointerType
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.input.pointer.PointerType r3 = (androidx.compose.ui.input.pointer.PointerType) r3
            int r3 = r3.m5121unboximpl()
            if (r2 == r3) goto Lf
            return r1
        Lf:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m5118equalsimpl0(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m5119hashCodeimpl(int r0) {
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m5120toStringimpl(int r1) {
            r0 = 1
            if (r1 == r0) goto L18
            r0 = 2
            if (r1 == r0) goto L15
            r0 = 3
            if (r1 == r0) goto L12
            r0 = 4
            if (r1 == r0) goto Lf
            java.lang.String r1 = "Unknown"
            goto L1a
        Lf:
            java.lang.String r1 = "Eraser"
            goto L1a
        L12:
            java.lang.String r1 = "Stylus"
            goto L1a
        L15:
            java.lang.String r1 = "Mouse"
            goto L1a
        L18:
            java.lang.String r1 = "Touch"
        L1a:
            return r1
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.value
            boolean r2 = m5117equalsimpl(r0, r2)
            return r2
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.value
            int r0 = m5119hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.value
            java.lang.String r0 = m5120toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ int m5121unboximpl() {
            r1 = this;
            int r0 = r1.value
            return r0
    }
}
