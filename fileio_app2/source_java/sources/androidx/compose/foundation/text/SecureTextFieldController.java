package androidx.compose.foundation.text;
/* compiled from: BasicSecureTextField.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000e\u0010\u0015\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010\u0016J\b\u0010\u0017\u001a\u00020\u0014H\u0002R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Landroidx/compose/foundation/text/SecureTextFieldController;", "", "obfuscationMaskState", "Landroidx/compose/runtime/State;", "", "(Landroidx/compose/runtime/State;)V", "codepointTransformation", "Landroidx/compose/foundation/text/input/internal/CodepointTransformation;", "getCodepointTransformation", "()Landroidx/compose/foundation/text/input/internal/CodepointTransformation;", "focusChangeModifier", "Landroidx/compose/ui/Modifier;", "getFocusChangeModifier", "()Landroidx/compose/ui/Modifier;", "passwordInputTransformation", "Landroidx/compose/foundation/text/PasswordInputTransformation;", "getPasswordInputTransformation", "()Landroidx/compose/foundation/text/PasswordInputTransformation;", "resetTimerSignal", "Lkotlinx/coroutines/channels/Channel;", "", "observeHideEvents", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scheduleHide", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SecureTextFieldController {
    public static final int $stable = 8;
    private final androidx.compose.foundation.text.input.internal.CodepointTransformation codepointTransformation;
    private final androidx.compose.ui.Modifier focusChangeModifier;
    private final androidx.compose.runtime.State<java.lang.Character> obfuscationMaskState;
    private final androidx.compose.foundation.text.PasswordInputTransformation passwordInputTransformation;
    private final kotlinx.coroutines.channels.Channel<kotlin.Unit> resetTimerSignal;

    public static /* synthetic */ int $r8$lambda$wjxjT7beRmVJ3_Qp45r4KrJUPx4(androidx.compose.foundation.text.SecureTextFieldController r0, int r1, int r2) {
            int r0 = codepointTransformation$lambda$0(r0, r1, r2)
            return r0
    }

    static {
            return
    }

    public SecureTextFieldController(androidx.compose.runtime.State<java.lang.Character> r3) {
            r2 = this;
            r2.<init>()
            r2.obfuscationMaskState = r3
            androidx.compose.foundation.text.PasswordInputTransformation r3 = new androidx.compose.foundation.text.PasswordInputTransformation
            androidx.compose.foundation.text.SecureTextFieldController$passwordInputTransformation$1 r0 = new androidx.compose.foundation.text.SecureTextFieldController$passwordInputTransformation$1
            r0.<init>(r2)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r3.<init>(r0)
            r2.passwordInputTransformation = r3
            androidx.compose.foundation.text.SecureTextFieldController$$ExternalSyntheticLambda0 r3 = new androidx.compose.foundation.text.SecureTextFieldController$$ExternalSyntheticLambda0
            r3.<init>(r2)
            r2.codepointTransformation = r3
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r3 = (androidx.compose.ui.Modifier) r3
            androidx.compose.foundation.text.SecureTextFieldController$focusChangeModifier$1 r0 = new androidx.compose.foundation.text.SecureTextFieldController$focusChangeModifier$1
            r0.<init>(r2)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.ui.Modifier r3 = androidx.compose.ui.focus.FocusChangedModifierKt.onFocusChanged(r3, r0)
            r2.focusChangeModifier = r3
            r3 = 0
            r0 = 6
            r1 = 2147483647(0x7fffffff, float:NaN)
            kotlinx.coroutines.channels.Channel r3 = kotlinx.coroutines.channels.ChannelKt.Channel$default(r1, r3, r3, r0, r3)
            r2.resetTimerSignal = r3
            return
    }

    public static final /* synthetic */ void access$scheduleHide(androidx.compose.foundation.text.SecureTextFieldController r0) {
            r0.scheduleHide()
            return
    }

    private static final int codepointTransformation$lambda$0(androidx.compose.foundation.text.SecureTextFieldController r1, int r2, int r3) {
            androidx.compose.foundation.text.PasswordInputTransformation r0 = r1.passwordInputTransformation
            int r0 = r0.getRevealCodepointIndex$foundation_release()
            if (r2 != r0) goto L9
            goto L15
        L9:
            androidx.compose.runtime.State<java.lang.Character> r1 = r1.obfuscationMaskState
            java.lang.Object r1 = r1.getValue()
            java.lang.Character r1 = (java.lang.Character) r1
            char r3 = r1.charValue()
        L15:
            return r3
    }

    private final void scheduleHide() {
            r2 = this;
            kotlinx.coroutines.channels.Channel<kotlin.Unit> r0 = r2.resetTimerSignal
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            java.lang.Object r0 = r0.mo8126trySendJP2dKIU(r1)
            boolean r0 = kotlinx.coroutines.channels.ChannelResult.m8145isFailureimpl(r0)
            if (r0 == 0) goto L13
            androidx.compose.foundation.text.PasswordInputTransformation r0 = r2.passwordInputTransformation
            r0.hide()
        L13:
            return
    }

    public final androidx.compose.foundation.text.input.internal.CodepointTransformation getCodepointTransformation() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.CodepointTransformation r0 = r1.codepointTransformation
            return r0
    }

    public final androidx.compose.ui.Modifier getFocusChangeModifier() {
            r1 = this;
            androidx.compose.ui.Modifier r0 = r1.focusChangeModifier
            return r0
    }

    public final androidx.compose.foundation.text.PasswordInputTransformation getPasswordInputTransformation() {
            r1 = this;
            androidx.compose.foundation.text.PasswordInputTransformation r0 = r1.passwordInputTransformation
            return r0
    }

    public final java.lang.Object observeHideEvents(kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r3 = this;
            kotlinx.coroutines.channels.Channel<kotlin.Unit> r0 = r3.resetTimerSignal
            kotlinx.coroutines.channels.ReceiveChannel r0 = (kotlinx.coroutines.channels.ReceiveChannel) r0
            kotlinx.coroutines.flow.Flow r0 = kotlinx.coroutines.flow.FlowKt.consumeAsFlow(r0)
            androidx.compose.foundation.text.SecureTextFieldController$observeHideEvents$2 r1 = new androidx.compose.foundation.text.SecureTextFieldController$observeHideEvents$2
            r2 = 0
            r1.<init>(r3, r2)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            java.lang.Object r4 = kotlinx.coroutines.flow.FlowKt.collectLatest(r0, r1, r4)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r4 != r0) goto L1b
            return r4
        L1b:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
    }
}
