package androidx.compose.ui.graphics;
/* compiled from: Brush.kt */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B/\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\u0002\u0010\tJ\u001e\u0010\u000b\u001a\u00060\fj\u0002`\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0096\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016R\u0016\u0010\u0002\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\nR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001a"}, d2 = {"Landroidx/compose/ui/graphics/SweepGradient;", "Landroidx/compose/ui/graphics/ShaderBrush;", "center", "Landroidx/compose/ui/geometry/Offset;", "colors", "", "Landroidx/compose/ui/graphics/Color;", "stops", "", "(JLjava/util/List;Ljava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "J", "createShader", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "size", "Landroidx/compose/ui/geometry/Size;", "createShader-uvyYCjk", "(J)Landroid/graphics/Shader;", "equals", "", "other", "", "hashCode", "", "toString", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SweepGradient extends androidx.compose.ui.graphics.ShaderBrush {
    private final long center;
    private final java.util.List<androidx.compose.ui.graphics.Color> colors;
    private final java.util.List<java.lang.Float> stops;

    private SweepGradient(long r1, java.util.List<androidx.compose.ui.graphics.Color> r3, java.util.List<java.lang.Float> r4) {
            r0 = this;
            r0.<init>()
            r0.center = r1
            r0.colors = r3
            r0.stops = r4
            return
    }

    public /* synthetic */ SweepGradient(long r7, java.util.List r9, java.util.List r10, int r11, kotlin.jvm.internal.DefaultConstructorMarker r12) {
            r6 = this;
            r11 = r11 & 4
            if (r11 == 0) goto L5
            r10 = 0
        L5:
            r4 = r10
            r5 = 0
            r0 = r6
            r1 = r7
            r3 = r9
            r0.<init>(r1, r3, r4, r5)
            return
    }

    public /* synthetic */ SweepGradient(long r1, java.util.List r3, java.util.List r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r0.<init>(r1, r3, r4)
            return
    }

    @Override // androidx.compose.ui.graphics.ShaderBrush
    /* renamed from: createShader-uvyYCjk */
    public android.graphics.Shader mo3809createShaderuvyYCjk(long r5) {
            r4 = this;
            long r0 = r4.center
            boolean r0 = androidx.compose.ui.geometry.OffsetKt.m3620isUnspecifiedk4lQ0M(r0)
            if (r0 == 0) goto Ld
            long r5 = androidx.compose.ui.geometry.SizeKt.m3678getCenteruvyYCjk(r5)
            goto L3d
        Ld:
            long r0 = r4.center
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r0)
            r1 = 2139095040(0x7f800000, float:Infinity)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L1e
            float r0 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r5)
            goto L24
        L1e:
            long r2 = r4.center
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r2)
        L24:
            long r2 = r4.center
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r2)
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 != 0) goto L33
            float r5 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r5)
            goto L39
        L33:
            long r5 = r4.center
            float r5 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r5)
        L39:
            long r5 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r5)
        L3d:
            java.util.List<androidx.compose.ui.graphics.Color> r0 = r4.colors
            java.util.List<java.lang.Float> r1 = r4.stops
            android.graphics.Shader r5 = androidx.compose.ui.graphics.ShaderKt.m4159SweepGradientShader9KIMszo(r5, r0, r1)
            return r5
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.compose.ui.graphics.SweepGradient
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            long r3 = r7.center
            androidx.compose.ui.graphics.SweepGradient r8 = (androidx.compose.ui.graphics.SweepGradient) r8
            long r5 = r8.center
            boolean r1 = androidx.compose.ui.geometry.Offset.m3596equalsimpl0(r3, r5)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.util.List<androidx.compose.ui.graphics.Color> r1 = r7.colors
            java.util.List<androidx.compose.ui.graphics.Color> r3 = r8.colors
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.util.List<java.lang.Float> r1 = r7.stops
            java.util.List<java.lang.Float> r8 = r8.stops
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r8)
            if (r8 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    public int hashCode() {
            r2 = this;
            long r0 = r2.center
            int r0 = androidx.compose.ui.geometry.Offset.m3601hashCodeimpl(r0)
            int r0 = r0 * 31
            java.util.List<androidx.compose.ui.graphics.Color> r1 = r2.colors
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.util.List<java.lang.Float> r1 = r2.stops
            if (r1 == 0) goto L1a
            int r1 = r1.hashCode()
            goto L1b
        L1a:
            r1 = 0
        L1b:
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            long r0 = r3.center
            boolean r0 = androidx.compose.ui.geometry.OffsetKt.m3618isSpecifiedk4lQ0M(r0)
            if (r0 == 0) goto L24
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "center="
            r0.<init>(r1)
            long r1 = r3.center
            java.lang.String r1 = androidx.compose.ui.geometry.Offset.m3607toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            goto L26
        L24:
            java.lang.String r0 = ""
        L26:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "SweepGradient("
            r1.<init>(r2)
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r1 = "colors="
            java.lang.StringBuilder r0 = r0.append(r1)
            java.util.List<androidx.compose.ui.graphics.Color> r1 = r3.colors
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", stops="
            java.lang.StringBuilder r0 = r0.append(r1)
            java.util.List<java.lang.Float> r1 = r3.stops
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
