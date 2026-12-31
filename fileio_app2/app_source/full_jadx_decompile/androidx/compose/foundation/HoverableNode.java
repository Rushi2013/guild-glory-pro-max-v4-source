package androidx.compose.foundation;
/* compiled from: Hoverable.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u000e\u0010\b\u001a\u00020\tH\u0082@¢\u0006\u0002\u0010\nJ\u000e\u0010\u000b\u001a\u00020\tH\u0082@¢\u0006\u0002\u0010\nJ\b\u0010\f\u001a\u00020\tH\u0016J\b\u0010\r\u001a\u00020\tH\u0016J*\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010\u0017\u001a\u00020\tH\u0002J\u000e\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0004R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0019"}, d2 = {"Landroidx/compose/foundation/HoverableNode;", "Landroidx/compose/ui/node/PointerInputModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "(Landroidx/compose/foundation/interaction/MutableInteractionSource;)V", "hoverInteraction", "Landroidx/compose/foundation/interaction/HoverInteraction$Enter;", "emitEnter", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emitExit", "onCancelPointerInput", "onDetach", "onPointerEvent", "pointerEvent", "Landroidx/compose/ui/input/pointer/PointerEvent;", "pass", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "bounds", "Landroidx/compose/ui/unit/IntSize;", "onPointerEvent-H0pRuoY", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;J)V", "tryEmitExit", "updateInteractionSource", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class HoverableNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.PointerInputModifierNode {
    private androidx.compose.foundation.interaction.HoverInteraction.Enter hoverInteraction;
    private androidx.compose.foundation.interaction.MutableInteractionSource interactionSource;

    public HoverableNode(androidx.compose.foundation.interaction.MutableInteractionSource r1) {
            r0 = this;
            r0.<init>()
            r0.interactionSource = r1
            return
    }

    public static final /* synthetic */ java.lang.Object access$emitEnter(androidx.compose.foundation.HoverableNode r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.emitEnter(r1)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$emitExit(androidx.compose.foundation.HoverableNode r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.emitExit(r1)
            return r0
    }

    private final java.lang.Object emitEnter(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r5 = this;
            boolean r0 = r6 instanceof androidx.compose.foundation.HoverableNode$emitEnter$1
            if (r0 == 0) goto L14
            r0 = r6
            androidx.compose.foundation.HoverableNode$emitEnter$1 r0 = (androidx.compose.foundation.HoverableNode$emitEnter$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            androidx.compose.foundation.HoverableNode$emitEnter$1 r0 = new androidx.compose.foundation.HoverableNode$emitEnter$1
            r0.<init>(r5, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r1 = r0.L$1
            androidx.compose.foundation.interaction.HoverInteraction$Enter r1 = (androidx.compose.foundation.interaction.HoverInteraction.Enter) r1
            java.lang.Object r0 = r0.L$0
            androidx.compose.foundation.HoverableNode r0 = (androidx.compose.foundation.HoverableNode) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L5a
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L3a:
            kotlin.ResultKt.throwOnFailure(r6)
            androidx.compose.foundation.interaction.HoverInteraction$Enter r6 = r5.hoverInteraction
            if (r6 != 0) goto L5c
            androidx.compose.foundation.interaction.HoverInteraction$Enter r6 = new androidx.compose.foundation.interaction.HoverInteraction$Enter
            r6.<init>()
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = r5.interactionSource
            r4 = r6
            androidx.compose.foundation.interaction.Interaction r4 = (androidx.compose.foundation.interaction.Interaction) r4
            r0.L$0 = r5
            r0.L$1 = r6
            r0.label = r3
            java.lang.Object r0 = r2.emit(r4, r0)
            if (r0 != r1) goto L58
            return r1
        L58:
            r0 = r5
            r1 = r6
        L5a:
            r0.hoverInteraction = r1
        L5c:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
    }

    private final java.lang.Object emitExit(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r4 = this;
            boolean r0 = r5 instanceof androidx.compose.foundation.HoverableNode$emitExit$1
            if (r0 == 0) goto L14
            r0 = r5
            androidx.compose.foundation.HoverableNode$emitExit$1 r0 = (androidx.compose.foundation.HoverableNode$emitExit$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            androidx.compose.foundation.HoverableNode$emitExit$1 r0 = new androidx.compose.foundation.HoverableNode$emitExit$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r0 = r0.L$0
            androidx.compose.foundation.HoverableNode r0 = (androidx.compose.foundation.HoverableNode) r0
            kotlin.ResultKt.throwOnFailure(r5)
            goto L52
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L36:
            kotlin.ResultKt.throwOnFailure(r5)
            androidx.compose.foundation.interaction.HoverInteraction$Enter r5 = r4.hoverInteraction
            if (r5 == 0) goto L55
            androidx.compose.foundation.interaction.HoverInteraction$Exit r2 = new androidx.compose.foundation.interaction.HoverInteraction$Exit
            r2.<init>(r5)
            androidx.compose.foundation.interaction.MutableInteractionSource r5 = r4.interactionSource
            androidx.compose.foundation.interaction.Interaction r2 = (androidx.compose.foundation.interaction.Interaction) r2
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = r5.emit(r2, r0)
            if (r5 != r1) goto L51
            return r1
        L51:
            r0 = r4
        L52:
            r5 = 0
            r0.hoverInteraction = r5
        L55:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
    }

    private final void tryEmitExit() {
            r2 = this;
            androidx.compose.foundation.interaction.HoverInteraction$Enter r0 = r2.hoverInteraction
            if (r0 == 0) goto L13
            androidx.compose.foundation.interaction.HoverInteraction$Exit r1 = new androidx.compose.foundation.interaction.HoverInteraction$Exit
            r1.<init>(r0)
            androidx.compose.foundation.interaction.MutableInteractionSource r0 = r2.interactionSource
            androidx.compose.foundation.interaction.Interaction r1 = (androidx.compose.foundation.interaction.Interaction) r1
            r0.tryEmit(r1)
            r0 = 0
            r2.hoverInteraction = r0
        L13:
            return
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public void onCancelPointerInput() {
            r0 = this;
            r0.tryEmitExit()
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onDetach() {
            r0 = this;
            r0.tryEmitExit()
            return
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    /* renamed from: onPointerEvent-H0pRuoY */
    public void mo209onPointerEventH0pRuoY(androidx.compose.ui.input.pointer.PointerEvent r7, androidx.compose.ui.input.pointer.PointerEventPass r8, long r9) {
            r6 = this;
            androidx.compose.ui.input.pointer.PointerEventPass r9 = androidx.compose.ui.input.pointer.PointerEventPass.Main
            if (r8 != r9) goto L48
            int r7 = r7.m4988getType7fucELk()
            androidx.compose.ui.input.pointer.PointerEventType$Companion r8 = androidx.compose.ui.input.pointer.PointerEventType.Companion
            int r8 = r8.m4999getEnter7fucELk()
            boolean r8 = androidx.compose.ui.input.pointer.PointerEventType.m4995equalsimpl0(r7, r8)
            r9 = 0
            if (r8 == 0) goto L29
            kotlinx.coroutines.CoroutineScope r0 = r6.getCoroutineScope()
            androidx.compose.foundation.HoverableNode$onPointerEvent$1 r7 = new androidx.compose.foundation.HoverableNode$onPointerEvent$1
            r7.<init>(r6, r9)
            r3 = r7
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r4 = 3
            r5 = 0
            r1 = 0
            r2 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r0, r1, r2, r3, r4, r5)
            goto L48
        L29:
            androidx.compose.ui.input.pointer.PointerEventType$Companion r8 = androidx.compose.ui.input.pointer.PointerEventType.Companion
            int r8 = r8.m5000getExit7fucELk()
            boolean r7 = androidx.compose.ui.input.pointer.PointerEventType.m4995equalsimpl0(r7, r8)
            if (r7 == 0) goto L48
            kotlinx.coroutines.CoroutineScope r0 = r6.getCoroutineScope()
            androidx.compose.foundation.HoverableNode$onPointerEvent$2 r7 = new androidx.compose.foundation.HoverableNode$onPointerEvent$2
            r7.<init>(r6, r9)
            r3 = r7
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r4 = 3
            r5 = 0
            r1 = 0
            r2 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r0, r1, r2, r3, r4, r5)
        L48:
            return
    }

    public final void updateInteractionSource(androidx.compose.foundation.interaction.MutableInteractionSource r2) {
            r1 = this;
            androidx.compose.foundation.interaction.MutableInteractionSource r0 = r1.interactionSource
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto Ld
            r1.tryEmitExit()
            r1.interactionSource = r2
        Ld:
            return
    }
}
