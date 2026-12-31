package androidx.compose.ui.input.nestedscroll;
/* compiled from: NestedScrollNode.kt */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001bH\u0016J#\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001eH\u0096@ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J*\u0010#\u001a\u00020$2\u0006\u0010\u001f\u001a\u00020$2\u0006\u0010 \u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0016ø\u0001\u0000¢\u0006\u0004\b'\u0010(J\u001b\u0010)\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001eH\u0096@ø\u0001\u0000¢\u0006\u0004\b*\u0010+J\"\u0010,\u001a\u00020$2\u0006\u0010 \u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0016ø\u0001\u0000¢\u0006\u0004\b-\u0010.J\b\u0010/\u001a\u00020\u001bH\u0002J\u0012\u00100\u001a\u00020\u001b2\b\u00101\u001a\u0004\u0018\u00010\u0006H\u0002J\b\u00102\u001a\u00020\u001bH\u0002J\u001f\u00103\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0002\b4R\u001a\u0010\u0004\u001a\u00020\u0002X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\tR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u00020\u0017X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00065"}, d2 = {"Landroidx/compose/ui/input/nestedscroll/NestedScrollNode;", "Landroidx/compose/ui/node/TraversableNode;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "Landroidx/compose/ui/Modifier$Node;", "connection", "dispatcher", "Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;", "(Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;)V", "getConnection", "()Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "setConnection", "(Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;)V", "nestedCoroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "getNestedCoroutineScope", "()Lkotlinx/coroutines/CoroutineScope;", "parentConnection", "getParentConnection", "parentNestedScrollNode", "getParentNestedScrollNode$ui_release", "()Landroidx/compose/ui/input/nestedscroll/NestedScrollNode;", "resolvedDispatcher", "traverseKey", "", "getTraverseKey", "()Ljava/lang/Object;", "onAttach", "", "onDetach", "onPostFling", "Landroidx/compose/ui/unit/Velocity;", "consumed", "available", "onPostFling-RZ2iAVY", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPostScroll", "Landroidx/compose/ui/geometry/Offset;", "source", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "onPostScroll-DzOQY0M", "(JJI)J", "onPreFling", "onPreFling-QWom1Mo", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPreScroll", "onPreScroll-OzD1aCk", "(JI)J", "resetDispatcherFields", "updateDispatcher", "newDispatcher", "updateDispatcherFields", "updateNode", "updateNode$ui_release", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class NestedScrollNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.TraversableNode, androidx.compose.ui.input.nestedscroll.NestedScrollConnection {
    public static final int $stable = 8;
    private androidx.compose.ui.input.nestedscroll.NestedScrollConnection connection;
    private androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher resolvedDispatcher;
    private final java.lang.Object traverseKey;

    static {
            return
    }

    public NestedScrollNode(androidx.compose.ui.input.nestedscroll.NestedScrollConnection r1, androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r2) {
            r0 = this;
            r0.<init>()
            r0.connection = r1
            if (r2 != 0) goto Lc
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r2 = new androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher
            r2.<init>()
        Lc:
            r0.resolvedDispatcher = r2
            java.lang.String r1 = "androidx.compose.ui.input.nestedscroll.NestedScrollNode"
            r0.traverseKey = r1
            return
    }

    public static final /* synthetic */ kotlinx.coroutines.CoroutineScope access$getNestedCoroutineScope(androidx.compose.ui.input.nestedscroll.NestedScrollNode r0) {
            kotlinx.coroutines.CoroutineScope r0 = r0.getNestedCoroutineScope()
            return r0
    }

    private final kotlinx.coroutines.CoroutineScope getNestedCoroutineScope() {
            r2 = this;
            androidx.compose.ui.input.nestedscroll.NestedScrollNode r0 = r2.getParentNestedScrollNode$ui_release()
            if (r0 == 0) goto Lc
            kotlinx.coroutines.CoroutineScope r0 = r0.getNestedCoroutineScope()
            if (r0 != 0) goto L14
        Lc:
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r0 = r2.resolvedDispatcher
            kotlinx.coroutines.CoroutineScope r0 = r0.getScope$ui_release()
            if (r0 == 0) goto L15
        L14:
            return r0
        L15:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first."
            r0.<init>(r1)
            throw r0
    }

    private final androidx.compose.ui.input.nestedscroll.NestedScrollConnection getParentConnection() {
            r1 = this;
            boolean r0 = r1.isAttached()
            if (r0 == 0) goto Ld
            androidx.compose.ui.input.nestedscroll.NestedScrollNode r0 = r1.getParentNestedScrollNode$ui_release()
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r0 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) r0
            goto Le
        Ld:
            r0 = 0
        Le:
            return r0
    }

    private final void resetDispatcherFields() {
            r2 = this;
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r0 = r2.resolvedDispatcher
            androidx.compose.ui.input.nestedscroll.NestedScrollNode r0 = r0.getNestedScrollNode$ui_release()
            if (r0 != r2) goto Le
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r0 = r2.resolvedDispatcher
            r1 = 0
            r0.setNestedScrollNode$ui_release(r1)
        Le:
            return
    }

    private final void updateDispatcher(androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r2) {
            r1 = this;
            r1.resetDispatcherFields()
            if (r2 != 0) goto Ld
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r2 = new androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher
            r2.<init>()
            r1.resolvedDispatcher = r2
            goto L17
        Ld:
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r0 = r1.resolvedDispatcher
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L17
            r1.resolvedDispatcher = r2
        L17:
            boolean r2 = r1.isAttached()
            if (r2 == 0) goto L20
            r1.updateDispatcherFields()
        L20:
            return
    }

    private final void updateDispatcherFields() {
            r2 = this;
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r0 = r2.resolvedDispatcher
            r0.setNestedScrollNode$ui_release(r2)
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r0 = r2.resolvedDispatcher
            androidx.compose.ui.input.nestedscroll.NestedScrollNode$updateDispatcherFields$1 r1 = new androidx.compose.ui.input.nestedscroll.NestedScrollNode$updateDispatcherFields$1
            r1.<init>(r2)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r0.setCalculateNestedScrollScope$ui_release(r1)
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r0 = r2.resolvedDispatcher
            kotlinx.coroutines.CoroutineScope r1 = r2.getCoroutineScope()
            r0.setScope$ui_release(r1)
            return
    }

    public final androidx.compose.ui.input.nestedscroll.NestedScrollConnection getConnection() {
            r1 = this;
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r0 = r1.connection
            return r0
    }

    public final androidx.compose.ui.input.nestedscroll.NestedScrollNode getParentNestedScrollNode$ui_release() {
            r1 = this;
            boolean r0 = r1.isAttached()
            if (r0 == 0) goto L10
            r0 = r1
            androidx.compose.ui.node.TraversableNode r0 = (androidx.compose.ui.node.TraversableNode) r0
            androidx.compose.ui.node.TraversableNode r0 = androidx.compose.ui.node.TraversableNodeKt.findNearestAncestor(r0)
            androidx.compose.ui.input.nestedscroll.NestedScrollNode r0 = (androidx.compose.ui.input.nestedscroll.NestedScrollNode) r0
            goto L11
        L10:
            r0 = 0
        L11:
            return r0
    }

    @Override // androidx.compose.ui.node.TraversableNode
    public java.lang.Object getTraverseKey() {
            r1 = this;
            java.lang.Object r0 = r1.traverseKey
            return r0
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onAttach() {
            r0 = this;
            r0.updateDispatcherFields()
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onDetach() {
            r0 = this;
            r0.resetDispatcherFields()
            return
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostFling-RZ2iAVY */
    public java.lang.Object mo482onPostFlingRZ2iAVY(long r16, long r18, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> r20) {
            r15 = this;
            r0 = r15
            r1 = r20
            boolean r2 = r1 instanceof androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPostFling$1
            if (r2 == 0) goto L17
            r2 = r1
            androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPostFling$1 r2 = (androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPostFling$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 & r4
            if (r3 == 0) goto L17
            int r1 = r2.label
            int r1 = r1 - r4
            r2.label = r1
            goto L1c
        L17:
            androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPostFling$1 r2 = new androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPostFling$1
            r2.<init>(r15, r1)
        L1c:
            java.lang.Object r1 = r2.result
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r2.label
            r10 = 2
            r4 = 1
            if (r3 == 0) goto L48
            if (r3 == r4) goto L3a
            if (r3 != r10) goto L32
            long r2 = r2.J$0
            kotlin.ResultKt.throwOnFailure(r1)
            goto L8d
        L32:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L3a:
            long r3 = r2.J$1
            long r5 = r2.J$0
            java.lang.Object r7 = r2.L$0
            androidx.compose.ui.input.nestedscroll.NestedScrollNode r7 = (androidx.compose.ui.input.nestedscroll.NestedScrollNode) r7
            kotlin.ResultKt.throwOnFailure(r1)
            r13 = r3
            r11 = r5
            goto L66
        L48:
            kotlin.ResultKt.throwOnFailure(r1)
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r3 = r0.connection
            r2.L$0 = r0
            r11 = r16
            r2.J$0 = r11
            r13 = r18
            r2.J$1 = r13
            r2.label = r4
            r4 = r16
            r6 = r18
            r8 = r2
            java.lang.Object r1 = r3.mo482onPostFlingRZ2iAVY(r4, r6, r8)
            if (r1 != r9) goto L65
            return r9
        L65:
            r7 = r0
        L66:
            androidx.compose.ui.unit.Velocity r1 = (androidx.compose.ui.unit.Velocity) r1
            long r4 = r1.m6545unboximpl()
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r3 = r7.getParentConnection()
            if (r3 == 0) goto L95
            long r6 = androidx.compose.ui.unit.Velocity.m6540plusAH228Gc(r11, r4)
            long r11 = androidx.compose.ui.unit.Velocity.m6539minusAH228Gc(r13, r4)
            r1 = 0
            r2.L$0 = r1
            r2.J$0 = r4
            r2.label = r10
            r13 = r4
            r4 = r6
            r6 = r11
            r8 = r2
            java.lang.Object r1 = r3.mo482onPostFlingRZ2iAVY(r4, r6, r8)
            if (r1 != r9) goto L8c
            return r9
        L8c:
            r2 = r13
        L8d:
            androidx.compose.ui.unit.Velocity r1 = (androidx.compose.ui.unit.Velocity) r1
            long r4 = r1.m6545unboximpl()
            r13 = r2
            goto L9c
        L95:
            r13 = r4
            androidx.compose.ui.unit.Velocity$Companion r1 = androidx.compose.ui.unit.Velocity.Companion
            long r4 = r1.m6547getZero9UxMQ8M()
        L9c:
            long r1 = androidx.compose.ui.unit.Velocity.m6540plusAH228Gc(r13, r4)
            androidx.compose.ui.unit.Velocity r1 = androidx.compose.ui.unit.Velocity.m6527boximpl(r1)
            return r1
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostScroll-DzOQY0M */
    public long mo483onPostScrollDzOQY0M(long r9, long r11, int r13) {
            r8 = this;
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r0 = r8.connection
            r1 = r9
            r3 = r11
            r5 = r13
            long r0 = r0.mo483onPostScrollDzOQY0M(r1, r3, r5)
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r2 = r8.getParentConnection()
            if (r2 == 0) goto L1d
            long r3 = androidx.compose.ui.geometry.Offset.m3604plusMKHz9U(r9, r0)
            long r5 = androidx.compose.ui.geometry.Offset.m3603minusMKHz9U(r11, r0)
            r7 = r13
            long r9 = r2.mo483onPostScrollDzOQY0M(r3, r5, r7)
            goto L23
        L1d:
            androidx.compose.ui.geometry.Offset$Companion r9 = androidx.compose.ui.geometry.Offset.Companion
            long r9 = r9.m3615getZeroF1C5BW0()
        L23:
            long r9 = androidx.compose.ui.geometry.Offset.m3604plusMKHz9U(r0, r9)
            return r9
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreFling-QWom1Mo */
    public java.lang.Object mo756onPreFlingQWom1Mo(long r9, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> r11) {
            r8 = this;
            boolean r0 = r11 instanceof androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPreFling$1
            if (r0 == 0) goto L14
            r0 = r11
            androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPreFling$1 r0 = (androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPreFling$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r11 = r0.label
            int r11 = r11 - r2
            r0.label = r11
            goto L19
        L14:
            androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPreFling$1 r0 = new androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPreFling$1
            r0.<init>(r8, r11)
        L19:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            long r9 = r0.J$0
            kotlin.ResultKt.throwOnFailure(r11)
            goto L7d
        L2f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L37:
            long r9 = r0.J$0
            java.lang.Object r2 = r0.L$0
            androidx.compose.ui.input.nestedscroll.NestedScrollNode r2 = (androidx.compose.ui.input.nestedscroll.NestedScrollNode) r2
            kotlin.ResultKt.throwOnFailure(r11)
            goto L58
        L41:
            kotlin.ResultKt.throwOnFailure(r11)
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r11 = r8.getParentConnection()
            if (r11 == 0) goto L5f
            r0.L$0 = r8
            r0.J$0 = r9
            r0.label = r4
            java.lang.Object r11 = r11.mo756onPreFlingQWom1Mo(r9, r0)
            if (r11 != r1) goto L57
            return r1
        L57:
            r2 = r8
        L58:
            androidx.compose.ui.unit.Velocity r11 = (androidx.compose.ui.unit.Velocity) r11
            long r4 = r11.m6545unboximpl()
            goto L66
        L5f:
            androidx.compose.ui.unit.Velocity$Companion r11 = androidx.compose.ui.unit.Velocity.Companion
            long r4 = r11.m6547getZero9UxMQ8M()
            r2 = r8
        L66:
            r6 = r9
            r9 = r4
            r4 = r6
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r11 = r2.connection
            long r4 = androidx.compose.ui.unit.Velocity.m6539minusAH228Gc(r4, r9)
            r2 = 0
            r0.L$0 = r2
            r0.J$0 = r9
            r0.label = r3
            java.lang.Object r11 = r11.mo756onPreFlingQWom1Mo(r4, r0)
            if (r11 != r1) goto L7d
            return r1
        L7d:
            androidx.compose.ui.unit.Velocity r11 = (androidx.compose.ui.unit.Velocity) r11
            long r0 = r11.m6545unboximpl()
            long r9 = androidx.compose.ui.unit.Velocity.m6540plusAH228Gc(r9, r0)
            androidx.compose.ui.unit.Velocity r9 = androidx.compose.ui.unit.Velocity.m6527boximpl(r9)
            return r9
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreScroll-OzD1aCk */
    public long mo757onPreScrollOzD1aCk(long r4, int r6) {
            r3 = this;
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r0 = r3.getParentConnection()
            if (r0 == 0) goto Lb
            long r0 = r0.mo757onPreScrollOzD1aCk(r4, r6)
            goto L11
        Lb:
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r0.m3615getZeroF1C5BW0()
        L11:
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r2 = r3.connection
            long r4 = androidx.compose.ui.geometry.Offset.m3603minusMKHz9U(r4, r0)
            long r4 = r2.mo757onPreScrollOzD1aCk(r4, r6)
            long r4 = androidx.compose.ui.geometry.Offset.m3604plusMKHz9U(r0, r4)
            return r4
    }

    public final void setConnection(androidx.compose.ui.input.nestedscroll.NestedScrollConnection r1) {
            r0 = this;
            r0.connection = r1
            return
    }

    public final void updateNode$ui_release(androidx.compose.ui.input.nestedscroll.NestedScrollConnection r1, androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r2) {
            r0 = this;
            r0.connection = r1
            r0.updateDispatcher(r2)
            return
    }
}
