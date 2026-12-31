package androidx.compose.ui.graphics;
/* compiled from: AndroidPathEffect.android.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0000\u001a\u0010\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\u0000\u001a\u0018\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0006H\u0000\u001a2\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\n\u0010\u0013\u001a\u00020\u0014*\u00020\u0001\u001a\u0016\u0010\u0015\u001a\u00020\u0016*\u00020\u0010H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\n\u0010\u0019\u001a\u00020\u0001*\u00020\u0014\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001a"}, d2 = {"actualChainPathEffect", "Landroidx/compose/ui/graphics/PathEffect;", "outer", "inner", "actualCornerPathEffect", "radius", "", "actualDashPathEffect", "intervals", "", "phase", "actualStampedPathEffect", "shape", "Landroidx/compose/ui/graphics/Path;", "advance", "style", "Landroidx/compose/ui/graphics/StampedPathEffectStyle;", "actualStampedPathEffect-7aD1DOk", "(Landroidx/compose/ui/graphics/Path;FFI)Landroidx/compose/ui/graphics/PathEffect;", "asAndroidPathEffect", "Landroid/graphics/PathEffect;", "toAndroidPathDashPathEffectStyle", "Landroid/graphics/PathDashPathEffect$Style;", "toAndroidPathDashPathEffectStyle-oQv6xUo", "(I)Landroid/graphics/PathDashPathEffect$Style;", "toComposePathEffect", "ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidPathEffect_androidKt {
    public static final androidx.compose.ui.graphics.PathEffect actualChainPathEffect(androidx.compose.ui.graphics.PathEffect r3, androidx.compose.ui.graphics.PathEffect r4) {
            androidx.compose.ui.graphics.AndroidPathEffect r0 = new androidx.compose.ui.graphics.AndroidPathEffect
            android.graphics.ComposePathEffect r1 = new android.graphics.ComposePathEffect
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidPathEffect"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r2)
            androidx.compose.ui.graphics.AndroidPathEffect r3 = (androidx.compose.ui.graphics.AndroidPathEffect) r3
            android.graphics.PathEffect r3 = r3.getNativePathEffect()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r2)
            androidx.compose.ui.graphics.AndroidPathEffect r4 = (androidx.compose.ui.graphics.AndroidPathEffect) r4
            android.graphics.PathEffect r4 = r4.getNativePathEffect()
            r1.<init>(r3, r4)
            android.graphics.PathEffect r1 = (android.graphics.PathEffect) r1
            r0.<init>(r1)
            androidx.compose.ui.graphics.PathEffect r0 = (androidx.compose.ui.graphics.PathEffect) r0
            return r0
    }

    public static final androidx.compose.ui.graphics.PathEffect actualCornerPathEffect(float r2) {
            androidx.compose.ui.graphics.AndroidPathEffect r0 = new androidx.compose.ui.graphics.AndroidPathEffect
            android.graphics.CornerPathEffect r1 = new android.graphics.CornerPathEffect
            r1.<init>(r2)
            android.graphics.PathEffect r1 = (android.graphics.PathEffect) r1
            r0.<init>(r1)
            androidx.compose.ui.graphics.PathEffect r0 = (androidx.compose.ui.graphics.PathEffect) r0
            return r0
    }

    public static final androidx.compose.ui.graphics.PathEffect actualDashPathEffect(float[] r2, float r3) {
            androidx.compose.ui.graphics.AndroidPathEffect r0 = new androidx.compose.ui.graphics.AndroidPathEffect
            android.graphics.DashPathEffect r1 = new android.graphics.DashPathEffect
            r1.<init>(r2, r3)
            android.graphics.PathEffect r1 = (android.graphics.PathEffect) r1
            r0.<init>(r1)
            androidx.compose.ui.graphics.PathEffect r0 = (androidx.compose.ui.graphics.PathEffect) r0
            return r0
    }

    /* renamed from: actualStampedPathEffect-7aD1DOk  reason: not valid java name */
    public static final androidx.compose.ui.graphics.PathEffect m3736actualStampedPathEffect7aD1DOk(androidx.compose.ui.graphics.Path r3, float r4, float r5, int r6) {
            androidx.compose.ui.graphics.AndroidPathEffect r0 = new androidx.compose.ui.graphics.AndroidPathEffect
            android.graphics.PathDashPathEffect r1 = new android.graphics.PathDashPathEffect
            boolean r2 = r3 instanceof androidx.compose.ui.graphics.AndroidPath
            if (r2 == 0) goto L1d
            androidx.compose.ui.graphics.AndroidPath r3 = (androidx.compose.ui.graphics.AndroidPath) r3
            android.graphics.Path r3 = r3.getInternalPath()
            android.graphics.PathDashPathEffect$Style r6 = m3737toAndroidPathDashPathEffectStyleoQv6xUo(r6)
            r1.<init>(r3, r4, r5, r6)
            android.graphics.PathEffect r1 = (android.graphics.PathEffect) r1
            r0.<init>(r1)
            androidx.compose.ui.graphics.PathEffect r0 = (androidx.compose.ui.graphics.PathEffect) r0
            return r0
        L1d:
            java.lang.UnsupportedOperationException r3 = new java.lang.UnsupportedOperationException
            java.lang.String r4 = "Unable to obtain android.graphics.Path"
            r3.<init>(r4)
            throw r3
    }

    public static final android.graphics.PathEffect asAndroidPathEffect(androidx.compose.ui.graphics.PathEffect r1) {
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidPathEffect"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            androidx.compose.ui.graphics.AndroidPathEffect r1 = (androidx.compose.ui.graphics.AndroidPathEffect) r1
            android.graphics.PathEffect r1 = r1.getNativePathEffect()
            return r1
    }

    /* renamed from: toAndroidPathDashPathEffectStyle-oQv6xUo  reason: not valid java name */
    public static final android.graphics.PathDashPathEffect.Style m3737toAndroidPathDashPathEffectStyleoQv6xUo(int r1) {
            androidx.compose.ui.graphics.StampedPathEffectStyle$Companion r0 = androidx.compose.ui.graphics.StampedPathEffectStyle.Companion
            int r0 = r0.m4183getMorphYpspkwk()
            boolean r0 = androidx.compose.ui.graphics.StampedPathEffectStyle.m4179equalsimpl0(r1, r0)
            if (r0 == 0) goto Lf
            android.graphics.PathDashPathEffect$Style r1 = android.graphics.PathDashPathEffect.Style.MORPH
            goto L2f
        Lf:
            androidx.compose.ui.graphics.StampedPathEffectStyle$Companion r0 = androidx.compose.ui.graphics.StampedPathEffectStyle.Companion
            int r0 = r0.m4184getRotateYpspkwk()
            boolean r0 = androidx.compose.ui.graphics.StampedPathEffectStyle.m4179equalsimpl0(r1, r0)
            if (r0 == 0) goto L1e
            android.graphics.PathDashPathEffect$Style r1 = android.graphics.PathDashPathEffect.Style.ROTATE
            goto L2f
        L1e:
            androidx.compose.ui.graphics.StampedPathEffectStyle$Companion r0 = androidx.compose.ui.graphics.StampedPathEffectStyle.Companion
            int r0 = r0.m4185getTranslateYpspkwk()
            boolean r1 = androidx.compose.ui.graphics.StampedPathEffectStyle.m4179equalsimpl0(r1, r0)
            if (r1 == 0) goto L2d
            android.graphics.PathDashPathEffect$Style r1 = android.graphics.PathDashPathEffect.Style.TRANSLATE
            goto L2f
        L2d:
            android.graphics.PathDashPathEffect$Style r1 = android.graphics.PathDashPathEffect.Style.TRANSLATE
        L2f:
            return r1
    }

    public static final androidx.compose.ui.graphics.PathEffect toComposePathEffect(android.graphics.PathEffect r1) {
            androidx.compose.ui.graphics.AndroidPathEffect r0 = new androidx.compose.ui.graphics.AndroidPathEffect
            r0.<init>(r1)
            androidx.compose.ui.graphics.PathEffect r0 = (androidx.compose.ui.graphics.PathEffect) r0
            return r0
    }
}
