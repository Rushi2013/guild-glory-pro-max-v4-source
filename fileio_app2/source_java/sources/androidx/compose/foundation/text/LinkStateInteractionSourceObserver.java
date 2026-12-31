package androidx.compose.foundation.text;
/* compiled from: LinkStateInteractionSourceObserver.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\t\u0010\u000bR\u0011\u0010\f\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\r\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000b¨\u0006\u0013"}, d2 = {"Landroidx/compose/foundation/text/LinkStateInteractionSourceObserver;", "", "()V", "Focused", "", "Hovered", "Pressed", "interactionState", "Landroidx/compose/runtime/MutableIntState;", "isFocused", "", "()Z", "isHovered", "isPressed", "collectInteractionsForLinks", "", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "(Landroidx/compose/foundation/interaction/InteractionSource;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LinkStateInteractionSourceObserver {
    public static final int $stable = 0;
    private final int Focused;
    private final int Hovered;
    private final int Pressed;
    private final androidx.compose.runtime.MutableIntState interactionState;

    static {
            return
    }

    public LinkStateInteractionSourceObserver() {
            r1 = this;
            r1.<init>()
            r0 = 1
            r1.Focused = r0
            r0 = 2
            r1.Hovered = r0
            r0 = 4
            r1.Pressed = r0
            r0 = 0
            androidx.compose.runtime.MutableIntState r0 = androidx.compose.runtime.SnapshotIntStateKt.mutableIntStateOf(r0)
            r1.interactionState = r0
            return
    }

    public static final /* synthetic */ int access$getFocused$p(androidx.compose.foundation.text.LinkStateInteractionSourceObserver r0) {
            int r0 = r0.Focused
            return r0
    }

    public static final /* synthetic */ int access$getHovered$p(androidx.compose.foundation.text.LinkStateInteractionSourceObserver r0) {
            int r0 = r0.Hovered
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.MutableIntState access$getInteractionState$p(androidx.compose.foundation.text.LinkStateInteractionSourceObserver r0) {
            androidx.compose.runtime.MutableIntState r0 = r0.interactionState
            return r0
    }

    public static final /* synthetic */ int access$getPressed$p(androidx.compose.foundation.text.LinkStateInteractionSourceObserver r0) {
            int r0 = r0.Pressed
            return r0
    }

    public final java.lang.Object collectInteractionsForLinks(androidx.compose.foundation.interaction.InteractionSource r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r4 = this;
            androidx.collection.MutableObjectList r0 = new androidx.collection.MutableObjectList
            r1 = 1
            r2 = 0
            r3 = 0
            r0.<init>(r3, r1, r2)
            kotlinx.coroutines.flow.Flow r5 = r5.getInteractions()
            androidx.compose.foundation.text.LinkStateInteractionSourceObserver$collectInteractionsForLinks$2 r1 = new androidx.compose.foundation.text.LinkStateInteractionSourceObserver$collectInteractionsForLinks$2
            r1.<init>(r0, r4)
            kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
            java.lang.Object r5 = r5.collect(r1, r6)
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r5 != r6) goto L1e
            return r5
        L1e:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
    }

    public final boolean isFocused() {
            r2 = this;
            androidx.compose.runtime.MutableIntState r0 = r2.interactionState
            int r0 = r0.getIntValue()
            int r1 = r2.Focused
            r0 = r0 & r1
            if (r0 == 0) goto Ld
            r0 = 1
            goto Le
        Ld:
            r0 = 0
        Le:
            return r0
    }

    public final boolean isHovered() {
            r2 = this;
            androidx.compose.runtime.MutableIntState r0 = r2.interactionState
            int r0 = r0.getIntValue()
            int r1 = r2.Hovered
            r0 = r0 & r1
            if (r0 == 0) goto Ld
            r0 = 1
            goto Le
        Ld:
            r0 = 0
        Le:
            return r0
    }

    public final boolean isPressed() {
            r2 = this;
            androidx.compose.runtime.MutableIntState r0 = r2.interactionState
            int r0 = r0.getIntValue()
            int r1 = r2.Pressed
            r0 = r0 & r1
            if (r0 == 0) goto Ld
            r0 = 1
            goto Le
        Ld:
            r0 = 0
        Le:
            return r0
    }
}
