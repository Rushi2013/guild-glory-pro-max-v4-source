package androidx.compose.ui.graphics;
/* compiled from: AndroidRenderEffect.android.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0007\u001a\u00020\bH\u0015J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u0016\u0010\u0003\u001a\u00020\u0004X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/graphics/OffsetEffect;", "Landroidx/compose/ui/graphics/RenderEffect;", "renderEffect", "offset", "Landroidx/compose/ui/geometry/Offset;", "(Landroidx/compose/ui/graphics/RenderEffect;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "J", "createRenderEffect", "Landroid/graphics/RenderEffect;", "equals", "", "other", "", "hashCode", "", "toString", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class OffsetEffect extends androidx.compose.ui.graphics.RenderEffect {
    private final long offset;
    private final androidx.compose.ui.graphics.RenderEffect renderEffect;

    private OffsetEffect(androidx.compose.ui.graphics.RenderEffect r2, long r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.renderEffect = r2
            r1.offset = r3
            return
    }

    public /* synthetic */ OffsetEffect(androidx.compose.ui.graphics.RenderEffect r1, long r2, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    @Override // androidx.compose.ui.graphics.RenderEffect
    protected android.graphics.RenderEffect createRenderEffect() {
            r4 = this;
            androidx.compose.ui.graphics.RenderEffectVerificationHelper r0 = androidx.compose.ui.graphics.RenderEffectVerificationHelper.INSTANCE
            androidx.compose.ui.graphics.RenderEffect r1 = r4.renderEffect
            long r2 = r4.offset
            android.graphics.RenderEffect r0 = r0.m4151createOffsetEffectUv8p0NA(r1, r2)
            return r0
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.compose.ui.graphics.OffsetEffect
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.graphics.RenderEffect r1 = r7.renderEffect
            androidx.compose.ui.graphics.OffsetEffect r8 = (androidx.compose.ui.graphics.OffsetEffect) r8
            androidx.compose.ui.graphics.RenderEffect r3 = r8.renderEffect
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            long r3 = r7.offset
            long r5 = r8.offset
            boolean r8 = androidx.compose.ui.geometry.Offset.m3596equalsimpl0(r3, r5)
            if (r8 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public int hashCode() {
            r3 = this;
            androidx.compose.ui.graphics.RenderEffect r0 = r3.renderEffect
            if (r0 == 0) goto L9
            int r0 = r0.hashCode()
            goto La
        L9:
            r0 = 0
        La:
            int r0 = r0 * 31
            long r1 = r3.offset
            int r1 = androidx.compose.ui.geometry.Offset.m3601hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "OffsetEffect(renderEffect="
            r0.<init>(r1)
            androidx.compose.ui.graphics.RenderEffect r1 = r3.renderEffect
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", offset="
            java.lang.StringBuilder r0 = r0.append(r1)
            long r1 = r3.offset
            java.lang.String r1 = androidx.compose.ui.geometry.Offset.m3607toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
