package androidx.compose.ui.platform;
/* compiled from: AndroidClipboardManager.android.kt */
@kotlin.Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eJ\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0014ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0012J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0017J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0019ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001fJ\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010 \u001a\u00020!ø\u0001\u0000¢\u0006\u0004\b\"\u0010\nJ\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010#\u001a\u00020$J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010%\u001a\u00020&J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010'\u001a\u00020(J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010)\u001a\u00020*J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010+\u001a\u00020,ø\u0001\u0000¢\u0006\u0004\b-\u0010\nJ\u0006\u0010.\u001a\u00020*J\u0006\u0010/\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00060"}, d2 = {"Landroidx/compose/ui/platform/EncodeHelper;", "", "()V", "parcel", "Landroid/os/Parcel;", "encode", "", "color", "Landroidx/compose/ui/graphics/Color;", "encode-8_81llA", "(J)V", "shadow", "Landroidx/compose/ui/graphics/Shadow;", "spanStyle", "Landroidx/compose/ui/text/SpanStyle;", "fontStyle", "Landroidx/compose/ui/text/font/FontStyle;", "encode-nzbMABs", "(I)V", "fontSynthesis", "Landroidx/compose/ui/text/font/FontSynthesis;", "encode-6p3vJLY", "fontWeight", "Landroidx/compose/ui/text/font/FontWeight;", "baselineShift", "Landroidx/compose/ui/text/style/BaselineShift;", "encode-4Dl_Bck", "(F)V", "textDecoration", "Landroidx/compose/ui/text/style/TextDecoration;", "textGeometricTransform", "Landroidx/compose/ui/text/style/TextGeometricTransform;", "textUnit", "Landroidx/compose/ui/unit/TextUnit;", "encode--R2X_6o", "byte", "", "float", "", "int", "", "string", "", "uLong", "Lkotlin/ULong;", "encode-VKZWuLQ", "encodedString", "reset", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class EncodeHelper {
    public static final int $stable = 8;
    private android.os.Parcel parcel;

    static {
            return
    }

    public EncodeHelper() {
            r1 = this;
            r1.<init>()
            android.os.Parcel r0 = android.os.Parcel.obtain()
            r1.parcel = r0
            return
    }

    public final void encode(byte r2) {
            r1 = this;
            android.os.Parcel r0 = r1.parcel
            r0.writeByte(r2)
            return
    }

    public final void encode(float r2) {
            r1 = this;
            android.os.Parcel r0 = r1.parcel
            r0.writeFloat(r2)
            return
    }

    public final void encode(int r2) {
            r1 = this;
            android.os.Parcel r0 = r1.parcel
            r0.writeInt(r2)
            return
    }

    public final void encode(androidx.compose.ui.graphics.Shadow r3) {
            r2 = this;
            long r0 = r3.m4165getColor0d7_KjU()
            r2.m5535encode8_81llA(r0)
            long r0 = r3.m4166getOffsetF1C5BW0()
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r0)
            r2.encode(r0)
            long r0 = r3.m4166getOffsetF1C5BW0()
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r0)
            r2.encode(r0)
            float r3 = r3.getBlurRadius()
            r2.encode(r3)
            return
    }

    public final void encode(androidx.compose.ui.text.SpanStyle r5) {
            r4 = this;
            long r0 = r5.m5734getColor0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r2 = r2.m3876getUnspecified0d7_KjU()
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r0, r2)
            if (r0 != 0) goto L1b
            r0 = 1
            r4.encode(r0)
            long r0 = r5.m5734getColor0d7_KjU()
            r4.m5535encode8_81llA(r0)
        L1b:
            long r0 = r5.m5735getFontSizeXSAIIZE()
            androidx.compose.ui.unit.TextUnit$Companion r2 = androidx.compose.ui.unit.TextUnit.Companion
            long r2 = r2.m6503getUnspecifiedXSAIIZE()
            boolean r0 = androidx.compose.ui.unit.TextUnit.m6489equalsimpl0(r0, r2)
            if (r0 != 0) goto L36
            r0 = 2
            r4.encode(r0)
            long r0 = r5.m5735getFontSizeXSAIIZE()
            r4.m5532encodeR2X_6o(r0)
        L36:
            androidx.compose.ui.text.font.FontWeight r0 = r5.getFontWeight()
            if (r0 == 0) goto L43
            r1 = 3
            r4.encode(r1)
            r4.encode(r0)
        L43:
            androidx.compose.ui.text.font.FontStyle r0 = r5.m5736getFontStyle4Lr2A7w()
            if (r0 == 0) goto L54
            int r0 = r0.m5897unboximpl()
            r1 = 4
            r4.encode(r1)
            r4.m5537encodenzbMABs(r0)
        L54:
            androidx.compose.ui.text.font.FontSynthesis r0 = r5.m5737getFontSynthesisZQGJjVo()
            if (r0 == 0) goto L65
            int r0 = r0.m5910unboximpl()
            r1 = 5
            r4.encode(r1)
            r4.m5534encode6p3vJLY(r0)
        L65:
            java.lang.String r0 = r5.getFontFeatureSettings()
            if (r0 == 0) goto L72
            r1 = 6
            r4.encode(r1)
            r4.encode(r0)
        L72:
            long r0 = r5.m5738getLetterSpacingXSAIIZE()
            androidx.compose.ui.unit.TextUnit$Companion r2 = androidx.compose.ui.unit.TextUnit.Companion
            long r2 = r2.m6503getUnspecifiedXSAIIZE()
            boolean r0 = androidx.compose.ui.unit.TextUnit.m6489equalsimpl0(r0, r2)
            if (r0 != 0) goto L8d
            r0 = 7
            r4.encode(r0)
            long r0 = r5.m5738getLetterSpacingXSAIIZE()
            r4.m5532encodeR2X_6o(r0)
        L8d:
            androidx.compose.ui.text.style.BaselineShift r0 = r5.m5733getBaselineShift5SSeXJ0()
            if (r0 == 0) goto L9f
            float r0 = r0.m6078unboximpl()
            r1 = 8
            r4.encode(r1)
            r4.m5533encode4Dl_Bck(r0)
        L9f:
            androidx.compose.ui.text.style.TextGeometricTransform r0 = r5.getTextGeometricTransform()
            if (r0 == 0) goto Lad
            r1 = 9
            r4.encode(r1)
            r4.encode(r0)
        Lad:
            long r0 = r5.m5732getBackground0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r2 = r2.m3876getUnspecified0d7_KjU()
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r0, r2)
            if (r0 != 0) goto Lc9
            r0 = 10
            r4.encode(r0)
            long r0 = r5.m5732getBackground0d7_KjU()
            r4.m5535encode8_81llA(r0)
        Lc9:
            androidx.compose.ui.text.style.TextDecoration r0 = r5.getTextDecoration()
            if (r0 == 0) goto Ld7
            r1 = 11
            r4.encode(r1)
            r4.encode(r0)
        Ld7:
            androidx.compose.ui.graphics.Shadow r5 = r5.getShadow()
            if (r5 == 0) goto Le5
            r0 = 12
            r4.encode(r0)
            r4.encode(r5)
        Le5:
            return
    }

    public final void encode(androidx.compose.ui.text.font.FontWeight r1) {
            r0 = this;
            int r1 = r1.getWeight()
            r0.encode(r1)
            return
    }

    public final void encode(androidx.compose.ui.text.style.TextDecoration r1) {
            r0 = this;
            int r1 = r1.getMask()
            r0.encode(r1)
            return
    }

    public final void encode(androidx.compose.ui.text.style.TextGeometricTransform r2) {
            r1 = this;
            float r0 = r2.getScaleX()
            r1.encode(r0)
            float r2 = r2.getSkewX()
            r1.encode(r2)
            return
    }

    public final void encode(java.lang.String r2) {
            r1 = this;
            android.os.Parcel r0 = r1.parcel
            r0.writeString(r2)
            return
    }

    /* renamed from: encode--R2X_6o  reason: not valid java name */
    public final void m5532encodeR2X_6o(long r7) {
            r6 = this;
            long r0 = androidx.compose.ui.unit.TextUnit.m6491getTypeUIouoOA(r7)
            androidx.compose.ui.unit.TextUnitType$Companion r2 = androidx.compose.ui.unit.TextUnitType.Companion
            long r2 = r2.m6526getUnspecifiedUIouoOA()
            boolean r2 = androidx.compose.ui.unit.TextUnitType.m6520equalsimpl0(r0, r2)
            r3 = 0
            if (r2 == 0) goto L12
            goto L2d
        L12:
            androidx.compose.ui.unit.TextUnitType$Companion r2 = androidx.compose.ui.unit.TextUnitType.Companion
            long r4 = r2.m6525getSpUIouoOA()
            boolean r2 = androidx.compose.ui.unit.TextUnitType.m6520equalsimpl0(r0, r4)
            if (r2 == 0) goto L20
            r3 = 1
            goto L2d
        L20:
            androidx.compose.ui.unit.TextUnitType$Companion r2 = androidx.compose.ui.unit.TextUnitType.Companion
            long r4 = r2.m6524getEmUIouoOA()
            boolean r0 = androidx.compose.ui.unit.TextUnitType.m6520equalsimpl0(r0, r4)
            if (r0 == 0) goto L2d
            r3 = 2
        L2d:
            r6.encode(r3)
            long r0 = androidx.compose.ui.unit.TextUnit.m6491getTypeUIouoOA(r7)
            androidx.compose.ui.unit.TextUnitType$Companion r2 = androidx.compose.ui.unit.TextUnitType.Companion
            long r2 = r2.m6526getUnspecifiedUIouoOA()
            boolean r0 = androidx.compose.ui.unit.TextUnitType.m6520equalsimpl0(r0, r2)
            if (r0 != 0) goto L47
            float r7 = androidx.compose.ui.unit.TextUnit.m6492getValueimpl(r7)
            r6.encode(r7)
        L47:
            return
    }

    /* renamed from: encode-4Dl_Bck  reason: not valid java name */
    public final void m5533encode4Dl_Bck(float r1) {
            r0 = this;
            r0.encode(r1)
            return
    }

    /* renamed from: encode-6p3vJLY  reason: not valid java name */
    public final void m5534encode6p3vJLY(int r3) {
            r2 = this;
            androidx.compose.ui.text.font.FontSynthesis$Companion r0 = androidx.compose.ui.text.font.FontSynthesis.Companion
            int r0 = r0.m5912getNoneGVVA2EU()
            boolean r0 = androidx.compose.ui.text.font.FontSynthesis.m5905equalsimpl0(r3, r0)
            r1 = 0
            if (r0 == 0) goto Le
            goto L37
        Le:
            androidx.compose.ui.text.font.FontSynthesis$Companion r0 = androidx.compose.ui.text.font.FontSynthesis.Companion
            int r0 = r0.m5911getAllGVVA2EU()
            boolean r0 = androidx.compose.ui.text.font.FontSynthesis.m5905equalsimpl0(r3, r0)
            if (r0 == 0) goto L1c
            r1 = 1
            goto L37
        L1c:
            androidx.compose.ui.text.font.FontSynthesis$Companion r0 = androidx.compose.ui.text.font.FontSynthesis.Companion
            int r0 = r0.m5914getWeightGVVA2EU()
            boolean r0 = androidx.compose.ui.text.font.FontSynthesis.m5905equalsimpl0(r3, r0)
            if (r0 == 0) goto L2a
            r1 = 2
            goto L37
        L2a:
            androidx.compose.ui.text.font.FontSynthesis$Companion r0 = androidx.compose.ui.text.font.FontSynthesis.Companion
            int r0 = r0.m5913getStyleGVVA2EU()
            boolean r3 = androidx.compose.ui.text.font.FontSynthesis.m5905equalsimpl0(r3, r0)
            if (r3 == 0) goto L37
            r1 = 3
        L37:
            r2.encode(r1)
            return
    }

    /* renamed from: encode-8_81llA  reason: not valid java name */
    public final void m5535encode8_81llA(long r1) {
            r0 = this;
            r0.m5536encodeVKZWuLQ(r1)
            return
    }

    /* renamed from: encode-VKZWuLQ  reason: not valid java name */
    public final void m5536encodeVKZWuLQ(long r2) {
            r1 = this;
            android.os.Parcel r0 = r1.parcel
            r0.writeLong(r2)
            return
    }

    /* renamed from: encode-nzbMABs  reason: not valid java name */
    public final void m5537encodenzbMABs(int r3) {
            r2 = this;
            androidx.compose.ui.text.font.FontStyle$Companion r0 = androidx.compose.ui.text.font.FontStyle.Companion
            int r0 = r0.m5901getNormal_LCdwA()
            boolean r0 = androidx.compose.ui.text.font.FontStyle.m5894equalsimpl0(r3, r0)
            r1 = 0
            if (r0 == 0) goto Le
            goto L1b
        Le:
            androidx.compose.ui.text.font.FontStyle$Companion r0 = androidx.compose.ui.text.font.FontStyle.Companion
            int r0 = r0.m5900getItalic_LCdwA()
            boolean r3 = androidx.compose.ui.text.font.FontStyle.m5894equalsimpl0(r3, r0)
            if (r3 == 0) goto L1b
            r1 = 1
        L1b:
            r2.encode(r1)
            return
    }

    public final java.lang.String encodedString() {
            r2 = this;
            android.os.Parcel r0 = r2.parcel
            byte[] r0 = r0.marshall()
            r1 = 0
            java.lang.String r0 = android.util.Base64.encodeToString(r0, r1)
            return r0
    }

    public final void reset() {
            r1 = this;
            android.os.Parcel r0 = r1.parcel
            r0.recycle()
            android.os.Parcel r0 = android.os.Parcel.obtain()
            r1.parcel = r0
            return
    }
}
