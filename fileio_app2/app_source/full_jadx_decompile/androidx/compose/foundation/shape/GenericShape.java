package androidx.compose.foundation.shape;
/* compiled from: GenericShape.kt */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001BH\u0012A\u0010\u0002\u001a=\u0012\u0004\u0012\u00020\u0004\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0003¢\u0006\u0002\b\f¢\u0006\u0002\u0010\rJ*\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0096\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016RI\u0010\u0002\u001a=\u0012\u0004\u0012\u00020\u0004\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0003¢\u0006\u0002\b\fX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001a"}, d2 = {"Landroidx/compose/foundation/shape/GenericShape;", "Landroidx/compose/ui/graphics/Shape;", "builder", "Lkotlin/Function3;", "Landroidx/compose/ui/graphics/Path;", "Landroidx/compose/ui/geometry/Size;", "Lkotlin/ParameterName;", "name", "size", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function3;)V", "createOutline", "Landroidx/compose/ui/graphics/Outline;", "density", "Landroidx/compose/ui/unit/Density;", "createOutline-Pq9zytI", "(JLandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/unit/Density;)Landroidx/compose/ui/graphics/Outline;", "equals", "", "other", "", "hashCode", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class GenericShape implements androidx.compose.ui.graphics.Shape {
    public static final int $stable = 0;
    private final kotlin.jvm.functions.Function3<androidx.compose.ui.graphics.Path, androidx.compose.ui.geometry.Size, androidx.compose.ui.unit.LayoutDirection, kotlin.Unit> builder;

    static {
            return
    }

    public GenericShape(kotlin.jvm.functions.Function3<? super androidx.compose.ui.graphics.Path, ? super androidx.compose.ui.geometry.Size, ? super androidx.compose.ui.unit.LayoutDirection, kotlin.Unit> r1) {
            r0 = this;
            r0.<init>()
            r0.builder = r1
            return
    }

    @Override // androidx.compose.ui.graphics.Shape
    /* renamed from: createOutline-Pq9zytI */
    public androidx.compose.ui.graphics.Outline mo284createOutlinePq9zytI(long r2, androidx.compose.ui.unit.LayoutDirection r4, androidx.compose.ui.unit.Density r5) {
            r1 = this;
            androidx.compose.ui.graphics.Path r5 = androidx.compose.ui.graphics.AndroidPath_androidKt.Path()
            kotlin.jvm.functions.Function3<androidx.compose.ui.graphics.Path, androidx.compose.ui.geometry.Size, androidx.compose.ui.unit.LayoutDirection, kotlin.Unit> r0 = r1.builder
            androidx.compose.ui.geometry.Size r2 = androidx.compose.ui.geometry.Size.m3656boximpl(r2)
            r0.invoke(r5, r2, r4)
            r5.close()
            androidx.compose.ui.graphics.Outline$Generic r2 = new androidx.compose.ui.graphics.Outline$Generic
            r2.<init>(r5)
            androidx.compose.ui.graphics.Outline r2 = (androidx.compose.ui.graphics.Outline) r2
            return r2
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.foundation.shape.GenericShape
            r2 = 0
            if (r1 == 0) goto Lc
            androidx.compose.foundation.shape.GenericShape r4 = (androidx.compose.foundation.shape.GenericShape) r4
            goto Ld
        Lc:
            r4 = r2
        Ld:
            if (r4 == 0) goto L11
            kotlin.jvm.functions.Function3<androidx.compose.ui.graphics.Path, androidx.compose.ui.geometry.Size, androidx.compose.ui.unit.LayoutDirection, kotlin.Unit> r2 = r4.builder
        L11:
            kotlin.jvm.functions.Function3<androidx.compose.ui.graphics.Path, androidx.compose.ui.geometry.Size, androidx.compose.ui.unit.LayoutDirection, kotlin.Unit> r4 = r3.builder
            if (r2 != r4) goto L16
            goto L17
        L16:
            r0 = 0
        L17:
            return r0
    }

    public int hashCode() {
            r1 = this;
            kotlin.jvm.functions.Function3<androidx.compose.ui.graphics.Path, androidx.compose.ui.geometry.Size, androidx.compose.ui.unit.LayoutDirection, kotlin.Unit> r0 = r1.builder
            int r0 = r0.hashCode()
            return r0
    }
}
