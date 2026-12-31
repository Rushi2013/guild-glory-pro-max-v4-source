package androidx.compose.animation;
/* compiled from: SharedElement.kt */
@kotlin.Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002BE\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0012J\u0013\u0010a\u001a\u00020bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bc\u00101J\u0010\u0010d\u001a\u00020e2\u0006\u0010f\u001a\u00020gH\u0016J\b\u0010h\u001a\u00020eH\u0016J\b\u0010i\u001a\u00020eH\u0016J\b\u0010j\u001a\u00020eH\u0016R+\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00068F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR/\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\u0013\u001a\u0004\u0018\u00010 8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010\u0019\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0017\u0010.\u001a\u00020/8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b0\u00101R+\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b6\u0010\u0019\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001c\u00107\u001a\u0004\u0018\u00010\u0000X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R+\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b@\u0010\u0019\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R+\u0010\r\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bE\u0010\u0019\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR+\u0010\t\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bH\u0010\u0019\u001a\u0004\bF\u0010B\"\u0004\bG\u0010DR+\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bM\u0010\u0019\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u0014\u0010N\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bO\u0010BR\u0014\u0010P\u001a\u00020\n8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010BR\u0011\u0010R\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\bS\u0010BR\u0011\u0010T\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\bU\u0010BR+\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bZ\u0010\u0019\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR+\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00118V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006k"}, d2 = {"Landroidx/compose/animation/SharedElementInternalState;", "Landroidx/compose/animation/LayerRenderer;", "Landroidx/compose/runtime/RememberObserver;", "sharedElement", "Landroidx/compose/animation/SharedElement;", "boundsAnimation", "Landroidx/compose/animation/BoundsAnimation;", "placeHolderSize", "Landroidx/compose/animation/SharedTransitionScope$PlaceHolderSize;", "renderOnlyWhenVisible", "", "overlayClip", "Landroidx/compose/animation/SharedTransitionScope$OverlayClip;", "renderInOverlayDuringTransition", "userState", "Landroidx/compose/animation/SharedTransitionScope$SharedContentState;", "zIndex", "", "(Landroidx/compose/animation/SharedElement;Landroidx/compose/animation/BoundsAnimation;Landroidx/compose/animation/SharedTransitionScope$PlaceHolderSize;ZLandroidx/compose/animation/SharedTransitionScope$OverlayClip;ZLandroidx/compose/animation/SharedTransitionScope$SharedContentState;F)V", "<set-?>", "getBoundsAnimation", "()Landroidx/compose/animation/BoundsAnimation;", "setBoundsAnimation", "(Landroidx/compose/animation/BoundsAnimation;)V", "boundsAnimation$delegate", "Landroidx/compose/runtime/MutableState;", "clipPathInOverlay", "Landroidx/compose/ui/graphics/Path;", "getClipPathInOverlay$animation_release", "()Landroidx/compose/ui/graphics/Path;", "setClipPathInOverlay$animation_release", "(Landroidx/compose/ui/graphics/Path;)V", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "layer", "getLayer", "()Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "setLayer", "(Landroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "layer$delegate", "lookaheadCoords", "Lkotlin/Function0;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "getLookaheadCoords", "()Lkotlin/jvm/functions/Function0;", "setLookaheadCoords", "(Lkotlin/jvm/functions/Function0;)V", "nonNullLookaheadSize", "Landroidx/compose/ui/geometry/Size;", "getNonNullLookaheadSize-NH-jbRc", "()J", "getOverlayClip", "()Landroidx/compose/animation/SharedTransitionScope$OverlayClip;", "setOverlayClip", "(Landroidx/compose/animation/SharedTransitionScope$OverlayClip;)V", "overlayClip$delegate", "parentState", "getParentState", "()Landroidx/compose/animation/SharedElementInternalState;", "setParentState", "(Landroidx/compose/animation/SharedElementInternalState;)V", "getPlaceHolderSize", "()Landroidx/compose/animation/SharedTransitionScope$PlaceHolderSize;", "setPlaceHolderSize", "(Landroidx/compose/animation/SharedTransitionScope$PlaceHolderSize;)V", "placeHolderSize$delegate", "getRenderInOverlayDuringTransition", "()Z", "setRenderInOverlayDuringTransition", "(Z)V", "renderInOverlayDuringTransition$delegate", "getRenderOnlyWhenVisible", "setRenderOnlyWhenVisible", "renderOnlyWhenVisible$delegate", "getSharedElement", "()Landroidx/compose/animation/SharedElement;", "setSharedElement", "(Landroidx/compose/animation/SharedElement;)V", "sharedElement$delegate", "shouldRenderBasedOnTarget", "getShouldRenderBasedOnTarget", "shouldRenderInOverlay", "getShouldRenderInOverlay$animation_release", "shouldRenderInPlace", "getShouldRenderInPlace", "target", "getTarget", "getUserState", "()Landroidx/compose/animation/SharedTransitionScope$SharedContentState;", "setUserState", "(Landroidx/compose/animation/SharedTransitionScope$SharedContentState;)V", "userState$delegate", "getZIndex", "()F", "setZIndex", "(F)V", "zIndex$delegate", "Landroidx/compose/runtime/MutableFloatState;", "calculateLookaheadOffset", "Landroidx/compose/ui/geometry/Offset;", "calculateLookaheadOffset-F1C5BW0", "drawInOverlay", "", "drawScope", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "onAbandoned", "onForgotten", "onRemembered", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SharedElementInternalState implements androidx.compose.animation.LayerRenderer, androidx.compose.runtime.RememberObserver {
    public static final int $stable = 8;
    private final androidx.compose.runtime.MutableState boundsAnimation$delegate;
    private androidx.compose.ui.graphics.Path clipPathInOverlay;
    private final androidx.compose.runtime.MutableState layer$delegate;
    private kotlin.jvm.functions.Function0<? extends androidx.compose.ui.layout.LayoutCoordinates> lookaheadCoords;
    private final androidx.compose.runtime.MutableState overlayClip$delegate;
    private androidx.compose.animation.SharedElementInternalState parentState;
    private final androidx.compose.runtime.MutableState placeHolderSize$delegate;
    private final androidx.compose.runtime.MutableState renderInOverlayDuringTransition$delegate;
    private final androidx.compose.runtime.MutableState renderOnlyWhenVisible$delegate;
    private final androidx.compose.runtime.MutableState sharedElement$delegate;
    private final androidx.compose.runtime.MutableState userState$delegate;
    private final androidx.compose.runtime.MutableFloatState zIndex$delegate;

    static {
            return
    }

    public SharedElementInternalState(androidx.compose.animation.SharedElement r2, androidx.compose.animation.BoundsAnimation r3, androidx.compose.animation.SharedTransitionScope.PlaceHolderSize r4, boolean r5, androidx.compose.animation.SharedTransitionScope.OverlayClip r6, boolean r7, androidx.compose.animation.SharedTransitionScope.SharedContentState r8, float r9) {
            r1 = this;
            r1.<init>()
            androidx.compose.runtime.MutableFloatState r9 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r9)
            r1.zIndex$delegate = r9
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            r9 = 0
            r0 = 2
            androidx.compose.runtime.MutableState r7 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r7, r9, r0, r9)
            r1.renderInOverlayDuringTransition$delegate = r7
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r2, r9, r0, r9)
            r1.sharedElement$delegate = r2
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r3, r9, r0, r9)
            r1.boundsAnimation$delegate = r2
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r4, r9, r0, r9)
            r1.placeHolderSize$delegate = r2
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r5)
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r2, r9, r0, r9)
            r1.renderOnlyWhenVisible$delegate = r2
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r6, r9, r0, r9)
            r1.overlayClip$delegate = r2
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r8, r9, r0, r9)
            r1.userState$delegate = r2
            androidx.compose.animation.SharedElementInternalState$lookaheadCoords$1 r2 = androidx.compose.animation.SharedElementInternalState$lookaheadCoords$1.INSTANCE
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            r1.lookaheadCoords = r2
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r9, r9, r0, r9)
            r1.layer$delegate = r2
            return
    }

    private final boolean getShouldRenderBasedOnTarget() {
            r1 = this;
            androidx.compose.animation.SharedElement r0 = r1.getSharedElement()
            androidx.compose.animation.SharedElementInternalState r0 = r0.getTargetBoundsProvider$animation_release()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L17
            boolean r0 = r1.getRenderOnlyWhenVisible()
            if (r0 != 0) goto L15
            goto L17
        L15:
            r0 = 0
            goto L18
        L17:
            r0 = 1
        L18:
            return r0
    }

    /* renamed from: calculateLookaheadOffset-F1C5BW0  reason: not valid java name */
    public final long m106calculateLookaheadOffsetF1C5BW0() {
            r4 = this;
            kotlin.jvm.functions.Function0<? extends androidx.compose.ui.layout.LayoutCoordinates> r0 = r4.lookaheadCoords
            java.lang.Object r0 = r0.invoke()
            if (r0 == 0) goto L21
            androidx.compose.ui.layout.LayoutCoordinates r0 = (androidx.compose.ui.layout.LayoutCoordinates) r0
            androidx.compose.animation.SharedElement r1 = r4.getSharedElement()
            androidx.compose.animation.SharedTransitionScopeImpl r1 = r1.getScope()
            androidx.compose.ui.layout.LayoutCoordinates r1 = r1.getLookaheadRoot$animation_release()
            androidx.compose.ui.geometry.Offset$Companion r2 = androidx.compose.ui.geometry.Offset.Companion
            long r2 = r2.m3615getZeroF1C5BW0()
            long r0 = r1.mo5184localPositionOfR5De75A(r0, r2)
            return r0
        L21:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Error: lookahead coordinates is null."
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    @Override // androidx.compose.animation.LayerRenderer
    public void drawInOverlay(androidx.compose.ui.graphics.drawscope.DrawScope r10) {
            r9 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r9.getLayer()
            if (r0 != 0) goto L7
            return
        L7:
            boolean r1 = r9.getShouldRenderInOverlay$animation_release()
            if (r1 == 0) goto Ld7
            androidx.compose.animation.SharedElement r1 = r9.getSharedElement()
            androidx.compose.ui.geometry.Rect r1 = r1.getCurrentBounds()
            if (r1 == 0) goto Lcb
            androidx.compose.animation.SharedElement r1 = r9.getSharedElement()
            androidx.compose.ui.geometry.Rect r1 = r1.getCurrentBounds()
            r2 = 0
            if (r1 == 0) goto L2b
            long r3 = r1.m3634getTopLeftF1C5BW0()
            androidx.compose.ui.geometry.Offset r1 = androidx.compose.ui.geometry.Offset.m3588boximpl(r3)
            goto L2c
        L2b:
            r1 = r2
        L2c:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            long r3 = r1.m3609unboximpl()
            float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            androidx.compose.ui.graphics.Path r4 = r9.clipPathInOverlay
            if (r4 == 0) goto L9e
            androidx.compose.ui.graphics.ClipOp$Companion r2 = androidx.compose.ui.graphics.ClipOp.Companion
            int r2 = r2.m3829getIntersectrtfAjoo()
            androidx.compose.ui.graphics.drawscope.DrawContext r5 = r10.getDrawContext()
            long r6 = r5.mo4317getSizeNHjbRc()
            androidx.compose.ui.graphics.Canvas r8 = r5.getCanvas()
            r8.save()
            androidx.compose.ui.graphics.drawscope.DrawTransform r8 = r5.getTransform()     // Catch: java.lang.Throwable -> L92
            r8.mo4319clipPathmtrdDE(r4, r2)     // Catch: java.lang.Throwable -> L92
            androidx.compose.ui.graphics.drawscope.DrawContext r2 = r10.getDrawContext()     // Catch: java.lang.Throwable -> L92
            androidx.compose.ui.graphics.drawscope.DrawTransform r2 = r2.getTransform()     // Catch: java.lang.Throwable -> L92
            r2.translate(r1, r3)     // Catch: java.lang.Throwable -> L92
            androidx.compose.ui.graphics.layer.GraphicsLayerKt.drawLayer(r10, r0)     // Catch: java.lang.Throwable -> L83
            androidx.compose.ui.graphics.drawscope.DrawContext r2 = r10.getDrawContext()     // Catch: java.lang.Throwable -> L92
            androidx.compose.ui.graphics.drawscope.DrawTransform r2 = r2.getTransform()     // Catch: java.lang.Throwable -> L92
            float r4 = -r1
            float r8 = -r3
            r2.translate(r4, r8)     // Catch: java.lang.Throwable -> L92
            androidx.compose.ui.graphics.Canvas r2 = r5.getCanvas()
            r2.restore()
            r5.mo4318setSizeuvyYCjk(r6)
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            goto L9e
        L83:
            r0 = move-exception
            androidx.compose.ui.graphics.drawscope.DrawContext r10 = r10.getDrawContext()     // Catch: java.lang.Throwable -> L92
            androidx.compose.ui.graphics.drawscope.DrawTransform r10 = r10.getTransform()     // Catch: java.lang.Throwable -> L92
            float r1 = -r1
            float r2 = -r3
            r10.translate(r1, r2)     // Catch: java.lang.Throwable -> L92
            throw r0     // Catch: java.lang.Throwable -> L92
        L92:
            r10 = move-exception
            androidx.compose.ui.graphics.Canvas r0 = r5.getCanvas()
            r0.restore()
            r5.mo4318setSizeuvyYCjk(r6)
            throw r10
        L9e:
            if (r2 != 0) goto Ld7
            androidx.compose.ui.graphics.drawscope.DrawContext r2 = r10.getDrawContext()
            androidx.compose.ui.graphics.drawscope.DrawTransform r2 = r2.getTransform()
            r2.translate(r1, r3)
            androidx.compose.ui.graphics.layer.GraphicsLayerKt.drawLayer(r10, r0)     // Catch: java.lang.Throwable -> Lbc
            androidx.compose.ui.graphics.drawscope.DrawContext r10 = r10.getDrawContext()
            androidx.compose.ui.graphics.drawscope.DrawTransform r10 = r10.getTransform()
            float r0 = -r1
            float r1 = -r3
            r10.translate(r0, r1)
            goto Ld7
        Lbc:
            r0 = move-exception
            androidx.compose.ui.graphics.drawscope.DrawContext r10 = r10.getDrawContext()
            androidx.compose.ui.graphics.drawscope.DrawTransform r10 = r10.getTransform()
            float r1 = -r1
            float r2 = -r3
            r10.translate(r1, r2)
            throw r0
        Lcb:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Error: current bounds not set yet."
            java.lang.String r0 = r0.toString()
            r10.<init>(r0)
            throw r10
        Ld7:
            return
    }

    public final androidx.compose.animation.BoundsAnimation getBoundsAnimation() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.boundsAnimation$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.animation.BoundsAnimation r0 = (androidx.compose.animation.BoundsAnimation) r0
            return r0
    }

    public final androidx.compose.ui.graphics.Path getClipPathInOverlay$animation_release() {
            r1 = this;
            androidx.compose.ui.graphics.Path r0 = r1.clipPathInOverlay
            return r0
    }

    public final androidx.compose.ui.graphics.layer.GraphicsLayer getLayer() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.layer$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.graphics.layer.GraphicsLayer r0 = (androidx.compose.ui.graphics.layer.GraphicsLayer) r0
            return r0
    }

    public final kotlin.jvm.functions.Function0<androidx.compose.ui.layout.LayoutCoordinates> getLookaheadCoords() {
            r1 = this;
            kotlin.jvm.functions.Function0<? extends androidx.compose.ui.layout.LayoutCoordinates> r0 = r1.lookaheadCoords
            return r0
    }

    /* renamed from: getNonNullLookaheadSize-NH-jbRc  reason: not valid java name */
    public final long m107getNonNullLookaheadSizeNHjbRc() {
            r2 = this;
            kotlin.jvm.functions.Function0<? extends androidx.compose.ui.layout.LayoutCoordinates> r0 = r2.lookaheadCoords
            java.lang.Object r0 = r0.invoke()
            if (r0 == 0) goto L13
            androidx.compose.ui.layout.LayoutCoordinates r0 = (androidx.compose.ui.layout.LayoutCoordinates) r0
            long r0 = r0.mo5183getSizeYbymL2g()
            long r0 = androidx.compose.ui.unit.IntSizeKt.m6481toSizeozmzZPI(r0)
            return r0
        L13:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Error: lookahead coordinates is null for "
            r0.<init>(r1)
            androidx.compose.animation.SharedElement r1 = r2.getSharedElement()
            java.lang.Object r1 = r1.getKey()
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 46
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
    }

    public final androidx.compose.animation.SharedTransitionScope.OverlayClip getOverlayClip() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.overlayClip$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.animation.SharedTransitionScope$OverlayClip r0 = (androidx.compose.animation.SharedTransitionScope.OverlayClip) r0
            return r0
    }

    @Override // androidx.compose.animation.LayerRenderer
    public androidx.compose.animation.SharedElementInternalState getParentState() {
            r1 = this;
            androidx.compose.animation.SharedElementInternalState r0 = r1.parentState
            return r0
    }

    public final androidx.compose.animation.SharedTransitionScope.PlaceHolderSize getPlaceHolderSize() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.placeHolderSize$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.animation.SharedTransitionScope$PlaceHolderSize r0 = (androidx.compose.animation.SharedTransitionScope.PlaceHolderSize) r0
            return r0
    }

    public final boolean getRenderInOverlayDuringTransition() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.renderInOverlayDuringTransition$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final boolean getRenderOnlyWhenVisible() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.renderOnlyWhenVisible$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final androidx.compose.animation.SharedElement getSharedElement() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.sharedElement$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.animation.SharedElement r0 = (androidx.compose.animation.SharedElement) r0
            return r0
    }

    public final boolean getShouldRenderInOverlay$animation_release() {
            r1 = this;
            boolean r0 = r1.getShouldRenderBasedOnTarget()
            if (r0 == 0) goto L18
            androidx.compose.animation.SharedElement r0 = r1.getSharedElement()
            boolean r0 = r0.getFoundMatch()
            if (r0 == 0) goto L18
            boolean r0 = r1.getRenderInOverlayDuringTransition()
            if (r0 == 0) goto L18
            r0 = 1
            goto L19
        L18:
            r0 = 0
        L19:
            return r0
    }

    public final boolean getShouldRenderInPlace() {
            r1 = this;
            androidx.compose.animation.SharedElement r0 = r1.getSharedElement()
            boolean r0 = r0.getFoundMatch()
            if (r0 == 0) goto L19
            boolean r0 = r1.getShouldRenderInOverlay$animation_release()
            if (r0 != 0) goto L17
            boolean r0 = r1.getShouldRenderBasedOnTarget()
            if (r0 == 0) goto L17
            goto L19
        L17:
            r0 = 0
            goto L1a
        L19:
            r0 = 1
        L1a:
            return r0
    }

    public final boolean getTarget() {
            r1 = this;
            androidx.compose.animation.BoundsAnimation r0 = r1.getBoundsAnimation()
            boolean r0 = r0.getTarget()
            return r0
    }

    public final androidx.compose.animation.SharedTransitionScope.SharedContentState getUserState() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.userState$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.animation.SharedTransitionScope$SharedContentState r0 = (androidx.compose.animation.SharedTransitionScope.SharedContentState) r0
            return r0
    }

    @Override // androidx.compose.animation.LayerRenderer
    public float getZIndex() {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.zIndex$delegate
            androidx.compose.runtime.FloatState r0 = (androidx.compose.runtime.FloatState) r0
            float r0 = r0.getFloatValue()
            return r0
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onAbandoned() {
            r0 = this;
            return
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onForgotten() {
            r1 = this;
            androidx.compose.animation.SharedElement r0 = r1.getSharedElement()
            androidx.compose.animation.SharedTransitionScopeImpl r0 = r0.getScope()
            r0.onStateRemoved$animation_release(r1)
            androidx.compose.animation.SharedElement r0 = r1.getSharedElement()
            r0.updateTargetBoundsProvider()
            return
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onRemembered() {
            r1 = this;
            androidx.compose.animation.SharedElement r0 = r1.getSharedElement()
            androidx.compose.animation.SharedTransitionScopeImpl r0 = r0.getScope()
            r0.onStateAdded$animation_release(r1)
            androidx.compose.animation.SharedElement r0 = r1.getSharedElement()
            r0.updateTargetBoundsProvider()
            return
    }

    public final void setBoundsAnimation(androidx.compose.animation.BoundsAnimation r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.boundsAnimation$delegate
            r0.setValue(r2)
            return
    }

    public final void setClipPathInOverlay$animation_release(androidx.compose.ui.graphics.Path r1) {
            r0 = this;
            r0.clipPathInOverlay = r1
            return
    }

    public final void setLayer(androidx.compose.ui.graphics.layer.GraphicsLayer r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.layer$delegate
            r0.setValue(r2)
            return
    }

    public final void setLookaheadCoords(kotlin.jvm.functions.Function0<? extends androidx.compose.ui.layout.LayoutCoordinates> r1) {
            r0 = this;
            r0.lookaheadCoords = r1
            return
    }

    public final void setOverlayClip(androidx.compose.animation.SharedTransitionScope.OverlayClip r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.overlayClip$delegate
            r0.setValue(r2)
            return
    }

    public void setParentState(androidx.compose.animation.SharedElementInternalState r1) {
            r0 = this;
            r0.parentState = r1
            return
    }

    public final void setPlaceHolderSize(androidx.compose.animation.SharedTransitionScope.PlaceHolderSize r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.placeHolderSize$delegate
            r0.setValue(r2)
            return
    }

    public final void setRenderInOverlayDuringTransition(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.renderInOverlayDuringTransition$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    public final void setRenderOnlyWhenVisible(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.renderOnlyWhenVisible$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    public final void setSharedElement(androidx.compose.animation.SharedElement r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.sharedElement$delegate
            r0.setValue(r2)
            return
    }

    public final void setUserState(androidx.compose.animation.SharedTransitionScope.SharedContentState r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.userState$delegate
            r0.setValue(r2)
            return
    }

    public void setZIndex(float r2) {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.zIndex$delegate
            r0.setFloatValue(r2)
            return
    }
}
