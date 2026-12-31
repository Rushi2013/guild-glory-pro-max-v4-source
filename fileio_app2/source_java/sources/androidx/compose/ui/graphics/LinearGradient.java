package androidx.compose.ui.graphics;
/* compiled from: Brush.kt */
@kotlin.Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001BA\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u001e\u0010\u0013\u001a\u00060\u0014j\u0002`\u00152\u0006\u0010\u0016\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0096\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020 H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\u00020\bX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0007\u001a\u00020\bX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\rR\u0016\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\u00020\u000bX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0012\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006!"}, d2 = {"Landroidx/compose/ui/graphics/LinearGradient;", "Landroidx/compose/ui/graphics/ShaderBrush;", "colors", "", "Landroidx/compose/ui/graphics/Color;", "stops", "", "start", "Landroidx/compose/ui/geometry/Offset;", "end", "tileMode", "Landroidx/compose/ui/graphics/TileMode;", "(Ljava/util/List;Ljava/util/List;JJILkotlin/jvm/internal/DefaultConstructorMarker;)V", "J", "intrinsicSize", "Landroidx/compose/ui/geometry/Size;", "getIntrinsicSize-NH-jbRc", "()J", "I", "createShader", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "size", "createShader-uvyYCjk", "(J)Landroid/graphics/Shader;", "equals", "", "other", "", "hashCode", "", "toString", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LinearGradient extends androidx.compose.ui.graphics.ShaderBrush {
    private final java.util.List<androidx.compose.ui.graphics.Color> colors;
    private final long end;
    private final long start;
    private final java.util.List<java.lang.Float> stops;
    private final int tileMode;

    private LinearGradient(java.util.List<androidx.compose.ui.graphics.Color> r1, java.util.List<java.lang.Float> r2, long r3, long r5, int r7) {
            r0 = this;
            r0.<init>()
            r0.colors = r1
            r0.stops = r2
            r0.start = r3
            r0.end = r5
            r0.tileMode = r7
            return
    }

    public /* synthetic */ LinearGradient(java.util.List r11, java.util.List r12, long r13, long r15, int r17, int r18, kotlin.jvm.internal.DefaultConstructorMarker r19) {
            r10 = this;
            r0 = r18 & 2
            if (r0 == 0) goto L7
            r0 = 0
            r3 = r0
            goto L8
        L7:
            r3 = r12
        L8:
            r0 = r18 & 16
            if (r0 == 0) goto L14
            androidx.compose.ui.graphics.TileMode$Companion r0 = androidx.compose.ui.graphics.TileMode.Companion
            int r0 = r0.m4213getClamp3opZhB0()
            r8 = r0
            goto L16
        L14:
            r8 = r17
        L16:
            r9 = 0
            r1 = r10
            r2 = r11
            r4 = r13
            r6 = r15
            r1.<init>(r2, r3, r4, r6, r8, r9)
            return
    }

    public /* synthetic */ LinearGradient(java.util.List r1, java.util.List r2, long r3, long r5, int r7, kotlin.jvm.internal.DefaultConstructorMarker r8) {
            r0 = this;
            r0.<init>(r1, r2, r3, r5, r7)
            return
    }

    @Override // androidx.compose.ui.graphics.ShaderBrush
    /* renamed from: createShader-uvyYCjk */
    public android.graphics.Shader mo3809createShaderuvyYCjk(long r12) {
            r11 = this;
            long r0 = r11.start
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r0)
            r1 = 2139095040(0x7f800000, float:Infinity)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L11
            float r0 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r12)
            goto L17
        L11:
            long r2 = r11.start
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r2)
        L17:
            long r2 = r11.start
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r2)
            int r2 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r2 != 0) goto L26
            float r2 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r12)
            goto L2c
        L26:
            long r2 = r11.start
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r2)
        L2c:
            long r3 = r11.end
            float r3 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 != 0) goto L3b
            float r3 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r12)
            goto L41
        L3b:
            long r3 = r11.end
            float r3 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
        L41:
            long r4 = r11.end
            float r4 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r4)
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r1 != 0) goto L50
            float r12 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r12)
            goto L56
        L50:
            long r12 = r11.end
            float r12 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r12)
        L56:
            java.util.List<androidx.compose.ui.graphics.Color> r8 = r11.colors
            java.util.List<java.lang.Float> r9 = r11.stops
            long r4 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r2)
            long r6 = androidx.compose.ui.geometry.OffsetKt.Offset(r3, r12)
            int r10 = r11.tileMode
            android.graphics.Shader r12 = androidx.compose.ui.graphics.ShaderKt.m4155LinearGradientShaderVjE6UOU(r4, r6, r8, r9, r10)
            return r12
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.compose.ui.graphics.LinearGradient
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            java.util.List<androidx.compose.ui.graphics.Color> r1 = r7.colors
            androidx.compose.ui.graphics.LinearGradient r8 = (androidx.compose.ui.graphics.LinearGradient) r8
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
            long r3 = r7.start
            long r5 = r8.start
            boolean r1 = androidx.compose.ui.geometry.Offset.m3596equalsimpl0(r3, r5)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            long r3 = r7.end
            long r5 = r8.end
            boolean r1 = androidx.compose.ui.geometry.Offset.m3596equalsimpl0(r3, r5)
            if (r1 != 0) goto L38
            return r2
        L38:
            int r1 = r7.tileMode
            int r8 = r8.tileMode
            boolean r8 = androidx.compose.ui.graphics.TileMode.m4209equalsimpl0(r1, r8)
            if (r8 != 0) goto L43
            return r2
        L43:
            return r0
    }

    @Override // androidx.compose.ui.graphics.Brush
    /* renamed from: getIntrinsicSize-NH-jbRc */
    public long mo3788getIntrinsicSizeNHjbRc() {
            r5 = this;
            long r0 = r5.start
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r0)
            boolean r1 = java.lang.Float.isInfinite(r0)
            r2 = 2143289344(0x7fc00000, float:NaN)
            if (r1 != 0) goto L38
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L38
            long r0 = r5.end
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r0)
            boolean r1 = java.lang.Float.isInfinite(r0)
            if (r1 != 0) goto L38
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L38
            long r0 = r5.start
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r0)
            long r3 = r5.end
            float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
            float r0 = r0 - r1
            float r0 = java.lang.Math.abs(r0)
            goto L39
        L38:
            r0 = r2
        L39:
            long r3 = r5.start
            float r1 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            boolean r3 = java.lang.Float.isInfinite(r1)
            if (r3 != 0) goto L6e
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L6e
            long r3 = r5.end
            float r1 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            boolean r3 = java.lang.Float.isInfinite(r1)
            if (r3 != 0) goto L6e
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L6e
            long r1 = r5.start
            float r1 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r1)
            long r2 = r5.end
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r2)
            float r1 = r1 - r2
            float r2 = java.lang.Math.abs(r1)
        L6e:
            long r0 = androidx.compose.ui.geometry.SizeKt.Size(r0, r2)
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
            long r1 = r3.start
            int r1 = androidx.compose.ui.geometry.Offset.m3601hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.end
            int r1 = androidx.compose.ui.geometry.Offset.m3601hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r3.tileMode
            int r1 = androidx.compose.ui.graphics.TileMode.m4210hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r5 = this;
            long r0 = r5.start
            boolean r0 = androidx.compose.ui.geometry.OffsetKt.m3616isFinitek4lQ0M(r0)
            java.lang.String r1 = ""
            java.lang.String r2 = ", "
            if (r0 == 0) goto L27
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "start="
            r0.<init>(r3)
            long r3 = r5.start
            java.lang.String r3 = androidx.compose.ui.geometry.Offset.m3607toStringimpl(r3)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r0 = r0.toString()
            goto L28
        L27:
            r0 = r1
        L28:
            long r3 = r5.end
            boolean r3 = androidx.compose.ui.geometry.OffsetKt.m3616isFinitek4lQ0M(r3)
            if (r3 == 0) goto L49
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "end="
            r1.<init>(r3)
            long r3 = r5.end
            java.lang.String r3 = androidx.compose.ui.geometry.Offset.m3607toStringimpl(r3)
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
        L49:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "LinearGradient(colors="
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
