package androidx.compose.material.ripple;
/* compiled from: RippleHostView.android.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0002\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001a\u001bB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\"\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0003H\u0016J \u0010\u0014\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u000e\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\n\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001c"}, d2 = {"Landroidx/compose/material/ripple/UnprojectedRipple;", "Landroid/graphics/drawable/RippleDrawable;", "bounded", "", "(Z)V", "projected", "rippleColor", "Landroidx/compose/ui/graphics/Color;", "rippleRadius", "", "Ljava/lang/Integer;", "calculateRippleColor", "color", "alpha", "", "calculateRippleColor-5vOe2sY", "(JF)J", "getDirtyBounds", "Landroid/graphics/Rect;", "isProjected", "setColor", "", "setColor-DxMtmZc", "(JF)V", "trySetRadius", "radius", "Companion", "MRadiusHelper", "material-ripple_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class UnprojectedRipple extends android.graphics.drawable.RippleDrawable {
    public static final androidx.compose.material.ripple.UnprojectedRipple.Companion Companion = null;
    private static boolean setMaxRadiusFetched;
    private static java.lang.reflect.Method setMaxRadiusMethod;
    private final boolean bounded;
    private boolean projected;
    private androidx.compose.ui.graphics.Color rippleColor;
    private java.lang.Integer rippleRadius;

    /* compiled from: RippleHostView.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Landroidx/compose/material/ripple/UnprojectedRipple$Companion;", "", "()V", "setMaxRadiusFetched", "", "setMaxRadiusMethod", "Ljava/lang/reflect/Method;", "material-ripple_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* compiled from: RippleHostView.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, d2 = {"Landroidx/compose/material/ripple/UnprojectedRipple$MRadiusHelper;", "", "()V", "setRadius", "", "ripple", "Landroid/graphics/drawable/RippleDrawable;", "radius", "", "material-ripple_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class MRadiusHelper {
        public static final androidx.compose.material.ripple.UnprojectedRipple.MRadiusHelper INSTANCE = null;

        static {
                androidx.compose.material.ripple.UnprojectedRipple$MRadiusHelper r0 = new androidx.compose.material.ripple.UnprojectedRipple$MRadiusHelper
                r0.<init>()
                androidx.compose.material.ripple.UnprojectedRipple.MRadiusHelper.INSTANCE = r0
                return
        }

        private MRadiusHelper() {
                r0 = this;
                r0.<init>()
                return
        }

        public final void setRadius(android.graphics.drawable.RippleDrawable r1, int r2) {
                r0 = this;
                r1.setRadius(r2)
                return
        }
    }

    static {
            androidx.compose.material.ripple.UnprojectedRipple$Companion r0 = new androidx.compose.material.ripple.UnprojectedRipple$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.material.ripple.UnprojectedRipple.Companion = r0
            return
    }

    public UnprojectedRipple(boolean r5) {
            r4 = this;
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            android.content.res.ColorStateList r0 = android.content.res.ColorStateList.valueOf(r0)
            r1 = 0
            if (r5 == 0) goto L10
            android.graphics.drawable.ColorDrawable r2 = new android.graphics.drawable.ColorDrawable
            r3 = -1
            r2.<init>(r3)
            goto L11
        L10:
            r2 = r1
        L11:
            android.graphics.drawable.Drawable r2 = (android.graphics.drawable.Drawable) r2
            r4.<init>(r0, r1, r2)
            r4.bounded = r5
            return
    }

    /* renamed from: calculateRippleColor-5vOe2sY  reason: not valid java name */
    private final long m1432calculateRippleColor5vOe2sY(long r10, float r12) {
            r9 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 >= r1) goto L9
            r0 = 2
            float r0 = (float) r0
            float r12 = r12 * r0
        L9:
            r0 = 1065353216(0x3f800000, float:1.0)
            float r3 = kotlin.ranges.RangesKt.coerceAtMost(r12, r0)
            r7 = 14
            r8 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r1 = r10
            long r10 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r1, r3, r4, r5, r6, r7, r8)
            return r10
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.Drawable
    public android.graphics.Rect getDirtyBounds() {
            r2 = this;
            boolean r0 = r2.bounded
            if (r0 != 0) goto L7
            r0 = 1
            r2.projected = r0
        L7:
            android.graphics.Rect r0 = super.getDirtyBounds()
            r1 = 0
            r2.projected = r1
            return r0
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public boolean isProjected() {
            r1 = this;
            boolean r0 = r1.projected
            return r0
    }

    /* renamed from: setColor-DxMtmZc  reason: not valid java name */
    public final void m1433setColorDxMtmZc(long r3, float r5) {
            r2 = this;
            long r3 = r2.m1432calculateRippleColor5vOe2sY(r3, r5)
            androidx.compose.ui.graphics.Color r5 = r2.rippleColor
            if (r5 != 0) goto La
            r5 = 0
            goto L12
        La:
            long r0 = r5.m3850unboximpl()
            boolean r5 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r0, r3)
        L12:
            if (r5 != 0) goto L25
            androidx.compose.ui.graphics.Color r5 = androidx.compose.ui.graphics.Color.m3830boximpl(r3)
            r2.rippleColor = r5
            int r3 = androidx.compose.ui.graphics.ColorKt.m3894toArgb8_81llA(r3)
            android.content.res.ColorStateList r3 = android.content.res.ColorStateList.valueOf(r3)
            r2.setColor(r3)
        L25:
            return
    }

    public final void trySetRadius(int r3) {
            r2 = this;
            java.lang.Integer r0 = r2.rippleRadius
            if (r0 != 0) goto L5
            goto Lb
        L5:
            int r0 = r0.intValue()
            if (r0 == r3) goto L19
        Lb:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r2.rippleRadius = r0
            androidx.compose.material.ripple.UnprojectedRipple$MRadiusHelper r0 = androidx.compose.material.ripple.UnprojectedRipple.MRadiusHelper.INSTANCE
            r1 = r2
            android.graphics.drawable.RippleDrawable r1 = (android.graphics.drawable.RippleDrawable) r1
            r0.setRadius(r1, r3)
        L19:
            return
    }
}
