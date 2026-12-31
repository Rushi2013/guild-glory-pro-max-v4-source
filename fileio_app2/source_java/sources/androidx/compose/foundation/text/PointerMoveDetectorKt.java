package androidx.compose.foundation.text;
/* compiled from: PointerMoveDetector.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a0\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006H\u0080@¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"detectMoves", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;", "pointerEventPass", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "onMove", "Lkotlin/Function1;", "Landroidx/compose/ui/geometry/Offset;", "(Landroidx/compose/ui/input/pointer/PointerInputScope;Landroidx/compose/ui/input/pointer/PointerEventPass;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PointerMoveDetectorKt {
    public static final java.lang.Object detectMoves(androidx.compose.ui.input.pointer.PointerInputScope r2, androidx.compose.ui.input.pointer.PointerEventPass r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, kotlin.Unit> r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            androidx.compose.foundation.text.PointerMoveDetectorKt$detectMoves$2 r0 = new androidx.compose.foundation.text.PointerMoveDetectorKt$detectMoves$2
            r1 = 0
            r0.<init>(r2, r3, r4, r1)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            java.lang.Object r2 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r5)
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r2 != r3) goto L13
            return r2
        L13:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
    }

    public static /* synthetic */ java.lang.Object detectMoves$default(androidx.compose.ui.input.pointer.PointerInputScope r0, androidx.compose.ui.input.pointer.PointerEventPass r1, kotlin.jvm.functions.Function1 r2, kotlin.coroutines.Continuation r3, int r4, java.lang.Object r5) {
            r4 = r4 & 1
            if (r4 == 0) goto L6
            androidx.compose.ui.input.pointer.PointerEventPass r1 = androidx.compose.ui.input.pointer.PointerEventPass.Initial
        L6:
            java.lang.Object r0 = detectMoves(r0, r1, r2, r3)
            return r0
    }
}
