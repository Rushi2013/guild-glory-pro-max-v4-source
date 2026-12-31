package androidx.compose.ui.platform;
/* compiled from: AndroidClipboardManager.android.kt */
@kotlin.Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0002J\u0015\u0010\t\u001a\u00020\nH\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\r\u001a\u00020\u000eH\u0002J\u0013\u0010\u000f\u001a\u00020\u0010ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\u0013\u0010\u0015\u001a\u00020\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001aø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001b\u0010\u0018J\u0006\u0010\u001c\u001a\u00020\u001dJ\b\u0010\u001e\u001a\u00020\bH\u0002J\b\u0010\u001f\u001a\u00020 H\u0002J\u0006\u0010!\u001a\u00020\"J\n\u0010#\u001a\u0004\u0018\u00010\u0003H\u0002J\b\u0010$\u001a\u00020%H\u0002J\b\u0010&\u001a\u00020'H\u0002J\u0013\u0010(\u001a\u00020)ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b*\u0010\u0012J\u0015\u0010+\u001a\u00020,H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b-\u0010\u0012R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006."}, d2 = {"Landroidx/compose/ui/platform/DecodeHelper;", "", "string", "", "(Ljava/lang/String;)V", "parcel", "Landroid/os/Parcel;", "dataAvailable", "", "decodeBaselineShift", "Landroidx/compose/ui/text/style/BaselineShift;", "decodeBaselineShift-y9eOQZs", "()F", "decodeByte", "", "decodeColor", "Landroidx/compose/ui/graphics/Color;", "decodeColor-0d7_KjU", "()J", "decodeFloat", "", "decodeFontStyle", "Landroidx/compose/ui/text/font/FontStyle;", "decodeFontStyle-_-LCdwA", "()I", "decodeFontSynthesis", "Landroidx/compose/ui/text/font/FontSynthesis;", "decodeFontSynthesis-GVVA2EU", "decodeFontWeight", "Landroidx/compose/ui/text/font/FontWeight;", "decodeInt", "decodeShadow", "Landroidx/compose/ui/graphics/Shadow;", "decodeSpanStyle", "Landroidx/compose/ui/text/SpanStyle;", "decodeString", "decodeTextDecoration", "Landroidx/compose/ui/text/style/TextDecoration;", "decodeTextGeometricTransform", "Landroidx/compose/ui/text/style/TextGeometricTransform;", "decodeTextUnit", "Landroidx/compose/ui/unit/TextUnit;", "decodeTextUnit-XSAIIZE", "decodeULong", "Lkotlin/ULong;", "decodeULong-s-VKNKU", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DecodeHelper {
    public static final int $stable = 8;
    private final android.os.Parcel parcel;

    static {
            return
    }

    public DecodeHelper(java.lang.String r4) {
            r3 = this;
            r3.<init>()
            android.os.Parcel r0 = android.os.Parcel.obtain()
            r3.parcel = r0
            r1 = 0
            byte[] r4 = android.util.Base64.decode(r4, r1)
            int r2 = r4.length
            r0.unmarshall(r4, r1, r2)
            r0.setDataPosition(r1)
            return
    }

    private final int dataAvailable() {
            r1 = this;
            android.os.Parcel r0 = r1.parcel
            int r0 = r0.dataAvail()
            return r0
    }

    /* renamed from: decodeBaselineShift-y9eOQZs  reason: not valid java name */
    private final float m5519decodeBaselineShifty9eOQZs() {
            r1 = this;
            float r0 = r1.decodeFloat()
            float r0 = androidx.compose.ui.text.style.BaselineShift.m6073constructorimpl(r0)
            return r0
    }

    private final byte decodeByte() {
            r1 = this;
            android.os.Parcel r0 = r1.parcel
            byte r0 = r0.readByte()
            return r0
    }

    private final float decodeFloat() {
            r1 = this;
            android.os.Parcel r0 = r1.parcel
            float r0 = r0.readFloat()
            return r0
    }

    private final int decodeInt() {
            r1 = this;
            android.os.Parcel r0 = r1.parcel
            int r0 = r0.readInt()
            return r0
    }

    private final androidx.compose.ui.graphics.Shadow decodeShadow() {
            r8 = this;
            androidx.compose.ui.graphics.Shadow r7 = new androidx.compose.ui.graphics.Shadow
            long r1 = r8.m5521decodeColor0d7_KjU()
            float r0 = r8.decodeFloat()
            float r3 = r8.decodeFloat()
            long r3 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r3)
            float r5 = r8.decodeFloat()
            r6 = 0
            r0 = r7
            r0.<init>(r1, r3, r5, r6)
            return r7
    }

    private final java.lang.String decodeString() {
            r1 = this;
            android.os.Parcel r0 = r1.parcel
            java.lang.String r0 = r0.readString()
            return r0
    }

    private final androidx.compose.ui.text.style.TextDecoration decodeTextDecoration() {
            r5 = this;
            int r0 = r5.decodeInt()
            androidx.compose.ui.text.style.TextDecoration$Companion r1 = androidx.compose.ui.text.style.TextDecoration.Companion
            androidx.compose.ui.text.style.TextDecoration r1 = r1.getLineThrough()
            int r1 = r1.getMask()
            r1 = r1 & r0
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L15
            r1 = r2
            goto L16
        L15:
            r1 = r3
        L16:
            androidx.compose.ui.text.style.TextDecoration$Companion r4 = androidx.compose.ui.text.style.TextDecoration.Companion
            androidx.compose.ui.text.style.TextDecoration r4 = r4.getUnderline()
            int r4 = r4.getMask()
            r0 = r0 & r4
            if (r0 == 0) goto L25
            r0 = r2
            goto L26
        L25:
            r0 = r3
        L26:
            if (r1 == 0) goto L48
            if (r0 == 0) goto L48
            androidx.compose.ui.text.style.TextDecoration$Companion r0 = androidx.compose.ui.text.style.TextDecoration.Companion
            r1 = 2
            androidx.compose.ui.text.style.TextDecoration[] r1 = new androidx.compose.ui.text.style.TextDecoration[r1]
            androidx.compose.ui.text.style.TextDecoration$Companion r4 = androidx.compose.ui.text.style.TextDecoration.Companion
            androidx.compose.ui.text.style.TextDecoration r4 = r4.getLineThrough()
            r1[r3] = r4
            androidx.compose.ui.text.style.TextDecoration$Companion r3 = androidx.compose.ui.text.style.TextDecoration.Companion
            androidx.compose.ui.text.style.TextDecoration r3 = r3.getUnderline()
            r1[r2] = r3
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r1)
            androidx.compose.ui.text.style.TextDecoration r0 = r0.combine(r1)
            goto L60
        L48:
            if (r1 == 0) goto L51
            androidx.compose.ui.text.style.TextDecoration$Companion r0 = androidx.compose.ui.text.style.TextDecoration.Companion
            androidx.compose.ui.text.style.TextDecoration r0 = r0.getLineThrough()
            goto L60
        L51:
            if (r0 == 0) goto L5a
            androidx.compose.ui.text.style.TextDecoration$Companion r0 = androidx.compose.ui.text.style.TextDecoration.Companion
            androidx.compose.ui.text.style.TextDecoration r0 = r0.getUnderline()
            goto L60
        L5a:
            androidx.compose.ui.text.style.TextDecoration$Companion r0 = androidx.compose.ui.text.style.TextDecoration.Companion
            androidx.compose.ui.text.style.TextDecoration r0 = r0.getNone()
        L60:
            return r0
    }

    private final androidx.compose.ui.text.style.TextGeometricTransform decodeTextGeometricTransform() {
            r3 = this;
            androidx.compose.ui.text.style.TextGeometricTransform r0 = new androidx.compose.ui.text.style.TextGeometricTransform
            float r1 = r3.decodeFloat()
            float r2 = r3.decodeFloat()
            r0.<init>(r1, r2)
            return r0
    }

    /* renamed from: decodeULong-s-VKNKU  reason: not valid java name */
    private final long m5520decodeULongsVKNKU() {
            r2 = this;
            android.os.Parcel r0 = r2.parcel
            long r0 = r0.readLong()
            long r0 = kotlin.ULong.m6797constructorimpl(r0)
            return r0
    }

    /* renamed from: decodeColor-0d7_KjU  reason: not valid java name */
    public final long m5521decodeColor0d7_KjU() {
            r2 = this;
            long r0 = r2.m5520decodeULongsVKNKU()
            long r0 = androidx.compose.ui.graphics.Color.m3836constructorimpl(r0)
            return r0
    }

    /* renamed from: decodeFontStyle-_-LCdwA  reason: not valid java name */
    public final int m5522decodeFontStyle_LCdwA() {
            r2 = this;
            byte r0 = r2.decodeByte()
            if (r0 != 0) goto Ld
            androidx.compose.ui.text.font.FontStyle$Companion r0 = androidx.compose.ui.text.font.FontStyle.Companion
            int r0 = r0.m5901getNormal_LCdwA()
            goto L1d
        Ld:
            r1 = 1
            if (r0 != r1) goto L17
            androidx.compose.ui.text.font.FontStyle$Companion r0 = androidx.compose.ui.text.font.FontStyle.Companion
            int r0 = r0.m5900getItalic_LCdwA()
            goto L1d
        L17:
            androidx.compose.ui.text.font.FontStyle$Companion r0 = androidx.compose.ui.text.font.FontStyle.Companion
            int r0 = r0.m5901getNormal_LCdwA()
        L1d:
            return r0
    }

    /* renamed from: decodeFontSynthesis-GVVA2EU  reason: not valid java name */
    public final int m5523decodeFontSynthesisGVVA2EU() {
            r2 = this;
            byte r0 = r2.decodeByte()
            if (r0 != 0) goto Ld
            androidx.compose.ui.text.font.FontSynthesis$Companion r0 = androidx.compose.ui.text.font.FontSynthesis.Companion
            int r0 = r0.m5912getNoneGVVA2EU()
            goto L31
        Ld:
            r1 = 1
            if (r0 != r1) goto L17
            androidx.compose.ui.text.font.FontSynthesis$Companion r0 = androidx.compose.ui.text.font.FontSynthesis.Companion
            int r0 = r0.m5911getAllGVVA2EU()
            goto L31
        L17:
            r1 = 3
            if (r0 != r1) goto L21
            androidx.compose.ui.text.font.FontSynthesis$Companion r0 = androidx.compose.ui.text.font.FontSynthesis.Companion
            int r0 = r0.m5913getStyleGVVA2EU()
            goto L31
        L21:
            r1 = 2
            if (r0 != r1) goto L2b
            androidx.compose.ui.text.font.FontSynthesis$Companion r0 = androidx.compose.ui.text.font.FontSynthesis.Companion
            int r0 = r0.m5914getWeightGVVA2EU()
            goto L31
        L2b:
            androidx.compose.ui.text.font.FontSynthesis$Companion r0 = androidx.compose.ui.text.font.FontSynthesis.Companion
            int r0 = r0.m5912getNoneGVVA2EU()
        L31:
            return r0
    }

    public final androidx.compose.ui.text.font.FontWeight decodeFontWeight() {
            r2 = this;
            androidx.compose.ui.text.font.FontWeight r0 = new androidx.compose.ui.text.font.FontWeight
            int r1 = r2.decodeInt()
            r0.<init>(r1)
            return r0
    }

    public final androidx.compose.ui.text.SpanStyle decodeSpanStyle() {
            r22 = this;
            androidx.compose.ui.platform.MutableSpanStyle r15 = new androidx.compose.ui.platform.MutableSpanStyle
            r0 = r15
            r19 = 16383(0x3fff, float:2.2957E-41)
            r20 = 0
            r1 = 0
            r3 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r16 = 0
            r21 = r15
            r15 = r16
            r17 = 0
            r18 = 0
            r0.<init>(r1, r3, r5, r6, r7, r8, r9, r10, r12, r13, r14, r15, r17, r18, r19, r20)
            r0 = r22
        L24:
            android.os.Parcel r1 = r0.parcel
            int r1 = r1.dataAvail()
            r2 = 1
            if (r1 <= r2) goto L112
            byte r1 = r22.decodeByte()
            r3 = 8
            if (r1 != r2) goto L45
            int r1 = r22.dataAvailable()
            if (r1 < r3) goto L112
            long r1 = r22.m5521decodeColor0d7_KjU()
            r4 = r21
            r4.m5553setColor8_81llA(r1)
            goto L24
        L45:
            r4 = r21
            r5 = 2
            r6 = 5
            if (r1 != r5) goto L5b
            int r1 = r22.dataAvailable()
            if (r1 < r6) goto L114
            long r1 = r22.m5524decodeTextUnitXSAIIZE()
            r4.m5554setFontSizeR2X_6o(r1)
        L58:
            r21 = r4
            goto L24
        L5b:
            r5 = 3
            r7 = 4
            if (r1 != r5) goto L6d
            int r1 = r22.dataAvailable()
            if (r1 < r7) goto L114
            androidx.compose.ui.text.font.FontWeight r1 = r22.decodeFontWeight()
            r4.setFontWeight(r1)
            goto L58
        L6d:
            if (r1 != r7) goto L81
            int r1 = r22.dataAvailable()
            if (r1 < r2) goto L114
            int r1 = r22.m5522decodeFontStyle_LCdwA()
            androidx.compose.ui.text.font.FontStyle r1 = androidx.compose.ui.text.font.FontStyle.m5891boximpl(r1)
            r4.m5555setFontStylemLjRB2g(r1)
            goto L58
        L81:
            if (r1 != r6) goto L95
            int r1 = r22.dataAvailable()
            if (r1 < r2) goto L114
            int r1 = r22.m5523decodeFontSynthesisGVVA2EU()
            androidx.compose.ui.text.font.FontSynthesis r1 = androidx.compose.ui.text.font.FontSynthesis.m5902boximpl(r1)
            r4.m5556setFontSynthesistDdu0R4(r1)
            goto L58
        L95:
            r2 = 6
            if (r1 != r2) goto La0
            java.lang.String r1 = r22.decodeString()
            r4.setFontFeatureSettings(r1)
            goto L58
        La0:
            r2 = 7
            if (r1 != r2) goto Lb1
            int r1 = r22.dataAvailable()
            if (r1 < r6) goto L114
            long r1 = r22.m5524decodeTextUnitXSAIIZE()
            r4.m5557setLetterSpacingR2X_6o(r1)
            goto L58
        Lb1:
            if (r1 != r3) goto Lc5
            int r1 = r22.dataAvailable()
            if (r1 < r7) goto L114
            float r1 = r22.m5519decodeBaselineShifty9eOQZs()
            androidx.compose.ui.text.style.BaselineShift r1 = androidx.compose.ui.text.style.BaselineShift.m6072boximpl(r1)
            r4.m5552setBaselineShift_isdbwI(r1)
            goto L58
        Lc5:
            r2 = 9
            if (r1 != r2) goto Ld7
            int r1 = r22.dataAvailable()
            if (r1 < r3) goto L114
            androidx.compose.ui.text.style.TextGeometricTransform r1 = r22.decodeTextGeometricTransform()
            r4.setTextGeometricTransform(r1)
            goto L58
        Ld7:
            r2 = 10
            if (r1 != r2) goto Lea
            int r1 = r22.dataAvailable()
            if (r1 < r3) goto L114
            long r1 = r22.m5521decodeColor0d7_KjU()
            r4.m5551setBackground8_81llA(r1)
            goto L58
        Lea:
            r2 = 11
            if (r1 != r2) goto Lfd
            int r1 = r22.dataAvailable()
            if (r1 < r7) goto L114
            androidx.compose.ui.text.style.TextDecoration r1 = r22.decodeTextDecoration()
            r4.setTextDecoration(r1)
            goto L58
        Lfd:
            r2 = 12
            if (r1 != r2) goto L58
            int r1 = r22.dataAvailable()
            r2 = 20
            if (r1 < r2) goto L114
            androidx.compose.ui.graphics.Shadow r1 = r22.decodeShadow()
            r4.setShadow(r1)
            goto L58
        L112:
            r4 = r21
        L114:
            androidx.compose.ui.text.SpanStyle r1 = r4.toSpanStyle()
            return r1
    }

    /* renamed from: decodeTextUnit-XSAIIZE  reason: not valid java name */
    public final long m5524decodeTextUnitXSAIIZE() {
            r4 = this;
            byte r0 = r4.decodeByte()
            r1 = 1
            if (r0 != r1) goto Le
            androidx.compose.ui.unit.TextUnitType$Companion r0 = androidx.compose.ui.unit.TextUnitType.Companion
            long r0 = r0.m6525getSpUIouoOA()
            goto L1e
        Le:
            r1 = 2
            if (r0 != r1) goto L18
            androidx.compose.ui.unit.TextUnitType$Companion r0 = androidx.compose.ui.unit.TextUnitType.Companion
            long r0 = r0.m6524getEmUIouoOA()
            goto L1e
        L18:
            androidx.compose.ui.unit.TextUnitType$Companion r0 = androidx.compose.ui.unit.TextUnitType.Companion
            long r0 = r0.m6526getUnspecifiedUIouoOA()
        L1e:
            androidx.compose.ui.unit.TextUnitType$Companion r2 = androidx.compose.ui.unit.TextUnitType.Companion
            long r2 = r2.m6526getUnspecifiedUIouoOA()
            boolean r2 = androidx.compose.ui.unit.TextUnitType.m6520equalsimpl0(r0, r2)
            if (r2 == 0) goto L31
            androidx.compose.ui.unit.TextUnit$Companion r0 = androidx.compose.ui.unit.TextUnit.Companion
            long r0 = r0.m6503getUnspecifiedXSAIIZE()
            return r0
        L31:
            float r2 = r4.decodeFloat()
            long r0 = androidx.compose.ui.unit.TextUnitKt.m6504TextUnitanM5pPY(r2, r0)
            return r0
    }
}
