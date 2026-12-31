package androidx.compose.ui.input.pointer.util;
/* compiled from: VelocityTracker.kt */
@kotlin.Metadata(d1 = {"\u0000P\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0011\n\u0002\u0010\u0014\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\u001a(\u0010\u0013\u001a\f\u0012\b\u0012\u00060\u0015j\u0002`\u00160\u00142\u0006\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0001H\u0082\b¢\u0006\u0002\u0010\u0019\u001a(\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u0007H\u0002\u001a\u0011\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0003H\u0082\b\u001a2\u0010!\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010$\u001a\u00020\u00012\b\b\u0002\u0010%\u001a\u00020\u0015H\u0000\u001a\u0012\u0010&\u001a\u00020'*\u00020(2\u0006\u0010)\u001a\u00020*\u001a\u0014\u0010+\u001a\u00020'*\u00020(2\u0006\u0010)\u001a\u00020*H\u0002\u001a\u0014\u0010,\u001a\u00020'*\u00020(2\u0006\u0010)\u001a\u00020*H\u0002\u001a\u0014\u0010-\u001a\u00020\u0003*\u00020\u00152\u0006\u0010.\u001a\u00020\u0015H\u0002\u001a,\u0010/\u001a\u00020\u0003*\f\u0012\u0004\u0012\u00020\u00150\u0014j\u0002`02\u0006\u00101\u001a\u00020\u00012\u0006\u00102\u001a\u00020\u0001H\u0082\n¢\u0006\u0002\u00103\u001a\r\u00104\u001a\u00020\u0003*\u00020\u0015H\u0082\b\u001a4\u00105\u001a\u00020'*\f\u0012\u0004\u0012\u00020\u00150\u0014j\u0002`02\u0006\u00101\u001a\u00020\u00012\u0006\u00102\u001a\u00020\u00012\u0006\u00106\u001a\u00020\u0003H\u0082\n¢\u0006\u0002\u00107\u001a1\u00105\u001a\u00020'*\n\u0012\u0006\u0012\u0004\u0018\u0001080\u00142\u0006\u00109\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020:2\u0006\u0010;\u001a\u00020\u0003H\u0002¢\u0006\u0002\u0010<\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\",\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078G@GX\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e\",\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078G@GX\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0010\u0010\n\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000e*\u0018\b\u0002\u0010\u0013\"\b\u0012\u0004\u0012\u00020\u00150\u00142\b\u0012\u0004\u0012\u00020\u00150\u0014*\f\b\u0002\u0010=\"\u00020\u00152\u00020\u0015¨\u0006>"}, d2 = {"AssumePointerMoveStoppedMilliseconds", "", "DefaultWeight", "", "HistorySize", "HorizonMilliseconds", "<set-?>", "", "VelocityTrackerAddPointsFix", "getVelocityTrackerAddPointsFix$annotations", "()V", "getVelocityTrackerAddPointsFix", "()Z", "setVelocityTrackerAddPointsFix", "(Z)V", "VelocityTrackerStrategyUseImpulse", "getVelocityTrackerStrategyUseImpulse$annotations", "getVelocityTrackerStrategyUseImpulse", "setVelocityTrackerStrategyUseImpulse", "Matrix", "", "", "Landroidx/compose/ui/input/pointer/util/Vector;", "rows", "cols", "(II)[[F", "calculateImpulseVelocity", "dataPoints", "time", "sampleCount", "isDataDifferential", "kineticEnergyToVelocity", "kineticEnergy", "polyFitLeastSquares", "x", "y", "degree", "coefficients", "addPointerInputChange", "", "Landroidx/compose/ui/input/pointer/util/VelocityTracker;", "event", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "addPointerInputChangeLegacy", "addPointerInputChangeWithFix", "dot", "a", "get", "Landroidx/compose/ui/input/pointer/util/Matrix;", "row", "col", "([[FII)F", "norm", "set", "value", "([[FIIF)V", "Landroidx/compose/ui/input/pointer/util/DataPointAtTime;", "index", "", "dataPoint", "([Landroidx/compose/ui/input/pointer/util/DataPointAtTime;IJF)V", "Vector", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class VelocityTrackerKt {
    private static final int AssumePointerMoveStoppedMilliseconds = 40;
    private static final float DefaultWeight = 1.0f;
    private static final int HistorySize = 20;
    private static final int HorizonMilliseconds = 100;
    private static boolean VelocityTrackerAddPointsFix = true;
    private static boolean VelocityTrackerStrategyUseImpulse;

    static {
            return
    }

    private static final float[][] Matrix(int r3, int r4) {
            float[][] r0 = new float[r3]
            r1 = 0
        L3:
            if (r1 >= r3) goto Lc
            float[] r2 = new float[r4]
            r0[r1] = r2
            int r1 = r1 + 1
            goto L3
        Lc:
            return r0
    }

    public static final /* synthetic */ float access$calculateImpulseVelocity(float[] r0, float[] r1, int r2, boolean r3) {
            float r0 = calculateImpulseVelocity(r0, r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ void access$set(androidx.compose.ui.input.pointer.util.DataPointAtTime[] r0, int r1, long r2, float r4) {
            set(r0, r1, r2, r4)
            return
    }

    public static final void addPointerInputChange(androidx.compose.ui.input.pointer.util.VelocityTracker r1, androidx.compose.ui.input.pointer.PointerInputChange r2) {
            boolean r0 = androidx.compose.ui.input.pointer.util.VelocityTrackerKt.VelocityTrackerAddPointsFix
            if (r0 == 0) goto L8
            addPointerInputChangeWithFix(r1, r2)
            goto Lb
        L8:
            addPointerInputChangeLegacy(r1, r2)
        Lb:
            return
    }

    private static final void addPointerInputChangeLegacy(androidx.compose.ui.input.pointer.util.VelocityTracker r10, androidx.compose.ui.input.pointer.PointerInputChange r11) {
            boolean r0 = androidx.compose.ui.input.pointer.PointerEventKt.changedToDownIgnoreConsumed(r11)
            if (r0 == 0) goto L10
            long r0 = r11.m5046getPositionF1C5BW0()
            r10.m5148setCurrentPointerPositionAccumulatork4lQ0M$ui_release(r0)
            r10.resetTracking()
        L10:
            long r0 = r11.m5047getPreviousPositionF1C5BW0()
            java.util.List r2 = r11.getHistorical()
            int r3 = r2.size()
            r4 = 0
        L1d:
            if (r4 >= r3) goto L4b
            java.lang.Object r5 = r2.get(r4)
            androidx.compose.ui.input.pointer.HistoricalChange r5 = (androidx.compose.ui.input.pointer.HistoricalChange) r5
            long r6 = r5.m4972getPositionF1C5BW0()
            long r0 = androidx.compose.ui.geometry.Offset.m3603minusMKHz9U(r6, r0)
            long r6 = r5.m4972getPositionF1C5BW0()
            long r8 = r10.m5147getCurrentPointerPositionAccumulatorF1C5BW0$ui_release()
            long r0 = androidx.compose.ui.geometry.Offset.m3604plusMKHz9U(r8, r0)
            r10.m5148setCurrentPointerPositionAccumulatork4lQ0M$ui_release(r0)
            long r0 = r5.getUptimeMillis()
            long r8 = r10.m5147getCurrentPointerPositionAccumulatorF1C5BW0$ui_release()
            r10.m5144addPositionUv8p0NA(r0, r8)
            int r4 = r4 + 1
            r0 = r6
            goto L1d
        L4b:
            long r2 = r11.m5046getPositionF1C5BW0()
            long r0 = androidx.compose.ui.geometry.Offset.m3603minusMKHz9U(r2, r0)
            long r2 = r10.m5147getCurrentPointerPositionAccumulatorF1C5BW0$ui_release()
            long r0 = androidx.compose.ui.geometry.Offset.m3604plusMKHz9U(r2, r0)
            r10.m5148setCurrentPointerPositionAccumulatork4lQ0M$ui_release(r0)
            long r0 = r11.getUptimeMillis()
            long r2 = r10.m5147getCurrentPointerPositionAccumulatorF1C5BW0$ui_release()
            r10.m5144addPositionUv8p0NA(r0, r2)
            return
    }

    private static final void addPointerInputChangeWithFix(androidx.compose.ui.input.pointer.util.VelocityTracker r8, androidx.compose.ui.input.pointer.PointerInputChange r9) {
            boolean r0 = androidx.compose.ui.input.pointer.PointerEventKt.changedToDownIgnoreConsumed(r9)
            if (r0 == 0) goto L9
            r8.resetTracking()
        L9:
            boolean r0 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUpIgnoreConsumed(r9)
            if (r0 != 0) goto L39
            java.util.List r0 = r9.getHistorical()
            int r1 = r0.size()
            r2 = 0
        L18:
            if (r2 >= r1) goto L2e
            java.lang.Object r3 = r0.get(r2)
            androidx.compose.ui.input.pointer.HistoricalChange r3 = (androidx.compose.ui.input.pointer.HistoricalChange) r3
            long r4 = r3.getUptimeMillis()
            long r6 = r3.m4971getOriginalEventPositionF1C5BW0$ui_release()
            r8.m5144addPositionUv8p0NA(r4, r6)
            int r2 = r2 + 1
            goto L18
        L2e:
            long r0 = r9.getUptimeMillis()
            long r2 = r9.m5045getOriginalEventPositionF1C5BW0$ui_release()
            r8.m5144addPositionUv8p0NA(r0, r2)
        L39:
            boolean r0 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUpIgnoreConsumed(r9)
            if (r0 == 0) goto L51
            long r0 = r9.getUptimeMillis()
            long r2 = r8.getLastMoveEventTimeStamp$ui_release()
            long r0 = r0 - r2
            r2 = 40
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L51
            r8.resetTracking()
        L51:
            long r0 = r9.getUptimeMillis()
            r8.setLastMoveEventTimeStamp$ui_release(r0)
            return
    }

    private static final float calculateImpulseVelocity(float[] r8, float[] r9, int r10, boolean r11) {
            int r10 = r10 + (-1)
            r0 = r9[r10]
            r1 = 0
            r2 = r10
        L6:
            r3 = 2
            if (r2 <= 0) goto L42
            int r4 = r2 + (-1)
            r5 = r9[r4]
            int r6 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r6 != 0) goto L12
            goto L3e
        L12:
            if (r11 == 0) goto L18
            r4 = r8[r4]
            float r4 = -r4
            goto L1e
        L18:
            r6 = r8[r2]
            r4 = r8[r4]
            float r4 = r6 - r4
        L1e:
            float r0 = r0 - r5
            float r4 = r4 / r0
            float r0 = java.lang.Math.signum(r1)
            float r3 = (float) r3
            float r6 = java.lang.Math.abs(r1)
            float r3 = r3 * r6
            double r6 = (double) r3
            double r6 = java.lang.Math.sqrt(r6)
            float r3 = (float) r6
            float r0 = r0 * r3
            float r0 = r4 - r0
            float r3 = java.lang.Math.abs(r4)
            float r0 = r0 * r3
            float r1 = r1 + r0
            if (r2 != r10) goto L3e
            r0 = 1056964608(0x3f000000, float:0.5)
            float r1 = r1 * r0
        L3e:
            int r2 = r2 + (-1)
            r0 = r5
            goto L6
        L42:
            float r8 = java.lang.Math.signum(r1)
            float r9 = (float) r3
            float r10 = java.lang.Math.abs(r1)
            float r9 = r9 * r10
            double r9 = (double) r9
            double r9 = java.lang.Math.sqrt(r9)
            float r9 = (float) r9
            float r8 = r8 * r9
            return r8
    }

    private static final float dot(float[] r5, float[] r6) {
            int r0 = r5.length
            r1 = 0
            r2 = 0
        L3:
            if (r2 >= r0) goto Le
            r3 = r5[r2]
            r4 = r6[r2]
            float r3 = r3 * r4
            float r1 = r1 + r3
            int r2 = r2 + 1
            goto L3
        Le:
            return r1
    }

    private static final float get(float[][] r0, int r1, int r2) {
            r0 = r0[r1]
            r0 = r0[r2]
            return r0
    }

    public static final boolean getVelocityTrackerAddPointsFix() {
            boolean r0 = androidx.compose.ui.input.pointer.util.VelocityTrackerKt.VelocityTrackerAddPointsFix
            return r0
    }

    public static /* synthetic */ void getVelocityTrackerAddPointsFix$annotations() {
            return
    }

    public static final boolean getVelocityTrackerStrategyUseImpulse() {
            boolean r0 = androidx.compose.ui.input.pointer.util.VelocityTrackerKt.VelocityTrackerStrategyUseImpulse
            return r0
    }

    public static /* synthetic */ void getVelocityTrackerStrategyUseImpulse$annotations() {
            return
    }

    private static final float kineticEnergyToVelocity(float r3) {
            float r0 = java.lang.Math.signum(r3)
            r1 = 2
            float r1 = (float) r1
            float r3 = java.lang.Math.abs(r3)
            float r1 = r1 * r3
            double r1 = (double) r1
            double r1 = java.lang.Math.sqrt(r1)
            float r3 = (float) r1
            float r0 = r0 * r3
            return r0
    }

    private static final float norm(float[] r2) {
            float r2 = dot(r2, r2)
            double r0 = (double) r2
            double r0 = java.lang.Math.sqrt(r0)
            float r2 = (float) r0
            return r2
    }

    public static final float[] polyFitLeastSquares(float[] r16, float[] r17, int r18, int r19, float[] r20) {
            r0 = r18
            r1 = r19
            r2 = 1
            if (r1 >= r2) goto Lc
            java.lang.String r3 = "The degree must be at positive integer"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalArgumentException(r3)
        Lc:
            if (r0 != 0) goto L13
            java.lang.String r3 = "At least one point must be provided"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalArgumentException(r3)
        L13:
            if (r1 < r0) goto L17
            int r1 = r0 + (-1)
        L17:
            int r3 = r1 + 1
            float[][] r4 = new float[r3]
            r5 = 0
            r6 = r5
        L1d:
            if (r6 >= r3) goto L26
            float[] r7 = new float[r0]
            r4[r6] = r7
            int r6 = r6 + 1
            goto L1d
        L26:
            r6 = r5
        L27:
            r7 = 1065353216(0x3f800000, float:1.0)
            if (r6 >= r0) goto L45
            r8 = r4[r5]
            r8[r6] = r7
            r7 = r2
        L30:
            if (r7 >= r3) goto L42
            int r8 = r7 + (-1)
            r8 = r4[r8]
            r8 = r8[r6]
            r9 = r16[r6]
            float r8 = r8 * r9
            r9 = r4[r7]
            r9[r6] = r8
            int r7 = r7 + 1
            goto L30
        L42:
            int r6 = r6 + 1
            goto L27
        L45:
            float[][] r2 = new float[r3]
            r6 = r5
        L48:
            if (r6 >= r3) goto L51
            float[] r8 = new float[r0]
            r2[r6] = r8
            int r6 = r6 + 1
            goto L48
        L51:
            float[][] r6 = new float[r3]
            r8 = r5
        L54:
            if (r8 >= r3) goto L5d
            float[] r9 = new float[r3]
            r6[r8] = r9
            int r8 = r8 + 1
            goto L54
        L5d:
            r8 = r5
        L5e:
            if (r8 >= r3) goto Lb7
            r9 = r2[r8]
            r10 = r4[r8]
            kotlin.collections.ArraysKt.copyInto(r10, r9, r5, r5, r0)
            r10 = r5
        L68:
            if (r10 >= r8) goto L81
            r11 = r2[r10]
            float r12 = dot(r9, r11)
            r13 = r5
        L71:
            if (r13 >= r0) goto L7e
            r14 = r9[r13]
            r15 = r11[r13]
            float r15 = r15 * r12
            float r14 = r14 - r15
            r9[r13] = r14
            int r13 = r13 + 1
            goto L71
        L7e:
            int r10 = r10 + 1
            goto L68
        L81:
            float r10 = dot(r9, r9)
            double r10 = (double) r10
            double r10 = java.lang.Math.sqrt(r10)
            float r10 = (float) r10
            r11 = 897988541(0x358637bd, float:1.0E-6)
            int r12 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r12 >= 0) goto L93
            r10 = r11
        L93:
            float r10 = r7 / r10
            r11 = r5
        L96:
            if (r11 >= r0) goto La0
            r12 = r9[r11]
            float r12 = r12 * r10
            r9[r11] = r12
            int r11 = r11 + 1
            goto L96
        La0:
            r10 = r6[r8]
            r11 = r5
        La3:
            if (r11 >= r3) goto Lb4
            if (r11 >= r8) goto La9
            r12 = 0
            goto Laf
        La9:
            r12 = r4[r11]
            float r12 = dot(r9, r12)
        Laf:
            r10[r11] = r12
            int r11 = r11 + 1
            goto La3
        Lb4:
            int r8 = r8 + 1
            goto L5e
        Lb7:
            r0 = r1
        Lb8:
            r3 = -1
            if (r3 >= r0) goto Ldd
            r3 = r2[r0]
            r4 = r17
            float r3 = dot(r3, r4)
            r5 = r6[r0]
            int r7 = r0 + 1
            if (r7 > r1) goto Ld5
            r8 = r1
        Lca:
            r9 = r5[r8]
            r10 = r20[r8]
            float r9 = r9 * r10
            float r3 = r3 - r9
            if (r8 == r7) goto Ld5
            int r8 = r8 + (-1)
            goto Lca
        Ld5:
            r5 = r5[r0]
            float r3 = r3 / r5
            r20[r0] = r3
            int r0 = r0 + (-1)
            goto Lb8
        Ldd:
            return r20
    }

    public static /* synthetic */ float[] polyFitLeastSquares$default(float[] r0, float[] r1, int r2, int r3, float[] r4, int r5, java.lang.Object r6) {
            r5 = r5 & 16
            if (r5 == 0) goto Ld
            int r4 = r3 + 1
            r5 = 0
            int r4 = kotlin.ranges.RangesKt.coerceAtLeast(r4, r5)
            float[] r4 = new float[r4]
        Ld:
            float[] r0 = polyFitLeastSquares(r0, r1, r2, r3, r4)
            return r0
    }

    private static final void set(androidx.compose.ui.input.pointer.util.DataPointAtTime[] r1, int r2, long r3, float r5) {
            r0 = r1[r2]
            if (r0 != 0) goto Lc
            androidx.compose.ui.input.pointer.util.DataPointAtTime r0 = new androidx.compose.ui.input.pointer.util.DataPointAtTime
            r0.<init>(r3, r5)
            r1[r2] = r0
            goto L12
        Lc:
            r0.setTime(r3)
            r0.setDataPoint(r5)
        L12:
            return
    }

    private static final void set(float[][] r0, int r1, int r2, float r3) {
            r0 = r0[r1]
            r0[r2] = r3
            return
    }

    public static final void setVelocityTrackerAddPointsFix(boolean r0) {
            androidx.compose.ui.input.pointer.util.VelocityTrackerKt.VelocityTrackerAddPointsFix = r0
            return
    }

    public static final void setVelocityTrackerStrategyUseImpulse(boolean r0) {
            androidx.compose.ui.input.pointer.util.VelocityTrackerKt.VelocityTrackerStrategyUseImpulse = r0
            return
    }
}
