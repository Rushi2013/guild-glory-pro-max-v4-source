package androidx.compose.foundation.text.input.internal.selection;
/* compiled from: PressDownGesture.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a,\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006H\u0080@¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"detectPressDownGesture", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;", "onDown", "Landroidx/compose/foundation/text/input/internal/selection/TapOnPosition;", "onUp", "Lkotlin/Function0;", "(Landroidx/compose/ui/input/pointer/PointerInputScope;Landroidx/compose/foundation/text/input/internal/selection/TapOnPosition;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PressDownGestureKt {
    public static final java.lang.Object detectPressDownGesture(androidx.compose.ui.input.pointer.PointerInputScope r2, androidx.compose.foundation.text.input.internal.selection.TapOnPosition r3, kotlin.jvm.functions.Function0<kotlin.Unit> r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            androidx.compose.foundation.text.input.internal.selection.PressDownGestureKt$detectPressDownGesture$2 r0 = new androidx.compose.foundation.text.input.internal.selection.PressDownGestureKt$detectPressDownGesture$2
            r1 = 0
            r0.<init>(r3, r4, r1)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            java.lang.Object r2 = androidx.compose.foundation.gestures.ForEachGestureKt.awaitEachGesture(r2, r0, r5)
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r2 != r3) goto L13
            return r2
        L13:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
    }

    public static /* synthetic */ java.lang.Object detectPressDownGesture$default(androidx.compose.ui.input.pointer.PointerInputScope r0, androidx.compose.foundation.text.input.internal.selection.TapOnPosition r1, kotlin.jvm.functions.Function0 r2, kotlin.coroutines.Continuation r3, int r4, java.lang.Object r5) {
            r4 = r4 & 2
            if (r4 == 0) goto L5
            r2 = 0
        L5:
            java.lang.Object r0 = detectPressDownGesture(r0, r1, r2, r3)
            return r0
    }
}
