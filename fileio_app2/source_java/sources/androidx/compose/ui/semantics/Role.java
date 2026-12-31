package androidx.compose.ui.semantics;
/* compiled from: SemanticsProperties.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/semantics/Role;", "", "value", "", "constructor-impl", "(I)I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Role {
    private static final int Button = 0;
    private static final int Checkbox = 0;
    public static final androidx.compose.ui.semantics.Role.Companion Companion = null;
    private static final int DropdownList = 0;
    private static final int Image = 0;
    private static final int RadioButton = 0;
    private static final int Switch = 0;
    private static final int Tab = 0;
    private final int value;

    /* compiled from: SemanticsProperties.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\n\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006R\u0019\u0010\f\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\r\u0010\u0006R\u0019\u0010\u000e\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000f\u0010\u0006R\u0019\u0010\u0010\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0011\u0010\u0006R\u0019\u0010\u0012\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0013\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/semantics/Role$Companion;", "", "()V", "Button", "Landroidx/compose/ui/semantics/Role;", "getButton-o7Vup1c", "()I", "I", "Checkbox", "getCheckbox-o7Vup1c", "DropdownList", "getDropdownList-o7Vup1c", "Image", "getImage-o7Vup1c", "RadioButton", "getRadioButton-o7Vup1c", "Switch", "getSwitch-o7Vup1c", "Tab", "getTab-o7Vup1c", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getButton-o7Vup1c  reason: not valid java name */
        public final int m5594getButtono7Vup1c() {
                r1 = this;
                int r0 = androidx.compose.ui.semantics.Role.access$getButton$cp()
                return r0
        }

        /* renamed from: getCheckbox-o7Vup1c  reason: not valid java name */
        public final int m5595getCheckboxo7Vup1c() {
                r1 = this;
                int r0 = androidx.compose.ui.semantics.Role.access$getCheckbox$cp()
                return r0
        }

        /* renamed from: getDropdownList-o7Vup1c  reason: not valid java name */
        public final int m5596getDropdownListo7Vup1c() {
                r1 = this;
                int r0 = androidx.compose.ui.semantics.Role.access$getDropdownList$cp()
                return r0
        }

        /* renamed from: getImage-o7Vup1c  reason: not valid java name */
        public final int m5597getImageo7Vup1c() {
                r1 = this;
                int r0 = androidx.compose.ui.semantics.Role.access$getImage$cp()
                return r0
        }

        /* renamed from: getRadioButton-o7Vup1c  reason: not valid java name */
        public final int m5598getRadioButtono7Vup1c() {
                r1 = this;
                int r0 = androidx.compose.ui.semantics.Role.access$getRadioButton$cp()
                return r0
        }

        /* renamed from: getSwitch-o7Vup1c  reason: not valid java name */
        public final int m5599getSwitcho7Vup1c() {
                r1 = this;
                int r0 = androidx.compose.ui.semantics.Role.access$getSwitch$cp()
                return r0
        }

        /* renamed from: getTab-o7Vup1c  reason: not valid java name */
        public final int m5600getTabo7Vup1c() {
                r1 = this;
                int r0 = androidx.compose.ui.semantics.Role.access$getTab$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.semantics.Role$Companion r0 = new androidx.compose.ui.semantics.Role$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.semantics.Role.Companion = r0
            r0 = 0
            int r0 = m5588constructorimpl(r0)
            androidx.compose.ui.semantics.Role.Button = r0
            r0 = 1
            int r0 = m5588constructorimpl(r0)
            androidx.compose.ui.semantics.Role.Checkbox = r0
            r0 = 2
            int r0 = m5588constructorimpl(r0)
            androidx.compose.ui.semantics.Role.Switch = r0
            r0 = 3
            int r0 = m5588constructorimpl(r0)
            androidx.compose.ui.semantics.Role.RadioButton = r0
            r0 = 4
            int r0 = m5588constructorimpl(r0)
            androidx.compose.ui.semantics.Role.Tab = r0
            r0 = 5
            int r0 = m5588constructorimpl(r0)
            androidx.compose.ui.semantics.Role.Image = r0
            r0 = 6
            int r0 = m5588constructorimpl(r0)
            androidx.compose.ui.semantics.Role.DropdownList = r0
            return
    }

    private /* synthetic */ Role(int r1) {
            r0 = this;
            r0.<init>()
            r0.value = r1
            return
    }

    public static final /* synthetic */ int access$getButton$cp() {
            int r0 = androidx.compose.ui.semantics.Role.Button
            return r0
    }

    public static final /* synthetic */ int access$getCheckbox$cp() {
            int r0 = androidx.compose.ui.semantics.Role.Checkbox
            return r0
    }

    public static final /* synthetic */ int access$getDropdownList$cp() {
            int r0 = androidx.compose.ui.semantics.Role.DropdownList
            return r0
    }

    public static final /* synthetic */ int access$getImage$cp() {
            int r0 = androidx.compose.ui.semantics.Role.Image
            return r0
    }

    public static final /* synthetic */ int access$getRadioButton$cp() {
            int r0 = androidx.compose.ui.semantics.Role.RadioButton
            return r0
    }

    public static final /* synthetic */ int access$getSwitch$cp() {
            int r0 = androidx.compose.ui.semantics.Role.Switch
            return r0
    }

    public static final /* synthetic */ int access$getTab$cp() {
            int r0 = androidx.compose.ui.semantics.Role.Tab
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.semantics.Role m5587boximpl(int r1) {
            androidx.compose.ui.semantics.Role r0 = new androidx.compose.ui.semantics.Role
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    private static int m5588constructorimpl(int r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m5589equalsimpl(int r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.ui.semantics.Role
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.semantics.Role r3 = (androidx.compose.ui.semantics.Role) r3
            int r3 = r3.m5593unboximpl()
            if (r2 == r3) goto Lf
            return r1
        Lf:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m5590equalsimpl0(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m5591hashCodeimpl(int r0) {
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m5592toStringimpl(int r1) {
            int r0 = androidx.compose.ui.semantics.Role.Button
            boolean r0 = m5590equalsimpl0(r1, r0)
            if (r0 == 0) goto Lb
            java.lang.String r1 = "Button"
            goto L4f
        Lb:
            int r0 = androidx.compose.ui.semantics.Role.Checkbox
            boolean r0 = m5590equalsimpl0(r1, r0)
            if (r0 == 0) goto L16
            java.lang.String r1 = "Checkbox"
            goto L4f
        L16:
            int r0 = androidx.compose.ui.semantics.Role.Switch
            boolean r0 = m5590equalsimpl0(r1, r0)
            if (r0 == 0) goto L21
            java.lang.String r1 = "Switch"
            goto L4f
        L21:
            int r0 = androidx.compose.ui.semantics.Role.RadioButton
            boolean r0 = m5590equalsimpl0(r1, r0)
            if (r0 == 0) goto L2c
            java.lang.String r1 = "RadioButton"
            goto L4f
        L2c:
            int r0 = androidx.compose.ui.semantics.Role.Tab
            boolean r0 = m5590equalsimpl0(r1, r0)
            if (r0 == 0) goto L37
            java.lang.String r1 = "Tab"
            goto L4f
        L37:
            int r0 = androidx.compose.ui.semantics.Role.Image
            boolean r0 = m5590equalsimpl0(r1, r0)
            if (r0 == 0) goto L42
            java.lang.String r1 = "Image"
            goto L4f
        L42:
            int r0 = androidx.compose.ui.semantics.Role.DropdownList
            boolean r1 = m5590equalsimpl0(r1, r0)
            if (r1 == 0) goto L4d
            java.lang.String r1 = "DropdownList"
            goto L4f
        L4d:
            java.lang.String r1 = "Unknown"
        L4f:
            return r1
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.value
            boolean r2 = m5589equalsimpl(r0, r2)
            return r2
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.value
            int r0 = m5591hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.value
            java.lang.String r0 = m5592toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ int m5593unboximpl() {
            r1 = this;
            int r0 = r1.value
            return r0
    }
}
