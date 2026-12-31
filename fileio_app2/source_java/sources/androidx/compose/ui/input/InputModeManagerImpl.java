package androidx.compose.ui.input;
/* compiled from: InputModeManager.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u001a\u0010\u0010\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0003H\u0017ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012R1\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00038V@VX\u0096\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/input/InputModeManagerImpl;", "Landroidx/compose/ui/input/InputModeManager;", "initialInputMode", "Landroidx/compose/ui/input/InputMode;", "onRequestInputModeChange", "Lkotlin/Function1;", "", "(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "<set-?>", "inputMode", "getInputMode-aOaMEAU", "()I", "setInputMode-iuPiT84", "(I)V", "inputMode$delegate", "Landroidx/compose/runtime/MutableState;", "requestInputMode", "requestInputMode-iuPiT84", "(I)Z", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class InputModeManagerImpl implements androidx.compose.ui.input.InputModeManager {
    public static final int $stable = 0;
    private final androidx.compose.runtime.MutableState inputMode$delegate;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.input.InputMode, java.lang.Boolean> onRequestInputModeChange;

    static {
            return
    }

    private InputModeManagerImpl(int r2, kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.InputMode, java.lang.Boolean> r3) {
            r1 = this;
            r1.<init>()
            r1.onRequestInputModeChange = r3
            androidx.compose.ui.input.InputMode r2 = androidx.compose.ui.input.InputMode.m4579boximpl(r2)
            r3 = 0
            r0 = 2
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r2, r3, r0, r3)
            r1.inputMode$delegate = r2
            return
    }

    public /* synthetic */ InputModeManagerImpl(int r1, kotlin.jvm.functions.Function1 r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    @Override // androidx.compose.ui.input.InputModeManager
    /* renamed from: getInputMode-aOaMEAU */
    public int mo4588getInputModeaOaMEAU() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.inputMode$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.input.InputMode r0 = (androidx.compose.ui.input.InputMode) r0
            int r0 = r0.m4585unboximpl()
            return r0
    }

    @Override // androidx.compose.ui.input.InputModeManager
    /* renamed from: requestInputMode-iuPiT84 */
    public boolean mo4589requestInputModeiuPiT84(int r2) {
            r1 = this;
            kotlin.jvm.functions.Function1<androidx.compose.ui.input.InputMode, java.lang.Boolean> r0 = r1.onRequestInputModeChange
            androidx.compose.ui.input.InputMode r2 = androidx.compose.ui.input.InputMode.m4579boximpl(r2)
            java.lang.Object r2 = r0.invoke(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            return r2
    }

    /* renamed from: setInputMode-iuPiT84  reason: not valid java name */
    public void m4590setInputModeiuPiT84(int r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.inputMode$delegate
            androidx.compose.ui.input.InputMode r2 = androidx.compose.ui.input.InputMode.m4579boximpl(r2)
            r0.setValue(r2)
            return
    }
}
