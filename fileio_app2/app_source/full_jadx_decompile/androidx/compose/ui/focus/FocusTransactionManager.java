package androidx.compose.ui.focus;
/* compiled from: FocusTransactionManager.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0013\u001a\u00020\u0006H\u0002J\b\u0010\u0014\u001a\u00020\u0006H\u0002J\b\u0010\u0015\u001a\u00020\u0006H\u0002J4\u0010\u0016\u001a\u0002H\u0017\"\u0004\b\u0000\u0010\u00172\u0010\b\n\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H\u00170\u0005H\u0086\b¢\u0006\u0002\u0010\u001aJ4\u0010\u001b\u001a\u0002H\u0017\"\u0004\b\u0000\u0010\u00172\u0010\b\n\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H\u00170\u0005H\u0086\b¢\u0006\u0002\u0010\u001aR\u001a\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u000e\u001a\u0004\u0018\u00010\f*\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/focus/FocusTransactionManager;", "", "()V", "cancellationListener", "Landroidx/compose/runtime/collection/MutableVector;", "Lkotlin/Function0;", "", "ongoingTransaction", "", "states", "Landroidx/collection/MutableScatterMap;", "Landroidx/compose/ui/focus/FocusTargetNode;", "Landroidx/compose/ui/focus/FocusStateImpl;", "value", "uncommittedFocusState", "getUncommittedFocusState", "(Landroidx/compose/ui/focus/FocusTargetNode;)Landroidx/compose/ui/focus/FocusStateImpl;", "setUncommittedFocusState", "(Landroidx/compose/ui/focus/FocusTargetNode;Landroidx/compose/ui/focus/FocusStateImpl;)V", "beginTransaction", "cancelTransaction", "commitTransaction", "withExistingTransaction", "T", "onCancelled", "block", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "withNewTransaction", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FocusTransactionManager {
    public static final int $stable = 8;
    private final androidx.compose.runtime.collection.MutableVector<kotlin.jvm.functions.Function0<kotlin.Unit>> cancellationListener;
    private boolean ongoingTransaction;
    private final androidx.collection.MutableScatterMap<androidx.compose.ui.focus.FocusTargetNode, androidx.compose.ui.focus.FocusStateImpl> states;

    static {
            return
    }

    public FocusTransactionManager() {
            r3 = this;
            r3.<init>()
            androidx.collection.MutableScatterMap r0 = androidx.collection.ScatterMapKt.mutableScatterMapOf()
            r3.states = r0
            androidx.compose.runtime.collection.MutableVector r0 = new androidx.compose.runtime.collection.MutableVector
            r1 = 16
            kotlin.jvm.functions.Function0[] r1 = new kotlin.jvm.functions.Function0[r1]
            r2 = 0
            r0.<init>(r1, r2)
            r3.cancellationListener = r0
            return
    }

    public static final /* synthetic */ void access$beginTransaction(androidx.compose.ui.focus.FocusTransactionManager r0) {
            r0.beginTransaction()
            return
    }

    public static final /* synthetic */ void access$cancelTransaction(androidx.compose.ui.focus.FocusTransactionManager r0) {
            r0.cancelTransaction()
            return
    }

    public static final /* synthetic */ void access$commitTransaction(androidx.compose.ui.focus.FocusTransactionManager r0) {
            r0.commitTransaction()
            return
    }

    public static final /* synthetic */ androidx.compose.runtime.collection.MutableVector access$getCancellationListener$p(androidx.compose.ui.focus.FocusTransactionManager r0) {
            androidx.compose.runtime.collection.MutableVector<kotlin.jvm.functions.Function0<kotlin.Unit>> r0 = r0.cancellationListener
            return r0
    }

    public static final /* synthetic */ boolean access$getOngoingTransaction$p(androidx.compose.ui.focus.FocusTransactionManager r0) {
            boolean r0 = r0.ongoingTransaction
            return r0
    }

    private final void beginTransaction() {
            r1 = this;
            r0 = 1
            r1.ongoingTransaction = r0
            return
    }

    private final void cancelTransaction() {
            r4 = this;
            androidx.collection.MutableScatterMap<androidx.compose.ui.focus.FocusTargetNode, androidx.compose.ui.focus.FocusStateImpl> r0 = r4.states
            r0.clear()
            r0 = 0
            r4.ongoingTransaction = r0
            androidx.compose.runtime.collection.MutableVector<kotlin.jvm.functions.Function0<kotlin.Unit>> r1 = r4.cancellationListener
            int r2 = r1.getSize()
            if (r2 <= 0) goto L1f
            java.lang.Object[] r1 = r1.getContent()
        L14:
            r3 = r1[r0]
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            r3.invoke()
            int r0 = r0 + 1
            if (r0 < r2) goto L14
        L1f:
            androidx.compose.runtime.collection.MutableVector<kotlin.jvm.functions.Function0<kotlin.Unit>> r0 = r4.cancellationListener
            r0.clear()
            return
    }

    private final void commitTransaction() {
            r14 = this;
            androidx.collection.MutableScatterMap<androidx.compose.ui.focus.FocusTargetNode, androidx.compose.ui.focus.FocusStateImpl> r0 = r14.states
            androidx.collection.ScatterMap r0 = (androidx.collection.ScatterMap) r0
            java.lang.Object[] r1 = r0.keys
            long[] r0 = r0.metadata
            int r2 = r0.length
            int r2 = r2 + (-2)
            r3 = 0
            if (r2 < 0) goto L49
            r4 = r3
        Lf:
            r5 = r0[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L44
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L29:
            if (r9 >= r7) goto L42
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L3e
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            androidx.compose.ui.focus.FocusTargetNode r10 = (androidx.compose.ui.focus.FocusTargetNode) r10
            r10.commitFocusState$ui_release()
        L3e:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L29
        L42:
            if (r7 != r8) goto L49
        L44:
            if (r4 == r2) goto L49
            int r4 = r4 + 1
            goto Lf
        L49:
            androidx.collection.MutableScatterMap<androidx.compose.ui.focus.FocusTargetNode, androidx.compose.ui.focus.FocusStateImpl> r0 = r14.states
            r0.clear()
            r14.ongoingTransaction = r3
            androidx.compose.runtime.collection.MutableVector<kotlin.jvm.functions.Function0<kotlin.Unit>> r0 = r14.cancellationListener
            r0.clear()
            return
    }

    public static /* synthetic */ java.lang.Object withExistingTransaction$default(androidx.compose.ui.focus.FocusTransactionManager r0, kotlin.jvm.functions.Function0 r1, kotlin.jvm.functions.Function0 r2, int r3, java.lang.Object r4) {
            r4 = 1
            r3 = r3 & r4
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            if (r1 == 0) goto Le
            androidx.compose.runtime.collection.MutableVector r3 = access$getCancellationListener$p(r0)
            r3.add(r1)
        Le:
            boolean r1 = access$getOngoingTransaction$p(r0)
            if (r1 == 0) goto L19
            java.lang.Object r0 = r2.invoke()
            goto L2a
        L19:
            access$beginTransaction(r0)     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r1 = r2.invoke()     // Catch: java.lang.Throwable -> L2b
            kotlin.jvm.internal.InlineMarker.finallyStart(r4)
            access$commitTransaction(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r4)
            r0 = r1
        L2a:
            return r0
        L2b:
            r1 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r4)
            access$commitTransaction(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r4)
            throw r1
    }

    public static /* synthetic */ java.lang.Object withNewTransaction$default(androidx.compose.ui.focus.FocusTransactionManager r0, kotlin.jvm.functions.Function0 r1, kotlin.jvm.functions.Function0 r2, int r3, java.lang.Object r4) {
            r4 = 1
            r3 = r3 & r4
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            boolean r3 = access$getOngoingTransaction$p(r0)     // Catch: java.lang.Throwable -> L28
            if (r3 == 0) goto Le
            access$cancelTransaction(r0)     // Catch: java.lang.Throwable -> L28
        Le:
            access$beginTransaction(r0)     // Catch: java.lang.Throwable -> L28
            if (r1 == 0) goto L1a
            androidx.compose.runtime.collection.MutableVector r3 = access$getCancellationListener$p(r0)     // Catch: java.lang.Throwable -> L28
            r3.add(r1)     // Catch: java.lang.Throwable -> L28
        L1a:
            java.lang.Object r1 = r2.invoke()     // Catch: java.lang.Throwable -> L28
            kotlin.jvm.internal.InlineMarker.finallyStart(r4)
            access$commitTransaction(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r4)
            return r1
        L28:
            r1 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r4)
            access$commitTransaction(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r4)
            throw r1
    }

    public final androidx.compose.ui.focus.FocusStateImpl getUncommittedFocusState(androidx.compose.ui.focus.FocusTargetNode r2) {
            r1 = this;
            androidx.collection.MutableScatterMap<androidx.compose.ui.focus.FocusTargetNode, androidx.compose.ui.focus.FocusStateImpl> r0 = r1.states
            java.lang.Object r2 = r0.get(r2)
            androidx.compose.ui.focus.FocusStateImpl r2 = (androidx.compose.ui.focus.FocusStateImpl) r2
            return r2
    }

    public final void setUncommittedFocusState(androidx.compose.ui.focus.FocusTargetNode r2, androidx.compose.ui.focus.FocusStateImpl r3) {
            r1 = this;
            androidx.collection.MutableScatterMap<androidx.compose.ui.focus.FocusTargetNode, androidx.compose.ui.focus.FocusStateImpl> r0 = r1.states
            if (r3 == 0) goto L8
            r0.set(r2, r3)
            return
        L8:
            java.lang.String r2 = "requires a non-null focus state"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateExceptionForNullCheck(r2)
            kotlin.KotlinNothingValueException r2 = new kotlin.KotlinNothingValueException
            r2.<init>()
            throw r2
    }

    public final <T> T withExistingTransaction(kotlin.jvm.functions.Function0<kotlin.Unit> r2, kotlin.jvm.functions.Function0<? extends T> r3) {
            r1 = this;
            if (r2 == 0) goto L9
            androidx.compose.runtime.collection.MutableVector r0 = access$getCancellationListener$p(r1)
            r0.add(r2)
        L9:
            boolean r2 = access$getOngoingTransaction$p(r1)
            if (r2 == 0) goto L14
            java.lang.Object r2 = r3.invoke()
            goto L26
        L14:
            r2 = 1
            access$beginTransaction(r1)     // Catch: java.lang.Throwable -> L27
            java.lang.Object r3 = r3.invoke()     // Catch: java.lang.Throwable -> L27
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            access$commitTransaction(r1)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            r2 = r3
        L26:
            return r2
        L27:
            r3 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            access$commitTransaction(r1)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            throw r3
    }

    public final <T> T withNewTransaction(kotlin.jvm.functions.Function0<kotlin.Unit> r3, kotlin.jvm.functions.Function0<? extends T> r4) {
            r2 = this;
            r0 = 1
            boolean r1 = access$getOngoingTransaction$p(r2)     // Catch: java.lang.Throwable -> L24
            if (r1 == 0) goto La
            access$cancelTransaction(r2)     // Catch: java.lang.Throwable -> L24
        La:
            access$beginTransaction(r2)     // Catch: java.lang.Throwable -> L24
            if (r3 == 0) goto L16
            androidx.compose.runtime.collection.MutableVector r1 = access$getCancellationListener$p(r2)     // Catch: java.lang.Throwable -> L24
            r1.add(r3)     // Catch: java.lang.Throwable -> L24
        L16:
            java.lang.Object r3 = r4.invoke()     // Catch: java.lang.Throwable -> L24
            kotlin.jvm.internal.InlineMarker.finallyStart(r0)
            access$commitTransaction(r2)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r0)
            return r3
        L24:
            r3 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r0)
            access$commitTransaction(r2)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r0)
            throw r3
    }
}
