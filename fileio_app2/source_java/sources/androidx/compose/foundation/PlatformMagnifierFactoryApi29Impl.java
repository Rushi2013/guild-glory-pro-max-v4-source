package androidx.compose.foundation;
/* compiled from: PlatformMagnifier.android.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JR\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0019"}, d2 = {"Landroidx/compose/foundation/PlatformMagnifierFactoryApi29Impl;", "Landroidx/compose/foundation/PlatformMagnifierFactory;", "()V", "canUpdateZoom", "", "getCanUpdateZoom", "()Z", "create", "Landroidx/compose/foundation/PlatformMagnifierFactoryApi29Impl$PlatformMagnifierImpl;", "view", "Landroid/view/View;", "useTextDefault", "size", "Landroidx/compose/ui/unit/DpSize;", "cornerRadius", "Landroidx/compose/ui/unit/Dp;", "elevation", "clippingEnabled", "density", "Landroidx/compose/ui/unit/Density;", "initialZoom", "", "create-nHHXs2Y", "(Landroid/view/View;ZJFFZLandroidx/compose/ui/unit/Density;F)Landroidx/compose/foundation/PlatformMagnifierFactoryApi29Impl$PlatformMagnifierImpl;", "PlatformMagnifierImpl", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PlatformMagnifierFactoryApi29Impl implements androidx.compose.foundation.PlatformMagnifierFactory {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.PlatformMagnifierFactoryApi29Impl INSTANCE = null;
    private static final boolean canUpdateZoom = false;

    /* compiled from: PlatformMagnifier.android.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J*\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000e"}, d2 = {"Landroidx/compose/foundation/PlatformMagnifierFactoryApi29Impl$PlatformMagnifierImpl;", "Landroidx/compose/foundation/PlatformMagnifierFactoryApi28Impl$PlatformMagnifierImpl;", "magnifier", "Landroid/widget/Magnifier;", "(Landroid/widget/Magnifier;)V", "update", "", "sourceCenter", "Landroidx/compose/ui/geometry/Offset;", "magnifierCenter", "zoom", "", "update-Wko1d7g", "(JJF)V", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class PlatformMagnifierImpl extends androidx.compose.foundation.PlatformMagnifierFactoryApi28Impl.PlatformMagnifierImpl {
        public static final int $stable = 0;

        static {
                return
        }

        public PlatformMagnifierImpl(android.widget.Magnifier r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        @Override // androidx.compose.foundation.PlatformMagnifierFactoryApi28Impl.PlatformMagnifierImpl, androidx.compose.foundation.PlatformMagnifier
        /* renamed from: update-Wko1d7g */
        public void mo326updateWko1d7g(long r2, long r4, float r6) {
                r1 = this;
                boolean r0 = java.lang.Float.isNaN(r6)
                if (r0 != 0) goto Ld
                android.widget.Magnifier r0 = r1.getMagnifier()
                r0.setZoom(r6)
            Ld:
                boolean r6 = androidx.compose.ui.geometry.OffsetKt.m3618isSpecifiedk4lQ0M(r4)
                if (r6 == 0) goto L2b
                android.widget.Magnifier r6 = r1.getMagnifier()
                float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r2)
                float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r2)
                float r3 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r4)
                float r4 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r4)
                r6.show(r0, r2, r3, r4)
                goto L3a
            L2b:
                android.widget.Magnifier r4 = r1.getMagnifier()
                float r5 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r2)
                float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r2)
                r4.show(r5, r2)
            L3a:
                return
        }
    }

    static {
            androidx.compose.foundation.PlatformMagnifierFactoryApi29Impl r0 = new androidx.compose.foundation.PlatformMagnifierFactoryApi29Impl
            r0.<init>()
            androidx.compose.foundation.PlatformMagnifierFactoryApi29Impl.INSTANCE = r0
            r0 = 1
            androidx.compose.foundation.PlatformMagnifierFactoryApi29Impl.canUpdateZoom = r0
            return
    }

    private PlatformMagnifierFactoryApi29Impl() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.compose.foundation.PlatformMagnifierFactory
    /* renamed from: create-nHHXs2Y */
    public /* bridge */ /* synthetic */ androidx.compose.foundation.PlatformMagnifier mo327createnHHXs2Y(android.view.View r1, boolean r2, long r3, float r5, float r6, boolean r7, androidx.compose.ui.unit.Density r8, float r9) {
            r0 = this;
            androidx.compose.foundation.PlatformMagnifierFactoryApi29Impl$PlatformMagnifierImpl r1 = r0.mo327createnHHXs2Y(r1, r2, r3, r5, r6, r7, r8, r9)
            androidx.compose.foundation.PlatformMagnifier r1 = (androidx.compose.foundation.PlatformMagnifier) r1
            return r1
    }

    @Override // androidx.compose.foundation.PlatformMagnifierFactory
    /* renamed from: create-nHHXs2Y */
    public androidx.compose.foundation.PlatformMagnifierFactoryApi29Impl.PlatformMagnifierImpl mo327createnHHXs2Y(android.view.View r3, boolean r4, long r5, float r7, float r8, boolean r9, androidx.compose.ui.unit.Density r10, float r11) {
            r2 = this;
            if (r4 == 0) goto Ld
            androidx.compose.foundation.PlatformMagnifierFactoryApi29Impl$PlatformMagnifierImpl r4 = new androidx.compose.foundation.PlatformMagnifierFactoryApi29Impl$PlatformMagnifierImpl
            android.widget.Magnifier r5 = new android.widget.Magnifier
            r5.<init>(r3)
            r4.<init>(r5)
            return r4
        Ld:
            long r4 = r10.mo374toSizeXkaWNTQ(r5)
            float r6 = r10.mo373toPx0680j_4(r7)
            float r7 = r10.mo373toPx0680j_4(r8)
            android.widget.Magnifier$Builder r8 = new android.widget.Magnifier$Builder
            r8.<init>(r3)
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r3 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r3 == 0) goto L3a
            float r3 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r4)
            int r3 = kotlin.math.MathKt.roundToInt(r3)
            float r4 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r4)
            int r4 = kotlin.math.MathKt.roundToInt(r4)
            r8.setSize(r3, r4)
        L3a:
            boolean r3 = java.lang.Float.isNaN(r6)
            if (r3 != 0) goto L43
            r8.setCornerRadius(r6)
        L43:
            boolean r3 = java.lang.Float.isNaN(r7)
            if (r3 != 0) goto L4c
            r8.setElevation(r7)
        L4c:
            boolean r3 = java.lang.Float.isNaN(r11)
            if (r3 != 0) goto L55
            r8.setInitialZoom(r11)
        L55:
            r8.setClippingEnabled(r9)
            android.widget.Magnifier r3 = r8.build()
            androidx.compose.foundation.PlatformMagnifierFactoryApi29Impl$PlatformMagnifierImpl r4 = new androidx.compose.foundation.PlatformMagnifierFactoryApi29Impl$PlatformMagnifierImpl
            r4.<init>(r3)
            return r4
    }

    @Override // androidx.compose.foundation.PlatformMagnifierFactory
    public boolean getCanUpdateZoom() {
            r1 = this;
            boolean r0 = androidx.compose.foundation.PlatformMagnifierFactoryApi29Impl.canUpdateZoom
            return r0
    }
}
