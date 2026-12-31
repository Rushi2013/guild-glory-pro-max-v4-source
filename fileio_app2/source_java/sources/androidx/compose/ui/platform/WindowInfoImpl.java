package androidx.compose.ui.platform;
/* compiled from: WindowInfo.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0005¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00058V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR0\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u000b8W@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\u0012\u0004\b\r\u0010\u0002\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/platform/WindowInfoImpl;", "Landroidx/compose/ui/platform/WindowInfo;", "()V", "_isWindowFocused", "Landroidx/compose/runtime/MutableState;", "", "value", "isWindowFocused", "()Z", "setWindowFocused", "(Z)V", "Landroidx/compose/ui/input/pointer/PointerKeyboardModifiers;", "keyboardModifiers", "getKeyboardModifiers-k7X9c1A$annotations", "getKeyboardModifiers-k7X9c1A", "()I", "setKeyboardModifiers-5xRPYO0", "(I)V", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class WindowInfoImpl implements androidx.compose.ui.platform.WindowInfo {
    public static final int $stable = 0;
    public static final androidx.compose.ui.platform.WindowInfoImpl.Companion Companion = null;
    private static final androidx.compose.runtime.MutableState<androidx.compose.ui.input.pointer.PointerKeyboardModifiers> GlobalKeyboardModifiers = null;
    private final androidx.compose.runtime.MutableState<java.lang.Boolean> _isWindowFocused;

    /* compiled from: WindowInfo.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/ui/platform/WindowInfoImpl$Companion;", "", "()V", "GlobalKeyboardModifiers", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/ui/input/pointer/PointerKeyboardModifiers;", "getGlobalKeyboardModifiers$ui_release", "()Landroidx/compose/runtime/MutableState;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final androidx.compose.runtime.MutableState<androidx.compose.ui.input.pointer.PointerKeyboardModifiers> getGlobalKeyboardModifiers$ui_release() {
                r1 = this;
                androidx.compose.runtime.MutableState r0 = androidx.compose.ui.platform.WindowInfoImpl.access$getGlobalKeyboardModifiers$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.platform.WindowInfoImpl$Companion r0 = new androidx.compose.ui.platform.WindowInfoImpl$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.platform.WindowInfoImpl.Companion = r0
            int r0 = androidx.compose.ui.input.pointer.PointerEvent_androidKt.EmptyPointerKeyboardModifiers()
            androidx.compose.ui.input.pointer.PointerKeyboardModifiers r0 = androidx.compose.ui.input.pointer.PointerKeyboardModifiers.m5108boximpl(r0)
            r2 = 2
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r0, r1, r2, r1)
            androidx.compose.ui.platform.WindowInfoImpl.GlobalKeyboardModifiers = r0
            return
    }

    public WindowInfoImpl() {
            r3 = this;
            r3.<init>()
            r0 = 0
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 0
            r2 = 2
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r0, r1, r2, r1)
            r3._isWindowFocused = r0
            return
    }

    public static final /* synthetic */ androidx.compose.runtime.MutableState access$getGlobalKeyboardModifiers$cp() {
            androidx.compose.runtime.MutableState<androidx.compose.ui.input.pointer.PointerKeyboardModifiers> r0 = androidx.compose.ui.platform.WindowInfoImpl.GlobalKeyboardModifiers
            return r0
    }

    /* renamed from: getKeyboardModifiers-k7X9c1A$annotations  reason: not valid java name */
    public static /* synthetic */ void m5575getKeyboardModifiersk7X9c1A$annotations() {
            return
    }

    @Override // androidx.compose.ui.platform.WindowInfo
    /* renamed from: getKeyboardModifiers-k7X9c1A */
    public int mo5574getKeyboardModifiersk7X9c1A() {
            r1 = this;
            androidx.compose.runtime.MutableState<androidx.compose.ui.input.pointer.PointerKeyboardModifiers> r0 = androidx.compose.ui.platform.WindowInfoImpl.GlobalKeyboardModifiers
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.input.pointer.PointerKeyboardModifiers r0 = (androidx.compose.ui.input.pointer.PointerKeyboardModifiers) r0
            int r0 = r0.m5114unboximpl()
            return r0
    }

    @Override // androidx.compose.ui.platform.WindowInfo
    public boolean isWindowFocused() {
            r1 = this;
            androidx.compose.runtime.MutableState<java.lang.Boolean> r0 = r1._isWindowFocused
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    /* renamed from: setKeyboardModifiers-5xRPYO0  reason: not valid java name */
    public void m5576setKeyboardModifiers5xRPYO0(int r2) {
            r1 = this;
            androidx.compose.runtime.MutableState<androidx.compose.ui.input.pointer.PointerKeyboardModifiers> r0 = androidx.compose.ui.platform.WindowInfoImpl.GlobalKeyboardModifiers
            androidx.compose.ui.input.pointer.PointerKeyboardModifiers r2 = androidx.compose.ui.input.pointer.PointerKeyboardModifiers.m5108boximpl(r2)
            r0.setValue(r2)
            return
    }

    public void setWindowFocused(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState<java.lang.Boolean> r0 = r1._isWindowFocused
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }
}
