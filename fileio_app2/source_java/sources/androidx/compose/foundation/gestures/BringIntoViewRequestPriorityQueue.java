package androidx.compose.foundation.gestures;
/* compiled from: BringIntoViewRequestPriorityQueue.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005J9\u0010\u0011\u001a\u00020\u000b2#\u0010\u0012\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0014¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u000b0\u0013H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J\u0006\u0010\u0018\u001a\u00020\u000fJ\u0006\u0010\u0019\u001a\u00020\u000bJ9\u0010\u001a\u001a\u00020\u000b2#\u0010\u0012\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0014¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u000f0\u0013H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u001b"}, d2 = {"Landroidx/compose/foundation/gestures/BringIntoViewRequestPriorityQueue;", "", "()V", "requests", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/foundation/gestures/ContentInViewNode$Request;", "size", "", "getSize", "()I", "cancelAndRemoveAll", "", "cause", "", "enqueue", "", "request", "forEachFromSmallest", "block", "Lkotlin/Function1;", "Landroidx/compose/ui/geometry/Rect;", "Lkotlin/ParameterName;", "name", "bounds", "isEmpty", "resumeAndRemoveAll", "resumeAndRemoveWhile", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BringIntoViewRequestPriorityQueue {
    public static final int $stable = 0;
    private final androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.gestures.ContentInViewNode.Request> requests;

    static {
            int r0 = androidx.compose.runtime.collection.MutableVector.$stable
            androidx.compose.foundation.gestures.BringIntoViewRequestPriorityQueue.$stable = r0
            return
    }

    public BringIntoViewRequestPriorityQueue() {
            r3 = this;
            r3.<init>()
            androidx.compose.runtime.collection.MutableVector r0 = new androidx.compose.runtime.collection.MutableVector
            r1 = 16
            androidx.compose.foundation.gestures.ContentInViewNode$Request[] r1 = new androidx.compose.foundation.gestures.ContentInViewNode.Request[r1]
            r2 = 0
            r0.<init>(r1, r2)
            r3.requests = r0
            return
    }

    public static final /* synthetic */ androidx.compose.runtime.collection.MutableVector access$getRequests$p(androidx.compose.foundation.gestures.BringIntoViewRequestPriorityQueue r0) {
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.gestures.ContentInViewNode$Request> r0 = r0.requests
            return r0
    }

    public final void cancelAndRemoveAll(java.lang.Throwable r7) {
            r6 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.gestures.ContentInViewNode$Request> r0 = r6.requests
            int r1 = r0.getSize()
            kotlinx.coroutines.CancellableContinuation[] r2 = new kotlinx.coroutines.CancellableContinuation[r1]
            r3 = 0
            r4 = r3
        La:
            if (r4 >= r1) goto L1d
            java.lang.Object[] r5 = r0.getContent()
            r5 = r5[r4]
            androidx.compose.foundation.gestures.ContentInViewNode$Request r5 = (androidx.compose.foundation.gestures.ContentInViewNode.Request) r5
            kotlinx.coroutines.CancellableContinuation r5 = r5.getContinuation()
            r2[r4] = r5
            int r4 = r4 + 1
            goto La
        L1d:
            if (r3 >= r1) goto L27
            r0 = r2[r3]
            r0.cancel(r7)
            int r3 = r3 + 1
            goto L1d
        L27:
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.gestures.ContentInViewNode$Request> r7 = r6.requests
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L30
            return
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "uncancelled requests present"
            java.lang.String r0 = r0.toString()
            r7.<init>(r0)
            throw r7
    }

    public final boolean enqueue(androidx.compose.foundation.gestures.ContentInViewNode.Request r10) {
            r9 = this;
            kotlin.jvm.functions.Function0 r0 = r10.getCurrentBounds()
            java.lang.Object r0 = r0.invoke()
            androidx.compose.ui.geometry.Rect r0 = (androidx.compose.ui.geometry.Rect) r0
            r1 = 0
            if (r0 != 0) goto L22
            r0 = r9
            androidx.compose.foundation.gestures.BringIntoViewRequestPriorityQueue r0 = (androidx.compose.foundation.gestures.BringIntoViewRequestPriorityQueue) r0
            kotlinx.coroutines.CancellableContinuation r10 = r10.getContinuation()
            kotlin.coroutines.Continuation r10 = (kotlin.coroutines.Continuation) r10
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            java.lang.Object r0 = kotlin.Result.m6622constructorimpl(r0)
            r10.resumeWith(r0)
            return r1
        L22:
            kotlinx.coroutines.CancellableContinuation r2 = r10.getContinuation()
            androidx.compose.foundation.gestures.BringIntoViewRequestPriorityQueue$enqueue$1 r3 = new androidx.compose.foundation.gestures.BringIntoViewRequestPriorityQueue$enqueue$1
            r3.<init>(r9, r10)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r2.invokeOnCancellation(r3)
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.gestures.ContentInViewNode$Request> r2 = r9.requests
            kotlin.ranges.IntRange r3 = new kotlin.ranges.IntRange
            int r2 = r2.getSize()
            r4 = 1
            int r2 = r2 - r4
            r3.<init>(r1, r2)
            int r2 = r3.getFirst()
            int r3 = r3.getLast()
            if (r2 > r3) goto La3
        L47:
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.gestures.ContentInViewNode$Request> r5 = r9.requests
            java.lang.Object[] r5 = r5.getContent()
            r5 = r5[r3]
            androidx.compose.foundation.gestures.ContentInViewNode$Request r5 = (androidx.compose.foundation.gestures.ContentInViewNode.Request) r5
            kotlin.jvm.functions.Function0 r5 = r5.getCurrentBounds()
            java.lang.Object r5 = r5.invoke()
            androidx.compose.ui.geometry.Rect r5 = (androidx.compose.ui.geometry.Rect) r5
            if (r5 != 0) goto L5e
            goto L9e
        L5e:
            androidx.compose.ui.geometry.Rect r6 = r0.intersect(r5)
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r7 == 0) goto L6f
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.gestures.ContentInViewNode$Request> r0 = r9.requests
            int r3 = r3 + r4
            r0.add(r3, r10)
            return r4
        L6f:
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r5)
            if (r5 != 0) goto L9e
            java.util.concurrent.CancellationException r5 = new java.util.concurrent.CancellationException
            java.lang.String r6 = "bringIntoView call interrupted by a newer, non-overlapping call"
            r5.<init>(r6)
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.gestures.ContentInViewNode$Request> r6 = r9.requests
            int r6 = r6.getSize()
            int r6 = r6 - r4
            if (r6 > r3) goto L9e
        L85:
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.gestures.ContentInViewNode$Request> r7 = r9.requests
            java.lang.Object[] r7 = r7.getContent()
            r7 = r7[r3]
            androidx.compose.foundation.gestures.ContentInViewNode$Request r7 = (androidx.compose.foundation.gestures.ContentInViewNode.Request) r7
            kotlinx.coroutines.CancellableContinuation r7 = r7.getContinuation()
            r8 = r5
            java.lang.Throwable r8 = (java.lang.Throwable) r8
            r7.cancel(r8)
            if (r6 == r3) goto L9e
            int r6 = r6 + 1
            goto L85
        L9e:
            if (r3 == r2) goto La3
            int r3 = r3 + (-1)
            goto L47
        La3:
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.gestures.ContentInViewNode$Request> r0 = r9.requests
            r0.add(r1, r10)
            return r4
    }

    public final void forEachFromSmallest(kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Rect, kotlin.Unit> r4) {
            r3 = this;
            androidx.compose.runtime.collection.MutableVector r0 = access$getRequests$p(r3)
            int r1 = r0.getSize()
            if (r1 <= 0) goto L23
            int r1 = r1 + (-1)
            java.lang.Object[] r0 = r0.getContent()
        L10:
            r2 = r0[r1]
            androidx.compose.foundation.gestures.ContentInViewNode$Request r2 = (androidx.compose.foundation.gestures.ContentInViewNode.Request) r2
            kotlin.jvm.functions.Function0 r2 = r2.getCurrentBounds()
            java.lang.Object r2 = r2.invoke()
            r4.invoke(r2)
            int r1 = r1 + (-1)
            if (r1 >= 0) goto L10
        L23:
            return
    }

    public final int getSize() {
            r1 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.gestures.ContentInViewNode$Request> r0 = r1.requests
            int r0 = r0.getSize()
            return r0
    }

    public final boolean isEmpty() {
            r1 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.gestures.ContentInViewNode$Request> r0 = r1.requests
            boolean r0 = r0.isEmpty()
            return r0
    }

    public final void resumeAndRemoveAll() {
            r5 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.gestures.ContentInViewNode$Request> r0 = r5.requests
            kotlin.ranges.IntRange r1 = new kotlin.ranges.IntRange
            int r0 = r0.getSize()
            int r0 = r0 + (-1)
            r2 = 0
            r1.<init>(r2, r0)
            int r0 = r1.getFirst()
            int r1 = r1.getLast()
            if (r0 > r1) goto L38
        L18:
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.gestures.ContentInViewNode$Request> r2 = r5.requests
            java.lang.Object[] r2 = r2.getContent()
            r2 = r2[r0]
            androidx.compose.foundation.gestures.ContentInViewNode$Request r2 = (androidx.compose.foundation.gestures.ContentInViewNode.Request) r2
            kotlinx.coroutines.CancellableContinuation r2 = r2.getContinuation()
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            kotlin.Result$Companion r4 = kotlin.Result.Companion
            java.lang.Object r3 = kotlin.Result.m6622constructorimpl(r3)
            r2.resumeWith(r3)
            if (r0 == r1) goto L38
            int r0 = r0 + 1
            goto L18
        L38:
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.gestures.ContentInViewNode$Request> r0 = r5.requests
            r0.clear()
            return
    }

    public final void resumeAndRemoveWhile(kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Rect, java.lang.Boolean> r4) {
            r3 = this;
        L0:
            androidx.compose.runtime.collection.MutableVector r0 = access$getRequests$p(r3)
            boolean r0 = r0.isNotEmpty()
            if (r0 == 0) goto L4e
            androidx.compose.runtime.collection.MutableVector r0 = access$getRequests$p(r3)
            java.lang.Object r0 = r0.last()
            androidx.compose.foundation.gestures.ContentInViewNode$Request r0 = (androidx.compose.foundation.gestures.ContentInViewNode.Request) r0
            kotlin.jvm.functions.Function0 r0 = r0.getCurrentBounds()
            java.lang.Object r0 = r0.invoke()
            java.lang.Object r0 = r4.invoke(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L4e
            androidx.compose.runtime.collection.MutableVector r0 = access$getRequests$p(r3)
            androidx.compose.runtime.collection.MutableVector r1 = access$getRequests$p(r3)
            int r1 = r1.getSize()
            int r1 = r1 + (-1)
            java.lang.Object r0 = r0.removeAt(r1)
            androidx.compose.foundation.gestures.ContentInViewNode$Request r0 = (androidx.compose.foundation.gestures.ContentInViewNode.Request) r0
            kotlinx.coroutines.CancellableContinuation r0 = r0.getContinuation()
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r1 = kotlin.Result.m6622constructorimpl(r1)
            r0.resumeWith(r1)
            goto L0
        L4e:
            return
    }
}
