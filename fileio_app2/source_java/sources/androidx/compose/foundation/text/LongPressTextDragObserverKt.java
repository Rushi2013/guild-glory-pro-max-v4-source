package androidx.compose.foundation.text;
/* compiled from: LongPressTextDragObserver.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0080@¢\u0006\u0002\u0010\u0005\u001a\u001a\u0010\u0006\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0080@¢\u0006\u0002\u0010\u0005\u001a\u001a\u0010\u0007\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0082@¢\u0006\u0002\u0010\u0005\u001a\u001a\u0010\b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0082@¢\u0006\u0002\u0010\u0005¨\u0006\t"}, d2 = {"detectDownAndDragGesturesWithObserver", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;", "observer", "Landroidx/compose/foundation/text/TextDragObserver;", "(Landroidx/compose/ui/input/pointer/PointerInputScope;Landroidx/compose/foundation/text/TextDragObserver;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "detectDragGesturesAfterLongPressWithObserver", "detectDragGesturesWithObserver", "detectPreDragGesturesWithObserver", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LongPressTextDragObserverKt {
    public static final /* synthetic */ java.lang.Object access$detectDragGesturesWithObserver(androidx.compose.ui.input.pointer.PointerInputScope r0, androidx.compose.foundation.text.TextDragObserver r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = detectDragGesturesWithObserver(r0, r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$detectPreDragGesturesWithObserver(androidx.compose.ui.input.pointer.PointerInputScope r0, androidx.compose.foundation.text.TextDragObserver r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = detectPreDragGesturesWithObserver(r0, r1, r2)
            return r0
    }

    public static final java.lang.Object detectDownAndDragGesturesWithObserver(androidx.compose.ui.input.pointer.PointerInputScope r2, androidx.compose.foundation.text.TextDragObserver r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDownAndDragGesturesWithObserver$2 r0 = new androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDownAndDragGesturesWithObserver$2
            r1 = 0
            r0.<init>(r2, r3, r1)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            java.lang.Object r2 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r4)
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r2 != r3) goto L13
            return r2
        L13:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
    }

    public static final java.lang.Object detectDragGesturesAfterLongPressWithObserver(androidx.compose.ui.input.pointer.PointerInputScope r7, androidx.compose.foundation.text.TextDragObserver r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
            androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDragGesturesAfterLongPressWithObserver$2 r0 = new androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDragGesturesAfterLongPressWithObserver$2
            r0.<init>(r8)
            r2 = r0
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDragGesturesAfterLongPressWithObserver$3 r0 = new androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDragGesturesAfterLongPressWithObserver$3
            r0.<init>(r8)
            r3 = r0
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDragGesturesAfterLongPressWithObserver$4 r0 = new androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDragGesturesAfterLongPressWithObserver$4
            r0.<init>(r8)
            r4 = r0
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDragGesturesAfterLongPressWithObserver$5 r0 = new androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDragGesturesAfterLongPressWithObserver$5
            r0.<init>(r8)
            r5 = r0
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r1 = r7
            r6 = r9
            java.lang.Object r7 = androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGesturesAfterLongPress(r1, r2, r3, r4, r5, r6)
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r7 != r8) goto L2d
            return r7
        L2d:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
    }

    private static final java.lang.Object detectDragGesturesWithObserver(androidx.compose.ui.input.pointer.PointerInputScope r7, androidx.compose.foundation.text.TextDragObserver r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
            androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDragGesturesWithObserver$2 r0 = new androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDragGesturesWithObserver$2
            r0.<init>(r8)
            r2 = r0
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDragGesturesWithObserver$3 r0 = new androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDragGesturesWithObserver$3
            r0.<init>(r8)
            r3 = r0
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDragGesturesWithObserver$4 r0 = new androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDragGesturesWithObserver$4
            r0.<init>(r8)
            r4 = r0
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDragGesturesWithObserver$5 r0 = new androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDragGesturesWithObserver$5
            r0.<init>(r8)
            r5 = r0
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r1 = r7
            r6 = r9
            java.lang.Object r7 = androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGestures(r1, r2, r3, r4, r5, r6)
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r7 != r8) goto L2d
            return r7
        L2d:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
    }

    private static final java.lang.Object detectPreDragGesturesWithObserver(androidx.compose.ui.input.pointer.PointerInputScope r2, androidx.compose.foundation.text.TextDragObserver r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            androidx.compose.foundation.text.LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2 r0 = new androidx.compose.foundation.text.LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2
            r1 = 0
            r0.<init>(r3, r1)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            java.lang.Object r2 = androidx.compose.foundation.gestures.ForEachGestureKt.awaitEachGesture(r2, r0, r4)
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r2 != r3) goto L13
            return r2
        L13:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
    }
}
