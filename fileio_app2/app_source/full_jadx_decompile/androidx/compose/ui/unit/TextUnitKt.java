package androidx.compose.ui.unit;
/* compiled from: TextUnit.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\b\u001a \u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\f2\u0006\u0010 \u001a\u00020!ø\u0001\u0000¢\u0006\u0004\b\"\u0010#\u001a\u001a\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0006H\u0001ø\u0001\u0000¢\u0006\u0004\b'\u0010\u0015\u001a\"\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u0006H\u0001ø\u0001\u0000¢\u0006\u0004\b)\u0010*\u001a*\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u0006H\u0001ø\u0001\u0000¢\u0006\u0004\b,\u0010-\u001a*\u0010.\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u00062\u0006\u00100\u001a\u00020\u00062\u0006\u00101\u001a\u00020\fH\u0007ø\u0001\u0000¢\u0006\u0004\b2\u00103\u001a\u001d\u00104\u001a\u00020\u00062\u0006\u00105\u001a\u00020\u00012\u0006\u00106\u001a\u00020\fH\u0001¢\u0006\u0002\u00107\u001a%\u00108\u001a\u00020\u0006*\u00020\u00062\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00060:H\u0086\bø\u0001\u0000¢\u0006\u0004\b;\u0010<\u001a\u001f\u0010=\u001a\u00020\u0006*\u00020\u00072\u0006\u0010>\u001a\u00020\u0006H\u0087\nø\u0001\u0000¢\u0006\u0004\b?\u0010@\u001a\u001f\u0010=\u001a\u00020\u0006*\u00020\f2\u0006\u0010>\u001a\u00020\u0006H\u0087\nø\u0001\u0000¢\u0006\u0004\b?\u0010#\u001a\u001f\u0010=\u001a\u00020\u0006*\u00020\u000f2\u0006\u0010>\u001a\u00020\u0006H\u0087\nø\u0001\u0000¢\u0006\u0004\b?\u0010A\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u001e\u0010\u0005\u001a\u00020\u0006*\u00020\u00078FX\u0087\u0004¢\u0006\f\u0012\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u001e\u0010\u0005\u001a\u00020\u0006*\u00020\f8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\b\u0010\r\u001a\u0004\b\n\u0010\u000e\"\u001e\u0010\u0005\u001a\u00020\u0006*\u00020\u000f8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\b\u0010\u0010\u001a\u0004\b\n\u0010\u0011\"\u001f\u0010\u0012\u001a\u00020\u0013*\u00020\u00068Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u001e\u0010\u0018\u001a\u00020\u0013*\u00020\u00068FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017\"\u001e\u0010\u001b\u001a\u00020\u0006*\u00020\u00078FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001c\u0010\t\u001a\u0004\b\u001d\u0010\u000b\"\u001e\u0010\u001b\u001a\u00020\u0006*\u00020\f8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001c\u0010\r\u001a\u0004\b\u001d\u0010\u000e\"\u001e\u0010\u001b\u001a\u00020\u0006*\u00020\u000f8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001c\u0010\u0010\u001a\u0004\b\u001d\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006B"}, d2 = {"UNIT_MASK", "", "UNIT_TYPE_EM", "UNIT_TYPE_SP", "UNIT_TYPE_UNSPECIFIED", "em", "Landroidx/compose/ui/unit/TextUnit;", "", "getEm$annotations", "(D)V", "getEm", "(D)J", "", "(F)V", "(F)J", "", "(I)V", "(I)J", "isSpecified", "", "isSpecified--R2X_6o$annotations", "(J)V", "isSpecified--R2X_6o", "(J)Z", "isUnspecified", "isUnspecified--R2X_6o$annotations", "isUnspecified--R2X_6o", "sp", "getSp$annotations", "getSp", "TextUnit", "value", "type", "Landroidx/compose/ui/unit/TextUnitType;", "TextUnit-anM5pPY", "(FJ)J", "checkArithmetic", "", "a", "checkArithmetic--R2X_6o", "b", "checkArithmetic-NB67dxo", "(JJ)V", "c", "checkArithmetic-vU-0ePk", "(JJJ)V", "lerp", "start", "stop", "fraction", "lerp-C3pnCVY", "(JJF)J", "pack", "unitType", "v", "(JF)J", "takeOrElse", "block", "Lkotlin/Function0;", "takeOrElse-eAf_CNQ", "(JLkotlin/jvm/functions/Function0;)J", "times", "other", "times-mpE4wyQ", "(DJ)J", "(IJ)J", "ui-unit_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextUnitKt {
    private static final long UNIT_MASK = 1095216660480L;
    private static final long UNIT_TYPE_EM = 8589934592L;
    private static final long UNIT_TYPE_SP = 4294967296L;
    private static final long UNIT_TYPE_UNSPECIFIED = 0;

    /* renamed from: TextUnit-anM5pPY  reason: not valid java name */
    public static final long m6504TextUnitanM5pPY(float r0, long r1) {
            long r0 = pack(r1, r0)
            return r0
    }

    /* renamed from: checkArithmetic--R2X_6o  reason: not valid java name */
    public static final void m6505checkArithmeticR2X_6o(long r0) {
            boolean r0 = m6510isUnspecifiedR2X_6o(r0)
            if (r0 != 0) goto L7
            return
        L7:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Cannot perform operation for Unspecified type."
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    /* renamed from: checkArithmetic-NB67dxo  reason: not valid java name */
    public static final void m6506checkArithmeticNB67dxo(long r4, long r6) {
            boolean r0 = m6510isUnspecifiedR2X_6o(r4)
            if (r0 != 0) goto L4e
            boolean r0 = m6510isUnspecifiedR2X_6o(r6)
            if (r0 != 0) goto L4e
            long r0 = androidx.compose.ui.unit.TextUnit.m6491getTypeUIouoOA(r4)
            long r2 = androidx.compose.ui.unit.TextUnit.m6491getTypeUIouoOA(r6)
            boolean r0 = androidx.compose.ui.unit.TextUnitType.m6520equalsimpl0(r0, r2)
            if (r0 == 0) goto L1b
            return
        L1b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cannot perform operation for "
            r0.<init>(r1)
            long r4 = androidx.compose.ui.unit.TextUnit.m6491getTypeUIouoOA(r4)
            java.lang.String r4 = androidx.compose.ui.unit.TextUnitType.m6522toStringimpl(r4)
            java.lang.StringBuilder r4 = r0.append(r4)
            java.lang.String r5 = " and "
            java.lang.StringBuilder r4 = r4.append(r5)
            long r5 = androidx.compose.ui.unit.TextUnit.m6491getTypeUIouoOA(r6)
            java.lang.String r5 = androidx.compose.ui.unit.TextUnitType.m6522toStringimpl(r5)
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
        L4e:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Cannot perform operation for Unspecified type."
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
    }

    /* renamed from: checkArithmetic-vU-0ePk  reason: not valid java name */
    public static final void m6507checkArithmeticvU0ePk(long r4, long r6, long r8) {
            boolean r0 = m6510isUnspecifiedR2X_6o(r4)
            if (r0 != 0) goto L62
            boolean r0 = m6510isUnspecifiedR2X_6o(r6)
            if (r0 != 0) goto L62
            boolean r0 = m6510isUnspecifiedR2X_6o(r8)
            if (r0 != 0) goto L62
            long r0 = androidx.compose.ui.unit.TextUnit.m6491getTypeUIouoOA(r4)
            long r2 = androidx.compose.ui.unit.TextUnit.m6491getTypeUIouoOA(r6)
            boolean r0 = androidx.compose.ui.unit.TextUnitType.m6520equalsimpl0(r0, r2)
            if (r0 == 0) goto L2f
            long r0 = androidx.compose.ui.unit.TextUnit.m6491getTypeUIouoOA(r6)
            long r8 = androidx.compose.ui.unit.TextUnit.m6491getTypeUIouoOA(r8)
            boolean r8 = androidx.compose.ui.unit.TextUnitType.m6520equalsimpl0(r0, r8)
            if (r8 == 0) goto L2f
            return
        L2f:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Cannot perform operation for "
            r8.<init>(r9)
            long r4 = androidx.compose.ui.unit.TextUnit.m6491getTypeUIouoOA(r4)
            java.lang.String r4 = androidx.compose.ui.unit.TextUnitType.m6522toStringimpl(r4)
            java.lang.StringBuilder r4 = r8.append(r4)
            java.lang.String r5 = " and "
            java.lang.StringBuilder r4 = r4.append(r5)
            long r5 = androidx.compose.ui.unit.TextUnit.m6491getTypeUIouoOA(r6)
            java.lang.String r5 = androidx.compose.ui.unit.TextUnitType.m6522toStringimpl(r5)
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
        L62:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Cannot perform operation for Unspecified type."
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
    }

    public static final long getEm(double r2) {
            r0 = 8589934592(0x200000000, double:4.243991582E-314)
            float r2 = (float) r2
            long r2 = pack(r0, r2)
            return r2
    }

    public static final long getEm(float r2) {
            r0 = 8589934592(0x200000000, double:4.243991582E-314)
            long r0 = pack(r0, r2)
            return r0
    }

    public static final long getEm(int r2) {
            r0 = 8589934592(0x200000000, double:4.243991582E-314)
            float r2 = (float) r2
            long r0 = pack(r0, r2)
            return r0
    }

    public static /* synthetic */ void getEm$annotations(double r0) {
            return
    }

    public static /* synthetic */ void getEm$annotations(float r0) {
            return
    }

    public static /* synthetic */ void getEm$annotations(int r0) {
            return
    }

    public static final long getSp(double r2) {
            r0 = 4294967296(0x100000000, double:2.121995791E-314)
            float r2 = (float) r2
            long r2 = pack(r0, r2)
            return r2
    }

    public static final long getSp(float r2) {
            r0 = 4294967296(0x100000000, double:2.121995791E-314)
            long r0 = pack(r0, r2)
            return r0
    }

    public static final long getSp(int r2) {
            r0 = 4294967296(0x100000000, double:2.121995791E-314)
            float r2 = (float) r2
            long r0 = pack(r0, r2)
            return r0
    }

    public static /* synthetic */ void getSp$annotations(double r0) {
            return
    }

    public static /* synthetic */ void getSp$annotations(float r0) {
            return
    }

    public static /* synthetic */ void getSp$annotations(int r0) {
            return
    }

    /* renamed from: isSpecified--R2X_6o  reason: not valid java name */
    public static final boolean m6508isSpecifiedR2X_6o(long r0) {
            boolean r0 = m6510isUnspecifiedR2X_6o(r0)
            r0 = r0 ^ 1
            return r0
    }

    /* renamed from: isSpecified--R2X_6o$annotations  reason: not valid java name */
    public static /* synthetic */ void m6509isSpecifiedR2X_6o$annotations(long r0) {
            return
    }

    /* renamed from: isUnspecified--R2X_6o  reason: not valid java name */
    public static final boolean m6510isUnspecifiedR2X_6o(long r2) {
            long r2 = androidx.compose.ui.unit.TextUnit.m6490getRawTypeimpl(r2)
            r0 = 0
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 != 0) goto Lc
            r2 = 1
            goto Ld
        Lc:
            r2 = 0
        Ld:
            return r2
    }

    /* renamed from: isUnspecified--R2X_6o$annotations  reason: not valid java name */
    public static /* synthetic */ void m6511isUnspecifiedR2X_6o$annotations(long r0) {
            return
    }

    /* renamed from: lerp-C3pnCVY  reason: not valid java name */
    public static final long m6512lerpC3pnCVY(long r2, long r4, float r6) {
            m6506checkArithmeticNB67dxo(r2, r4)
            long r0 = androidx.compose.ui.unit.TextUnit.m6490getRawTypeimpl(r2)
            float r2 = androidx.compose.ui.unit.TextUnit.m6492getValueimpl(r2)
            float r3 = androidx.compose.ui.unit.TextUnit.m6492getValueimpl(r4)
            float r2 = androidx.compose.ui.util.MathHelpersKt.lerp(r2, r3, r6)
            long r2 = pack(r0, r2)
            return r2
    }

    public static final long pack(long r4, float r6) {
            int r6 = java.lang.Float.floatToIntBits(r6)
            long r0 = (long) r6
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            long r4 = r4 | r0
            long r4 = androidx.compose.ui.unit.TextUnit.m6484constructorimpl(r4)
            return r4
    }

    /* renamed from: takeOrElse-eAf_CNQ  reason: not valid java name */
    public static final long m6513takeOrElseeAf_CNQ(long r1, kotlin.jvm.functions.Function0<androidx.compose.ui.unit.TextUnit> r3) {
            boolean r0 = m6510isUnspecifiedR2X_6o(r1)
            if (r0 != 0) goto L7
            goto L11
        L7:
            java.lang.Object r1 = r3.invoke()
            androidx.compose.ui.unit.TextUnit r1 = (androidx.compose.ui.unit.TextUnit) r1
            long r1 = r1.m6501unboximpl()
        L11:
            return r1
    }

    /* renamed from: times-mpE4wyQ  reason: not valid java name */
    public static final long m6514timesmpE4wyQ(double r2, long r4) {
            m6505checkArithmeticR2X_6o(r4)
            long r0 = androidx.compose.ui.unit.TextUnit.m6490getRawTypeimpl(r4)
            float r2 = (float) r2
            float r3 = androidx.compose.ui.unit.TextUnit.m6492getValueimpl(r4)
            float r2 = r2 * r3
            long r2 = pack(r0, r2)
            return r2
    }

    /* renamed from: times-mpE4wyQ  reason: not valid java name */
    public static final long m6515timesmpE4wyQ(float r2, long r3) {
            m6505checkArithmeticR2X_6o(r3)
            long r0 = androidx.compose.ui.unit.TextUnit.m6490getRawTypeimpl(r3)
            float r3 = androidx.compose.ui.unit.TextUnit.m6492getValueimpl(r3)
            float r2 = r2 * r3
            long r2 = pack(r0, r2)
            return r2
    }

    /* renamed from: times-mpE4wyQ  reason: not valid java name */
    public static final long m6516timesmpE4wyQ(int r2, long r3) {
            m6505checkArithmeticR2X_6o(r3)
            long r0 = androidx.compose.ui.unit.TextUnit.m6490getRawTypeimpl(r3)
            float r2 = (float) r2
            float r3 = androidx.compose.ui.unit.TextUnit.m6492getValueimpl(r3)
            float r2 = r2 * r3
            long r2 = pack(r0, r2)
            return r2
    }
}
