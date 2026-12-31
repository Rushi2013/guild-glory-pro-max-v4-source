package androidx.compose.ui.draw;
/* compiled from: DrawModifier.kt */
@kotlin.Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\b\u0000¢\u0006\u0002\u0010\u0002J\u0006\u0010*\u001a\u00020+J\u001f\u0010,\u001a\u00020\u00142\u0017\u0010-\u001a\u0013\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u0002000.¢\u0006\u0002\b1J\u001f\u00102\u001a\u00020\u00142\u0017\u0010-\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u0002000.¢\u0006\u0002\b1JK\u00103\u001a\u000200*\u00020+2\b\b\u0002\u0010\u000f\u001a\u00020\u00012\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010&\u001a\u0002042\u0017\u0010-\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u0002000.¢\u0006\u0002\b1ø\u0001\u0000¢\u0006\u0004\b5\u00106R\u001a\u0010\u0003\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0012R\"\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0011\u0010\"\u001a\u00020#8F¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0017\u0010&\u001a\u00020'8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b(\u0010)\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00067"}, d2 = {"Landroidx/compose/ui/draw/CacheDrawScope;", "Landroidx/compose/ui/unit/Density;", "()V", "cacheParams", "Landroidx/compose/ui/draw/BuildDrawCacheParams;", "getCacheParams$ui_release", "()Landroidx/compose/ui/draw/BuildDrawCacheParams;", "setCacheParams$ui_release", "(Landroidx/compose/ui/draw/BuildDrawCacheParams;)V", "contentDrawScope", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "getContentDrawScope$ui_release", "()Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "setContentDrawScope$ui_release", "(Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;)V", "density", "", "getDensity", "()F", "drawResult", "Landroidx/compose/ui/draw/DrawResult;", "getDrawResult$ui_release", "()Landroidx/compose/ui/draw/DrawResult;", "setDrawResult$ui_release", "(Landroidx/compose/ui/draw/DrawResult;)V", "fontScale", "getFontScale", "graphicsContextProvider", "Lkotlin/Function0;", "Landroidx/compose/ui/graphics/GraphicsContext;", "getGraphicsContextProvider$ui_release", "()Lkotlin/jvm/functions/Function0;", "setGraphicsContextProvider$ui_release", "(Lkotlin/jvm/functions/Function0;)V", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "size", "Landroidx/compose/ui/geometry/Size;", "getSize-NH-jbRc", "()J", "obtainGraphicsLayer", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "onDrawBehind", "block", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "", "Lkotlin/ExtensionFunctionType;", "onDrawWithContent", "record", "Landroidx/compose/ui/unit/IntSize;", "record-TdoYBX4", "(Landroidx/compose/ui/graphics/layer/GraphicsLayer;Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;JLkotlin/jvm/functions/Function1;)V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CacheDrawScope implements androidx.compose.ui.unit.Density {
    public static final int $stable = 0;
    private androidx.compose.ui.draw.BuildDrawCacheParams cacheParams;
    private androidx.compose.ui.graphics.drawscope.ContentDrawScope contentDrawScope;
    private androidx.compose.ui.draw.DrawResult drawResult;
    private kotlin.jvm.functions.Function0<? extends androidx.compose.ui.graphics.GraphicsContext> graphicsContextProvider;

    static {
            return
    }

    public CacheDrawScope() {
            r1 = this;
            r1.<init>()
            androidx.compose.ui.draw.EmptyBuildDrawCacheParams r0 = androidx.compose.ui.draw.EmptyBuildDrawCacheParams.INSTANCE
            androidx.compose.ui.draw.BuildDrawCacheParams r0 = (androidx.compose.ui.draw.BuildDrawCacheParams) r0
            r1.cacheParams = r0
            return
    }

    /* renamed from: record-TdoYBX4$default  reason: not valid java name */
    public static /* synthetic */ void m3488recordTdoYBX4$default(androidx.compose.ui.draw.CacheDrawScope r7, androidx.compose.ui.graphics.layer.GraphicsLayer r8, androidx.compose.ui.unit.Density r9, androidx.compose.ui.unit.LayoutDirection r10, long r11, kotlin.jvm.functions.Function1 r13, int r14, java.lang.Object r15) {
            r15 = r14 & 1
            if (r15 == 0) goto L7
            r9 = r7
            androidx.compose.ui.unit.Density r9 = (androidx.compose.ui.unit.Density) r9
        L7:
            r2 = r9
            r9 = r14 & 2
            if (r9 == 0) goto L10
            androidx.compose.ui.unit.LayoutDirection r10 = r7.getLayoutDirection()
        L10:
            r3 = r10
            r9 = r14 & 4
            if (r9 == 0) goto L1d
            long r9 = r7.m3489getSizeNHjbRc()
            long r11 = androidx.compose.ui.unit.IntSizeKt.m6480toIntSizeuvyYCjk(r9)
        L1d:
            r4 = r11
            r0 = r7
            r1 = r8
            r6 = r13
            r0.m3490recordTdoYBX4(r1, r2, r3, r4, r6)
            return
    }

    public final androidx.compose.ui.draw.BuildDrawCacheParams getCacheParams$ui_release() {
            r1 = this;
            androidx.compose.ui.draw.BuildDrawCacheParams r0 = r1.cacheParams
            return r0
    }

    public final androidx.compose.ui.graphics.drawscope.ContentDrawScope getContentDrawScope$ui_release() {
            r1 = this;
            androidx.compose.ui.graphics.drawscope.ContentDrawScope r0 = r1.contentDrawScope
            return r0
    }

    @Override // androidx.compose.ui.unit.Density
    public float getDensity() {
            r1 = this;
            androidx.compose.ui.draw.BuildDrawCacheParams r0 = r1.cacheParams
            androidx.compose.ui.unit.Density r0 = r0.getDensity()
            float r0 = r0.getDensity()
            return r0
    }

    public final androidx.compose.ui.draw.DrawResult getDrawResult$ui_release() {
            r1 = this;
            androidx.compose.ui.draw.DrawResult r0 = r1.drawResult
            return r0
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public float getFontScale() {
            r1 = this;
            androidx.compose.ui.draw.BuildDrawCacheParams r0 = r1.cacheParams
            androidx.compose.ui.unit.Density r0 = r0.getDensity()
            float r0 = r0.getFontScale()
            return r0
    }

    public final kotlin.jvm.functions.Function0<androidx.compose.ui.graphics.GraphicsContext> getGraphicsContextProvider$ui_release() {
            r1 = this;
            kotlin.jvm.functions.Function0<? extends androidx.compose.ui.graphics.GraphicsContext> r0 = r1.graphicsContextProvider
            return r0
    }

    public final androidx.compose.ui.unit.LayoutDirection getLayoutDirection() {
            r1 = this;
            androidx.compose.ui.draw.BuildDrawCacheParams r0 = r1.cacheParams
            androidx.compose.ui.unit.LayoutDirection r0 = r0.getLayoutDirection()
            return r0
    }

    /* renamed from: getSize-NH-jbRc  reason: not valid java name */
    public final long m3489getSizeNHjbRc() {
            r2 = this;
            androidx.compose.ui.draw.BuildDrawCacheParams r0 = r2.cacheParams
            long r0 = r0.mo3487getSizeNHjbRc()
            return r0
    }

    public final androidx.compose.ui.graphics.layer.GraphicsLayer obtainGraphicsLayer() {
            r1 = this;
            kotlin.jvm.functions.Function0<? extends androidx.compose.ui.graphics.GraphicsContext> r0 = r1.graphicsContextProvider
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Object r0 = r0.invoke()
            androidx.compose.ui.graphics.GraphicsContext r0 = (androidx.compose.ui.graphics.GraphicsContext) r0
            androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r0.createGraphicsLayer()
            return r0
    }

    public final androidx.compose.ui.draw.DrawResult onDrawBehind(kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r2) {
            r1 = this;
            androidx.compose.ui.draw.CacheDrawScope$onDrawBehind$1 r0 = new androidx.compose.ui.draw.CacheDrawScope$onDrawBehind$1
            r0.<init>(r2)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.ui.draw.DrawResult r2 = r1.onDrawWithContent(r0)
            return r2
    }

    public final androidx.compose.ui.draw.DrawResult onDrawWithContent(kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.ContentDrawScope, kotlin.Unit> r2) {
            r1 = this;
            androidx.compose.ui.draw.DrawResult r0 = new androidx.compose.ui.draw.DrawResult
            r0.<init>(r2)
            r1.drawResult = r0
            return r0
    }

    /* renamed from: record-TdoYBX4  reason: not valid java name */
    public final void m3490recordTdoYBX4(androidx.compose.ui.graphics.layer.GraphicsLayer r9, androidx.compose.ui.unit.Density r10, androidx.compose.ui.unit.LayoutDirection r11, long r12, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.ContentDrawScope, kotlin.Unit> r14) {
            r8 = this;
            androidx.compose.ui.draw.CacheDrawScope$record$1 r7 = new androidx.compose.ui.draw.CacheDrawScope$record$1
            r0 = r7
            r1 = r8
            r2 = r10
            r3 = r11
            r4 = r12
            r6 = r14
            r0.<init>(r1, r2, r3, r4, r6)
            r5 = r7
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r0 = r9
            r1 = r10
            r2 = r11
            r3 = r12
            r0.m4490recordmLhObY(r1, r2, r3, r5)
            return
    }

    public final void setCacheParams$ui_release(androidx.compose.ui.draw.BuildDrawCacheParams r1) {
            r0 = this;
            r0.cacheParams = r1
            return
    }

    public final void setContentDrawScope$ui_release(androidx.compose.ui.graphics.drawscope.ContentDrawScope r1) {
            r0 = this;
            r0.contentDrawScope = r1
            return
    }

    public final void setDrawResult$ui_release(androidx.compose.ui.draw.DrawResult r1) {
            r0 = this;
            r0.drawResult = r1
            return
    }

    public final void setGraphicsContextProvider$ui_release(kotlin.jvm.functions.Function0<? extends androidx.compose.ui.graphics.GraphicsContext> r1) {
            r0 = this;
            r0.graphicsContextProvider = r1
            return
    }
}
