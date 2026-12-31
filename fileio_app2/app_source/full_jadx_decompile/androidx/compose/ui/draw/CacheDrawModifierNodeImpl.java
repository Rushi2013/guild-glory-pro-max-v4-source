package androidx.compose.ui.draw;
/* compiled from: DrawModifier.kt */
@kotlin.Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B&\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\n¢\u0006\u0002\u0010\u000bJ\u0010\u0010%\u001a\u00020\t2\u0006\u0010&\u001a\u00020'H\u0002J\b\u0010(\u001a\u00020)H\u0016J\b\u0010*\u001a\u00020)H\u0016J\b\u0010+\u001a\u00020)H\u0016J\b\u0010,\u001a\u00020)H\u0016J\f\u0010-\u001a\u00020)*\u00020'H\u0016RF\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\n2\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\n@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\"8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b#\u0010$\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006."}, d2 = {"Landroidx/compose/ui/draw/CacheDrawModifierNodeImpl;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/draw/CacheDrawModifierNode;", "Landroidx/compose/ui/node/ObserverModifierNode;", "Landroidx/compose/ui/draw/BuildDrawCacheParams;", "cacheDrawScope", "Landroidx/compose/ui/draw/CacheDrawScope;", "block", "Lkotlin/Function1;", "Landroidx/compose/ui/draw/DrawResult;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/ui/draw/CacheDrawScope;Lkotlin/jvm/functions/Function1;)V", "value", "getBlock", "()Lkotlin/jvm/functions/Function1;", "setBlock", "(Lkotlin/jvm/functions/Function1;)V", "cachedGraphicsContext", "Landroidx/compose/ui/draw/ScopedGraphicsContext;", "density", "Landroidx/compose/ui/unit/Density;", "getDensity", "()Landroidx/compose/ui/unit/Density;", "graphicsContext", "Landroidx/compose/ui/graphics/GraphicsContext;", "getGraphicsContext", "()Landroidx/compose/ui/graphics/GraphicsContext;", "isCacheValid", "", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "size", "Landroidx/compose/ui/geometry/Size;", "getSize-NH-jbRc", "()J", "getOrBuildCachedDrawBlock", "contentDrawScope", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "invalidateDrawCache", "", "onDetach", "onMeasureResultChanged", "onObservedReadsChanged", "draw", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class CacheDrawModifierNodeImpl extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.draw.CacheDrawModifierNode, androidx.compose.ui.node.ObserverModifierNode, androidx.compose.ui.draw.BuildDrawCacheParams {
    private kotlin.jvm.functions.Function1<? super androidx.compose.ui.draw.CacheDrawScope, androidx.compose.ui.draw.DrawResult> block;
    private final androidx.compose.ui.draw.CacheDrawScope cacheDrawScope;
    private androidx.compose.ui.draw.ScopedGraphicsContext cachedGraphicsContext;
    private boolean isCacheValid;


    public CacheDrawModifierNodeImpl(androidx.compose.ui.draw.CacheDrawScope r1, kotlin.jvm.functions.Function1<? super androidx.compose.ui.draw.CacheDrawScope, androidx.compose.ui.draw.DrawResult> r2) {
            r0 = this;
            r0.<init>()
            r0.cacheDrawScope = r1
            r0.block = r2
            r2 = r0
            androidx.compose.ui.draw.BuildDrawCacheParams r2 = (androidx.compose.ui.draw.BuildDrawCacheParams) r2
            r1.setCacheParams$ui_release(r2)
            androidx.compose.ui.draw.CacheDrawModifierNodeImpl$1 r2 = new androidx.compose.ui.draw.CacheDrawModifierNodeImpl$1
            r2.<init>(r0)
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            r1.setGraphicsContextProvider$ui_release(r2)
            return
    }

    private final androidx.compose.ui.draw.DrawResult getOrBuildCachedDrawBlock(androidx.compose.ui.graphics.drawscope.ContentDrawScope r3) {
            r2 = this;
            boolean r0 = r2.isCacheValid
            if (r0 != 0) goto L2f
            androidx.compose.ui.draw.CacheDrawScope r0 = r2.cacheDrawScope
            r1 = 0
            r0.setDrawResult$ui_release(r1)
            r0.setContentDrawScope$ui_release(r3)
            r3 = r2
            androidx.compose.ui.Modifier$Node r3 = (androidx.compose.ui.Modifier.Node) r3
            androidx.compose.ui.draw.CacheDrawModifierNodeImpl$getOrBuildCachedDrawBlock$1$1 r1 = new androidx.compose.ui.draw.CacheDrawModifierNodeImpl$getOrBuildCachedDrawBlock$1$1
            r1.<init>(r2, r0)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            androidx.compose.ui.node.ObserverModifierNodeKt.observeReads(r3, r1)
            androidx.compose.ui.draw.DrawResult r3 = r0.getDrawResult$ui_release()
            if (r3 == 0) goto L24
            r3 = 1
            r2.isCacheValid = r3
            goto L2f
        L24:
            java.lang.String r3 = "DrawResult not defined, did you forget to call onDraw?"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateExceptionForNullCheck(r3)
            kotlin.KotlinNothingValueException r3 = new kotlin.KotlinNothingValueException
            r3.<init>()
            throw r3
        L2f:
            androidx.compose.ui.draw.CacheDrawScope r3 = r2.cacheDrawScope
            androidx.compose.ui.draw.DrawResult r3 = r3.getDrawResult$ui_release()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            return r3
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public void draw(androidx.compose.ui.graphics.drawscope.ContentDrawScope r2) {
            r1 = this;
            androidx.compose.ui.draw.DrawResult r0 = r1.getOrBuildCachedDrawBlock(r2)
            kotlin.jvm.functions.Function1 r0 = r0.getBlock$ui_release()
            r0.invoke(r2)
            return
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.ui.draw.CacheDrawScope, androidx.compose.ui.draw.DrawResult> getBlock() {
            r1 = this;
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.draw.CacheDrawScope, androidx.compose.ui.draw.DrawResult> r0 = r1.block
            return r0
    }

    @Override // androidx.compose.ui.draw.BuildDrawCacheParams
    public androidx.compose.ui.unit.Density getDensity() {
            r1 = this;
            r0 = r1
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            androidx.compose.ui.unit.Density r0 = androidx.compose.ui.node.DelegatableNodeKt.requireDensity(r0)
            return r0
    }

    public final androidx.compose.ui.graphics.GraphicsContext getGraphicsContext() {
            r2 = this;
            androidx.compose.ui.draw.ScopedGraphicsContext r0 = r2.cachedGraphicsContext
            if (r0 != 0) goto Lb
            androidx.compose.ui.draw.ScopedGraphicsContext r0 = new androidx.compose.ui.draw.ScopedGraphicsContext
            r0.<init>()
            r2.cachedGraphicsContext = r0
        Lb:
            androidx.compose.ui.graphics.GraphicsContext r1 = r0.getGraphicsContext()
            if (r1 != 0) goto L1b
            r1 = r2
            androidx.compose.ui.node.DelegatableNode r1 = (androidx.compose.ui.node.DelegatableNode) r1
            androidx.compose.ui.graphics.GraphicsContext r1 = androidx.compose.ui.node.DelegatableNodeKt.requireGraphicsContext(r1)
            r0.setGraphicsContext(r1)
        L1b:
            androidx.compose.ui.graphics.GraphicsContext r0 = (androidx.compose.ui.graphics.GraphicsContext) r0
            return r0
    }

    @Override // androidx.compose.ui.draw.BuildDrawCacheParams
    public androidx.compose.ui.unit.LayoutDirection getLayoutDirection() {
            r1 = this;
            r0 = r1
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            androidx.compose.ui.unit.LayoutDirection r0 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutDirection(r0)
            return r0
    }

    @Override // androidx.compose.ui.draw.BuildDrawCacheParams
    /* renamed from: getSize-NH-jbRc */
    public long mo3487getSizeNHjbRc() {
            r2 = this;
            r0 = r2
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            r1 = 128(0x80, float:1.8E-43)
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            androidx.compose.ui.node.NodeCoordinator r0 = androidx.compose.ui.node.DelegatableNodeKt.m5297requireCoordinator64DMado(r0, r1)
            long r0 = r0.mo5183getSizeYbymL2g()
            long r0 = androidx.compose.ui.unit.IntSizeKt.m6481toSizeozmzZPI(r0)
            return r0
    }

    @Override // androidx.compose.ui.draw.CacheDrawModifierNode
    public void invalidateDrawCache() {
            r2 = this;
            androidx.compose.ui.draw.ScopedGraphicsContext r0 = r2.cachedGraphicsContext
            if (r0 == 0) goto L7
            r0.releaseGraphicsLayers()
        L7:
            r0 = 0
            r2.isCacheValid = r0
            androidx.compose.ui.draw.CacheDrawScope r0 = r2.cacheDrawScope
            r1 = 0
            r0.setDrawResult$ui_release(r1)
            r0 = r2
            androidx.compose.ui.node.DrawModifierNode r0 = (androidx.compose.ui.node.DrawModifierNode) r0
            androidx.compose.ui.node.DrawModifierNodeKt.invalidateDraw(r0)
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onDetach() {
            r1 = this;
            super.onDetach()
            androidx.compose.ui.draw.ScopedGraphicsContext r0 = r1.cachedGraphicsContext
            if (r0 == 0) goto La
            r0.releaseGraphicsLayers()
        La:
            return
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public void onMeasureResultChanged() {
            r0 = this;
            r0.invalidateDrawCache()
            return
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public void onObservedReadsChanged() {
            r0 = this;
            r0.invalidateDrawCache()
            return
    }

    public final void setBlock(kotlin.jvm.functions.Function1<? super androidx.compose.ui.draw.CacheDrawScope, androidx.compose.ui.draw.DrawResult> r1) {
            r0 = this;
            r0.block = r1
            r0.invalidateDrawCache()
            return
    }
}
