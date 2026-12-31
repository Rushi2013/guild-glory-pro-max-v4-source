package androidx.compose.foundation;
/* compiled from: Clickable.kt */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002Bm\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010\u0013Jx\u0010\u0014\u001a\u00020\u00052\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016ø\u0001\u0000¢\u0006\u0002\b\u0015J\f\u0010\u0016\u001a\u00020\u0005*\u00020\u0017H\u0016J\u0012\u0010\u0018\u001a\u00020\u0005*\u00020\u0019H\u0096@¢\u0006\u0002\u0010\u001aR\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001b"}, d2 = {"Landroidx/compose/foundation/CombinedClickableNodeImpl;", "Landroidx/compose/foundation/CombinedClickableNode;", "Landroidx/compose/foundation/AbstractClickableNode;", "onClick", "Lkotlin/Function0;", "", "onLongClickLabel", "", "onLongClick", "onDoubleClick", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "indicationNodeFactory", "Landroidx/compose/foundation/IndicationNodeFactory;", "enabled", "", "onClickLabel", "role", "Landroidx/compose/ui/semantics/Role;", "(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/IndicationNodeFactory;ZLjava/lang/String;Landroidx/compose/ui/semantics/Role;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "update", "update-nSzSaCc", "applyAdditionalSemantics", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "clickPointerInput", "Landroidx/compose/ui/input/pointer/PointerInputScope;", "(Landroidx/compose/ui/input/pointer/PointerInputScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class CombinedClickableNodeImpl extends androidx.compose.foundation.AbstractClickableNode implements androidx.compose.foundation.CombinedClickableNode {
    private kotlin.jvm.functions.Function0<kotlin.Unit> onDoubleClick;
    private kotlin.jvm.functions.Function0<kotlin.Unit> onLongClick;
    private java.lang.String onLongClickLabel;

    private CombinedClickableNodeImpl(kotlin.jvm.functions.Function0<kotlin.Unit> r10, java.lang.String r11, kotlin.jvm.functions.Function0<kotlin.Unit> r12, kotlin.jvm.functions.Function0<kotlin.Unit> r13, androidx.compose.foundation.interaction.MutableInteractionSource r14, androidx.compose.foundation.IndicationNodeFactory r15, boolean r16, java.lang.String r17, androidx.compose.ui.semantics.Role r18) {
            r9 = this;
            r8 = r9
            r7 = 0
            r0 = r9
            r1 = r14
            r2 = r15
            r3 = r16
            r4 = r17
            r5 = r18
            r6 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r0 = r11
            r8.onLongClickLabel = r0
            r0 = r12
            r8.onLongClick = r0
            r0 = r13
            r8.onDoubleClick = r0
            return
    }

    public /* synthetic */ CombinedClickableNodeImpl(kotlin.jvm.functions.Function0 r1, java.lang.String r2, kotlin.jvm.functions.Function0 r3, kotlin.jvm.functions.Function0 r4, androidx.compose.foundation.interaction.MutableInteractionSource r5, androidx.compose.foundation.IndicationNodeFactory r6, boolean r7, java.lang.String r8, androidx.compose.ui.semantics.Role r9, kotlin.jvm.internal.DefaultConstructorMarker r10) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function0 access$getOnDoubleClick$p(androidx.compose.foundation.CombinedClickableNodeImpl r0) {
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r0.onDoubleClick
            return r0
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function0 access$getOnLongClick$p(androidx.compose.foundation.CombinedClickableNodeImpl r0) {
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r0.onLongClick
            return r0
    }

    @Override // androidx.compose.foundation.AbstractClickableNode
    public void applyAdditionalSemantics(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3) {
            r2 = this;
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r2.onLongClick
            if (r0 == 0) goto L10
            java.lang.String r0 = r2.onLongClickLabel
            androidx.compose.foundation.CombinedClickableNodeImpl$applyAdditionalSemantics$1 r1 = new androidx.compose.foundation.CombinedClickableNodeImpl$applyAdditionalSemantics$1
            r1.<init>(r2)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            androidx.compose.ui.semantics.SemanticsPropertiesKt.onLongClick(r3, r0, r1)
        L10:
            return
    }

    @Override // androidx.compose.foundation.AbstractClickableNode
    public java.lang.Object clickPointerInput(androidx.compose.ui.input.pointer.PointerInputScope r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
            r8 = this;
            boolean r0 = r8.getEnabled()
            r1 = 0
            if (r0 == 0) goto L14
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r8.onDoubleClick
            if (r0 == 0) goto L14
            androidx.compose.foundation.CombinedClickableNodeImpl$clickPointerInput$2 r0 = new androidx.compose.foundation.CombinedClickableNodeImpl$clickPointerInput$2
            r0.<init>(r8)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r3 = r0
            goto L15
        L14:
            r3 = r1
        L15:
            boolean r0 = r8.getEnabled()
            if (r0 == 0) goto L28
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r8.onLongClick
            if (r0 == 0) goto L28
            androidx.compose.foundation.CombinedClickableNodeImpl$clickPointerInput$3 r0 = new androidx.compose.foundation.CombinedClickableNodeImpl$clickPointerInput$3
            r0.<init>(r8)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r4 = r0
            goto L29
        L28:
            r4 = r1
        L29:
            androidx.compose.foundation.CombinedClickableNodeImpl$clickPointerInput$4 r0 = new androidx.compose.foundation.CombinedClickableNodeImpl$clickPointerInput$4
            r0.<init>(r8, r1)
            r5 = r0
            kotlin.jvm.functions.Function3 r5 = (kotlin.jvm.functions.Function3) r5
            androidx.compose.foundation.CombinedClickableNodeImpl$clickPointerInput$5 r0 = new androidx.compose.foundation.CombinedClickableNodeImpl$clickPointerInput$5
            r0.<init>(r8)
            r6 = r0
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            r2 = r9
            r7 = r10
            java.lang.Object r9 = androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures(r2, r3, r4, r5, r6, r7)
            java.lang.Object r10 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r9 != r10) goto L46
            return r9
        L46:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
    }

    @Override // androidx.compose.foundation.CombinedClickableNode
    /* renamed from: update-nSzSaCc */
    public void mo285updatenSzSaCc(kotlin.jvm.functions.Function0<kotlin.Unit> r10, java.lang.String r11, kotlin.jvm.functions.Function0<kotlin.Unit> r12, kotlin.jvm.functions.Function0<kotlin.Unit> r13, androidx.compose.foundation.interaction.MutableInteractionSource r14, androidx.compose.foundation.IndicationNodeFactory r15, boolean r16, java.lang.String r17, androidx.compose.ui.semantics.Role r18) {
            r9 = this;
            r7 = r9
            r0 = r11
            r1 = r12
            r2 = r13
            java.lang.String r3 = r7.onLongClickLabel
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r11)
            if (r3 != 0) goto L14
            r7.onLongClickLabel = r0
            r0 = r7
            androidx.compose.ui.node.SemanticsModifierNode r0 = (androidx.compose.ui.node.SemanticsModifierNode) r0
            androidx.compose.ui.node.SemanticsModifierNodeKt.invalidateSemantics(r0)
        L14:
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r7.onLongClick
            r3 = 1
            r4 = 0
            if (r0 != 0) goto L1c
            r0 = r3
            goto L1d
        L1c:
            r0 = r4
        L1d:
            if (r1 != 0) goto L21
            r5 = r3
            goto L22
        L21:
            r5 = r4
        L22:
            if (r0 == r5) goto L2f
            r9.disposeInteractions()
            r0 = r7
            androidx.compose.ui.node.SemanticsModifierNode r0 = (androidx.compose.ui.node.SemanticsModifierNode) r0
            androidx.compose.ui.node.SemanticsModifierNodeKt.invalidateSemantics(r0)
            r0 = r3
            goto L30
        L2f:
            r0 = r4
        L30:
            r7.onLongClick = r1
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r7.onDoubleClick
            if (r1 != 0) goto L38
            r1 = r3
            goto L39
        L38:
            r1 = r4
        L39:
            if (r2 != 0) goto L3c
            r4 = r3
        L3c:
            if (r1 == r4) goto L3f
            r0 = r3
        L3f:
            r7.onDoubleClick = r2
            boolean r1 = r9.getEnabled()
            r4 = r16
            if (r1 == r4) goto L4b
            r8 = r3
            goto L4c
        L4b:
            r8 = r0
        L4c:
            r0 = r9
            r1 = r14
            r2 = r15
            r3 = r16
            r4 = r17
            r5 = r18
            r6 = r10
            r0.m211updateCommonQzZPfjk(r1, r2, r3, r4, r5, r6)
            if (r8 == 0) goto L5e
            r9.resetPointerInputHandler()
        L5e:
            return
    }
}
