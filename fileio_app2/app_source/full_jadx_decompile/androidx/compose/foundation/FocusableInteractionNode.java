package androidx.compose.foundation;
/* compiled from: Focusable.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0002J\u000e\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\bJ\u0010\u0010\u000f\u001a\u00020\f2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003J\u0014\u0010\u0010\u001a\u00020\f*\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Landroidx/compose/foundation/FocusableInteractionNode;", "Landroidx/compose/ui/Modifier$Node;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "(Landroidx/compose/foundation/interaction/MutableInteractionSource;)V", "focusedInteraction", "Landroidx/compose/foundation/interaction/FocusInteraction$Focus;", "shouldAutoInvalidate", "", "getShouldAutoInvalidate", "()Z", "disposeInteractionSource", "", "setFocus", "isFocused", "update", "emitWithFallback", "interaction", "Landroidx/compose/foundation/interaction/Interaction;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class FocusableInteractionNode extends androidx.compose.ui.Modifier.Node {
    private androidx.compose.foundation.interaction.FocusInteraction.Focus focusedInteraction;
    private androidx.compose.foundation.interaction.MutableInteractionSource interactionSource;
    private final boolean shouldAutoInvalidate;

    public FocusableInteractionNode(androidx.compose.foundation.interaction.MutableInteractionSource r1) {
            r0 = this;
            r0.<init>()
            r0.interactionSource = r1
            return
    }

    private final void disposeInteractionSource() {
            r3 = this;
            androidx.compose.foundation.interaction.MutableInteractionSource r0 = r3.interactionSource
            if (r0 == 0) goto L12
            androidx.compose.foundation.interaction.FocusInteraction$Focus r1 = r3.focusedInteraction
            if (r1 == 0) goto L12
            androidx.compose.foundation.interaction.FocusInteraction$Unfocus r2 = new androidx.compose.foundation.interaction.FocusInteraction$Unfocus
            r2.<init>(r1)
            androidx.compose.foundation.interaction.Interaction r2 = (androidx.compose.foundation.interaction.Interaction) r2
            r0.tryEmit(r2)
        L12:
            r0 = 0
            r3.focusedInteraction = r0
            return
    }

    private final void emitWithFallback(androidx.compose.foundation.interaction.MutableInteractionSource r9, androidx.compose.foundation.interaction.Interaction r10) {
            r8 = this;
            boolean r0 = r8.isAttached()
            if (r0 == 0) goto L3c
            kotlinx.coroutines.CoroutineScope r0 = r8.getCoroutineScope()
            kotlin.coroutines.CoroutineContext r0 = r0.getCoroutineContext()
            kotlinx.coroutines.Job$Key r1 = kotlinx.coroutines.Job.Key
            kotlin.coroutines.CoroutineContext$Key r1 = (kotlin.coroutines.CoroutineContext.Key) r1
            kotlin.coroutines.CoroutineContext$Element r0 = r0.get(r1)
            kotlinx.coroutines.Job r0 = (kotlinx.coroutines.Job) r0
            r1 = 0
            if (r0 == 0) goto L27
            androidx.compose.foundation.FocusableInteractionNode$emitWithFallback$handler$1 r2 = new androidx.compose.foundation.FocusableInteractionNode$emitWithFallback$handler$1
            r2.<init>(r9, r10)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            kotlinx.coroutines.DisposableHandle r0 = r0.invokeOnCompletion(r2)
            goto L28
        L27:
            r0 = r1
        L28:
            kotlinx.coroutines.CoroutineScope r2 = r8.getCoroutineScope()
            androidx.compose.foundation.FocusableInteractionNode$emitWithFallback$1 r3 = new androidx.compose.foundation.FocusableInteractionNode$emitWithFallback$1
            r3.<init>(r9, r10, r0, r1)
            r5 = r3
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r6 = 3
            r7 = 0
            r3 = 0
            r4 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r2, r3, r4, r5, r6, r7)
            goto L3f
        L3c:
            r9.tryEmit(r10)
        L3f:
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public boolean getShouldAutoInvalidate() {
            r1 = this;
            boolean r0 = r1.shouldAutoInvalidate
            return r0
    }

    public final void setFocus(boolean r4) {
            r3 = this;
            androidx.compose.foundation.interaction.MutableInteractionSource r0 = r3.interactionSource
            if (r0 == 0) goto L35
            r1 = 0
            if (r4 == 0) goto L25
            androidx.compose.foundation.interaction.FocusInteraction$Focus r4 = r3.focusedInteraction
            if (r4 == 0) goto L17
            androidx.compose.foundation.interaction.FocusInteraction$Unfocus r2 = new androidx.compose.foundation.interaction.FocusInteraction$Unfocus
            r2.<init>(r4)
            androidx.compose.foundation.interaction.Interaction r2 = (androidx.compose.foundation.interaction.Interaction) r2
            r3.emitWithFallback(r0, r2)
            r3.focusedInteraction = r1
        L17:
            androidx.compose.foundation.interaction.FocusInteraction$Focus r4 = new androidx.compose.foundation.interaction.FocusInteraction$Focus
            r4.<init>()
            r1 = r4
            androidx.compose.foundation.interaction.Interaction r1 = (androidx.compose.foundation.interaction.Interaction) r1
            r3.emitWithFallback(r0, r1)
            r3.focusedInteraction = r4
            goto L35
        L25:
            androidx.compose.foundation.interaction.FocusInteraction$Focus r4 = r3.focusedInteraction
            if (r4 == 0) goto L35
            androidx.compose.foundation.interaction.FocusInteraction$Unfocus r2 = new androidx.compose.foundation.interaction.FocusInteraction$Unfocus
            r2.<init>(r4)
            androidx.compose.foundation.interaction.Interaction r2 = (androidx.compose.foundation.interaction.Interaction) r2
            r3.emitWithFallback(r0, r2)
            r3.focusedInteraction = r1
        L35:
            return
    }

    public final void update(androidx.compose.foundation.interaction.MutableInteractionSource r2) {
            r1 = this;
            androidx.compose.foundation.interaction.MutableInteractionSource r0 = r1.interactionSource
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto Ld
            r1.disposeInteractionSource()
            r1.interactionSource = r2
        Ld:
            return
    }
}
