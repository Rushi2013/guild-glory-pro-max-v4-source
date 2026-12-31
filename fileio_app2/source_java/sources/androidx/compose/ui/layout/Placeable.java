package androidx.compose.ui.layout;
/* compiled from: Placeable.kt */
@kotlin.Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001:\u0001,B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0002J=\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\"2\u0019\u0010#\u001a\u0015\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u001e\u0018\u00010$¢\u0006\u0002\b&H$ø\u0001\u0000¢\u0006\u0004\b'\u0010(J*\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\"2\u0006\u0010)\u001a\u00020*H\u0014ø\u0001\u0000¢\u0006\u0004\b'\u0010+R&\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@BX\u0084\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u001e\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR,\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0010@DX\u0084\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u001a\u0004\b\u0012\u0010\u0007\"\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\fR,\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u0017@DX\u0084\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u001a\u0004\b\u0019\u0010\u0007\"\u0004\b\u001a\u0010\u0014R\u001e\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006-"}, d2 = {"Landroidx/compose/ui/layout/Placeable;", "Landroidx/compose/ui/layout/Measured;", "()V", "<set-?>", "Landroidx/compose/ui/unit/IntOffset;", "apparentToRealOffset", "getApparentToRealOffset-nOcc-ac", "()J", "J", "", "height", "getHeight", "()I", "measuredHeight", "getMeasuredHeight", "value", "Landroidx/compose/ui/unit/IntSize;", "measuredSize", "getMeasuredSize-YbymL2g", "setMeasuredSize-ozmzZPI", "(J)V", "measuredWidth", "getMeasuredWidth", "Landroidx/compose/ui/unit/Constraints;", "measurementConstraints", "getMeasurementConstraints-msEJaDk", "setMeasurementConstraints-BRTryo0", "width", "getWidth", "onMeasuredSizeChanged", "", "placeAt", "position", "zIndex", "", "layerBlock", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "Lkotlin/ExtensionFunctionType;", "placeAt-f8xVGno", "(JFLkotlin/jvm/functions/Function1;)V", "layer", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "(JFLandroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "PlacementScope", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class Placeable implements androidx.compose.ui.layout.Measured {
    public static final int $stable = 8;
    private long apparentToRealOffset;
    private int height;
    private long measuredSize;
    private long measurementConstraints;
    private int width;

    /* compiled from: Placeable.kt */
    @kotlin.Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b'\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001f\u0010\u0011\u001a\u00020\u00122\u0017\u0010\u0013\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00120\u0014¢\u0006\u0002\b\u0015J\u0014\u0010\u0016\u001a\u00020\u0017*\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0017H\u0016J\f\u0010\u001a\u001a\u00020\u0012*\u00020\u001bH\u0002J&\u0010\u001c\u001a\u00020\u0012*\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u0017ø\u0001\u0000¢\u0006\u0004\b \u0010!J$\u0010\u001c\u001a\u00020\u0012*\u00020\u001b2\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u000e2\b\b\u0002\u0010\u001f\u001a\u00020\u0017JD\u0010$\u001a\u00020\u0012*\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00172\u001b\b\b\u0010%\u001a\u0015\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0014¢\u0006\u0002\b\u0015H\u0080\bø\u0001\u0000¢\u0006\u0004\b'\u0010(J/\u0010$\u001a\u00020\u0012*\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00172\u0006\u0010)\u001a\u00020*H\u0080\bø\u0001\u0000¢\u0006\u0004\b'\u0010+JD\u0010,\u001a\u00020\u0012*\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00172\u001b\b\b\u0010%\u001a\u0015\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0014¢\u0006\u0002\b\u0015H\u0080\bø\u0001\u0000¢\u0006\u0004\b-\u0010(J/\u0010,\u001a\u00020\u0012*\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00172\u0006\u0010)\u001a\u00020*H\u0080\bø\u0001\u0000¢\u0006\u0004\b-\u0010+J&\u0010.\u001a\u00020\u0012*\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u0017ø\u0001\u0000¢\u0006\u0004\b/\u0010!J$\u0010.\u001a\u00020\u0012*\u00020\u001b2\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u000e2\b\b\u0002\u0010\u001f\u001a\u00020\u0017J.\u00100\u001a\u00020\u0012*\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020*2\b\b\u0002\u0010\u001f\u001a\u00020\u0017ø\u0001\u0000¢\u0006\u0004\b1\u00102JA\u00100\u001a\u00020\u0012*\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u00172\u0019\b\u0002\u0010%\u001a\u0013\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00120\u0014¢\u0006\u0002\b\u0015ø\u0001\u0000¢\u0006\u0004\b1\u0010(J,\u00100\u001a\u00020\u0012*\u00020\u001b2\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020*2\b\b\u0002\u0010\u001f\u001a\u00020\u0017J?\u00100\u001a\u00020\u0012*\u00020\u001b2\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u000e2\b\b\u0002\u0010\u001f\u001a\u00020\u00172\u0019\b\u0002\u0010%\u001a\u0013\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00120\u0014¢\u0006\u0002\b\u0015J.\u00103\u001a\u00020\u0012*\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020*2\b\b\u0002\u0010\u001f\u001a\u00020\u0017ø\u0001\u0000¢\u0006\u0004\b4\u00102JA\u00103\u001a\u00020\u0012*\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u00172\u0019\b\u0002\u0010%\u001a\u0013\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00120\u0014¢\u0006\u0002\b\u0015ø\u0001\u0000¢\u0006\u0004\b4\u0010(J,\u00103\u001a\u00020\u0012*\u00020\u001b2\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020*2\b\b\u0002\u0010\u001f\u001a\u00020\u0017J?\u00103\u001a\u00020\u0012*\u00020\u001b2\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u000e2\b\b\u0002\u0010\u001f\u001a\u00020\u00172\u0019\b\u0002\u0010%\u001a\u0013\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00120\u0014¢\u0006\u0002\b\u0015R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u00020\nX¤\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0012\u0010\r\u001a\u00020\u000eX¤\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00065"}, d2 = {"Landroidx/compose/ui/layout/Placeable$PlacementScope;", "", "()V", "coordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "getCoordinates", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "motionFrameOfReferencePlacement", "", "parentLayoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getParentLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "parentWidth", "", "getParentWidth", "()I", "withMotionFrameOfReferencePlacement", "", "block", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "current", "", "Landroidx/compose/ui/layout/Ruler;", "defaultValue", "handleMotionFrameOfReferencePlacement", "Landroidx/compose/ui/layout/Placeable;", "place", "position", "Landroidx/compose/ui/unit/IntOffset;", "zIndex", "place-70tqf50", "(Landroidx/compose/ui/layout/Placeable;JF)V", "x", "y", "placeApparentToRealOffset", "layerBlock", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "placeApparentToRealOffset-aW-9-wM$ui_release", "(Landroidx/compose/ui/layout/Placeable;JFLkotlin/jvm/functions/Function1;)V", "layer", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "(Landroidx/compose/ui/layout/Placeable;JFLandroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "placeAutoMirrored", "placeAutoMirrored-aW-9-wM$ui_release", "placeRelative", "placeRelative-70tqf50", "placeRelativeWithLayer", "placeRelativeWithLayer-aW-9-wM", "(Landroidx/compose/ui/layout/Placeable;JLandroidx/compose/ui/graphics/layer/GraphicsLayer;F)V", "placeWithLayer", "placeWithLayer-aW-9-wM", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @androidx.compose.ui.layout.PlacementScopeMarker
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static abstract class PlacementScope {
        public static final int $stable = 8;
        private boolean motionFrameOfReferencePlacement;

        static {
                return
        }

        public PlacementScope() {
                r0 = this;
                r0.<init>()
                return
        }

        public static final /* synthetic */ androidx.compose.ui.unit.LayoutDirection access$getParentLayoutDirection(androidx.compose.ui.layout.Placeable.PlacementScope r0) {
                androidx.compose.ui.unit.LayoutDirection r0 = r0.getParentLayoutDirection()
                return r0
        }

        public static final /* synthetic */ int access$getParentWidth(androidx.compose.ui.layout.Placeable.PlacementScope r0) {
                int r0 = r0.getParentWidth()
                return r0
        }

        public static final /* synthetic */ void access$handleMotionFrameOfReferencePlacement(androidx.compose.ui.layout.Placeable.PlacementScope r0, androidx.compose.ui.layout.Placeable r1) {
                r0.handleMotionFrameOfReferencePlacement(r1)
                return
        }

        private final void handleMotionFrameOfReferencePlacement(androidx.compose.ui.layout.Placeable r2) {
                r1 = this;
                boolean r0 = r2 instanceof androidx.compose.ui.node.MotionReferencePlacementDelegate
                if (r0 == 0) goto Lb
                androidx.compose.ui.node.MotionReferencePlacementDelegate r2 = (androidx.compose.ui.node.MotionReferencePlacementDelegate) r2
                boolean r0 = r1.motionFrameOfReferencePlacement
                r2.setPlacedUnderMotionFrameOfReference(r0)
            Lb:
                return
        }

        public static /* synthetic */ void place$default(androidx.compose.ui.layout.Placeable.PlacementScope r0, androidx.compose.ui.layout.Placeable r1, int r2, int r3, float r4, int r5, java.lang.Object r6) {
                if (r6 != 0) goto Lb
                r5 = r5 & 4
                if (r5 == 0) goto L7
                r4 = 0
            L7:
                r0.place(r1, r2, r3, r4)
                return
            Lb:
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Super calls with default arguments not supported in this target, function: place"
                r0.<init>(r1)
                throw r0
        }

        /* renamed from: place-70tqf50$default  reason: not valid java name */
        public static /* synthetic */ void m5239place70tqf50$default(androidx.compose.ui.layout.Placeable.PlacementScope r0, androidx.compose.ui.layout.Placeable r1, long r2, float r4, int r5, java.lang.Object r6) {
                if (r6 != 0) goto Lb
                r5 = r5 & 2
                if (r5 == 0) goto L7
                r4 = 0
            L7:
                r0.m5245place70tqf50(r1, r2, r4)
                return
            Lb:
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Super calls with default arguments not supported in this target, function: place-70tqf50"
                r0.<init>(r1)
                throw r0
        }

        public static /* synthetic */ void placeRelative$default(androidx.compose.ui.layout.Placeable.PlacementScope r0, androidx.compose.ui.layout.Placeable r1, int r2, int r3, float r4, int r5, java.lang.Object r6) {
                if (r6 != 0) goto Lb
                r5 = r5 & 4
                if (r5 == 0) goto L7
                r4 = 0
            L7:
                r0.placeRelative(r1, r2, r3, r4)
                return
            Lb:
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Super calls with default arguments not supported in this target, function: placeRelative"
                r0.<init>(r1)
                throw r0
        }

        /* renamed from: placeRelative-70tqf50$default  reason: not valid java name */
        public static /* synthetic */ void m5240placeRelative70tqf50$default(androidx.compose.ui.layout.Placeable.PlacementScope r0, androidx.compose.ui.layout.Placeable r1, long r2, float r4, int r5, java.lang.Object r6) {
                if (r6 != 0) goto Lb
                r5 = r5 & 2
                if (r5 == 0) goto L7
                r4 = 0
            L7:
                r0.m5250placeRelative70tqf50(r1, r2, r4)
                return
            Lb:
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Super calls with default arguments not supported in this target, function: placeRelative-70tqf50"
                r0.<init>(r1)
                throw r0
        }

        public static /* synthetic */ void placeRelativeWithLayer$default(androidx.compose.ui.layout.Placeable.PlacementScope r6, androidx.compose.ui.layout.Placeable r7, int r8, int r9, float r10, kotlin.jvm.functions.Function1 r11, int r12, java.lang.Object r13) {
                if (r13 != 0) goto L19
                r13 = r12 & 4
                if (r13 == 0) goto L7
                r10 = 0
            L7:
                r4 = r10
                r10 = r12 & 8
                if (r10 == 0) goto L10
                kotlin.jvm.functions.Function1 r11 = androidx.compose.ui.layout.PlaceableKt.access$getDefaultLayerBlock$p()
            L10:
                r5 = r11
                r0 = r6
                r1 = r7
                r2 = r8
                r3 = r9
                r0.placeRelativeWithLayer(r1, r2, r3, r4, r5)
                return
            L19:
                java.lang.UnsupportedOperationException r6 = new java.lang.UnsupportedOperationException
                java.lang.String r7 = "Super calls with default arguments not supported in this target, function: placeRelativeWithLayer"
                r6.<init>(r7)
                throw r6
        }

        public static /* synthetic */ void placeRelativeWithLayer$default(androidx.compose.ui.layout.Placeable.PlacementScope r6, androidx.compose.ui.layout.Placeable r7, int r8, int r9, androidx.compose.ui.graphics.layer.GraphicsLayer r10, float r11, int r12, java.lang.Object r13) {
                if (r13 != 0) goto L11
                r12 = r12 & 8
                if (r12 == 0) goto L7
                r11 = 0
            L7:
                r5 = r11
                r0 = r6
                r1 = r7
                r2 = r8
                r3 = r9
                r4 = r10
                r0.placeRelativeWithLayer(r1, r2, r3, r4, r5)
                return
            L11:
                java.lang.UnsupportedOperationException r6 = new java.lang.UnsupportedOperationException
                java.lang.String r7 = "Super calls with default arguments not supported in this target, function: placeRelativeWithLayer"
                r6.<init>(r7)
                throw r6
        }

        /* renamed from: placeRelativeWithLayer-aW-9-wM$default  reason: not valid java name */
        public static /* synthetic */ void m5241placeRelativeWithLayeraW9wM$default(androidx.compose.ui.layout.Placeable.PlacementScope r6, androidx.compose.ui.layout.Placeable r7, long r8, float r10, kotlin.jvm.functions.Function1 r11, int r12, java.lang.Object r13) {
                if (r13 != 0) goto L18
                r13 = r12 & 2
                if (r13 == 0) goto L7
                r10 = 0
            L7:
                r4 = r10
                r10 = r12 & 4
                if (r10 == 0) goto L10
                kotlin.jvm.functions.Function1 r11 = androidx.compose.ui.layout.PlaceableKt.access$getDefaultLayerBlock$p()
            L10:
                r5 = r11
                r0 = r6
                r1 = r7
                r2 = r8
                r0.m5251placeRelativeWithLayeraW9wM(r1, r2, r4, r5)
                return
            L18:
                java.lang.UnsupportedOperationException r6 = new java.lang.UnsupportedOperationException
                java.lang.String r7 = "Super calls with default arguments not supported in this target, function: placeRelativeWithLayer-aW-9-wM"
                r6.<init>(r7)
                throw r6
        }

        /* renamed from: placeRelativeWithLayer-aW-9-wM$default  reason: not valid java name */
        public static /* synthetic */ void m5242placeRelativeWithLayeraW9wM$default(androidx.compose.ui.layout.Placeable.PlacementScope r6, androidx.compose.ui.layout.Placeable r7, long r8, androidx.compose.ui.graphics.layer.GraphicsLayer r10, float r11, int r12, java.lang.Object r13) {
                if (r13 != 0) goto L10
                r12 = r12 & 4
                if (r12 == 0) goto L7
                r11 = 0
            L7:
                r5 = r11
                r0 = r6
                r1 = r7
                r2 = r8
                r4 = r10
                r0.m5252placeRelativeWithLayeraW9wM(r1, r2, r4, r5)
                return
            L10:
                java.lang.UnsupportedOperationException r6 = new java.lang.UnsupportedOperationException
                java.lang.String r7 = "Super calls with default arguments not supported in this target, function: placeRelativeWithLayer-aW-9-wM"
                r6.<init>(r7)
                throw r6
        }

        public static /* synthetic */ void placeWithLayer$default(androidx.compose.ui.layout.Placeable.PlacementScope r6, androidx.compose.ui.layout.Placeable r7, int r8, int r9, float r10, kotlin.jvm.functions.Function1 r11, int r12, java.lang.Object r13) {
                if (r13 != 0) goto L19
                r13 = r12 & 4
                if (r13 == 0) goto L7
                r10 = 0
            L7:
                r4 = r10
                r10 = r12 & 8
                if (r10 == 0) goto L10
                kotlin.jvm.functions.Function1 r11 = androidx.compose.ui.layout.PlaceableKt.access$getDefaultLayerBlock$p()
            L10:
                r5 = r11
                r0 = r6
                r1 = r7
                r2 = r8
                r3 = r9
                r0.placeWithLayer(r1, r2, r3, r4, r5)
                return
            L19:
                java.lang.UnsupportedOperationException r6 = new java.lang.UnsupportedOperationException
                java.lang.String r7 = "Super calls with default arguments not supported in this target, function: placeWithLayer"
                r6.<init>(r7)
                throw r6
        }

        public static /* synthetic */ void placeWithLayer$default(androidx.compose.ui.layout.Placeable.PlacementScope r6, androidx.compose.ui.layout.Placeable r7, int r8, int r9, androidx.compose.ui.graphics.layer.GraphicsLayer r10, float r11, int r12, java.lang.Object r13) {
                if (r13 != 0) goto L11
                r12 = r12 & 8
                if (r12 == 0) goto L7
                r11 = 0
            L7:
                r5 = r11
                r0 = r6
                r1 = r7
                r2 = r8
                r3 = r9
                r4 = r10
                r0.placeWithLayer(r1, r2, r3, r4, r5)
                return
            L11:
                java.lang.UnsupportedOperationException r6 = new java.lang.UnsupportedOperationException
                java.lang.String r7 = "Super calls with default arguments not supported in this target, function: placeWithLayer"
                r6.<init>(r7)
                throw r6
        }

        /* renamed from: placeWithLayer-aW-9-wM$default  reason: not valid java name */
        public static /* synthetic */ void m5243placeWithLayeraW9wM$default(androidx.compose.ui.layout.Placeable.PlacementScope r6, androidx.compose.ui.layout.Placeable r7, long r8, float r10, kotlin.jvm.functions.Function1 r11, int r12, java.lang.Object r13) {
                if (r13 != 0) goto L18
                r13 = r12 & 2
                if (r13 == 0) goto L7
                r10 = 0
            L7:
                r4 = r10
                r10 = r12 & 4
                if (r10 == 0) goto L10
                kotlin.jvm.functions.Function1 r11 = androidx.compose.ui.layout.PlaceableKt.access$getDefaultLayerBlock$p()
            L10:
                r5 = r11
                r0 = r6
                r1 = r7
                r2 = r8
                r0.m5253placeWithLayeraW9wM(r1, r2, r4, r5)
                return
            L18:
                java.lang.UnsupportedOperationException r6 = new java.lang.UnsupportedOperationException
                java.lang.String r7 = "Super calls with default arguments not supported in this target, function: placeWithLayer-aW-9-wM"
                r6.<init>(r7)
                throw r6
        }

        /* renamed from: placeWithLayer-aW-9-wM$default  reason: not valid java name */
        public static /* synthetic */ void m5244placeWithLayeraW9wM$default(androidx.compose.ui.layout.Placeable.PlacementScope r6, androidx.compose.ui.layout.Placeable r7, long r8, androidx.compose.ui.graphics.layer.GraphicsLayer r10, float r11, int r12, java.lang.Object r13) {
                if (r13 != 0) goto L10
                r12 = r12 & 4
                if (r12 == 0) goto L7
                r11 = 0
            L7:
                r5 = r11
                r0 = r6
                r1 = r7
                r2 = r8
                r4 = r10
                r0.m5254placeWithLayeraW9wM(r1, r2, r4, r5)
                return
            L10:
                java.lang.UnsupportedOperationException r6 = new java.lang.UnsupportedOperationException
                java.lang.String r7 = "Super calls with default arguments not supported in this target, function: placeWithLayer-aW-9-wM"
                r6.<init>(r7)
                throw r6
        }

        public float current(androidx.compose.ui.layout.Ruler r1, float r2) {
                r0 = this;
                return r2
        }

        public androidx.compose.ui.layout.LayoutCoordinates getCoordinates() {
                r1 = this;
                r0 = 0
                return r0
        }

        protected abstract androidx.compose.ui.unit.LayoutDirection getParentLayoutDirection();

        protected abstract int getParentWidth();

        public final void place(androidx.compose.ui.layout.Placeable r3, int r4, int r5, float r6) {
                r2 = this;
                long r4 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r4, r5)
                access$handleMotionFrameOfReferencePlacement(r2, r3)
                long r0 = androidx.compose.ui.layout.Placeable.m5230access$getApparentToRealOffsetnOccac(r3)
                long r4 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r4, r0)
                r0 = 0
                androidx.compose.ui.layout.Placeable.m5232access$placeAtf8xVGno(r3, r4, r6, r0)
                return
        }

        /* renamed from: place-70tqf50  reason: not valid java name */
        public final void m5245place70tqf50(androidx.compose.ui.layout.Placeable r3, long r4, float r6) {
                r2 = this;
                access$handleMotionFrameOfReferencePlacement(r2, r3)
                long r0 = androidx.compose.ui.layout.Placeable.m5230access$getApparentToRealOffsetnOccac(r3)
                long r4 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r4, r0)
                r0 = 0
                androidx.compose.ui.layout.Placeable.m5232access$placeAtf8xVGno(r3, r4, r6, r0)
                return
        }

        /* renamed from: placeApparentToRealOffset-aW-9-wM$ui_release  reason: not valid java name */
        public final void m5246placeApparentToRealOffsetaW9wM$ui_release(androidx.compose.ui.layout.Placeable r3, long r4, float r6, androidx.compose.ui.graphics.layer.GraphicsLayer r7) {
                r2 = this;
                access$handleMotionFrameOfReferencePlacement(r2, r3)
                long r0 = androidx.compose.ui.layout.Placeable.m5230access$getApparentToRealOffsetnOccac(r3)
                long r4 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r4, r0)
                androidx.compose.ui.layout.Placeable.m5231access$placeAtf8xVGno(r3, r4, r6, r7)
                return
        }

        /* renamed from: placeApparentToRealOffset-aW-9-wM$ui_release  reason: not valid java name */
        public final void m5247placeApparentToRealOffsetaW9wM$ui_release(androidx.compose.ui.layout.Placeable r3, long r4, float r6, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> r7) {
                r2 = this;
                access$handleMotionFrameOfReferencePlacement(r2, r3)
                long r0 = androidx.compose.ui.layout.Placeable.m5230access$getApparentToRealOffsetnOccac(r3)
                long r4 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r4, r0)
                androidx.compose.ui.layout.Placeable.m5232access$placeAtf8xVGno(r3, r4, r6, r7)
                return
        }

        /* renamed from: placeAutoMirrored-aW-9-wM$ui_release  reason: not valid java name */
        public final void m5248placeAutoMirroredaW9wM$ui_release(androidx.compose.ui.layout.Placeable r3, long r4, float r6, androidx.compose.ui.graphics.layer.GraphicsLayer r7) {
                r2 = this;
                androidx.compose.ui.unit.LayoutDirection r0 = access$getParentLayoutDirection(r2)
                androidx.compose.ui.unit.LayoutDirection r1 = androidx.compose.ui.unit.LayoutDirection.Ltr
                if (r0 == r1) goto L34
                int r0 = access$getParentWidth(r2)
                if (r0 != 0) goto Lf
                goto L34
            Lf:
                int r0 = access$getParentWidth(r2)
                int r1 = r3.getWidth()
                int r0 = r0 - r1
                int r1 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r4)
                int r0 = r0 - r1
                int r4 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r4)
                long r4 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r0, r4)
                access$handleMotionFrameOfReferencePlacement(r2, r3)
                long r0 = androidx.compose.ui.layout.Placeable.m5230access$getApparentToRealOffsetnOccac(r3)
                long r4 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r4, r0)
                androidx.compose.ui.layout.Placeable.m5231access$placeAtf8xVGno(r3, r4, r6, r7)
                goto L42
            L34:
                access$handleMotionFrameOfReferencePlacement(r2, r3)
                long r0 = androidx.compose.ui.layout.Placeable.m5230access$getApparentToRealOffsetnOccac(r3)
                long r4 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r4, r0)
                androidx.compose.ui.layout.Placeable.m5231access$placeAtf8xVGno(r3, r4, r6, r7)
            L42:
                return
        }

        /* renamed from: placeAutoMirrored-aW-9-wM$ui_release  reason: not valid java name */
        public final void m5249placeAutoMirroredaW9wM$ui_release(androidx.compose.ui.layout.Placeable r3, long r4, float r6, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> r7) {
                r2 = this;
                androidx.compose.ui.unit.LayoutDirection r0 = access$getParentLayoutDirection(r2)
                androidx.compose.ui.unit.LayoutDirection r1 = androidx.compose.ui.unit.LayoutDirection.Ltr
                if (r0 == r1) goto L34
                int r0 = access$getParentWidth(r2)
                if (r0 != 0) goto Lf
                goto L34
            Lf:
                int r0 = access$getParentWidth(r2)
                int r1 = r3.getWidth()
                int r0 = r0 - r1
                int r1 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r4)
                int r0 = r0 - r1
                int r4 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r4)
                long r4 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r0, r4)
                access$handleMotionFrameOfReferencePlacement(r2, r3)
                long r0 = androidx.compose.ui.layout.Placeable.m5230access$getApparentToRealOffsetnOccac(r3)
                long r4 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r4, r0)
                androidx.compose.ui.layout.Placeable.m5232access$placeAtf8xVGno(r3, r4, r6, r7)
                goto L42
            L34:
                access$handleMotionFrameOfReferencePlacement(r2, r3)
                long r0 = androidx.compose.ui.layout.Placeable.m5230access$getApparentToRealOffsetnOccac(r3)
                long r4 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r4, r0)
                androidx.compose.ui.layout.Placeable.m5232access$placeAtf8xVGno(r3, r4, r6, r7)
            L42:
                return
        }

        public final void placeRelative(androidx.compose.ui.layout.Placeable r4, int r5, int r6, float r7) {
                r3 = this;
                long r5 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r5, r6)
                androidx.compose.ui.unit.LayoutDirection r0 = access$getParentLayoutDirection(r3)
                androidx.compose.ui.unit.LayoutDirection r1 = androidx.compose.ui.unit.LayoutDirection.Ltr
                r2 = 0
                if (r0 == r1) goto L39
                int r0 = access$getParentWidth(r3)
                if (r0 != 0) goto L14
                goto L39
            L14:
                int r0 = access$getParentWidth(r3)
                int r1 = r4.getWidth()
                int r0 = r0 - r1
                int r1 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r5)
                int r0 = r0 - r1
                int r5 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r5)
                long r5 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r0, r5)
                access$handleMotionFrameOfReferencePlacement(r3, r4)
                long r0 = androidx.compose.ui.layout.Placeable.m5230access$getApparentToRealOffsetnOccac(r4)
                long r5 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r5, r0)
                androidx.compose.ui.layout.Placeable.m5232access$placeAtf8xVGno(r4, r5, r7, r2)
                goto L47
            L39:
                access$handleMotionFrameOfReferencePlacement(r3, r4)
                long r0 = androidx.compose.ui.layout.Placeable.m5230access$getApparentToRealOffsetnOccac(r4)
                long r5 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r5, r0)
                androidx.compose.ui.layout.Placeable.m5232access$placeAtf8xVGno(r4, r5, r7, r2)
            L47:
                return
        }

        /* renamed from: placeRelative-70tqf50  reason: not valid java name */
        public final void m5250placeRelative70tqf50(androidx.compose.ui.layout.Placeable r4, long r5, float r7) {
                r3 = this;
                androidx.compose.ui.unit.LayoutDirection r0 = access$getParentLayoutDirection(r3)
                androidx.compose.ui.unit.LayoutDirection r1 = androidx.compose.ui.unit.LayoutDirection.Ltr
                r2 = 0
                if (r0 == r1) goto L35
                int r0 = access$getParentWidth(r3)
                if (r0 != 0) goto L10
                goto L35
            L10:
                int r0 = access$getParentWidth(r3)
                int r1 = r4.getWidth()
                int r0 = r0 - r1
                int r1 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r5)
                int r0 = r0 - r1
                int r5 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r5)
                long r5 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r0, r5)
                access$handleMotionFrameOfReferencePlacement(r3, r4)
                long r0 = androidx.compose.ui.layout.Placeable.m5230access$getApparentToRealOffsetnOccac(r4)
                long r5 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r5, r0)
                androidx.compose.ui.layout.Placeable.m5232access$placeAtf8xVGno(r4, r5, r7, r2)
                goto L43
            L35:
                access$handleMotionFrameOfReferencePlacement(r3, r4)
                long r0 = androidx.compose.ui.layout.Placeable.m5230access$getApparentToRealOffsetnOccac(r4)
                long r5 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r5, r0)
                androidx.compose.ui.layout.Placeable.m5232access$placeAtf8xVGno(r4, r5, r7, r2)
            L43:
                return
        }

        public final void placeRelativeWithLayer(androidx.compose.ui.layout.Placeable r3, int r4, int r5, float r6, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> r7) {
                r2 = this;
                long r4 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r4, r5)
                androidx.compose.ui.unit.LayoutDirection r0 = access$getParentLayoutDirection(r2)
                androidx.compose.ui.unit.LayoutDirection r1 = androidx.compose.ui.unit.LayoutDirection.Ltr
                if (r0 == r1) goto L38
                int r0 = access$getParentWidth(r2)
                if (r0 != 0) goto L13
                goto L38
            L13:
                int r0 = access$getParentWidth(r2)
                int r1 = r3.getWidth()
                int r0 = r0 - r1
                int r1 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r4)
                int r0 = r0 - r1
                int r4 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r4)
                long r4 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r0, r4)
                access$handleMotionFrameOfReferencePlacement(r2, r3)
                long r0 = androidx.compose.ui.layout.Placeable.m5230access$getApparentToRealOffsetnOccac(r3)
                long r4 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r4, r0)
                androidx.compose.ui.layout.Placeable.m5232access$placeAtf8xVGno(r3, r4, r6, r7)
                goto L46
            L38:
                access$handleMotionFrameOfReferencePlacement(r2, r3)
                long r0 = androidx.compose.ui.layout.Placeable.m5230access$getApparentToRealOffsetnOccac(r3)
                long r4 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r4, r0)
                androidx.compose.ui.layout.Placeable.m5232access$placeAtf8xVGno(r3, r4, r6, r7)
            L46:
                return
        }

        public final void placeRelativeWithLayer(androidx.compose.ui.layout.Placeable r3, int r4, int r5, androidx.compose.ui.graphics.layer.GraphicsLayer r6, float r7) {
                r2 = this;
                long r4 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r4, r5)
                androidx.compose.ui.unit.LayoutDirection r0 = access$getParentLayoutDirection(r2)
                androidx.compose.ui.unit.LayoutDirection r1 = androidx.compose.ui.unit.LayoutDirection.Ltr
                if (r0 == r1) goto L38
                int r0 = access$getParentWidth(r2)
                if (r0 != 0) goto L13
                goto L38
            L13:
                int r0 = access$getParentWidth(r2)
                int r1 = r3.getWidth()
                int r0 = r0 - r1
                int r1 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r4)
                int r0 = r0 - r1
                int r4 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r4)
                long r4 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r0, r4)
                access$handleMotionFrameOfReferencePlacement(r2, r3)
                long r0 = androidx.compose.ui.layout.Placeable.m5230access$getApparentToRealOffsetnOccac(r3)
                long r4 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r4, r0)
                androidx.compose.ui.layout.Placeable.m5231access$placeAtf8xVGno(r3, r4, r7, r6)
                goto L46
            L38:
                access$handleMotionFrameOfReferencePlacement(r2, r3)
                long r0 = androidx.compose.ui.layout.Placeable.m5230access$getApparentToRealOffsetnOccac(r3)
                long r4 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r4, r0)
                androidx.compose.ui.layout.Placeable.m5231access$placeAtf8xVGno(r3, r4, r7, r6)
            L46:
                return
        }

        /* renamed from: placeRelativeWithLayer-aW-9-wM  reason: not valid java name */
        public final void m5251placeRelativeWithLayeraW9wM(androidx.compose.ui.layout.Placeable r3, long r4, float r6, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> r7) {
                r2 = this;
                androidx.compose.ui.unit.LayoutDirection r0 = access$getParentLayoutDirection(r2)
                androidx.compose.ui.unit.LayoutDirection r1 = androidx.compose.ui.unit.LayoutDirection.Ltr
                if (r0 == r1) goto L34
                int r0 = access$getParentWidth(r2)
                if (r0 != 0) goto Lf
                goto L34
            Lf:
                int r0 = access$getParentWidth(r2)
                int r1 = r3.getWidth()
                int r0 = r0 - r1
                int r1 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r4)
                int r0 = r0 - r1
                int r4 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r4)
                long r4 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r0, r4)
                access$handleMotionFrameOfReferencePlacement(r2, r3)
                long r0 = androidx.compose.ui.layout.Placeable.m5230access$getApparentToRealOffsetnOccac(r3)
                long r4 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r4, r0)
                androidx.compose.ui.layout.Placeable.m5232access$placeAtf8xVGno(r3, r4, r6, r7)
                goto L42
            L34:
                access$handleMotionFrameOfReferencePlacement(r2, r3)
                long r0 = androidx.compose.ui.layout.Placeable.m5230access$getApparentToRealOffsetnOccac(r3)
                long r4 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r4, r0)
                androidx.compose.ui.layout.Placeable.m5232access$placeAtf8xVGno(r3, r4, r6, r7)
            L42:
                return
        }

        /* renamed from: placeRelativeWithLayer-aW-9-wM  reason: not valid java name */
        public final void m5252placeRelativeWithLayeraW9wM(androidx.compose.ui.layout.Placeable r3, long r4, androidx.compose.ui.graphics.layer.GraphicsLayer r6, float r7) {
                r2 = this;
                androidx.compose.ui.unit.LayoutDirection r0 = access$getParentLayoutDirection(r2)
                androidx.compose.ui.unit.LayoutDirection r1 = androidx.compose.ui.unit.LayoutDirection.Ltr
                if (r0 == r1) goto L34
                int r0 = access$getParentWidth(r2)
                if (r0 != 0) goto Lf
                goto L34
            Lf:
                int r0 = access$getParentWidth(r2)
                int r1 = r3.getWidth()
                int r0 = r0 - r1
                int r1 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r4)
                int r0 = r0 - r1
                int r4 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r4)
                long r4 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r0, r4)
                access$handleMotionFrameOfReferencePlacement(r2, r3)
                long r0 = androidx.compose.ui.layout.Placeable.m5230access$getApparentToRealOffsetnOccac(r3)
                long r4 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r4, r0)
                androidx.compose.ui.layout.Placeable.m5231access$placeAtf8xVGno(r3, r4, r7, r6)
                goto L42
            L34:
                access$handleMotionFrameOfReferencePlacement(r2, r3)
                long r0 = androidx.compose.ui.layout.Placeable.m5230access$getApparentToRealOffsetnOccac(r3)
                long r4 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r4, r0)
                androidx.compose.ui.layout.Placeable.m5231access$placeAtf8xVGno(r3, r4, r7, r6)
            L42:
                return
        }

        public final void placeWithLayer(androidx.compose.ui.layout.Placeable r3, int r4, int r5, float r6, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> r7) {
                r2 = this;
                long r4 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r4, r5)
                access$handleMotionFrameOfReferencePlacement(r2, r3)
                long r0 = androidx.compose.ui.layout.Placeable.m5230access$getApparentToRealOffsetnOccac(r3)
                long r4 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r4, r0)
                androidx.compose.ui.layout.Placeable.m5232access$placeAtf8xVGno(r3, r4, r6, r7)
                return
        }

        public final void placeWithLayer(androidx.compose.ui.layout.Placeable r3, int r4, int r5, androidx.compose.ui.graphics.layer.GraphicsLayer r6, float r7) {
                r2 = this;
                long r4 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r4, r5)
                access$handleMotionFrameOfReferencePlacement(r2, r3)
                long r0 = androidx.compose.ui.layout.Placeable.m5230access$getApparentToRealOffsetnOccac(r3)
                long r4 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r4, r0)
                androidx.compose.ui.layout.Placeable.m5231access$placeAtf8xVGno(r3, r4, r7, r6)
                return
        }

        /* renamed from: placeWithLayer-aW-9-wM  reason: not valid java name */
        public final void m5253placeWithLayeraW9wM(androidx.compose.ui.layout.Placeable r3, long r4, float r6, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> r7) {
                r2 = this;
                access$handleMotionFrameOfReferencePlacement(r2, r3)
                long r0 = androidx.compose.ui.layout.Placeable.m5230access$getApparentToRealOffsetnOccac(r3)
                long r4 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r4, r0)
                androidx.compose.ui.layout.Placeable.m5232access$placeAtf8xVGno(r3, r4, r6, r7)
                return
        }

        /* renamed from: placeWithLayer-aW-9-wM  reason: not valid java name */
        public final void m5254placeWithLayeraW9wM(androidx.compose.ui.layout.Placeable r3, long r4, androidx.compose.ui.graphics.layer.GraphicsLayer r6, float r7) {
                r2 = this;
                access$handleMotionFrameOfReferencePlacement(r2, r3)
                long r0 = androidx.compose.ui.layout.Placeable.m5230access$getApparentToRealOffsetnOccac(r3)
                long r4 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r4, r0)
                androidx.compose.ui.layout.Placeable.m5231access$placeAtf8xVGno(r3, r4, r7, r6)
                return
        }

        public final void withMotionFrameOfReferencePlacement(kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit> r2) {
                r1 = this;
                r0 = 1
                r1.motionFrameOfReferencePlacement = r0
                r2.invoke(r1)
                r2 = 0
                r1.motionFrameOfReferencePlacement = r2
                return
        }
    }

    static {
            return
    }

    public Placeable() {
            r2 = this;
            r2.<init>()
            r0 = 0
            long r0 = androidx.compose.ui.unit.IntSizeKt.IntSize(r0, r0)
            r2.measuredSize = r0
            long r0 = androidx.compose.ui.layout.PlaceableKt.access$getDefaultConstraints$p()
            r2.measurementConstraints = r0
            androidx.compose.ui.unit.IntOffset$Companion r0 = androidx.compose.ui.unit.IntOffset.Companion
            long r0 = r0.m6437getZeronOccac()
            r2.apparentToRealOffset = r0
            return
    }

    /* renamed from: access$getApparentToRealOffset-nOcc-ac  reason: not valid java name */
    public static final /* synthetic */ long m5230access$getApparentToRealOffsetnOccac(androidx.compose.ui.layout.Placeable r2) {
            long r0 = r2.apparentToRealOffset
            return r0
    }

    /* renamed from: access$placeAt-f8xVGno  reason: not valid java name */
    public static final /* synthetic */ void m5231access$placeAtf8xVGno(androidx.compose.ui.layout.Placeable r0, long r1, float r3, androidx.compose.ui.graphics.layer.GraphicsLayer r4) {
            r0.mo5236placeAtf8xVGno(r1, r3, r4)
            return
    }

    /* renamed from: access$placeAt-f8xVGno  reason: not valid java name */
    public static final /* synthetic */ void m5232access$placeAtf8xVGno(androidx.compose.ui.layout.Placeable r0, long r1, float r3, kotlin.jvm.functions.Function1 r4) {
            r0.mo5176placeAtf8xVGno(r1, r3, r4)
            return
    }

    private final void onMeasuredSizeChanged() {
            r4 = this;
            long r0 = r4.measuredSize
            int r0 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r0)
            long r1 = r4.measurementConstraints
            int r1 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r1)
            long r2 = r4.measurementConstraints
            int r2 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r2)
            int r0 = kotlin.ranges.RangesKt.coerceIn(r0, r1, r2)
            r4.width = r0
            long r0 = r4.measuredSize
            int r0 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r0)
            long r1 = r4.measurementConstraints
            int r1 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r1)
            long r2 = r4.measurementConstraints
            int r2 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r2)
            int r0 = kotlin.ranges.RangesKt.coerceIn(r0, r1, r2)
            r4.height = r0
            int r0 = r4.width
            long r1 = r4.measuredSize
            int r1 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r1)
            int r0 = r0 - r1
            int r0 = r0 / 2
            int r1 = r4.height
            long r2 = r4.measuredSize
            int r2 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r2)
            int r1 = r1 - r2
            int r1 = r1 / 2
            long r0 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r0, r1)
            r4.apparentToRealOffset = r0
            return
    }

    /* renamed from: getApparentToRealOffset-nOcc-ac  reason: not valid java name */
    protected final long m5233getApparentToRealOffsetnOccac() {
            r2 = this;
            long r0 = r2.apparentToRealOffset
            return r0
    }

    public final int getHeight() {
            r1 = this;
            int r0 = r1.height
            return r0
    }

    @Override // androidx.compose.ui.layout.Measured
    public int getMeasuredHeight() {
            r2 = this;
            long r0 = r2.measuredSize
            int r0 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r0)
            return r0
    }

    /* renamed from: getMeasuredSize-YbymL2g  reason: not valid java name */
    protected final long m5234getMeasuredSizeYbymL2g() {
            r2 = this;
            long r0 = r2.measuredSize
            return r0
    }

    @Override // androidx.compose.ui.layout.Measured
    public int getMeasuredWidth() {
            r2 = this;
            long r0 = r2.measuredSize
            int r0 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r0)
            return r0
    }

    /* renamed from: getMeasurementConstraints-msEJaDk  reason: not valid java name */
    protected final long m5235getMeasurementConstraintsmsEJaDk() {
            r2 = this;
            long r0 = r2.measurementConstraints
            return r0
    }

    public final int getWidth() {
            r1 = this;
            int r0 = r1.width
            return r0
    }

    /* renamed from: placeAt-f8xVGno  reason: not valid java name */
    protected void mo5236placeAtf8xVGno(long r1, float r3, androidx.compose.ui.graphics.layer.GraphicsLayer r4) {
            r0 = this;
            r4 = 0
            r0.mo5176placeAtf8xVGno(r1, r3, r4)
            return
    }

    /* renamed from: placeAt-f8xVGno */
    protected abstract void mo5176placeAtf8xVGno(long r1, float r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> r4);

    /* renamed from: setMeasuredSize-ozmzZPI  reason: not valid java name */
    protected final void m5237setMeasuredSizeozmzZPI(long r3) {
            r2 = this;
            long r0 = r2.measuredSize
            boolean r0 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r0, r3)
            if (r0 != 0) goto Ld
            r2.measuredSize = r3
            r2.onMeasuredSizeChanged()
        Ld:
            return
    }

    /* renamed from: setMeasurementConstraints-BRTryo0  reason: not valid java name */
    protected final void m5238setMeasurementConstraintsBRTryo0(long r3) {
            r2 = this;
            long r0 = r2.measurementConstraints
            boolean r0 = androidx.compose.ui.unit.Constraints.m6245equalsimpl0(r0, r3)
            if (r0 != 0) goto Ld
            r2.measurementConstraints = r3
            r2.onMeasuredSizeChanged()
        Ld:
            return
    }
}
