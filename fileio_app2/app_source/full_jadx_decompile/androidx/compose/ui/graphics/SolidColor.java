package androidx.compose.ui.graphics;
/* compiled from: Brush.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J*\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0096\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016R\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001a"}, d2 = {"Landroidx/compose/ui/graphics/SolidColor;", "Landroidx/compose/ui/graphics/Brush;", "value", "Landroidx/compose/ui/graphics/Color;", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getValue-0d7_KjU", "()J", "J", "applyTo", "", "size", "Landroidx/compose/ui/geometry/Size;", "p", "Landroidx/compose/ui/graphics/Paint;", "alpha", "", "applyTo-Pq9zytI", "(JLandroidx/compose/ui/graphics/Paint;F)V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SolidColor extends androidx.compose.ui.graphics.Brush {
    private final long value;

    private SolidColor(long r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.value = r2
            return
    }

    public /* synthetic */ SolidColor(long r1, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @Override // androidx.compose.ui.graphics.Brush
    /* renamed from: applyTo-Pq9zytI */
    public void mo3787applyToPq9zytI(long r9, androidx.compose.ui.graphics.Paint r11, float r12) {
            r8 = this;
            r9 = 1065353216(0x3f800000, float:1.0)
            r11.setAlpha(r9)
            int r9 = (r12 > r9 ? 1 : (r12 == r9 ? 0 : -1))
            if (r9 != 0) goto Lc
            long r9 = r8.value
            goto L1e
        Lc:
            long r0 = r8.value
            float r9 = androidx.compose.ui.graphics.Color.m3842getAlphaimpl(r0)
            float r2 = r9 * r12
            r6 = 14
            r7 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            long r9 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r0, r2, r3, r4, r5, r6, r7)
        L1e:
            r11.mo3719setColor8_81llA(r9)
            android.graphics.Shader r9 = r11.getShader()
            if (r9 == 0) goto L2b
            r9 = 0
            r11.setShader(r9)
        L2b:
            return
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.compose.ui.graphics.SolidColor
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            long r3 = r7.value
            androidx.compose.ui.graphics.SolidColor r8 = (androidx.compose.ui.graphics.SolidColor) r8
            long r5 = r8.value
            boolean r8 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r3, r5)
            if (r8 != 0) goto L17
            return r2
        L17:
            return r0
    }

    /* renamed from: getValue-0d7_KjU  reason: not valid java name */
    public final long m4175getValue0d7_KjU() {
            r2 = this;
            long r0 = r2.value
            return r0
    }

    public int hashCode() {
            r2 = this;
            long r0 = r2.value
            int r0 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SolidColor(value="
            r0.<init>(r1)
            long r1 = r3.value
            java.lang.String r1 = androidx.compose.ui.graphics.Color.m3848toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
