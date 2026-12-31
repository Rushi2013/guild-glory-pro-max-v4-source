package androidx.compose.ui.draganddrop;
/* compiled from: ComposeDragShadowBuilder.android.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B.\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n¢\u0006\u0002\u0010\u000bJ\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0016R\u0016\u0010\u0004\u001a\u00020\u0005X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/draganddrop/ComposeDragShadowBuilder;", "Landroid/view/View$DragShadowBuilder;", "density", "Landroidx/compose/ui/unit/Density;", "decorationSize", "Landroidx/compose/ui/geometry/Size;", "drawDragDecoration", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/ui/unit/Density;JLkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "J", "onDrawShadow", "canvas", "Landroid/graphics/Canvas;", "onProvideShadowMetrics", "outShadowSize", "Landroid/graphics/Point;", "outShadowTouchPoint", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ComposeDragShadowBuilder extends android.view.View.DragShadowBuilder {
    public static final int $stable = 0;
    private final long decorationSize;
    private final androidx.compose.ui.unit.Density density;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> drawDragDecoration;

    static {
            return
    }

    private ComposeDragShadowBuilder(androidx.compose.ui.unit.Density r1, long r2, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r4) {
            r0 = this;
            r0.<init>()
            r0.density = r1
            r0.decorationSize = r2
            r0.drawDragDecoration = r4
            return
    }

    public /* synthetic */ ComposeDragShadowBuilder(androidx.compose.ui.unit.Density r1, long r2, kotlin.jvm.functions.Function1 r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r0.<init>(r1, r2, r4)
            return
    }

    @Override // android.view.View.DragShadowBuilder
    public void onDrawShadow(android.graphics.Canvas r13) {
            r12 = this;
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r0 = new androidx.compose.ui.graphics.drawscope.CanvasDrawScope
            r0.<init>()
            androidx.compose.ui.unit.Density r1 = r12.density
            long r2 = r12.decorationSize
            androidx.compose.ui.unit.LayoutDirection r4 = androidx.compose.ui.unit.LayoutDirection.Ltr
            androidx.compose.ui.graphics.Canvas r13 = androidx.compose.ui.graphics.AndroidCanvas_androidKt.Canvas(r13)
            kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r5 = r12.drawDragDecoration
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r6 = r0.getDrawParams()
            androidx.compose.ui.unit.Density r7 = r6.component1()
            androidx.compose.ui.unit.LayoutDirection r8 = r6.component2()
            androidx.compose.ui.graphics.Canvas r9 = r6.component3()
            long r10 = r6.m4313component4NHjbRc()
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r6 = r0.getDrawParams()
            r6.setDensity(r1)
            r6.setLayoutDirection(r4)
            r6.setCanvas(r13)
            r6.m4316setSizeuvyYCjk(r2)
            r13.save()
            r5.invoke(r0)
            r13.restore()
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r13 = r0.getDrawParams()
            r13.setDensity(r7)
            r13.setLayoutDirection(r8)
            r13.setCanvas(r9)
            r13.m4316setSizeuvyYCjk(r10)
            return
    }

    @Override // android.view.View.DragShadowBuilder
    public void onProvideShadowMetrics(android.graphics.Point r5, android.graphics.Point r6) {
            r4 = this;
            androidx.compose.ui.unit.Density r0 = r4.density
            long r1 = r4.decorationSize
            float r1 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r1)
            float r1 = r0.mo369toDpu2uoSUM(r1)
            int r1 = r0.mo367roundToPx0680j_4(r1)
            long r2 = r4.decorationSize
            float r2 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r2)
            float r2 = r0.mo369toDpu2uoSUM(r2)
            int r0 = r0.mo367roundToPx0680j_4(r2)
            r5.set(r1, r0)
            int r0 = r5.x
            int r0 = r0 / 2
            int r5 = r5.y
            int r5 = r5 / 2
            r6.set(r0, r5)
            return
    }
}
