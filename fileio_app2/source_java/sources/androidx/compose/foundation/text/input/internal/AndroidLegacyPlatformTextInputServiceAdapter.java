package androidx.compose.foundation.text.input.internal;
/* compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
@kotlin.Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0005H\u0016J\u001e\u0010\u0010\u001a\u00020\u00052\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0012H\u0002JF\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0018\u0010\u0017\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0004\u0012\u00020\u00050\u00122\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00050\u0012H\u0016J\b\u0010\u001c\u001a\u00020\u0005H\u0016J\b\u0010\u001d\u001a\u00020\u0005H\u0016J\u001a\u0010\u001e\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u00142\u0006\u0010 \u001a\u00020\u0014H\u0016JD\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00142\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00050\u00122\u0006\u0010)\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020\u000fH\u0016R\u0016\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006+"}, d2 = {"Landroidx/compose/foundation/text/input/internal/AndroidLegacyPlatformTextInputServiceAdapter;", "Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter;", "()V", "backingStylusHandwritingTrigger", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "", "currentRequest", "Landroidx/compose/foundation/text/input/internal/LegacyTextInputMethodRequest;", "job", "Lkotlinx/coroutines/Job;", "stylusHandwritingTrigger", "getStylusHandwritingTrigger", "()Lkotlinx/coroutines/flow/MutableSharedFlow;", "notifyFocusedRect", "rect", "Landroidx/compose/ui/geometry/Rect;", "startInput", "initializeRequest", "Lkotlin/Function1;", "value", "Landroidx/compose/ui/text/input/TextFieldValue;", "imeOptions", "Landroidx/compose/ui/text/input/ImeOptions;", "onEditCommand", "", "Landroidx/compose/ui/text/input/EditCommand;", "onImeActionPerformed", "Landroidx/compose/ui/text/input/ImeAction;", "startStylusHandwriting", "stopInput", "updateState", "oldValue", "newValue", "updateTextLayoutResult", "textFieldValue", "offsetMapping", "Landroidx/compose/ui/text/input/OffsetMapping;", "textLayoutResult", "Landroidx/compose/ui/text/TextLayoutResult;", "textFieldToRootTransform", "Landroidx/compose/ui/graphics/Matrix;", "innerTextFieldBounds", "decorationBoxBounds", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidLegacyPlatformTextInputServiceAdapter extends androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter {
    public static final int $stable = 8;
    private kotlinx.coroutines.flow.MutableSharedFlow<kotlin.Unit> backingStylusHandwritingTrigger;
    private androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest currentRequest;
    private kotlinx.coroutines.Job job;

    static {
            return
    }

    public AndroidLegacyPlatformTextInputServiceAdapter() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ kotlinx.coroutines.flow.MutableSharedFlow access$getStylusHandwritingTrigger(androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter r0) {
            kotlinx.coroutines.flow.MutableSharedFlow r0 = r0.getStylusHandwritingTrigger()
            return r0
    }

    public static final /* synthetic */ void access$setCurrentRequest$p(androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter r0, androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest r1) {
            r0.currentRequest = r1
            return
    }

    public static final /* synthetic */ void access$startInput$localToScreen(androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter.LegacyPlatformTextInputNode r0, float[] r1) {
            startInput$localToScreen(r0, r1)
            return
    }

    private final kotlinx.coroutines.flow.MutableSharedFlow<kotlin.Unit> getStylusHandwritingTrigger() {
            r5 = this;
            kotlinx.coroutines.flow.MutableSharedFlow<kotlin.Unit> r0 = r5.backingStylusHandwritingTrigger
            if (r0 == 0) goto L5
            return r0
        L5:
            boolean r0 = androidx.compose.foundation.text.handwriting.StylusHandwriting_androidKt.isStylusHandwritingSupported()
            r1 = 0
            if (r0 != 0) goto Ld
            return r1
        Ld:
            kotlinx.coroutines.channels.BufferOverflow r0 = kotlinx.coroutines.channels.BufferOverflow.DROP_LATEST
            r2 = 2
            r3 = 1
            r4 = 0
            kotlinx.coroutines.flow.MutableSharedFlow r0 = kotlinx.coroutines.flow.SharedFlowKt.MutableSharedFlow$default(r3, r4, r0, r2, r1)
            r5.backingStylusHandwritingTrigger = r0
            return r0
    }

    private final void startInput(kotlin.jvm.functions.Function1<? super androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest, kotlin.Unit> r4) {
            r3 = this;
            androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode r0 = r3.getTextInputModifierNode()
            if (r0 != 0) goto L7
            return
        L7:
            androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2 r1 = new androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2
            r2 = 0
            r1.<init>(r4, r3, r0, r2)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            kotlinx.coroutines.Job r4 = r0.launchTextInputSession(r1)
            r3.job = r4
            return
    }

    private static final void startInput$localToScreen(androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter.LegacyPlatformTextInputNode r1, float[] r2) {
            androidx.compose.ui.layout.LayoutCoordinates r1 = r1.getLayoutCoordinates()
            if (r1 == 0) goto L14
            boolean r0 = r1.isAttached()
            if (r0 == 0) goto Ld
            goto Le
        Ld:
            r1 = 0
        Le:
            if (r1 != 0) goto L11
            goto L14
        L11:
            r1.mo5191transformToScreen58bKbWc(r2)
        L14:
            return
    }

    @Override // androidx.compose.ui.text.input.PlatformTextInputService
    public void notifyFocusedRect(androidx.compose.ui.geometry.Rect r2) {
            r1 = this;
            androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest r0 = r1.currentRequest
            if (r0 == 0) goto L7
            r0.notifyFocusedRect(r2)
        L7:
            return
    }

    @Override // androidx.compose.ui.text.input.PlatformTextInputService
    public void startInput() {
            r1 = this;
            r0 = 0
            r1.startInput(r0)
            return
    }

    @Override // androidx.compose.ui.text.input.PlatformTextInputService
    public void startInput(androidx.compose.ui.text.input.TextFieldValue r8, androidx.compose.ui.text.input.ImeOptions r9, kotlin.jvm.functions.Function1<? super java.util.List<? extends androidx.compose.ui.text.input.EditCommand>, kotlin.Unit> r10, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.ImeAction, kotlin.Unit> r11) {
            r7 = this;
            androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$1 r6 = new androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$1
            r0 = r6
            r1 = r8
            r2 = r7
            r3 = r9
            r4 = r10
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            r7.startInput(r6)
            return
    }

    @Override // androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter
    public void startStylusHandwriting() {
            r2 = this;
            kotlinx.coroutines.flow.MutableSharedFlow r0 = r2.getStylusHandwritingTrigger()
            if (r0 == 0) goto Lb
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            r0.tryEmit(r1)
        Lb:
            return
    }

    @Override // androidx.compose.ui.text.input.PlatformTextInputService
    public void stopInput() {
            r3 = this;
            kotlinx.coroutines.Job r0 = r3.job
            r1 = 0
            if (r0 == 0) goto L9
            r2 = 1
            kotlinx.coroutines.Job.DefaultImpls.cancel$default(r0, r1, r2, r1)
        L9:
            r3.job = r1
            kotlinx.coroutines.flow.MutableSharedFlow r0 = r3.getStylusHandwritingTrigger()
            if (r0 == 0) goto L14
            r0.resetReplayCache()
        L14:
            return
    }

    @Override // androidx.compose.ui.text.input.PlatformTextInputService
    public void updateState(androidx.compose.ui.text.input.TextFieldValue r2, androidx.compose.ui.text.input.TextFieldValue r3) {
            r1 = this;
            androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest r0 = r1.currentRequest
            if (r0 == 0) goto L7
            r0.updateState(r2, r3)
        L7:
            return
    }

    @Override // androidx.compose.ui.text.input.PlatformTextInputService
    public void updateTextLayoutResult(androidx.compose.ui.text.input.TextFieldValue r7, androidx.compose.ui.text.input.OffsetMapping r8, androidx.compose.ui.text.TextLayoutResult r9, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.Matrix, kotlin.Unit> r10, androidx.compose.ui.geometry.Rect r11, androidx.compose.ui.geometry.Rect r12) {
            r6 = this;
            androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest r0 = r6.currentRequest
            if (r0 == 0) goto Lc
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r11
            r5 = r12
            r0.updateTextLayoutResult(r1, r2, r3, r4, r5)
        Lc:
            return
    }
}
