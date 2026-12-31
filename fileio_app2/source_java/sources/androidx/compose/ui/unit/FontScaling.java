package androidx.compose.ui.unit;
/* compiled from: FontScaling.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J\u0016\u0010\b\u001a\u00020\t*\u00020\nH\u0017ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\r\u001a\u00020\n*\u00020\tH\u0017ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0002\u001a\u00020\u00038&X§\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/unit/FontScaling;", "", "fontScale", "", "getFontScale$annotations", "()V", "getFontScale", "()F", "toDp", "Landroidx/compose/ui/unit/Dp;", "Landroidx/compose/ui/unit/TextUnit;", "toDp-GaN1DYA", "(J)F", "toSp", "toSp-0xMU5do", "(F)J", "ui-unit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface FontScaling {

    /* compiled from: FontScaling.android.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void getFontScale$annotations() {
                return
        }

        @java.lang.Deprecated
        /* renamed from: toDp-GaN1DYA  reason: not valid java name */
        public static float m6410toDpGaN1DYA(androidx.compose.ui.unit.FontScaling r0, long r1) {
                float r0 = androidx.compose.ui.unit.FontScaling.m6408access$toDpGaN1DYA$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toSp-0xMU5do  reason: not valid java name */
        public static long m6411toSp0xMU5do(androidx.compose.ui.unit.FontScaling r0, float r1) {
                long r0 = androidx.compose.ui.unit.FontScaling.m6409access$toSp0xMU5do$jd(r0, r1)
                return r0
        }
    }

    /* renamed from: access$toDp-GaN1DYA$jd  reason: not valid java name */
    static /* synthetic */ float m6408access$toDpGaN1DYA$jd(androidx.compose.ui.unit.FontScaling r0, long r1) {
            float r0 = super.mo368toDpGaN1DYA(r1)
            return r0
    }

    /* renamed from: access$toSp-0xMU5do$jd  reason: not valid java name */
    static /* synthetic */ long m6409access$toSp0xMU5do$jd(androidx.compose.ui.unit.FontScaling r0, float r1) {
            long r0 = super.mo375toSp0xMU5do(r1)
            return r0
    }

    float getFontScale();

    /* renamed from: toDp-GaN1DYA */
    default float mo368toDpGaN1DYA(long r5) {
            r4 = this;
            long r0 = androidx.compose.ui.unit.TextUnit.m6491getTypeUIouoOA(r5)
            androidx.compose.ui.unit.TextUnitType$Companion r2 = androidx.compose.ui.unit.TextUnitType.Companion
            long r2 = r2.m6525getSpUIouoOA()
            boolean r0 = androidx.compose.ui.unit.TextUnitType.m6520equalsimpl0(r0, r2)
            if (r0 != 0) goto L15
            java.lang.String r0 = "Only Sp can convert to Px"
            androidx.compose.ui.unit.InlineClassHelperKt.throwIllegalStateException(r0)
        L15:
            androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory r0 = androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory.INSTANCE
            float r1 = r4.getFontScale()
            boolean r0 = r0.isNonLinearFontScalingActive(r1)
            if (r0 != 0) goto L2f
            float r5 = androidx.compose.ui.unit.TextUnit.m6492getValueimpl(r5)
            float r6 = r4.getFontScale()
            float r5 = r5 * r6
            float r5 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r5)
            return r5
        L2f:
            androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory r0 = androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory.INSTANCE
            float r1 = r4.getFontScale()
            androidx.compose.ui.unit.fontscaling.FontScaleConverter r0 = r0.forScale(r1)
            float r5 = androidx.compose.ui.unit.TextUnit.m6492getValueimpl(r5)
            if (r0 != 0) goto L45
            float r6 = r4.getFontScale()
            float r5 = r5 * r6
            goto L49
        L45:
            float r5 = r0.convertSpToDp(r5)
        L49:
            float r5 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r5)
            return r5
    }

    /* renamed from: toSp-0xMU5do */
    default long mo375toSp0xMU5do(float r3) {
            r2 = this;
            androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory r0 = androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory.INSTANCE
            float r1 = r2.getFontScale()
            boolean r0 = r0.isNonLinearFontScalingActive(r1)
            if (r0 != 0) goto L16
            float r0 = r2.getFontScale()
            float r3 = r3 / r0
            long r0 = androidx.compose.ui.unit.TextUnitKt.getSp(r3)
            return r0
        L16:
            androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory r0 = androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory.INSTANCE
            float r1 = r2.getFontScale()
            androidx.compose.ui.unit.fontscaling.FontScaleConverter r0 = r0.forScale(r1)
            if (r0 == 0) goto L27
            float r3 = r0.convertDpToSp(r3)
            goto L2c
        L27:
            float r0 = r2.getFontScale()
            float r3 = r3 / r0
        L2c:
            long r0 = androidx.compose.ui.unit.TextUnitKt.getSp(r3)
            return r0
    }
}
