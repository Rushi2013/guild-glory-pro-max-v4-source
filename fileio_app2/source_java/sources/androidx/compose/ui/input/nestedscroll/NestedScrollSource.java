package androidx.compose.ui.input.nestedscroll;
/* compiled from: NestedScrollModifier.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "", "value", "", "constructor-impl", "(I)I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class NestedScrollSource {
    public static final androidx.compose.ui.input.nestedscroll.NestedScrollSource.Companion Companion = null;
    private static final int Drag = 0;
    private static final int Fling = 0;
    private static final int Relocate = 0;
    private static final int SideEffect = 0;
    private static final int UserInput = 0;
    private static final int Wheel = 0;
    private final int value;

    /* compiled from: NestedScrollModifier.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R$\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R$\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\n\u0010\u0002\u001a\u0004\b\u000b\u0010\u0007R$\u0010\f\u001a\u00020\u00048GX\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\r\u0010\u0002\u001a\u0004\b\u000e\u0010\u0007R\u0019\u0010\u000f\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0010\u0010\u0007R\u0019\u0010\u0011\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0012\u0010\u0007R$\u0010\u0013\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\u0014\u0010\u0002\u001a\u0004\b\u0015\u0010\u0007\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/input/nestedscroll/NestedScrollSource$Companion;", "", "()V", "Drag", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "getDrag-WNlRxjI$annotations", "getDrag-WNlRxjI", "()I", "I", "Fling", "getFling-WNlRxjI$annotations", "getFling-WNlRxjI", "Relocate", "getRelocate-WNlRxjI$annotations", "getRelocate-WNlRxjI", "SideEffect", "getSideEffect-WNlRxjI", "UserInput", "getUserInput-WNlRxjI", "Wheel", "getWheel-WNlRxjI$annotations", "getWheel-WNlRxjI", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        @kotlin.Deprecated(message = "This has been replaced by UserInput.", replaceWith = @kotlin.ReplaceWith(expression = "NestedScrollSource.UserInput", imports = {"import androidx.compose.ui.input.nestedscroll.NestedScrollSource.Companion.UserInput"}))
        /* renamed from: getDrag-WNlRxjI$annotations  reason: not valid java name */
        public static /* synthetic */ void m4933getDragWNlRxjI$annotations() {
                return
        }

        @kotlin.Deprecated(message = "This has been replaced by SideEffect.", replaceWith = @kotlin.ReplaceWith(expression = "NestedScrollSource.SideEffect", imports = {"import androidx.compose.ui.input.nestedscroll.NestedScrollSource.Companion.SideEffect"}))
        /* renamed from: getFling-WNlRxjI$annotations  reason: not valid java name */
        public static /* synthetic */ void m4934getFlingWNlRxjI$annotations() {
                return
        }

        @kotlin.Deprecated(message = "Do not use. Will be removed in the future.")
        /* renamed from: getRelocate-WNlRxjI$annotations  reason: not valid java name */
        public static /* synthetic */ void m4935getRelocateWNlRxjI$annotations() {
                return
        }

        @kotlin.Deprecated(message = "This has been replaced by UserInput.", replaceWith = @kotlin.ReplaceWith(expression = "NestedScrollSource.UserInput", imports = {"import androidx.compose.ui.input.nestedscroll.NestedScrollSource.Companion.UserInput"}))
        /* renamed from: getWheel-WNlRxjI$annotations  reason: not valid java name */
        public static /* synthetic */ void m4936getWheelWNlRxjI$annotations() {
                return
        }

        /* renamed from: getDrag-WNlRxjI  reason: not valid java name */
        public final int m4937getDragWNlRxjI() {
                r1 = this;
                int r0 = androidx.compose.ui.input.nestedscroll.NestedScrollSource.access$getDrag$cp()
                return r0
        }

        /* renamed from: getFling-WNlRxjI  reason: not valid java name */
        public final int m4938getFlingWNlRxjI() {
                r1 = this;
                int r0 = androidx.compose.ui.input.nestedscroll.NestedScrollSource.access$getFling$cp()
                return r0
        }

        /* renamed from: getRelocate-WNlRxjI  reason: not valid java name */
        public final int m4939getRelocateWNlRxjI() {
                r1 = this;
                int r0 = androidx.compose.ui.input.nestedscroll.NestedScrollSource.access$getRelocate$cp()
                return r0
        }

        /* renamed from: getSideEffect-WNlRxjI  reason: not valid java name */
        public final int m4940getSideEffectWNlRxjI() {
                r1 = this;
                int r0 = androidx.compose.ui.input.nestedscroll.NestedScrollSource.access$getSideEffect$cp()
                return r0
        }

        /* renamed from: getUserInput-WNlRxjI  reason: not valid java name */
        public final int m4941getUserInputWNlRxjI() {
                r1 = this;
                int r0 = androidx.compose.ui.input.nestedscroll.NestedScrollSource.access$getUserInput$cp()
                return r0
        }

        /* renamed from: getWheel-WNlRxjI  reason: not valid java name */
        public final int m4942getWheelWNlRxjI() {
                r1 = this;
                int r0 = androidx.compose.ui.input.nestedscroll.NestedScrollSource.access$getWheel$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.input.nestedscroll.NestedScrollSource$Companion r0 = new androidx.compose.ui.input.nestedscroll.NestedScrollSource$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.input.nestedscroll.NestedScrollSource.Companion = r0
            r0 = 1
            int r0 = m4927constructorimpl(r0)
            androidx.compose.ui.input.nestedscroll.NestedScrollSource.UserInput = r0
            r1 = 2
            int r1 = m4927constructorimpl(r1)
            androidx.compose.ui.input.nestedscroll.NestedScrollSource.SideEffect = r1
            androidx.compose.ui.input.nestedscroll.NestedScrollSource.Drag = r0
            androidx.compose.ui.input.nestedscroll.NestedScrollSource.Fling = r1
            r1 = 3
            int r1 = m4927constructorimpl(r1)
            androidx.compose.ui.input.nestedscroll.NestedScrollSource.Relocate = r1
            androidx.compose.ui.input.nestedscroll.NestedScrollSource.Wheel = r0
            return
    }

    private /* synthetic */ NestedScrollSource(int r1) {
            r0 = this;
            r0.<init>()
            r0.value = r1
            return
    }

    public static final /* synthetic */ int access$getDrag$cp() {
            int r0 = androidx.compose.ui.input.nestedscroll.NestedScrollSource.Drag
            return r0
    }

    public static final /* synthetic */ int access$getFling$cp() {
            int r0 = androidx.compose.ui.input.nestedscroll.NestedScrollSource.Fling
            return r0
    }

    public static final /* synthetic */ int access$getRelocate$cp() {
            int r0 = androidx.compose.ui.input.nestedscroll.NestedScrollSource.Relocate
            return r0
    }

    public static final /* synthetic */ int access$getSideEffect$cp() {
            int r0 = androidx.compose.ui.input.nestedscroll.NestedScrollSource.SideEffect
            return r0
    }

    public static final /* synthetic */ int access$getUserInput$cp() {
            int r0 = androidx.compose.ui.input.nestedscroll.NestedScrollSource.UserInput
            return r0
    }

    public static final /* synthetic */ int access$getWheel$cp() {
            int r0 = androidx.compose.ui.input.nestedscroll.NestedScrollSource.Wheel
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.input.nestedscroll.NestedScrollSource m4926boximpl(int r1) {
            androidx.compose.ui.input.nestedscroll.NestedScrollSource r0 = new androidx.compose.ui.input.nestedscroll.NestedScrollSource
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static int m4927constructorimpl(int r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m4928equalsimpl(int r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.ui.input.nestedscroll.NestedScrollSource
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.input.nestedscroll.NestedScrollSource r3 = (androidx.compose.ui.input.nestedscroll.NestedScrollSource) r3
            int r3 = r3.m4932unboximpl()
            if (r2 == r3) goto Lf
            return r1
        Lf:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m4929equalsimpl0(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m4930hashCodeimpl(int r0) {
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m4931toStringimpl(int r1) {
            int r0 = androidx.compose.ui.input.nestedscroll.NestedScrollSource.UserInput
            boolean r0 = m4929equalsimpl0(r1, r0)
            if (r0 == 0) goto Lb
            java.lang.String r1 = "UserInput"
            goto L23
        Lb:
            int r0 = androidx.compose.ui.input.nestedscroll.NestedScrollSource.SideEffect
            boolean r0 = m4929equalsimpl0(r1, r0)
            if (r0 == 0) goto L16
            java.lang.String r1 = "SideEffect"
            goto L23
        L16:
            int r0 = androidx.compose.ui.input.nestedscroll.NestedScrollSource.Relocate
            boolean r1 = m4929equalsimpl0(r1, r0)
            if (r1 == 0) goto L21
            java.lang.String r1 = "Relocate"
            goto L23
        L21:
            java.lang.String r1 = "Invalid"
        L23:
            return r1
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.value
            boolean r2 = m4928equalsimpl(r0, r2)
            return r2
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.value
            int r0 = m4930hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.value
            java.lang.String r0 = m4931toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ int m4932unboximpl() {
            r1 = this;
            int r0 = r1.value
            return r0
    }
}
