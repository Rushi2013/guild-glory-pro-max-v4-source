package androidx.compose.ui.graphics;
/* compiled from: AndroidRenderEffect.android.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\n\u001a\u00020\u000bH\u0015J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0096\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u0016\u0010\u0006\u001a\u00020\u0007X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/graphics/BlurEffect;", "Landroidx/compose/ui/graphics/RenderEffect;", "renderEffect", "radiusX", "", "radiusY", "edgeTreatment", "Landroidx/compose/ui/graphics/TileMode;", "(Landroidx/compose/ui/graphics/RenderEffect;FFILkotlin/jvm/internal/DefaultConstructorMarker;)V", "I", "createRenderEffect", "Landroid/graphics/RenderEffect;", "equals", "", "other", "", "hashCode", "", "toString", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BlurEffect extends androidx.compose.ui.graphics.RenderEffect {
    private final int edgeTreatment;
    private final float radiusX;
    private final float radiusY;
    private final androidx.compose.ui.graphics.RenderEffect renderEffect;

    private BlurEffect(androidx.compose.ui.graphics.RenderEffect r2, float r3, float r4, int r5) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.renderEffect = r2
            r1.radiusX = r3
            r1.radiusY = r4
            r1.edgeTreatment = r5
            return
    }

    public /* synthetic */ BlurEffect(androidx.compose.ui.graphics.RenderEffect r7, float r8, float r9, int r10, int r11, kotlin.jvm.internal.DefaultConstructorMarker r12) {
            r6 = this;
            r12 = r11 & 4
            if (r12 == 0) goto L6
            r3 = r8
            goto L7
        L6:
            r3 = r9
        L7:
            r9 = r11 & 8
            if (r9 == 0) goto L11
            androidx.compose.ui.graphics.TileMode$Companion r9 = androidx.compose.ui.graphics.TileMode.Companion
            int r10 = r9.m4213getClamp3opZhB0()
        L11:
            r4 = r10
            r5 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public /* synthetic */ BlurEffect(androidx.compose.ui.graphics.RenderEffect r1, float r2, float r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4)
            return
    }

    @Override // androidx.compose.ui.graphics.RenderEffect
    protected android.graphics.RenderEffect createRenderEffect() {
            r5 = this;
            androidx.compose.ui.graphics.RenderEffectVerificationHelper r0 = androidx.compose.ui.graphics.RenderEffectVerificationHelper.INSTANCE
            androidx.compose.ui.graphics.RenderEffect r1 = r5.renderEffect
            float r2 = r5.radiusX
            float r3 = r5.radiusY
            int r4 = r5.edgeTreatment
            android.graphics.RenderEffect r0 = r0.m4150createBlurEffect8A3gB4(r1, r2, r3, r4)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.graphics.BlurEffect
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            float r1 = r4.radiusX
            androidx.compose.ui.graphics.BlurEffect r5 = (androidx.compose.ui.graphics.BlurEffect) r5
            float r3 = r5.radiusX
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L33
            float r1 = r4.radiusY
            float r3 = r5.radiusY
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L33
            int r1 = r4.edgeTreatment
            int r3 = r5.edgeTreatment
            boolean r1 = androidx.compose.ui.graphics.TileMode.m4209equalsimpl0(r1, r3)
            if (r1 != 0) goto L27
            return r2
        L27:
            androidx.compose.ui.graphics.RenderEffect r1 = r4.renderEffect
            androidx.compose.ui.graphics.RenderEffect r5 = r5.renderEffect
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L32
            return r2
        L32:
            return r0
        L33:
            return r2
    }

    public int hashCode() {
            r2 = this;
            androidx.compose.ui.graphics.RenderEffect r0 = r2.renderEffect
            if (r0 == 0) goto L9
            int r0 = r0.hashCode()
            goto La
        L9:
            r0 = 0
        La:
            int r0 = r0 * 31
            float r1 = r2.radiusX
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.radiusY
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.edgeTreatment
            int r1 = androidx.compose.ui.graphics.TileMode.m4210hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BlurEffect(renderEffect="
            r0.<init>(r1)
            androidx.compose.ui.graphics.RenderEffect r1 = r2.renderEffect
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", radiusX="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r2.radiusX
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", radiusY="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r2.radiusY
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", edgeTreatment="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.edgeTreatment
            java.lang.String r1 = androidx.compose.ui.graphics.TileMode.m4211toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
