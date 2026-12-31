package androidx.compose.foundation.draganddrop;
/* compiled from: DragAndDropSource.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002BG\u0012\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007\u0012'\u0010\b\u001a#\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\t¢\u0006\u0002\b\u0007¢\u0006\u0002\u0010\rJ\u001a\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0018H\u0016ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cR=\u0010\b\u001a#\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\t¢\u0006\u0002\b\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R+\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\u00020\u0018X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0019\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/draganddrop/DragAndDropSourceNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/node/LayoutAwareModifierNode;", "drawDragDecoration", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "", "Lkotlin/ExtensionFunctionType;", "dragAndDropSourceHandler", "Lkotlin/Function2;", "Landroidx/compose/foundation/draganddrop/DragAndDropSourceScope;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "getDragAndDropSourceHandler", "()Lkotlin/jvm/functions/Function2;", "setDragAndDropSourceHandler", "(Lkotlin/jvm/functions/Function2;)V", "Lkotlin/jvm/functions/Function2;", "getDrawDragDecoration", "()Lkotlin/jvm/functions/Function1;", "setDrawDragDecoration", "(Lkotlin/jvm/functions/Function1;)V", "size", "Landroidx/compose/ui/unit/IntSize;", "J", "onRemeasured", "onRemeasured-ozmzZPI", "(J)V", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DragAndDropSourceNode extends androidx.compose.ui.node.DelegatingNode implements androidx.compose.ui.node.LayoutAwareModifierNode {
    public static final int $stable = 8;
    private kotlin.jvm.functions.Function2<? super androidx.compose.foundation.draganddrop.DragAndDropSourceScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> dragAndDropSourceHandler;
    private kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> drawDragDecoration;
    private long size;

    /* compiled from: DragAndDropSource.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.draganddrop.DragAndDropSourceNode$1", f = "DragAndDropSource.kt", i = {}, l = {113}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.compose.foundation.draganddrop.DragAndDropSourceNode$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.PointerInputScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ androidx.compose.ui.draganddrop.DragAndDropModifierNode $dragAndDropModifierNode;
        private /* synthetic */ java.lang.Object L$0;
        int label;
        final /* synthetic */ androidx.compose.foundation.draganddrop.DragAndDropSourceNode this$0;

        /* compiled from: DragAndDropSource.kt */
        @kotlin.Metadata(d1 = {"\u0000\u0083\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J=\u0010\u001b\u001a\u0002H\u001c\"\u0004\b\u0000\u0010\u001c2'\u0010\u001d\u001a#\b\u0001\u0012\u0004\u0012\u00020\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001c0 \u0012\u0006\u0012\u0004\u0018\u00010!0\u001e¢\u0006\u0002\b\"H\u0096A¢\u0006\u0002\u0010#J\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0016J\u0017\u0010(\u001a\u00020)*\u00020*H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b+\u0010,J\u0017\u0010(\u001a\u00020)*\u00020-H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020**\u00020-H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b1\u00102J\u001a\u00100\u001a\u00020**\u00020\u0004H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b3\u00104J\u001a\u00100\u001a\u00020**\u00020)H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b3\u00105J\u0017\u00106\u001a\u000207*\u00020\bH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u0004*\u00020*H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b;\u00104J\u0017\u0010:\u001a\u00020\u0004*\u00020-H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b<\u00102J\r\u0010=\u001a\u00020>*\u00020?H\u0097\u0001J\u0017\u0010@\u001a\u00020\b*\u000207H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\bA\u00109J\u0017\u0010B\u001a\u00020-*\u00020*H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\bC\u0010DJ\u001a\u0010B\u001a\u00020-*\u00020\u0004H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bE\u0010DJ\u001a\u0010B\u001a\u00020-*\u00020)H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bE\u0010FR\u0014\u0010\u0003\u001a\u00020\u00048\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\b8VX\u0096\u0005ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b\f\u0010\u0006R$\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000e8V@VX\u0096\u000f¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0014\u001a\u00020\u0015X\u0096\u0005ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0016\u0010\nR\u0012\u0010\u0017\u001a\u00020\u0018X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006G"}, d2 = {"androidx/compose/foundation/draganddrop/DragAndDropSourceNode$1$1", "Landroidx/compose/foundation/draganddrop/DragAndDropSourceScope;", "Landroidx/compose/ui/input/pointer/PointerInputScope;", "density", "", "getDensity", "()F", "extendedTouchPadding", "Landroidx/compose/ui/geometry/Size;", "getExtendedTouchPadding-NH-jbRc", "()J", "fontScale", "getFontScale", "<anonymous parameter 0>", "", "interceptOutOfBoundsChildEvents", "getInterceptOutOfBoundsChildEvents", "()Z", "setInterceptOutOfBoundsChildEvents", "(Z)V", "size", "Landroidx/compose/ui/unit/IntSize;", "getSize-YbymL2g", "viewConfiguration", "Landroidx/compose/ui/platform/ViewConfiguration;", "getViewConfiguration", "()Landroidx/compose/ui/platform/ViewConfiguration;", "awaitPointerEventScope", "R", "block", "Lkotlin/Function2;", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startTransfer", "", "transferData", "Landroidx/compose/ui/draganddrop/DragAndDropTransferData;", "roundToPx", "", "Landroidx/compose/ui/unit/Dp;", "roundToPx-0680j_4", "(F)I", "Landroidx/compose/ui/unit/TextUnit;", "roundToPx--R2X_6o", "(J)I", "toDp", "toDp-GaN1DYA", "(J)F", "toDp-u2uoSUM", "(F)F", "(I)F", "toDpSize", "Landroidx/compose/ui/unit/DpSize;", "toDpSize-k-rfVVM", "(J)J", "toPx", "toPx-0680j_4", "toPx--R2X_6o", "toRect", "Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/unit/DpRect;", "toSize", "toSize-XkaWNTQ", "toSp", "toSp-0xMU5do", "(F)J", "toSp-kPz2Gy4", "(I)J", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* renamed from: androidx.compose.foundation.draganddrop.DragAndDropSourceNode$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        public static final class C00071 implements androidx.compose.foundation.draganddrop.DragAndDropSourceScope, androidx.compose.ui.input.pointer.PointerInputScope {
            private final /* synthetic */ androidx.compose.ui.input.pointer.PointerInputScope $$delegate_0;
            final /* synthetic */ androidx.compose.ui.draganddrop.DragAndDropModifierNode $dragAndDropModifierNode;
            final /* synthetic */ androidx.compose.foundation.draganddrop.DragAndDropSourceNode this$0;

            C00071(androidx.compose.ui.input.pointer.PointerInputScope r1, androidx.compose.ui.draganddrop.DragAndDropModifierNode r2, androidx.compose.foundation.draganddrop.DragAndDropSourceNode r3) {
                    r0 = this;
                    r0.$dragAndDropModifierNode = r2
                    r0.this$0 = r3
                    r0.<init>()
                    r0.$$delegate_0 = r1
                    return
            }

            @Override // androidx.compose.ui.input.pointer.PointerInputScope
            public <R> java.lang.Object awaitPointerEventScope(kotlin.jvm.functions.Function2<? super androidx.compose.ui.input.pointer.AwaitPointerEventScope, ? super kotlin.coroutines.Continuation<? super R>, ? extends java.lang.Object> r2, kotlin.coroutines.Continuation<? super R> r3) {
                    r1 = this;
                    androidx.compose.ui.input.pointer.PointerInputScope r0 = r1.$$delegate_0
                    java.lang.Object r2 = r0.awaitPointerEventScope(r2, r3)
                    return r2
            }

            @Override // androidx.compose.ui.unit.Density
            public float getDensity() {
                    r1 = this;
                    androidx.compose.ui.input.pointer.PointerInputScope r0 = r1.$$delegate_0
                    float r0 = r0.getDensity()
                    return r0
            }

            @Override // androidx.compose.ui.input.pointer.PointerInputScope
            /* renamed from: getExtendedTouchPadding-NH-jbRc  reason: not valid java name */
            public long mo364getExtendedTouchPaddingNHjbRc() {
                    r2 = this;
                    androidx.compose.ui.input.pointer.PointerInputScope r0 = r2.$$delegate_0
                    long r0 = r0.mo364getExtendedTouchPaddingNHjbRc()
                    return r0
            }

            @Override // androidx.compose.ui.unit.FontScaling
            public float getFontScale() {
                    r1 = this;
                    androidx.compose.ui.input.pointer.PointerInputScope r0 = r1.$$delegate_0
                    float r0 = r0.getFontScale()
                    return r0
            }

            @Override // androidx.compose.ui.input.pointer.PointerInputScope
            public boolean getInterceptOutOfBoundsChildEvents() {
                    r1 = this;
                    androidx.compose.ui.input.pointer.PointerInputScope r0 = r1.$$delegate_0
                    boolean r0 = r0.getInterceptOutOfBoundsChildEvents()
                    return r0
            }

            @Override // androidx.compose.ui.input.pointer.PointerInputScope
            /* renamed from: getSize-YbymL2g  reason: not valid java name */
            public long mo365getSizeYbymL2g() {
                    r2 = this;
                    androidx.compose.ui.input.pointer.PointerInputScope r0 = r2.$$delegate_0
                    long r0 = r0.mo365getSizeYbymL2g()
                    return r0
            }

            @Override // androidx.compose.ui.input.pointer.PointerInputScope
            public androidx.compose.ui.platform.ViewConfiguration getViewConfiguration() {
                    r1 = this;
                    androidx.compose.ui.input.pointer.PointerInputScope r0 = r1.$$delegate_0
                    androidx.compose.ui.platform.ViewConfiguration r0 = r0.getViewConfiguration()
                    return r0
            }

            @Override // androidx.compose.ui.unit.Density
            /* renamed from: roundToPx--R2X_6o  reason: not valid java name */
            public int mo366roundToPxR2X_6o(long r2) {
                    r1 = this;
                    androidx.compose.ui.input.pointer.PointerInputScope r0 = r1.$$delegate_0
                    int r2 = r0.mo366roundToPxR2X_6o(r2)
                    return r2
            }

            @Override // androidx.compose.ui.unit.Density
            /* renamed from: roundToPx-0680j_4  reason: not valid java name */
            public int mo367roundToPx0680j_4(float r2) {
                    r1 = this;
                    androidx.compose.ui.input.pointer.PointerInputScope r0 = r1.$$delegate_0
                    int r2 = r0.mo367roundToPx0680j_4(r2)
                    return r2
            }

            @Override // androidx.compose.ui.input.pointer.PointerInputScope
            public void setInterceptOutOfBoundsChildEvents(boolean r2) {
                    r1 = this;
                    androidx.compose.ui.input.pointer.PointerInputScope r0 = r1.$$delegate_0
                    r0.setInterceptOutOfBoundsChildEvents(r2)
                    return
            }

            @Override // androidx.compose.foundation.draganddrop.DragAndDropSourceScope
            public void startTransfer(androidx.compose.ui.draganddrop.DragAndDropTransferData r5) {
                    r4 = this;
                    androidx.compose.ui.draganddrop.DragAndDropModifierNode r0 = r4.$dragAndDropModifierNode
                    long r1 = r4.mo365getSizeYbymL2g()
                    long r1 = androidx.compose.ui.unit.IntSizeKt.m6481toSizeozmzZPI(r1)
                    androidx.compose.foundation.draganddrop.DragAndDropSourceNode r3 = r4.this$0
                    kotlin.jvm.functions.Function1 r3 = r3.getDrawDragDecoration()
                    r0.mo3471drag12SF9DM(r5, r1, r3)
                    return
            }

            @Override // androidx.compose.ui.unit.FontScaling
            /* renamed from: toDp-GaN1DYA  reason: not valid java name */
            public float mo368toDpGaN1DYA(long r2) {
                    r1 = this;
                    androidx.compose.ui.input.pointer.PointerInputScope r0 = r1.$$delegate_0
                    float r2 = r0.mo368toDpGaN1DYA(r2)
                    return r2
            }

            @Override // androidx.compose.ui.unit.Density
            /* renamed from: toDp-u2uoSUM  reason: not valid java name */
            public float mo369toDpu2uoSUM(float r2) {
                    r1 = this;
                    androidx.compose.ui.input.pointer.PointerInputScope r0 = r1.$$delegate_0
                    float r2 = r0.mo369toDpu2uoSUM(r2)
                    return r2
            }

            @Override // androidx.compose.ui.unit.Density
            /* renamed from: toDp-u2uoSUM  reason: not valid java name */
            public float mo370toDpu2uoSUM(int r2) {
                    r1 = this;
                    androidx.compose.ui.input.pointer.PointerInputScope r0 = r1.$$delegate_0
                    float r2 = r0.mo370toDpu2uoSUM(r2)
                    return r2
            }

            @Override // androidx.compose.ui.unit.Density
            /* renamed from: toDpSize-k-rfVVM  reason: not valid java name */
            public long mo371toDpSizekrfVVM(long r2) {
                    r1 = this;
                    androidx.compose.ui.input.pointer.PointerInputScope r0 = r1.$$delegate_0
                    long r2 = r0.mo371toDpSizekrfVVM(r2)
                    return r2
            }

            @Override // androidx.compose.ui.unit.Density
            /* renamed from: toPx--R2X_6o  reason: not valid java name */
            public float mo372toPxR2X_6o(long r2) {
                    r1 = this;
                    androidx.compose.ui.input.pointer.PointerInputScope r0 = r1.$$delegate_0
                    float r2 = r0.mo372toPxR2X_6o(r2)
                    return r2
            }

            @Override // androidx.compose.ui.unit.Density
            /* renamed from: toPx-0680j_4  reason: not valid java name */
            public float mo373toPx0680j_4(float r2) {
                    r1 = this;
                    androidx.compose.ui.input.pointer.PointerInputScope r0 = r1.$$delegate_0
                    float r2 = r0.mo373toPx0680j_4(r2)
                    return r2
            }

            @Override // androidx.compose.ui.unit.Density
            public androidx.compose.ui.geometry.Rect toRect(androidx.compose.ui.unit.DpRect r2) {
                    r1 = this;
                    androidx.compose.ui.input.pointer.PointerInputScope r0 = r1.$$delegate_0
                    androidx.compose.ui.geometry.Rect r2 = r0.toRect(r2)
                    return r2
            }

            @Override // androidx.compose.ui.unit.Density
            /* renamed from: toSize-XkaWNTQ  reason: not valid java name */
            public long mo374toSizeXkaWNTQ(long r2) {
                    r1 = this;
                    androidx.compose.ui.input.pointer.PointerInputScope r0 = r1.$$delegate_0
                    long r2 = r0.mo374toSizeXkaWNTQ(r2)
                    return r2
            }

            @Override // androidx.compose.ui.unit.FontScaling
            /* renamed from: toSp-0xMU5do  reason: not valid java name */
            public long mo375toSp0xMU5do(float r3) {
                    r2 = this;
                    androidx.compose.ui.input.pointer.PointerInputScope r0 = r2.$$delegate_0
                    long r0 = r0.mo375toSp0xMU5do(r3)
                    return r0
            }

            @Override // androidx.compose.ui.unit.Density
            /* renamed from: toSp-kPz2Gy4  reason: not valid java name */
            public long mo376toSpkPz2Gy4(float r3) {
                    r2 = this;
                    androidx.compose.ui.input.pointer.PointerInputScope r0 = r2.$$delegate_0
                    long r0 = r0.mo376toSpkPz2Gy4(r3)
                    return r0
            }

            @Override // androidx.compose.ui.unit.Density
            /* renamed from: toSp-kPz2Gy4  reason: not valid java name */
            public long mo377toSpkPz2Gy4(int r3) {
                    r2 = this;
                    androidx.compose.ui.input.pointer.PointerInputScope r0 = r2.$$delegate_0
                    long r0 = r0.mo377toSpkPz2Gy4(r3)
                    return r0
            }
        }

        AnonymousClass1(androidx.compose.foundation.draganddrop.DragAndDropSourceNode r1, androidx.compose.ui.draganddrop.DragAndDropModifierNode r2, kotlin.coroutines.Continuation<? super androidx.compose.foundation.draganddrop.DragAndDropSourceNode.AnonymousClass1> r3) {
                r0 = this;
                r0.this$0 = r1
                r0.$dragAndDropModifierNode = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                r3 = this;
                androidx.compose.foundation.draganddrop.DragAndDropSourceNode$1 r0 = new androidx.compose.foundation.draganddrop.DragAndDropSourceNode$1
                androidx.compose.foundation.draganddrop.DragAndDropSourceNode r1 = r3.this$0
                androidx.compose.ui.draganddrop.DragAndDropModifierNode r2 = r3.$dragAndDropModifierNode
                r0.<init>(r1, r2, r5)
                r0.L$0 = r4
                kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
                return r0
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(androidx.compose.ui.input.pointer.PointerInputScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
                androidx.compose.foundation.draganddrop.DragAndDropSourceNode$1 r1 = (androidx.compose.foundation.draganddrop.DragAndDropSourceNode.AnonymousClass1) r1
                kotlin.Unit r2 = kotlin.Unit.INSTANCE
                java.lang.Object r1 = r1.invokeSuspend(r2)
                return r1
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ java.lang.Object invoke(androidx.compose.ui.input.pointer.PointerInputScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                androidx.compose.ui.input.pointer.PointerInputScope r1 = (androidx.compose.ui.input.pointer.PointerInputScope) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r1 = r0.invoke2(r1, r2)
                return r1
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                kotlin.ResultKt.throwOnFailure(r7)
                goto L36
            Lf:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L17:
                kotlin.ResultKt.throwOnFailure(r7)
                java.lang.Object r7 = r6.L$0
                androidx.compose.ui.input.pointer.PointerInputScope r7 = (androidx.compose.ui.input.pointer.PointerInputScope) r7
                androidx.compose.foundation.draganddrop.DragAndDropSourceNode r1 = r6.this$0
                kotlin.jvm.functions.Function2 r1 = r1.getDragAndDropSourceHandler()
                androidx.compose.foundation.draganddrop.DragAndDropSourceNode$1$1 r3 = new androidx.compose.foundation.draganddrop.DragAndDropSourceNode$1$1
                androidx.compose.ui.draganddrop.DragAndDropModifierNode r4 = r6.$dragAndDropModifierNode
                androidx.compose.foundation.draganddrop.DragAndDropSourceNode r5 = r6.this$0
                r3.<init>(r7, r4, r5)
                r6.label = r2
                java.lang.Object r7 = r1.invoke(r3, r6)
                if (r7 != r0) goto L36
                return r0
            L36:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
        }
    }

    static {
            return
    }

    public DragAndDropSourceNode(kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r2, kotlin.jvm.functions.Function2<? super androidx.compose.foundation.draganddrop.DragAndDropSourceScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r3) {
            r1 = this;
            r1.<init>()
            r1.drawDragDecoration = r2
            r1.dragAndDropSourceHandler = r3
            androidx.compose.ui.unit.IntSize$Companion r2 = androidx.compose.ui.unit.IntSize.Companion
            long r2 = r2.m6474getZeroYbymL2g()
            r1.size = r2
            androidx.compose.ui.draganddrop.DragAndDropModifierNode r2 = androidx.compose.ui.draganddrop.DragAndDropNodeKt.DragAndDropModifierNode()
            androidx.compose.ui.node.DelegatableNode r2 = (androidx.compose.ui.node.DelegatableNode) r2
            androidx.compose.ui.node.DelegatableNode r2 = r1.delegate(r2)
            androidx.compose.ui.draganddrop.DragAndDropModifierNode r2 = (androidx.compose.ui.draganddrop.DragAndDropModifierNode) r2
            androidx.compose.foundation.draganddrop.DragAndDropSourceNode$1 r3 = new androidx.compose.foundation.draganddrop.DragAndDropSourceNode$1
            r0 = 0
            r3.<init>(r1, r2, r0)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode r2 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.SuspendingPointerInputModifierNode(r3)
            androidx.compose.ui.node.DelegatableNode r2 = (androidx.compose.ui.node.DelegatableNode) r2
            r1.delegate(r2)
            return
    }

    public final kotlin.jvm.functions.Function2<androidx.compose.foundation.draganddrop.DragAndDropSourceScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> getDragAndDropSourceHandler() {
            r1 = this;
            kotlin.jvm.functions.Function2<? super androidx.compose.foundation.draganddrop.DragAndDropSourceScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r0 = r1.dragAndDropSourceHandler
            return r0
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> getDrawDragDecoration() {
            r1 = this;
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r0 = r1.drawDragDecoration
            return r0
    }

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode
    /* renamed from: onRemeasured-ozmzZPI  reason: not valid java name */
    public void mo363onRemeasuredozmzZPI(long r1) {
            r0 = this;
            r0.size = r1
            return
    }

    public final void setDragAndDropSourceHandler(kotlin.jvm.functions.Function2<? super androidx.compose.foundation.draganddrop.DragAndDropSourceScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r1) {
            r0 = this;
            r0.dragAndDropSourceHandler = r1
            return
    }

    public final void setDrawDragDecoration(kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r1) {
            r0 = this;
            r0.drawDragDecoration = r1
            return
    }
}
