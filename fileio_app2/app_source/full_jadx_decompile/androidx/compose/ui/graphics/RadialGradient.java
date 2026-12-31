package androidx.compose.ui.graphics;
/* compiled from: Brush.kt */
@kotlin.Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001BA\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u001e\u0010\u0013\u001a\u00060\u0014j\u0002`\u00152\u0006\u0010\u0016\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0096\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020 H\u0016R\u0016\u0010\u0007\u001a\u00020\bX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\rR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\u00020\u000bX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0012\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006!"}, d2 = {"Landroidx/compose/ui/graphics/RadialGradient;", "Landroidx/compose/ui/graphics/ShaderBrush;", "colors", "", "Landroidx/compose/ui/graphics/Color;", "stops", "", "center", "Landroidx/compose/ui/geometry/Offset;", "radius", "tileMode", "Landroidx/compose/ui/graphics/TileMode;", "(Ljava/util/List;Ljava/util/List;JFILkotlin/jvm/internal/DefaultConstructorMarker;)V", "J", "intrinsicSize", "Landroidx/compose/ui/geometry/Size;", "getIntrinsicSize-NH-jbRc", "()J", "I", "createShader", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "size", "createShader-uvyYCjk", "(J)Landroid/graphics/Shader;", "equals", "", "other", "", "hashCode", "", "toString", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RadialGradient extends androidx.compose.ui.graphics.ShaderBrush {
    private final long center;
    private final java.util.List<androidx.compose.ui.graphics.Color> colors;
    private final float radius;
    private final java.util.List<java.lang.Float> stops;
    private final int tileMode;

    private RadialGradient(java.util.List<androidx.compose.ui.graphics.Color> r1, java.util.List<java.lang.Float> r2, long r3, float r5, int r6) {
            r0 = this;
            r0.<init>()
            r0.colors = r1
            r0.stops = r2
            r0.center = r3
            r0.radius = r5
            r0.tileMode = r6
            return
    }

    public /* synthetic */ RadialGradient(java.util.List r10, java.util.List r11, long r12, float r14, int r15, int r16, kotlin.jvm.internal.DefaultConstructorMarker r17) {
            r9 = this;
            r0 = r16 & 2
            if (r0 == 0) goto L7
            r0 = 0
            r3 = r0
            goto L8
        L7:
            r3 = r11
        L8:
            r0 = r16 & 16
            if (r0 == 0) goto L14
            androidx.compose.ui.graphics.TileMode$Companion r0 = androidx.compose.ui.graphics.TileMode.Companion
            int r0 = r0.m4213getClamp3opZhB0()
            r7 = r0
            goto L15
        L14:
            r7 = r15
        L15:
            r8 = 0
            r1 = r9
            r2 = r10
            r4 = r12
            r6 = r14
            r1.<init>(r2, r3, r4, r6, r7, r8)
            return
    }

    public /* synthetic */ RadialGradient(java.util.List r1, java.util.List r2, long r3, float r5, int r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
            r0 = this;
            r0.<init>(r1, r2, r3, r5, r6)
            return
    }

    @Override // androidx.compose.ui.graphics.ShaderBrush
    /* renamed from: createShader-uvyYCjk */
    public android.graphics.Shader mo3809createShaderuvyYCjk(long r10) {
            r9 = this;
            long r0 = r9.center
            boolean r0 = androidx.compose.ui.geometry.OffsetKt.m3620isUnspecifiedk4lQ0M(r0)
            r1 = 2139095040(0x7f800000, float:Infinity)
            if (r0 == 0) goto L17
            long r2 = androidx.compose.ui.geometry.SizeKt.m3678getCenteruvyYCjk(r10)
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r2)
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r2)
            goto L41
        L17:
            long r2 = r9.center
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r2)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L26
            float r0 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r10)
            goto L2c
        L26:
            long r2 = r9.center
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r2)
        L2c:
            long r2 = r9.center
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r2)
            int r2 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r2 != 0) goto L3b
            float r2 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r10)
            goto L41
        L3b:
            long r2 = r9.center
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r2)
        L41:
            java.util.List<androidx.compose.ui.graphics.Color> r6 = r9.colors
            java.util.List<java.lang.Float> r7 = r9.stops
            long r3 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r2)
            float r0 = r9.radius
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 != 0) goto L58
            float r10 = androidx.compose.ui.geometry.Size.m3667getMinDimensionimpl(r10)
            r11 = 2
            float r11 = (float) r11
            float r10 = r10 / r11
            r5 = r10
            goto L59
        L58:
            r5 = r0
        L59:
            int r8 = r9.tileMode
            android.graphics.Shader r10 = androidx.compose.ui.graphics.ShaderKt.m4157RadialGradientShader8uybcMk(r3, r5, r6, r7, r8)
            return r10
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.compose.ui.graphics.RadialGradient
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            java.util.List<androidx.compose.ui.graphics.Color> r1 = r7.colors
            androidx.compose.ui.graphics.RadialGradient r8 = (androidx.compose.ui.graphics.RadialGradient) r8
            java.util.List<androidx.compose.ui.graphics.Color> r3 = r8.colors
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.util.List<java.lang.Float> r1 = r7.stops
            java.util.List<java.lang.Float> r3 = r8.stops
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            long r3 = r7.center
            long r5 = r8.center
            boolean r1 = androidx.compose.ui.geometry.Offset.m3596equalsimpl0(r3, r5)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            float r1 = r7.radius
            float r3 = r8.radius
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L41
            int r1 = r7.tileMode
            int r8 = r8.tileMode
            boolean r8 = androidx.compose.ui.graphics.TileMode.m4209equalsimpl0(r1, r8)
            if (r8 != 0) goto L40
            return r2
        L40:
            return r0
        L41:
            return r2
    }

    @Override // androidx.compose.ui.graphics.Brush
    /* renamed from: getIntrinsicSize-NH-jbRc */
    public long mo3788getIntrinsicSizeNHjbRc() {
            r3 = this;
            float r0 = r3.radius
            boolean r1 = java.lang.Float.isInfinite(r0)
            if (r1 != 0) goto L1a
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L1a
            float r0 = r3.radius
            r1 = 2
            float r1 = (float) r1
            float r2 = r0 * r1
            float r0 = r0 * r1
            long r0 = androidx.compose.ui.geometry.SizeKt.Size(r2, r0)
            goto L20
        L1a:
            androidx.compose.ui.geometry.Size$Companion r0 = androidx.compose.ui.geometry.Size.Companion
            long r0 = r0.m3676getUnspecifiedNHjbRc()
        L20:
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.util.List<androidx.compose.ui.graphics.Color> r0 = r3.colors
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.util.List<java.lang.Float> r1 = r3.stops
            if (r1 == 0) goto L11
            int r1 = r1.hashCode()
            goto L12
        L11:
            r1 = 0
        L12:
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.center
            int r1 = androidx.compose.ui.geometry.Offset.m3601hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r3.radius
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r3.tileMode
            int r1 = androidx.compose.ui.graphics.TileMode.m4210hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r5 = this;
            long r0 = r5.center
            boolean r0 = androidx.compose.ui.geometry.OffsetKt.m3618isSpecifiedk4lQ0M(r0)
            java.lang.String r1 = ""
            java.lang.String r2 = ", "
            if (r0 == 0) goto L26
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "center="
            r0.<init>(r3)
            long r3 = r5.center
            java.lang.String r3 = androidx.compose.ui.geometry.Offset.m3607toStringimpl(r3)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r0 = r0.toString()
            goto L27
        L26:
            r0 = r1
        L27:
            float r3 = r5.radius
            boolean r4 = java.lang.Float.isInfinite(r3)
            if (r4 != 0) goto L4a
            boolean r3 = java.lang.Float.isNaN(r3)
            if (r3 != 0) goto L4a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "radius="
            r1.<init>(r3)
            float r3 = r5.radius
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
        L4a:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "RadialGradient(colors="
            r3.<init>(r4)
            java.util.List<androidx.compose.ui.graphics.Color> r4 = r5.colors
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r4 = ", stops="
            java.lang.StringBuilder r3 = r3.append(r4)
            java.util.List<java.lang.Float> r4 = r5.stops
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r2 = r3.append(r2)
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "tileMode="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r5.tileMode
            java.lang.String r1 = androidx.compose.ui.graphics.TileMode.m4211toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
