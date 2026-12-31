package androidx.compose.ui.node;
/* compiled from: LookaheadDelegate.kt */
@kotlin.Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u0000 e2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001eB\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010?\u001a\u00020@2\u0006\u0010!\u001a\u00020\"2\u0006\u0010A\u001a\u000205H\u0002J\u0010\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020EH&J\u0017\u0010F\u001a\u00020@2\b\u0010G\u001a\u0004\u0018\u00010&H\u0000¢\u0006\u0002\bHJ\u0010\u0010F\u001a\u00020@2\u0006\u0010I\u001a\u00020JH\u0002J\u0010\u0010K\u001a\u00020\u00002\u0006\u0010A\u001a\u000205H\u0002J\u0016\u0010L\u001a\u00020M2\u0006\u0010A\u001a\u0002052\u0006\u0010N\u001a\u00020MJ\u0011\u0010O\u001a\u00020C2\u0006\u0010D\u001a\u00020EH\u0086\u0002J\u0010\u0010P\u001a\u00020@2\u0006\u0010A\u001a\u000205H\u0002J`\u0010Q\u001a\u00020&2\u0006\u0010R\u001a\u00020C2\u0006\u0010S\u001a\u00020C2\u0012\u0010T\u001a\u000e\u0012\u0004\u0012\u00020E\u0012\u0004\u0012\u00020C0U2\u0019\u0010V\u001a\u0015\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020@\u0018\u00010W¢\u0006\u0002\bX2\u0017\u0010Y\u001a\u0013\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020@0W¢\u0006\u0002\bXH\u0016J&\u0010Z\u001a\u00020@2\u001c\u0010[\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\"07j\b\u0012\u0004\u0012\u00020\"`806H\u0002J\u0016\u0010\\\u001a\u00020@2\u0006\u0010A\u001a\u0002052\u0006\u0010]\u001a\u00020MJ\u0016\u0010^\u001a\u00020@2\u0006\u0010A\u001a\u0002052\u0006\u0010]\u001a\u00020MJ\r\u0010_\u001a\u00020@H ¢\u0006\u0002\b`J\f\u0010a\u001a\u00020@*\u00020bH\u0004J\u0014\u0010c\u001a\u00020\u0013*\u00020\"2\u0006\u0010d\u001a\u00020\"H\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00020\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u0004\u0018\u00010\u0000X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u00138VX\u0096\u0004¢\u0006\f\u0012\u0004\b\u0017\u0010\u0004\u001a\u0004\b\u0016\u0010\u0015R\u001a\u0010\u0018\u001a\u00020\u0013X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u0013X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u001aR\u001a\u0010\u001e\u001a\u00020\u0013X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0015\"\u0004\b \u0010\u001aR\u0012\u0010!\u001a\u00020\"X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0012\u0010%\u001a\u00020&X \u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0014\u0010)\u001a\u0004\u0018\u00010\u0000X¦\u0004¢\u0006\u0006\u001a\u0004\b*\u0010\rR\u0011\u0010+\u001a\u00020,¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0018\u0010/\u001a\u000200X¦\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b1\u00102R2\u00103\u001a&\u0012\u0004\u0012\u000205\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\"07j\b\u0012\u0004\u0012\u00020\"`806\u0018\u000104X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u00109\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b:\u0010;R\u0016\u0010<\u001a\n\u0012\u0004\u0012\u000205\u0018\u00010=X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010>\u001a\n\u0012\u0004\u0012\u000205\u0018\u00010=X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006f"}, d2 = {"Landroidx/compose/ui/node/LookaheadCapablePlaceable;", "Landroidx/compose/ui/layout/Placeable;", "Landroidx/compose/ui/node/MeasureScopeWithLayoutNode;", "Landroidx/compose/ui/node/MotionReferencePlacementDelegate;", "()V", "_rulerScope", "Landroidx/compose/ui/layout/RulerScope;", "alignmentLinesOwner", "Landroidx/compose/ui/node/AlignmentLinesOwner;", "getAlignmentLinesOwner", "()Landroidx/compose/ui/node/AlignmentLinesOwner;", "child", "getChild", "()Landroidx/compose/ui/node/LookaheadCapablePlaceable;", "coordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "getCoordinates", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "hasMeasureResult", "", "getHasMeasureResult", "()Z", "isLookingAhead", "isLookingAhead$annotations", "isPlacedUnderMotionFrameOfReference", "setPlacedUnderMotionFrameOfReference", "(Z)V", "isPlacingForAlignment", "isPlacingForAlignment$ui_release", "setPlacingForAlignment$ui_release", "isShallowPlacing", "isShallowPlacing$ui_release", "setShallowPlacing$ui_release", "layoutNode", "Landroidx/compose/ui/node/LayoutNode;", "getLayoutNode", "()Landroidx/compose/ui/node/LayoutNode;", "measureResult", "Landroidx/compose/ui/layout/MeasureResult;", "getMeasureResult$ui_release", "()Landroidx/compose/ui/layout/MeasureResult;", "parent", "getParent", "placementScope", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "getPlacementScope", "()Landroidx/compose/ui/layout/Placeable$PlacementScope;", "position", "Landroidx/compose/ui/unit/IntOffset;", "getPosition-nOcc-ac", "()J", "rulerReaders", "Landroidx/collection/MutableScatterMap;", "Landroidx/compose/ui/layout/Ruler;", "Landroidx/collection/MutableScatterSet;", "Ljava/lang/ref/WeakReference;", "Landroidx/compose/ui/node/WeakReference;", "rulerScope", "getRulerScope", "()Landroidx/compose/ui/layout/RulerScope;", "rulerValues", "Landroidx/collection/MutableObjectFloatMap;", "rulerValuesCache", "addRulerReader", "", "ruler", "calculateAlignmentLine", "", "alignmentLine", "Landroidx/compose/ui/layout/AlignmentLine;", "captureRulers", "result", "captureRulers$ui_release", "placeableResult", "Landroidx/compose/ui/node/PlaceableResult;", "findAncestorRulerDefiner", "findRulerValue", "", "defaultValue", "get", "invalidateChildrenOfDefiningRuler", "layout", "width", "height", "alignmentLines", "", "rulers", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "placementBlock", "notifyRulerValueChange", "layoutNodes", "provideRelativeRulerValue", "value", "provideRulerValue", "replace", "replace$ui_release", "invalidateAlignmentLinesFromPositionChange", "Landroidx/compose/ui/node/NodeCoordinator;", "isLayoutNodeAncestor", "ancestor", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class LookaheadCapablePlaceable extends androidx.compose.ui.layout.Placeable implements androidx.compose.ui.node.MeasureScopeWithLayoutNode, androidx.compose.ui.node.MotionReferencePlacementDelegate {
    public static final int $stable = 0;
    public static final androidx.compose.ui.node.LookaheadCapablePlaceable.Companion Companion = null;
    private static final kotlin.jvm.functions.Function1<androidx.compose.ui.node.PlaceableResult, kotlin.Unit> onCommitAffectingRuler = null;
    private androidx.compose.ui.layout.RulerScope _rulerScope;
    private boolean isPlacedUnderMotionFrameOfReference;
    private boolean isPlacingForAlignment;
    private boolean isShallowPlacing;
    private final androidx.compose.ui.layout.Placeable.PlacementScope placementScope;
    private androidx.collection.MutableScatterMap<androidx.compose.ui.layout.Ruler, androidx.collection.MutableScatterSet<java.lang.ref.WeakReference<androidx.compose.ui.node.LayoutNode>>> rulerReaders;
    private androidx.collection.MutableObjectFloatMap<androidx.compose.ui.layout.Ruler> rulerValues;
    private androidx.collection.MutableObjectFloatMap<androidx.compose.ui.layout.Ruler> rulerValuesCache;

    /* compiled from: LookaheadDelegate.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/node/LookaheadCapablePlaceable$Companion;", "", "()V", "onCommitAffectingRuler", "Lkotlin/Function1;", "Landroidx/compose/ui/node/PlaceableResult;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            androidx.compose.ui.node.LookaheadCapablePlaceable$Companion r0 = new androidx.compose.ui.node.LookaheadCapablePlaceable$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.node.LookaheadCapablePlaceable.Companion = r0
            androidx.compose.ui.node.LookaheadCapablePlaceable$Companion$onCommitAffectingRuler$1 r0 = androidx.compose.ui.node.LookaheadCapablePlaceable$Companion$onCommitAffectingRuler$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.ui.node.LookaheadCapablePlaceable.onCommitAffectingRuler = r0
            return
    }

    public LookaheadCapablePlaceable() {
            r1 = this;
            r1.<init>()
            androidx.compose.ui.layout.Placeable$PlacementScope r0 = androidx.compose.ui.layout.PlaceableKt.PlacementScope(r1)
            r1.placementScope = r0
            return
    }

    public static final /* synthetic */ void access$captureRulers(androidx.compose.ui.node.LookaheadCapablePlaceable r0, androidx.compose.ui.node.PlaceableResult r1) {
            r0.captureRulers(r1)
            return
    }

    private final void addRulerReader(androidx.compose.ui.node.LayoutNode r30, androidx.compose.ui.layout.Ruler r31) {
            r29 = this;
            r0 = r29
            r1 = r31
            androidx.collection.MutableScatterMap<androidx.compose.ui.layout.Ruler, androidx.collection.MutableScatterSet<java.lang.ref.WeakReference<androidx.compose.ui.node.LayoutNode>>> r2 = r0.rulerReaders
            r5 = 255(0xff, double:1.26E-321)
            r7 = 7
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r10 = 8
            if (r2 == 0) goto L117
            androidx.collection.ScatterMap r2 = (androidx.collection.ScatterMap) r2
            java.lang.Object[] r13 = r2.values
            long[] r2 = r2.metadata
            int r14 = r2.length
            int r14 = r14 + (-2)
            if (r14 < 0) goto L117
            r15 = 0
        L1e:
            r11 = r2[r15]
            long r3 = ~r11
            long r3 = r3 << r7
            long r3 = r3 & r11
            long r3 = r3 & r8
            int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r3 == 0) goto Lfd
            int r3 = r15 - r14
            int r3 = ~r3
            int r3 = r3 >>> 31
            int r3 = 8 - r3
            r4 = 0
        L30:
            if (r4 >= r3) goto Lf1
            long r18 = r11 & r5
            r16 = 128(0x80, double:6.3E-322)
            int r18 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
            if (r18 >= 0) goto Ld4
            int r18 = r15 << 3
            int r18 = r18 + r4
            r18 = r13[r18]
            r5 = r18
            androidx.collection.MutableScatterSet r5 = (androidx.collection.MutableScatterSet) r5
            java.lang.Object[] r6 = r5.elements
            r10 = r5
            androidx.collection.ScatterSet r10 = (androidx.collection.ScatterSet) r10
            long[] r10 = r10.metadata
            int r8 = r10.length
            int r8 = r8 + (-2)
            r23 = r2
            if (r8 < 0) goto Lcd
            r9 = 0
        L53:
            r1 = r10[r9]
            r24 = r13
            r25 = r14
            long r13 = ~r1
            long r13 = r13 << r7
            long r13 = r13 & r1
            r21 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r13 = r13 & r21
            int r13 = (r13 > r21 ? 1 : (r13 == r21 ? 0 : -1))
            if (r13 == 0) goto Lbb
            int r13 = r9 - r8
            int r13 = ~r13
            int r13 = r13 >>> 31
            r14 = 8
            int r13 = 8 - r13
            r14 = 0
        L71:
            if (r14 >= r13) goto Lb2
            r19 = 255(0xff, double:1.26E-321)
            long r26 = r1 & r19
            r16 = 128(0x80, double:6.3E-322)
            int r26 = (r26 > r16 ? 1 : (r26 == r16 ? 0 : -1))
            if (r26 >= 0) goto La3
            int r26 = r9 << 3
            int r7 = r26 + r14
            r26 = r6[r7]
            java.lang.ref.WeakReference r26 = (java.lang.ref.WeakReference) r26
            java.lang.Object r26 = r26.get()
            androidx.compose.ui.node.LayoutNode r26 = (androidx.compose.ui.node.LayoutNode) r26
            r28 = r6
            if (r26 == 0) goto L9a
            boolean r6 = r26.isAttached()
            r26 = r10
            r10 = 1
            if (r6 != r10) goto L9c
            r10 = 1
            goto L9d
        L9a:
            r26 = r10
        L9c:
            r10 = 0
        L9d:
            if (r10 != 0) goto La7
            r5.removeElementAt(r7)
            goto La7
        La3:
            r28 = r6
            r26 = r10
        La7:
            r6 = 8
            long r1 = r1 >> r6
            int r14 = r14 + 1
            r10 = r26
            r6 = r28
            r7 = 7
            goto L71
        Lb2:
            r28 = r6
            r26 = r10
            r6 = 8
            if (r13 != r6) goto Ld1
            goto Lbf
        Lbb:
            r28 = r6
            r26 = r10
        Lbf:
            if (r9 == r8) goto Ld1
            int r9 = r9 + 1
            r13 = r24
            r14 = r25
            r10 = r26
            r6 = r28
            r7 = 7
            goto L53
        Lcd:
            r24 = r13
            r25 = r14
        Ld1:
            r1 = 8
            goto Ldb
        Ld4:
            r23 = r2
            r24 = r13
            r25 = r14
            r1 = r10
        Ldb:
            long r11 = r11 >> r1
            int r4 = r4 + 1
            r10 = r1
            r2 = r23
            r13 = r24
            r14 = r25
            r5 = 255(0xff, double:1.26E-321)
            r7 = 7
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r1 = r31
            goto L30
        Lf1:
            r23 = r2
            r1 = r10
            r24 = r13
            r25 = r14
            if (r3 != r1) goto L117
            r14 = r25
            goto L101
        Lfd:
            r23 = r2
            r24 = r13
        L101:
            if (r15 == r14) goto L117
            int r15 = r15 + 1
            r1 = r31
            r2 = r23
            r13 = r24
            r5 = 255(0xff, double:1.26E-321)
            r7 = 7
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r10 = 8
            goto L1e
        L117:
            androidx.collection.MutableScatterMap<androidx.compose.ui.layout.Ruler, androidx.collection.MutableScatterSet<java.lang.ref.WeakReference<androidx.compose.ui.node.LayoutNode>>> r1 = r0.rulerReaders
            if (r1 == 0) goto L17f
            r2 = r1
            androidx.collection.ScatterMap r2 = (androidx.collection.ScatterMap) r2
            long[] r2 = r2.metadata
            int r3 = r2.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto L17f
            r4 = 0
        L126:
            r5 = r2[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r10
            int r7 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r7 == 0) goto L174
            int r7 = r4 - r3
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r8 = 0
        L140:
            if (r8 >= r7) goto L16b
            r12 = 255(0xff, double:1.26E-321)
            long r14 = r5 & r12
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L164
            int r14 = r4 << 3
            int r14 = r14 + r8
            java.lang.Object[] r15 = r1.keys
            r15 = r15[r14]
            java.lang.Object[] r9 = r1.values
            r9 = r9[r14]
            androidx.collection.MutableScatterSet r9 = (androidx.collection.MutableScatterSet) r9
            androidx.compose.ui.layout.Ruler r15 = (androidx.compose.ui.layout.Ruler) r15
            boolean r9 = r9.isEmpty()
            if (r9 == 0) goto L164
            r1.removeValueAt(r14)
        L164:
            r9 = 8
            long r5 = r5 >> r9
            int r8 = r8 + 1
            r9 = 7
            goto L140
        L16b:
            r9 = 8
            r12 = 255(0xff, double:1.26E-321)
            r16 = 128(0x80, double:6.3E-322)
            if (r7 != r9) goto L17f
            goto L17a
        L174:
            r9 = 8
            r12 = 255(0xff, double:1.26E-321)
            r16 = 128(0x80, double:6.3E-322)
        L17a:
            if (r4 == r3) goto L17f
            int r4 = r4 + 1
            goto L126
        L17f:
            androidx.collection.MutableScatterMap<androidx.compose.ui.layout.Ruler, androidx.collection.MutableScatterSet<java.lang.ref.WeakReference<androidx.compose.ui.node.LayoutNode>>> r1 = r0.rulerReaders
            r2 = 0
            if (r1 != 0) goto L18e
            androidx.collection.MutableScatterMap r1 = new androidx.collection.MutableScatterMap
            r3 = 1
            r4 = 0
            r1.<init>(r4, r3, r2)
            r0.rulerReaders = r1
            goto L190
        L18e:
            r3 = 1
            r4 = 0
        L190:
            r5 = r31
            java.lang.Object r6 = r1.get(r5)
            if (r6 != 0) goto L1a0
            androidx.collection.MutableScatterSet r6 = new androidx.collection.MutableScatterSet
            r6.<init>(r4, r3, r2)
            r1.set(r5, r6)
        L1a0:
            androidx.collection.MutableScatterSet r6 = (androidx.collection.MutableScatterSet) r6
            java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
            r2 = r30
            r1.<init>(r2)
            r6.plusAssign(r1)
            return
    }

    private final void captureRulers(androidx.compose.ui.node.PlaceableResult r25) {
            r24 = this;
            r0 = r24
            r1 = r25
            boolean r2 = r0.isPlacingForAlignment
            if (r2 == 0) goto L9
            return
        L9:
            androidx.compose.ui.layout.MeasureResult r2 = r25.getResult()
            kotlin.jvm.functions.Function1 r2 = r2.getRulers()
            androidx.collection.MutableScatterMap<androidx.compose.ui.layout.Ruler, androidx.collection.MutableScatterSet<java.lang.ref.WeakReference<androidx.compose.ui.node.LayoutNode>>> r3 = r0.rulerReaders
            r8 = 7
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r11 = 0
            r12 = 8
            if (r2 != 0) goto L68
            if (r3 == 0) goto L17a
            r1 = r3
            androidx.collection.ScatterMap r1 = (androidx.collection.ScatterMap) r1
            java.lang.Object[] r2 = r1.values
            long[] r1 = r1.metadata
            int r13 = r1.length
            int r13 = r13 + (-2)
            if (r13 < 0) goto L63
            r14 = r11
        L2d:
            r4 = r1[r14]
            long r6 = ~r4
            long r6 = r6 << r8
            long r6 = r6 & r4
            long r6 = r6 & r9
            int r6 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r6 == 0) goto L5e
            int r6 = r14 - r13
            int r6 = ~r6
            int r6 = r6 >>> 31
            int r6 = 8 - r6
            r7 = r11
        L3f:
            if (r7 >= r6) goto L5c
            r17 = 255(0xff, double:1.26E-321)
            long r19 = r4 & r17
            r15 = 128(0x80, double:6.3E-322)
            int r19 = (r19 > r15 ? 1 : (r19 == r15 ? 0 : -1))
            if (r19 >= 0) goto L58
            int r19 = r14 << 3
            int r19 = r19 + r7
            r19 = r2[r19]
            r15 = r19
            androidx.collection.MutableScatterSet r15 = (androidx.collection.MutableScatterSet) r15
            r0.notifyRulerValueChange(r15)
        L58:
            long r4 = r4 >> r12
            int r7 = r7 + 1
            goto L3f
        L5c:
            if (r6 != r12) goto L63
        L5e:
            if (r14 == r13) goto L63
            int r14 = r14 + 1
            goto L2d
        L63:
            r3.clear()
            goto L17a
        L68:
            androidx.collection.MutableObjectFloatMap<androidx.compose.ui.layout.Ruler> r2 = r0.rulerValuesCache
            r4 = 0
            r5 = 1
            if (r2 != 0) goto L75
            androidx.collection.MutableObjectFloatMap r2 = new androidx.collection.MutableObjectFloatMap
            r2.<init>(r11, r5, r4)
            r0.rulerValuesCache = r2
        L75:
            androidx.collection.MutableObjectFloatMap<androidx.compose.ui.layout.Ruler> r6 = r0.rulerValues
            if (r6 != 0) goto L80
            androidx.collection.MutableObjectFloatMap r6 = new androidx.collection.MutableObjectFloatMap
            r6.<init>(r11, r5, r4)
            r0.rulerValues = r6
        L80:
            r4 = r6
            androidx.collection.ObjectFloatMap r4 = (androidx.collection.ObjectFloatMap) r4
            r2.putAll(r4)
            r6.clear()
            androidx.compose.ui.node.LayoutNode r5 = r24.getLayoutNode()
            androidx.compose.ui.node.Owner r5 = r5.getOwner$ui_release()
            if (r5 == 0) goto La8
            androidx.compose.ui.node.OwnerSnapshotObserver r5 = r5.getSnapshotObserver()
            if (r5 == 0) goto La8
            r7 = r1
            androidx.compose.ui.node.OwnerScope r7 = (androidx.compose.ui.node.OwnerScope) r7
            kotlin.jvm.functions.Function1<androidx.compose.ui.node.PlaceableResult, kotlin.Unit> r13 = androidx.compose.ui.node.LookaheadCapablePlaceable.onCommitAffectingRuler
            androidx.compose.ui.node.LookaheadCapablePlaceable$captureRulers$3 r14 = new androidx.compose.ui.node.LookaheadCapablePlaceable$captureRulers$3
            r14.<init>(r1, r0)
            kotlin.jvm.functions.Function0 r14 = (kotlin.jvm.functions.Function0) r14
            r5.observeReads$ui_release(r7, r13, r14)
        La8:
            if (r3 == 0) goto L116
            r1 = r2
            androidx.collection.ObjectFloatMap r1 = (androidx.collection.ObjectFloatMap) r1
            java.lang.Object[] r5 = r1.keys
            float[] r7 = r1.values
            long[] r1 = r1.metadata
            int r13 = r1.length
            int r13 = r13 + (-2)
            if (r13 < 0) goto L116
            r14 = r11
        Lb9:
            r11 = r1[r14]
            long r9 = ~r11
            long r9 = r9 << r8
            long r9 = r9 & r11
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r15
            int r9 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r9 == 0) goto L10b
            int r9 = r14 - r13
            int r9 = ~r9
            int r9 = r9 >>> 31
            r10 = 8
            int r9 = 8 - r9
            r10 = 0
        Ld2:
            if (r10 >= r9) goto L107
            r15 = 255(0xff, double:1.26E-321)
            long r22 = r11 & r15
            r15 = 128(0x80, double:6.3E-322)
            int r20 = (r22 > r15 ? 1 : (r22 == r15 ? 0 : -1))
            if (r20 >= 0) goto L100
            int r20 = r14 << 3
            int r20 = r20 + r10
            r21 = r5[r20]
            r20 = r7[r20]
            r15 = r21
            androidx.compose.ui.layout.Ruler r15 = (androidx.compose.ui.layout.Ruler) r15
            r8 = 2143289344(0x7fc00000, float:NaN)
            float r8 = r6.getOrDefault(r15, r8)
            int r8 = (r8 > r20 ? 1 : (r8 == r20 ? 0 : -1))
            if (r8 != 0) goto Lf5
            goto L100
        Lf5:
            java.lang.Object r8 = r3.remove(r15)
            androidx.collection.MutableScatterSet r8 = (androidx.collection.MutableScatterSet) r8
            if (r8 == 0) goto L100
            r0.notifyRulerValueChange(r8)
        L100:
            r8 = 8
            long r11 = r11 >> r8
            int r10 = r10 + 1
            r8 = 7
            goto Ld2
        L107:
            r8 = 8
            if (r9 != r8) goto L116
        L10b:
            if (r14 == r13) goto L116
            int r14 = r14 + 1
            r8 = 7
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            goto Lb9
        L116:
            java.lang.Object[] r1 = r4.keys
            long[] r3 = r4.metadata
            int r4 = r3.length
            int r4 = r4 + (-2)
            if (r4 < 0) goto L177
            r5 = 0
        L120:
            r6 = r3[r5]
            long r8 = ~r6
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r6
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r11
            int r8 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r8 == 0) goto L16c
            int r8 = r5 - r4
            int r8 = ~r8
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r9 = 0
        L13a:
            if (r9 >= r8) goto L163
            r13 = 255(0xff, double:1.26E-321)
            long r15 = r6 & r13
            r17 = 128(0x80, double:6.3E-322)
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 >= 0) goto L15c
            int r15 = r5 << 3
            int r15 = r15 + r9
            r15 = r1[r15]
            androidx.compose.ui.layout.Ruler r15 = (androidx.compose.ui.layout.Ruler) r15
            boolean r16 = r2.contains(r15)
            if (r16 != 0) goto L15c
            androidx.compose.ui.node.LookaheadCapablePlaceable r10 = r24.getParent()
            if (r10 == 0) goto L15c
            r10.invalidateChildrenOfDefiningRuler(r15)
        L15c:
            r10 = 8
            long r6 = r6 >> r10
            int r9 = r9 + 1
            r10 = 7
            goto L13a
        L163:
            r10 = 8
            r13 = 255(0xff, double:1.26E-321)
            r17 = 128(0x80, double:6.3E-322)
            if (r8 != r10) goto L177
            goto L172
        L16c:
            r10 = 8
            r13 = 255(0xff, double:1.26E-321)
            r17 = 128(0x80, double:6.3E-322)
        L172:
            if (r5 == r4) goto L177
            int r5 = r5 + 1
            goto L120
        L177:
            r2.clear()
        L17a:
            return
    }

    private final androidx.compose.ui.node.LookaheadCapablePlaceable findAncestorRulerDefiner(androidx.compose.ui.layout.Ruler r4) {
            r3 = this;
            r0 = r3
        L1:
            androidx.collection.MutableObjectFloatMap<androidx.compose.ui.layout.Ruler> r1 = r0.rulerValues
            if (r1 == 0) goto Ld
            boolean r1 = r1.contains(r4)
            r2 = 1
            if (r1 != r2) goto Ld
            return r0
        Ld:
            androidx.compose.ui.node.LookaheadCapablePlaceable r1 = r0.getParent()
            if (r1 != 0) goto L14
            return r0
        L14:
            r0 = r1
            goto L1
    }

    private final void invalidateChildrenOfDefiningRuler(androidx.compose.ui.layout.Ruler r2) {
            r1 = this;
            androidx.compose.ui.node.LookaheadCapablePlaceable r0 = r1.findAncestorRulerDefiner(r2)
            androidx.collection.MutableScatterMap<androidx.compose.ui.layout.Ruler, androidx.collection.MutableScatterSet<java.lang.ref.WeakReference<androidx.compose.ui.node.LayoutNode>>> r0 = r0.rulerReaders
            if (r0 == 0) goto Lf
            java.lang.Object r2 = r0.remove(r2)
            androidx.collection.MutableScatterSet r2 = (androidx.collection.MutableScatterSet) r2
            goto L10
        Lf:
            r2 = 0
        L10:
            if (r2 == 0) goto L15
            r1.notifyRulerValueChange(r2)
        L15:
            return
    }

    private final boolean isLayoutNodeAncestor(androidx.compose.ui.node.LayoutNode r1, androidx.compose.ui.node.LayoutNode r2) {
            r0 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            androidx.compose.ui.node.LayoutNode r1 = r1.getParent$ui_release()
            if (r1 == 0) goto Lf
            boolean r1 = r0.isLayoutNodeAncestor(r1, r2)
            goto L10
        Lf:
            r1 = 0
        L10:
            return r1
    }

    public static /* synthetic */ void isLookingAhead$annotations() {
            return
    }

    private final void notifyRulerValueChange(androidx.collection.MutableScatterSet<java.lang.ref.WeakReference<androidx.compose.ui.node.LayoutNode>> r14) {
            r13 = this;
            androidx.collection.ScatterSet r14 = (androidx.collection.ScatterSet) r14
            java.lang.Object[] r0 = r14.elements
            long[] r14 = r14.metadata
            int r1 = r14.length
            int r1 = r1 + (-2)
            if (r1 < 0) goto L59
            r2 = 0
            r3 = r2
        Ld:
            r4 = r14[r3]
            long r6 = ~r4
            r8 = 7
            long r6 = r6 << r8
            long r6 = r6 & r4
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto L54
            int r6 = r3 - r1
            int r6 = ~r6
            int r6 = r6 >>> 31
            r7 = 8
            int r6 = 8 - r6
            r8 = r2
        L27:
            if (r8 >= r6) goto L52
            r9 = 255(0xff, double:1.26E-321)
            long r9 = r9 & r4
            r11 = 128(0x80, double:6.3E-322)
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 >= 0) goto L4e
            int r9 = r3 << 3
            int r9 = r9 + r8
            r9 = r0[r9]
            java.lang.ref.WeakReference r9 = (java.lang.ref.WeakReference) r9
            java.lang.Object r9 = r9.get()
            androidx.compose.ui.node.LayoutNode r9 = (androidx.compose.ui.node.LayoutNode) r9
            if (r9 == 0) goto L4e
            boolean r10 = r13.isLookingAhead()
            if (r10 == 0) goto L4b
            r9.requestLookaheadRelayout$ui_release(r2)
            goto L4e
        L4b:
            r9.requestRelayout$ui_release(r2)
        L4e:
            long r4 = r4 >> r7
            int r8 = r8 + 1
            goto L27
        L52:
            if (r6 != r7) goto L59
        L54:
            if (r3 == r1) goto L59
            int r3 = r3 + 1
            goto Ld
        L59:
            return
    }

    public abstract int calculateAlignmentLine(androidx.compose.ui.layout.AlignmentLine r1);

    public final void captureRulers$ui_release(androidx.compose.ui.layout.MeasureResult r14) {
            r13 = this;
            if (r14 == 0) goto Lb
            androidx.compose.ui.node.PlaceableResult r0 = new androidx.compose.ui.node.PlaceableResult
            r0.<init>(r14, r13)
            r13.captureRulers(r0)
            goto L64
        Lb:
            androidx.collection.MutableScatterMap<androidx.compose.ui.layout.Ruler, androidx.collection.MutableScatterSet<java.lang.ref.WeakReference<androidx.compose.ui.node.LayoutNode>>> r14 = r13.rulerReaders
            if (r14 == 0) goto L56
            androidx.collection.ScatterMap r14 = (androidx.collection.ScatterMap) r14
            java.lang.Object[] r0 = r14.values
            long[] r14 = r14.metadata
            int r1 = r14.length
            int r1 = r1 + (-2)
            if (r1 < 0) goto L56
            r2 = 0
            r3 = r2
        L1c:
            r4 = r14[r3]
            long r6 = ~r4
            r8 = 7
            long r6 = r6 << r8
            long r6 = r6 & r4
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto L51
            int r6 = r3 - r1
            int r6 = ~r6
            int r6 = r6 >>> 31
            r7 = 8
            int r6 = 8 - r6
            r8 = r2
        L36:
            if (r8 >= r6) goto L4f
            r9 = 255(0xff, double:1.26E-321)
            long r9 = r9 & r4
            r11 = 128(0x80, double:6.3E-322)
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 >= 0) goto L4b
            int r9 = r3 << 3
            int r9 = r9 + r8
            r9 = r0[r9]
            androidx.collection.MutableScatterSet r9 = (androidx.collection.MutableScatterSet) r9
            r13.notifyRulerValueChange(r9)
        L4b:
            long r4 = r4 >> r7
            int r8 = r8 + 1
            goto L36
        L4f:
            if (r6 != r7) goto L56
        L51:
            if (r3 == r1) goto L56
            int r3 = r3 + 1
            goto L1c
        L56:
            androidx.collection.MutableScatterMap<androidx.compose.ui.layout.Ruler, androidx.collection.MutableScatterSet<java.lang.ref.WeakReference<androidx.compose.ui.node.LayoutNode>>> r14 = r13.rulerReaders
            if (r14 == 0) goto L5d
            r14.clear()
        L5d:
            androidx.collection.MutableObjectFloatMap<androidx.compose.ui.layout.Ruler> r14 = r13.rulerValues
            if (r14 == 0) goto L64
            r14.clear()
        L64:
            return
    }

    public final float findRulerValue(androidx.compose.ui.layout.Ruler r4, float r5) {
            r3 = this;
            boolean r0 = r3.isPlacingForAlignment
            if (r0 == 0) goto L5
            return r5
        L5:
            r0 = r3
        L6:
            androidx.collection.MutableObjectFloatMap<androidx.compose.ui.layout.Ruler> r1 = r0.rulerValues
            r2 = 2143289344(0x7fc00000, float:NaN)
            if (r1 == 0) goto L10
            float r2 = r1.getOrDefault(r4, r2)
        L10:
            boolean r1 = java.lang.Float.isNaN(r2)
            if (r1 != 0) goto L2a
            androidx.compose.ui.node.LayoutNode r5 = r3.getLayoutNode()
            r0.addRulerReader(r5, r4)
            androidx.compose.ui.layout.LayoutCoordinates r5 = r0.getCoordinates()
            androidx.compose.ui.layout.LayoutCoordinates r0 = r3.getCoordinates()
            float r4 = r4.calculateCoordinate$ui_release(r2, r5, r0)
            return r4
        L2a:
            androidx.compose.ui.node.LookaheadCapablePlaceable r1 = r0.getParent()
            if (r1 != 0) goto L38
            androidx.compose.ui.node.LayoutNode r1 = r3.getLayoutNode()
            r0.addRulerReader(r1, r4)
            return r5
        L38:
            r0 = r1
            goto L6
    }

    @Override // androidx.compose.ui.layout.Measured
    public final int get(androidx.compose.ui.layout.AlignmentLine r4) {
            r3 = this;
            boolean r0 = r3.getHasMeasureResult()
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 != 0) goto L9
            return r1
        L9:
            int r0 = r3.calculateAlignmentLine(r4)
            if (r0 != r1) goto L10
            return r1
        L10:
            boolean r4 = r4 instanceof androidx.compose.ui.layout.VerticalAlignmentLine
            if (r4 == 0) goto L1d
            long r1 = r3.m5233getApparentToRealOffsetnOccac()
            int r4 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r1)
            goto L25
        L1d:
            long r1 = r3.m5233getApparentToRealOffsetnOccac()
            int r4 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r1)
        L25:
            int r0 = r0 + r4
            return r0
    }

    public abstract androidx.compose.ui.node.AlignmentLinesOwner getAlignmentLinesOwner();

    public abstract androidx.compose.ui.node.LookaheadCapablePlaceable getChild();

    public abstract androidx.compose.ui.layout.LayoutCoordinates getCoordinates();

    public abstract boolean getHasMeasureResult();

    @Override // androidx.compose.ui.node.MeasureScopeWithLayoutNode
    public abstract androidx.compose.ui.node.LayoutNode getLayoutNode();

    public abstract androidx.compose.ui.layout.MeasureResult getMeasureResult$ui_release();

    public abstract androidx.compose.ui.node.LookaheadCapablePlaceable getParent();

    public final androidx.compose.ui.layout.Placeable.PlacementScope getPlacementScope() {
            r1 = this;
            androidx.compose.ui.layout.Placeable$PlacementScope r0 = r1.placementScope
            return r0
    }

    /* renamed from: getPosition-nOcc-ac  reason: not valid java name */
    public abstract long mo5353getPositionnOccac();

    public final androidx.compose.ui.layout.RulerScope getRulerScope() {
            r1 = this;
            androidx.compose.ui.layout.RulerScope r0 = r1._rulerScope
            if (r0 != 0) goto Lb
            androidx.compose.ui.node.LookaheadCapablePlaceable$rulerScope$1 r0 = new androidx.compose.ui.node.LookaheadCapablePlaceable$rulerScope$1
            r0.<init>(r1)
            androidx.compose.ui.layout.RulerScope r0 = (androidx.compose.ui.layout.RulerScope) r0
        Lb:
            return r0
    }

    protected final void invalidateAlignmentLinesFromPositionChange(androidx.compose.ui.node.NodeCoordinator r3) {
            r2 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r3.getWrapped$ui_release()
            if (r0 == 0) goto Lb
            androidx.compose.ui.node.LayoutNode r0 = r0.getLayoutNode()
            goto Lc
        Lb:
            r0 = 0
        Lc:
            androidx.compose.ui.node.LayoutNode r1 = r3.getLayoutNode()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L22
            androidx.compose.ui.node.AlignmentLinesOwner r3 = r3.getAlignmentLinesOwner()
            androidx.compose.ui.node.AlignmentLines r3 = r3.getAlignmentLines()
            r3.onAlignmentsChanged()
            goto L35
        L22:
            androidx.compose.ui.node.AlignmentLinesOwner r3 = r3.getAlignmentLinesOwner()
            androidx.compose.ui.node.AlignmentLinesOwner r3 = r3.getParentAlignmentLinesOwner()
            if (r3 == 0) goto L35
            androidx.compose.ui.node.AlignmentLines r3 = r3.getAlignmentLines()
            if (r3 == 0) goto L35
            r3.onAlignmentsChanged()
        L35:
            return
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
    public boolean isLookingAhead() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.compose.ui.node.MotionReferencePlacementDelegate
    public boolean isPlacedUnderMotionFrameOfReference() {
            r1 = this;
            boolean r0 = r1.isPlacedUnderMotionFrameOfReference
            return r0
    }

    public final boolean isPlacingForAlignment$ui_release() {
            r1 = this;
            boolean r0 = r1.isPlacingForAlignment
            return r0
    }

    public final boolean isShallowPlacing$ui_release() {
            r1 = this;
            boolean r0 = r1.isShallowPlacing
            return r0
    }

    @Override // androidx.compose.ui.layout.MeasureScope
    public androidx.compose.ui.layout.MeasureResult layout(int r9, int r10, java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> r11, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.RulerScope, kotlin.Unit> r12, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit> r13) {
            r8 = this;
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r1 = r9 & r0
            if (r1 != 0) goto Lb
            r0 = r0 & r10
            if (r0 != 0) goto Lb
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            if (r0 != 0) goto L30
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Size("
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r9)
            java.lang.String r1 = " x "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r10)
            java.lang.String r1 = ") is out of range. Each dimension must be between 0 and 16777215."
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        L30:
            androidx.compose.ui.node.LookaheadCapablePlaceable$layout$1 r0 = new androidx.compose.ui.node.LookaheadCapablePlaceable$layout$1
            r1 = r0
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r7 = r8
            r1.<init>(r2, r3, r4, r5, r6, r7)
            androidx.compose.ui.layout.MeasureResult r0 = (androidx.compose.ui.layout.MeasureResult) r0
            return r0
    }

    public final void provideRelativeRulerValue(androidx.compose.ui.layout.Ruler r5, float r6) {
            r4 = this;
            androidx.collection.MutableObjectFloatMap<androidx.compose.ui.layout.Ruler> r0 = r4.rulerValues
            if (r0 != 0) goto Le
            androidx.collection.MutableObjectFloatMap r0 = new androidx.collection.MutableObjectFloatMap
            r1 = 1
            r2 = 0
            r3 = 0
            r0.<init>(r3, r1, r2)
            r4.rulerValues = r0
        Le:
            androidx.compose.ui.unit.LayoutDirection r1 = r4.getLayoutDirection()
            androidx.compose.ui.unit.LayoutDirection r2 = androidx.compose.ui.unit.LayoutDirection.Ltr
            if (r1 != r2) goto L17
            goto L1e
        L17:
            int r1 = r4.getWidth()
            float r1 = (float) r1
            float r6 = r1 - r6
        L1e:
            r0.set(r5, r6)
            return
    }

    public final void provideRulerValue(androidx.compose.ui.layout.Ruler r5, float r6) {
            r4 = this;
            androidx.collection.MutableObjectFloatMap<androidx.compose.ui.layout.Ruler> r0 = r4.rulerValues
            if (r0 != 0) goto Le
            androidx.collection.MutableObjectFloatMap r0 = new androidx.collection.MutableObjectFloatMap
            r1 = 1
            r2 = 0
            r3 = 0
            r0.<init>(r3, r1, r2)
            r4.rulerValues = r0
        Le:
            r0.set(r5, r6)
            return
    }

    public abstract void replace$ui_release();

    @Override // androidx.compose.ui.node.MotionReferencePlacementDelegate
    public void setPlacedUnderMotionFrameOfReference(boolean r1) {
            r0 = this;
            r0.isPlacedUnderMotionFrameOfReference = r1
            return
    }

    public final void setPlacingForAlignment$ui_release(boolean r1) {
            r0 = this;
            r0.isPlacingForAlignment = r1
            return
    }

    public final void setShallowPlacing$ui_release(boolean r1) {
            r0 = this;
            r0.isShallowPlacing = r1
            return
    }
}
