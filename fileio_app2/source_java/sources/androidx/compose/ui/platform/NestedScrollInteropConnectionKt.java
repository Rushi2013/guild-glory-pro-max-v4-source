package androidx.compose.ui.platform;
/* compiled from: NestedScrollInteropConnection.android.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0001H\u0000\u001a\u0017\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\r\u001a\"\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0004H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\f\u0010\u0014\u001a\u00020\u0001*\u00020\u0001H\u0002\u001a\f\u0010\u0015\u001a\u00020\u0001*\u00020\u0003H\u0002\u001a\u0016\u0010\u0016\u001a\u00020\u0003*\u00020\u0017H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\f\u0010\u001a\u001a\u00020\u0001*\u00020\u0001H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0018\u0010\u0002\u001a\u00020\u0003*\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001b"}, d2 = {"ScrollingAxesThreshold", "", "scrollAxes", "", "Landroidx/compose/ui/geometry/Offset;", "getScrollAxes-k-4lQ0M", "(J)I", "composeToViewOffset", "offset", "rememberNestedScrollInteropConnection", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "hostView", "Landroid/view/View;", "(Landroid/view/View;Landroidx/compose/runtime/Composer;II)Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "toOffset", "consumed", "", "available", "toOffset-Uv8p0NA", "([IJ)J", "ceilAwayFromZero", "reverseAxis", "toViewType", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "toViewType-GyEprt8", "(I)I", "toViewVelocity", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class NestedScrollInteropConnectionKt {
    private static final float ScrollingAxesThreshold = 0.5f;

    /* renamed from: access$getScrollAxes-k-4lQ0M  reason: not valid java name */
    public static final /* synthetic */ int m5558access$getScrollAxesk4lQ0M(long r0) {
            int r0 = m5561getScrollAxesk4lQ0M(r0)
            return r0
    }

    /* renamed from: access$toOffset-Uv8p0NA  reason: not valid java name */
    public static final /* synthetic */ long m5559access$toOffsetUv8p0NA(int[] r0, long r1) {
            long r0 = m5562toOffsetUv8p0NA(r0, r1)
            return r0
    }

    /* renamed from: access$toViewType-GyEprt8  reason: not valid java name */
    public static final /* synthetic */ int m5560access$toViewTypeGyEprt8(int r0) {
            int r0 = m5563toViewTypeGyEprt8(r0)
            return r0
    }

    public static final /* synthetic */ float access$toViewVelocity(float r0) {
            float r0 = toViewVelocity(r0)
            return r0
    }

    private static final float ceilAwayFromZero(float r2) {
            r0 = 0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 < 0) goto Lb
            double r0 = (double) r2
            double r0 = java.lang.Math.ceil(r0)
            goto L10
        Lb:
            double r0 = (double) r2
            double r0 = java.lang.Math.floor(r0)
        L10:
            float r2 = (float) r0
            return r2
    }

    public static final int composeToViewOffset(float r0) {
            float r0 = ceilAwayFromZero(r0)
            int r0 = (int) r0
            int r0 = r0 * (-1)
            return r0
    }

    /* renamed from: getScrollAxes-k-4lQ0M  reason: not valid java name */
    private static final int m5561getScrollAxesk4lQ0M(long r2) {
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r2)
            float r0 = java.lang.Math.abs(r0)
            r1 = 1056964608(0x3f000000, float:0.5)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L10
            r0 = 1
            goto L11
        L10:
            r0 = 0
        L11:
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r2)
            float r2 = java.lang.Math.abs(r2)
            int r2 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r2 < 0) goto L1f
            r0 = r0 | 2
        L1f:
            return r0
    }

    public static final androidx.compose.ui.input.nestedscroll.NestedScrollConnection rememberNestedScrollInteropConnection(android.view.View r2, androidx.compose.runtime.Composer r3, int r4, int r5) {
            java.lang.String r0 = "C(rememberNestedScrollInteropConnection)234@8199L7,235@8235L66:NestedScrollInteropConnection.android.kt#itgzvw"
            r1 = 1075877987(0x40209863, float:2.509301)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r1, r0)
            r5 = r5 & 1
            if (r5 == 0) goto L23
            androidx.compose.runtime.ProvidableCompositionLocal r2 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalView()
            androidx.compose.runtime.CompositionLocal r2 = (androidx.compose.runtime.CompositionLocal) r2
            r5 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r0 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r5, r0)
            java.lang.Object r2 = r3.consume(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            android.view.View r2 = (android.view.View) r2
        L23:
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L2f
            r5 = -1
            java.lang.String r0 = "androidx.compose.ui.platform.rememberNestedScrollInteropConnection (NestedScrollInteropConnection.android.kt:235)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r4, r5, r0)
        L2f:
            r4 = -5563766(0xffffffffffab1a8a, float:NaN)
            java.lang.String r5 = "CC(remember):NestedScrollInteropConnection.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r4, r5)
            boolean r4 = r3.changed(r2)
            java.lang.Object r5 = r3.rememberedValue()
            if (r4 != 0) goto L49
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r5 != r4) goto L51
        L49:
            androidx.compose.ui.platform.NestedScrollInteropConnection r5 = new androidx.compose.ui.platform.NestedScrollInteropConnection
            r5.<init>(r2)
            r3.updateRememberedValue(r5)
        L51:
            androidx.compose.ui.platform.NestedScrollInteropConnection r5 = (androidx.compose.ui.platform.NestedScrollInteropConnection) r5
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L5f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L5f:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r5 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) r5
            return r5
    }

    private static final float reverseAxis(int r1) {
            float r1 = (float) r1
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r1 = r1 * r0
            return r1
    }

    /* renamed from: toOffset-Uv8p0NA  reason: not valid java name */
    private static final long m5562toOffsetUv8p0NA(int[] r3, long r4) {
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r4)
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r2 = 0
            if (r0 < 0) goto L19
            r0 = r3[r2]
            float r0 = reverseAxis(r0)
            float r2 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r4)
            float r0 = kotlin.ranges.RangesKt.coerceAtMost(r0, r2)
            goto L27
        L19:
            r0 = r3[r2]
            float r0 = reverseAxis(r0)
            float r2 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r4)
            float r0 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r2)
        L27:
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r4)
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            r2 = 1
            if (r1 < 0) goto L3f
            r3 = r3[r2]
            float r3 = reverseAxis(r3)
            float r4 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r4)
            float r3 = kotlin.ranges.RangesKt.coerceAtMost(r3, r4)
            goto L4d
        L3f:
            r3 = r3[r2]
            float r3 = reverseAxis(r3)
            float r4 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r4)
            float r3 = kotlin.ranges.RangesKt.coerceAtLeast(r3, r4)
        L4d:
            long r3 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r3)
            return r3
    }

    /* renamed from: toViewType-GyEprt8  reason: not valid java name */
    private static final int m5563toViewTypeGyEprt8(int r1) {
            androidx.compose.ui.input.nestedscroll.NestedScrollSource$Companion r0 = androidx.compose.ui.input.nestedscroll.NestedScrollSource.Companion
            int r0 = r0.m4941getUserInputWNlRxjI()
            boolean r1 = androidx.compose.ui.input.nestedscroll.NestedScrollSource.m4929equalsimpl0(r1, r0)
            r1 = r1 ^ 1
            return r1
    }

    private static final float toViewVelocity(float r1) {
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r1 = r1 * r0
            return r1
    }
}
