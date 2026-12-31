package androidx.compose.ui.layout;
/* compiled from: ScaleFactor.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001d\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\u000e\u001a*\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0015\u001a\u00020\u0016*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0002H\u0087\u0002ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\f\u0010\u001a\u001a\u00020\f*\u00020\fH\u0002\u001a%\u0010\u001b\u001a\u00020\u0002*\u00020\u00022\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u001dH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001f\u0010 \u001a\u00020\u0016*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0002H\u0087\u0002ø\u0001\u0000¢\u0006\u0004\b!\u0010\u0019\u001a\u001f\u0010 \u001a\u00020\u0016*\u00020\u00022\u0006\u0010\"\u001a\u00020\u0016H\u0087\u0002ø\u0001\u0000¢\u0006\u0004\b#\u0010\u0019\"\u001f\u0010\u0000\u001a\u00020\u0001*\u00020\u00028Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u001f\u0010\u0007\u001a\u00020\u0001*\u00020\u00028Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006$"}, d2 = {"isSpecified", "", "Landroidx/compose/ui/layout/ScaleFactor;", "isSpecified-FK8aYYs$annotations", "(J)V", "isSpecified-FK8aYYs", "(J)Z", "isUnspecified", "isUnspecified-FK8aYYs$annotations", "isUnspecified-FK8aYYs", "ScaleFactor", "scaleX", "", "scaleY", "(FF)J", "lerp", "start", "stop", "fraction", "lerp--bDIf60", "(JJF)J", "div", "Landroidx/compose/ui/geometry/Size;", "scaleFactor", "div-UQTWf7w", "(JJ)J", "roundToTenths", "takeOrElse", "block", "Lkotlin/Function0;", "takeOrElse-oyDd2qo", "(JLkotlin/jvm/functions/Function0;)J", "times", "times-UQTWf7w", "size", "times-m-w2e94", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ScaleFactorKt {
    public static final long ScaleFactor(float r4, float r5) {
            int r4 = java.lang.Float.floatToRawIntBits(r4)
            long r0 = (long) r4
            int r4 = java.lang.Float.floatToRawIntBits(r5)
            long r4 = (long) r4
            r2 = 32
            long r0 = r0 << r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            long r4 = androidx.compose.ui.layout.ScaleFactor.m5258constructorimpl(r4)
            return r4
    }

    public static final /* synthetic */ float access$roundToTenths(float r0) {
            float r0 = roundToTenths(r0)
            return r0
    }

    /* renamed from: div-UQTWf7w  reason: not valid java name */
    public static final long m5272divUQTWf7w(long r2, long r4) {
            float r0 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r2)
            float r1 = androidx.compose.ui.layout.ScaleFactor.m5264getScaleXimpl(r4)
            float r0 = r0 / r1
            float r2 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r2)
            float r3 = androidx.compose.ui.layout.ScaleFactor.m5265getScaleYimpl(r4)
            float r2 = r2 / r3
            long r2 = androidx.compose.ui.geometry.SizeKt.Size(r0, r2)
            return r2
    }

    /* renamed from: isSpecified-FK8aYYs  reason: not valid java name */
    public static final boolean m5273isSpecifiedFK8aYYs(long r2) {
            androidx.compose.ui.layout.ScaleFactor$Companion r0 = androidx.compose.ui.layout.ScaleFactor.Companion
            long r0 = r0.m5271getUnspecified_hLwfpc()
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 == 0) goto Lc
            r2 = 1
            goto Ld
        Lc:
            r2 = 0
        Ld:
            return r2
    }

    /* renamed from: isSpecified-FK8aYYs$annotations  reason: not valid java name */
    public static /* synthetic */ void m5274isSpecifiedFK8aYYs$annotations(long r0) {
            return
    }

    /* renamed from: isUnspecified-FK8aYYs  reason: not valid java name */
    public static final boolean m5275isUnspecifiedFK8aYYs(long r2) {
            androidx.compose.ui.layout.ScaleFactor$Companion r0 = androidx.compose.ui.layout.ScaleFactor.Companion
            long r0 = r0.m5271getUnspecified_hLwfpc()
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 != 0) goto Lc
            r2 = 1
            goto Ld
        Lc:
            r2 = 0
        Ld:
            return r2
    }

    /* renamed from: isUnspecified-FK8aYYs$annotations  reason: not valid java name */
    public static /* synthetic */ void m5276isUnspecifiedFK8aYYs$annotations(long r0) {
            return
    }

    /* renamed from: lerp--bDIf60  reason: not valid java name */
    public static final long m5277lerpbDIf60(long r2, long r4, float r6) {
            float r0 = androidx.compose.ui.layout.ScaleFactor.m5264getScaleXimpl(r2)
            float r1 = androidx.compose.ui.layout.ScaleFactor.m5264getScaleXimpl(r4)
            float r0 = androidx.compose.ui.util.MathHelpersKt.lerp(r0, r1, r6)
            float r2 = androidx.compose.ui.layout.ScaleFactor.m5265getScaleYimpl(r2)
            float r3 = androidx.compose.ui.layout.ScaleFactor.m5265getScaleYimpl(r4)
            float r2 = androidx.compose.ui.util.MathHelpersKt.lerp(r2, r3, r6)
            long r2 = ScaleFactor(r0, r2)
            return r2
    }

    private static final float roundToTenths(float r3) {
            r0 = 10
            float r0 = (float) r0
            float r3 = r3 * r0
            int r1 = (int) r3
            float r2 = (float) r1
            float r3 = r3 - r2
            r2 = 1056964608(0x3f000000, float:0.5)
            int r3 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r3 < 0) goto Lf
            int r1 = r1 + 1
        Lf:
            float r3 = (float) r1
            float r3 = r3 / r0
            return r3
    }

    /* renamed from: takeOrElse-oyDd2qo  reason: not valid java name */
    public static final long m5278takeOrElseoyDd2qo(long r2, kotlin.jvm.functions.Function0<androidx.compose.ui.layout.ScaleFactor> r4) {
            androidx.compose.ui.layout.ScaleFactor$Companion r0 = androidx.compose.ui.layout.ScaleFactor.Companion
            long r0 = r0.m5271getUnspecified_hLwfpc()
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 == 0) goto Lb
            goto L15
        Lb:
            java.lang.Object r2 = r4.invoke()
            androidx.compose.ui.layout.ScaleFactor r2 = (androidx.compose.ui.layout.ScaleFactor) r2
            long r2 = r2.m5269unboximpl()
        L15:
            return r2
    }

    /* renamed from: times-UQTWf7w  reason: not valid java name */
    public static final long m5279timesUQTWf7w(long r2, long r4) {
            float r0 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r2)
            float r1 = androidx.compose.ui.layout.ScaleFactor.m5264getScaleXimpl(r4)
            float r0 = r0 * r1
            float r2 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r2)
            float r3 = androidx.compose.ui.layout.ScaleFactor.m5265getScaleYimpl(r4)
            float r2 = r2 * r3
            long r2 = androidx.compose.ui.geometry.SizeKt.Size(r0, r2)
            return r2
    }

    /* renamed from: times-m-w2e94  reason: not valid java name */
    public static final long m5280timesmw2e94(long r0, long r2) {
            long r0 = m5279timesUQTWf7w(r2, r0)
            return r0
    }
}
