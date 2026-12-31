package androidx.compose.foundation;
/* compiled from: Clickable.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\u0010\u000fJL\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rø\u0001\u0000¢\u0006\u0002\b\u0011J\u0012\u0010\u0012\u001a\u00020\u000e*\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0014\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/ClickableNode;", "Landroidx/compose/foundation/AbstractClickableNode;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "indicationNodeFactory", "Landroidx/compose/foundation/IndicationNodeFactory;", "enabled", "", "onClickLabel", "", "role", "Landroidx/compose/ui/semantics/Role;", "onClick", "Lkotlin/Function0;", "", "(Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/IndicationNodeFactory;ZLjava/lang/String;Landroidx/compose/ui/semantics/Role;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "update", "update-QzZPfjk", "clickPointerInput", "Landroidx/compose/ui/input/pointer/PointerInputScope;", "(Landroidx/compose/ui/input/pointer/PointerInputScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public class ClickableNode extends androidx.compose.foundation.AbstractClickableNode {
    public static final int $stable = 0;

    static {
            return
    }

    private ClickableNode(androidx.compose.foundation.interaction.MutableInteractionSource r9, androidx.compose.foundation.IndicationNodeFactory r10, boolean r11, java.lang.String r12, androidx.compose.ui.semantics.Role r13, kotlin.jvm.functions.Function0<kotlin.Unit> r14) {
            r8 = this;
            r7 = 0
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public /* synthetic */ ClickableNode(androidx.compose.foundation.interaction.MutableInteractionSource r1, androidx.compose.foundation.IndicationNodeFactory r2, boolean r3, java.lang.String r4, androidx.compose.ui.semantics.Role r5, kotlin.jvm.functions.Function0 r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    static /* synthetic */ java.lang.Object clickPointerInput$suspendImpl(androidx.compose.foundation.ClickableNode r2, androidx.compose.ui.input.pointer.PointerInputScope r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            androidx.compose.foundation.ClickableNode$clickPointerInput$2 r0 = new androidx.compose.foundation.ClickableNode$clickPointerInput$2
            r1 = 0
            r0.<init>(r2, r1)
            kotlin.jvm.functions.Function3 r0 = (kotlin.jvm.functions.Function3) r0
            androidx.compose.foundation.ClickableNode$clickPointerInput$3 r1 = new androidx.compose.foundation.ClickableNode$clickPointerInput$3
            r1.<init>(r2)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            java.lang.Object r2 = androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapAndPress(r3, r0, r1, r4)
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r2 != r3) goto L1a
            return r2
        L1a:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
    }

    @Override // androidx.compose.foundation.AbstractClickableNode
    public java.lang.Object clickPointerInput(androidx.compose.ui.input.pointer.PointerInputScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            java.lang.Object r1 = clickPointerInput$suspendImpl(r0, r1, r2)
            return r1
    }

    /* renamed from: update-QzZPfjk  reason: not valid java name */
    public final void m277updateQzZPfjk(androidx.compose.foundation.interaction.MutableInteractionSource r1, androidx.compose.foundation.IndicationNodeFactory r2, boolean r3, java.lang.String r4, androidx.compose.ui.semantics.Role r5, kotlin.jvm.functions.Function0<kotlin.Unit> r6) {
            r0 = this;
            r0.m211updateCommonQzZPfjk(r1, r2, r3, r4, r5, r6)
            return
    }
}
