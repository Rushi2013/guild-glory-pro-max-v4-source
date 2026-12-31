package androidx.compose.ui.text;
/* compiled from: AndroidParagraph.android.kt */
@kotlin.Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\u0002\u001a\u001a\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001a\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\n\u001a\u001a\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\n\u001a\u001a\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0015H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\n\u001a\u001a\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0019H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\n\u001a\f\u0010\u001b\u001a\u00020\u001c*\u00020\u001cH\u0002\u001a\u0014\u0010\u001d\u001a\u00020\u0006*\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0006H\u0002\u001a\u0016\u0010 \u001a\u00020\u0006*\u00020!H\u0002ø\u0001\u0000¢\u0006\u0004\b\"\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006#"}, d2 = {"shouldAttachIndentationFixSpan", "", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "ellipsis", "toLayoutAlign", "", "align", "Landroidx/compose/ui/text/style/TextAlign;", "toLayoutAlign-aXe7zB0", "(I)I", "toLayoutBreakStrategy", "breakStrategy", "Landroidx/compose/ui/text/style/LineBreak$Strategy;", "toLayoutBreakStrategy-xImikfE", "toLayoutHyphenationFrequency", "hyphens", "Landroidx/compose/ui/text/style/Hyphens;", "toLayoutHyphenationFrequency--3fSNIE", "toLayoutLineBreakStyle", "lineBreakStrictness", "Landroidx/compose/ui/text/style/LineBreak$Strictness;", "toLayoutLineBreakStyle-hpcqdu8", "toLayoutLineBreakWordStyle", "lineBreakWordStyle", "Landroidx/compose/ui/text/style/LineBreak$WordBreak;", "toLayoutLineBreakWordStyle-wPN0Rpw", "attachIndentationFixSpan", "", "numberOfLinesThatFitMaxHeight", "Landroidx/compose/ui/text/android/TextLayout;", "maxHeight", "toLayoutTextGranularity", "Landroidx/compose/ui/text/TextGranularity;", "toLayoutTextGranularity-duNsdkg", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidParagraph_androidKt {
    public static final /* synthetic */ java.lang.CharSequence access$attachIndentationFixSpan(java.lang.CharSequence r0) {
            java.lang.CharSequence r0 = attachIndentationFixSpan(r0)
            return r0
    }

    public static final /* synthetic */ int access$numberOfLinesThatFitMaxHeight(androidx.compose.ui.text.android.TextLayout r0, int r1) {
            int r0 = numberOfLinesThatFitMaxHeight(r0, r1)
            return r0
    }

    public static final /* synthetic */ boolean access$shouldAttachIndentationFixSpan(androidx.compose.ui.text.TextStyle r0, boolean r1) {
            boolean r0 = shouldAttachIndentationFixSpan(r0, r1)
            return r0
    }

    /* renamed from: access$toLayoutAlign-aXe7zB0  reason: not valid java name */
    public static final /* synthetic */ int m5623access$toLayoutAlignaXe7zB0(int r0) {
            int r0 = m5629toLayoutAlignaXe7zB0(r0)
            return r0
    }

    /* renamed from: access$toLayoutBreakStrategy-xImikfE  reason: not valid java name */
    public static final /* synthetic */ int m5624access$toLayoutBreakStrategyxImikfE(int r0) {
            int r0 = m5630toLayoutBreakStrategyxImikfE(r0)
            return r0
    }

    /* renamed from: access$toLayoutHyphenationFrequency--3fSNIE  reason: not valid java name */
    public static final /* synthetic */ int m5625access$toLayoutHyphenationFrequency3fSNIE(int r0) {
            int r0 = m5631toLayoutHyphenationFrequency3fSNIE(r0)
            return r0
    }

    /* renamed from: access$toLayoutLineBreakStyle-hpcqdu8  reason: not valid java name */
    public static final /* synthetic */ int m5626access$toLayoutLineBreakStylehpcqdu8(int r0) {
            int r0 = m5632toLayoutLineBreakStylehpcqdu8(r0)
            return r0
    }

    /* renamed from: access$toLayoutLineBreakWordStyle-wPN0Rpw  reason: not valid java name */
    public static final /* synthetic */ int m5627access$toLayoutLineBreakWordStylewPN0Rpw(int r0) {
            int r0 = m5633toLayoutLineBreakWordStylewPN0Rpw(r0)
            return r0
    }

    /* renamed from: access$toLayoutTextGranularity-duNsdkg  reason: not valid java name */
    public static final /* synthetic */ int m5628access$toLayoutTextGranularityduNsdkg(int r0) {
            int r0 = m5634toLayoutTextGranularityduNsdkg(r0)
            return r0
    }

    private static final java.lang.CharSequence attachIndentationFixSpan(java.lang.CharSequence r3) {
            int r0 = r3.length()
            if (r0 != 0) goto L7
            return r3
        L7:
            boolean r0 = r3 instanceof android.text.Spannable
            if (r0 == 0) goto Le
            android.text.Spannable r3 = (android.text.Spannable) r3
            goto L16
        Le:
            android.text.SpannableString r0 = new android.text.SpannableString
            r0.<init>(r3)
            r3 = r0
            android.text.Spannable r3 = (android.text.Spannable) r3
        L16:
            androidx.compose.ui.text.android.style.IndentationFixSpan r0 = new androidx.compose.ui.text.android.style.IndentationFixSpan
            r0.<init>()
            int r1 = r3.length()
            int r1 = r1 + (-1)
            int r2 = r3.length()
            int r2 = r2 + (-1)
            androidx.compose.ui.text.platform.extensions.SpannableExtensions_androidKt.setSpan(r3, r0, r1, r2)
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            return r3
    }

    private static final int numberOfLinesThatFitMaxHeight(androidx.compose.ui.text.android.TextLayout r4, int r5) {
            int r0 = r4.getLineCount()
            r1 = 0
        L5:
            if (r1 >= r0) goto L14
            float r2 = r4.getLineBottom(r1)
            float r3 = (float) r5
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 <= 0) goto L11
            return r1
        L11:
            int r1 = r1 + 1
            goto L5
        L14:
            int r4 = r4.getLineCount()
            return r4
    }

    private static final boolean shouldAttachIndentationFixSpan(androidx.compose.ui.text.TextStyle r5, boolean r6) {
            r0 = 0
            if (r6 == 0) goto L52
            long r1 = r5.m5820getLetterSpacingXSAIIZE()
            long r3 = androidx.compose.ui.unit.TextUnitKt.getSp(r0)
            boolean r6 = androidx.compose.ui.unit.TextUnit.m6489equalsimpl0(r1, r3)
            if (r6 != 0) goto L52
            long r1 = r5.m5820getLetterSpacingXSAIIZE()
            androidx.compose.ui.unit.TextUnit$Companion r6 = androidx.compose.ui.unit.TextUnit.Companion
            long r3 = r6.m6503getUnspecifiedXSAIIZE()
            boolean r6 = androidx.compose.ui.unit.TextUnit.m6489equalsimpl0(r1, r3)
            if (r6 != 0) goto L52
            int r6 = r5.m5825getTextAligne0LSkKk()
            androidx.compose.ui.text.style.TextAlign$Companion r1 = androidx.compose.ui.text.style.TextAlign.Companion
            int r1 = r1.m6194getUnspecifiede0LSkKk()
            boolean r6 = androidx.compose.ui.text.style.TextAlign.m6184equalsimpl0(r6, r1)
            if (r6 != 0) goto L52
            int r6 = r5.m5825getTextAligne0LSkKk()
            androidx.compose.ui.text.style.TextAlign$Companion r1 = androidx.compose.ui.text.style.TextAlign.Companion
            int r1 = r1.m6193getStarte0LSkKk()
            boolean r6 = androidx.compose.ui.text.style.TextAlign.m6184equalsimpl0(r6, r1)
            if (r6 != 0) goto L52
            int r5 = r5.m5825getTextAligne0LSkKk()
            androidx.compose.ui.text.style.TextAlign$Companion r6 = androidx.compose.ui.text.style.TextAlign.Companion
            int r6 = r6.m6190getJustifye0LSkKk()
            boolean r5 = androidx.compose.ui.text.style.TextAlign.m6184equalsimpl0(r5, r6)
            if (r5 != 0) goto L52
            r0 = 1
        L52:
            return r0
    }

    /* renamed from: toLayoutAlign-aXe7zB0  reason: not valid java name */
    private static final int m5629toLayoutAlignaXe7zB0(int r2) {
            androidx.compose.ui.text.style.TextAlign$Companion r0 = androidx.compose.ui.text.style.TextAlign.Companion
            int r0 = r0.m6191getLefte0LSkKk()
            boolean r0 = androidx.compose.ui.text.style.TextAlign.m6184equalsimpl0(r2, r0)
            if (r0 == 0) goto Le
            r2 = 3
            goto L46
        Le:
            androidx.compose.ui.text.style.TextAlign$Companion r0 = androidx.compose.ui.text.style.TextAlign.Companion
            int r0 = r0.m6192getRighte0LSkKk()
            boolean r0 = androidx.compose.ui.text.style.TextAlign.m6184equalsimpl0(r2, r0)
            if (r0 == 0) goto L1c
            r2 = 4
            goto L46
        L1c:
            androidx.compose.ui.text.style.TextAlign$Companion r0 = androidx.compose.ui.text.style.TextAlign.Companion
            int r0 = r0.m6188getCentere0LSkKk()
            boolean r0 = androidx.compose.ui.text.style.TextAlign.m6184equalsimpl0(r2, r0)
            if (r0 == 0) goto L2a
            r2 = 2
            goto L46
        L2a:
            androidx.compose.ui.text.style.TextAlign$Companion r0 = androidx.compose.ui.text.style.TextAlign.Companion
            int r0 = r0.m6193getStarte0LSkKk()
            boolean r0 = androidx.compose.ui.text.style.TextAlign.m6184equalsimpl0(r2, r0)
            r1 = 0
            if (r0 == 0) goto L39
        L37:
            r2 = r1
            goto L46
        L39:
            androidx.compose.ui.text.style.TextAlign$Companion r0 = androidx.compose.ui.text.style.TextAlign.Companion
            int r0 = r0.m6189getEnde0LSkKk()
            boolean r2 = androidx.compose.ui.text.style.TextAlign.m6184equalsimpl0(r2, r0)
            if (r2 == 0) goto L37
            r2 = 1
        L46:
            return r2
    }

    /* renamed from: toLayoutBreakStrategy-xImikfE  reason: not valid java name */
    private static final int m5630toLayoutBreakStrategyxImikfE(int r2) {
            androidx.compose.ui.text.style.LineBreak$Strategy$Companion r0 = androidx.compose.ui.text.style.LineBreak.Strategy.Companion
            int r0 = r0.m6131getSimplefcGXIks()
            boolean r0 = androidx.compose.ui.text.style.LineBreak.Strategy.m6125equalsimpl0(r2, r0)
            r1 = 0
            if (r0 == 0) goto Le
            goto L29
        Le:
            androidx.compose.ui.text.style.LineBreak$Strategy$Companion r0 = androidx.compose.ui.text.style.LineBreak.Strategy.Companion
            int r0 = r0.m6130getHighQualityfcGXIks()
            boolean r0 = androidx.compose.ui.text.style.LineBreak.Strategy.m6125equalsimpl0(r2, r0)
            if (r0 == 0) goto L1c
            r1 = 1
            goto L29
        L1c:
            androidx.compose.ui.text.style.LineBreak$Strategy$Companion r0 = androidx.compose.ui.text.style.LineBreak.Strategy.Companion
            int r0 = r0.m6129getBalancedfcGXIks()
            boolean r2 = androidx.compose.ui.text.style.LineBreak.Strategy.m6125equalsimpl0(r2, r0)
            if (r2 == 0) goto L29
            r1 = 2
        L29:
            return r1
    }

    /* renamed from: toLayoutHyphenationFrequency--3fSNIE  reason: not valid java name */
    private static final int m5631toLayoutHyphenationFrequency3fSNIE(int r1) {
            androidx.compose.ui.text.style.Hyphens$Companion r0 = androidx.compose.ui.text.style.Hyphens.Companion
            int r0 = r0.m6098getAutovmbZdU8()
            boolean r0 = androidx.compose.ui.text.style.Hyphens.m6094equalsimpl0(r1, r0)
            if (r0 == 0) goto L16
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 32
            if (r1 > r0) goto L14
            r1 = 2
            goto L20
        L14:
            r1 = 4
            goto L20
        L16:
            androidx.compose.ui.text.style.Hyphens$Companion r0 = androidx.compose.ui.text.style.Hyphens.Companion
            int r0 = r0.m6099getNonevmbZdU8()
            androidx.compose.ui.text.style.Hyphens.m6094equalsimpl0(r1, r0)
            r1 = 0
        L20:
            return r1
    }

    /* renamed from: toLayoutLineBreakStyle-hpcqdu8  reason: not valid java name */
    private static final int m5632toLayoutLineBreakStylehpcqdu8(int r2) {
            androidx.compose.ui.text.style.LineBreak$Strictness$Companion r0 = androidx.compose.ui.text.style.LineBreak.Strictness.Companion
            int r0 = r0.m6140getDefaultusljTpc()
            boolean r0 = androidx.compose.ui.text.style.LineBreak.Strictness.m6136equalsimpl0(r2, r0)
            r1 = 0
            if (r0 == 0) goto Le
            goto L37
        Le:
            androidx.compose.ui.text.style.LineBreak$Strictness$Companion r0 = androidx.compose.ui.text.style.LineBreak.Strictness.Companion
            int r0 = r0.m6141getLooseusljTpc()
            boolean r0 = androidx.compose.ui.text.style.LineBreak.Strictness.m6136equalsimpl0(r2, r0)
            if (r0 == 0) goto L1c
            r1 = 1
            goto L37
        L1c:
            androidx.compose.ui.text.style.LineBreak$Strictness$Companion r0 = androidx.compose.ui.text.style.LineBreak.Strictness.Companion
            int r0 = r0.m6142getNormalusljTpc()
            boolean r0 = androidx.compose.ui.text.style.LineBreak.Strictness.m6136equalsimpl0(r2, r0)
            if (r0 == 0) goto L2a
            r1 = 2
            goto L37
        L2a:
            androidx.compose.ui.text.style.LineBreak$Strictness$Companion r0 = androidx.compose.ui.text.style.LineBreak.Strictness.Companion
            int r0 = r0.m6143getStrictusljTpc()
            boolean r2 = androidx.compose.ui.text.style.LineBreak.Strictness.m6136equalsimpl0(r2, r0)
            if (r2 == 0) goto L37
            r1 = 3
        L37:
            return r1
    }

    /* renamed from: toLayoutLineBreakWordStyle-wPN0Rpw  reason: not valid java name */
    private static final int m5633toLayoutLineBreakWordStylewPN0Rpw(int r2) {
            androidx.compose.ui.text.style.LineBreak$WordBreak$Companion r0 = androidx.compose.ui.text.style.LineBreak.WordBreak.Companion
            int r0 = r0.m6152getDefaultjp8hJ3c()
            boolean r0 = androidx.compose.ui.text.style.LineBreak.WordBreak.m6148equalsimpl0(r2, r0)
            r1 = 0
            if (r0 == 0) goto Le
            goto L1b
        Le:
            androidx.compose.ui.text.style.LineBreak$WordBreak$Companion r0 = androidx.compose.ui.text.style.LineBreak.WordBreak.Companion
            int r0 = r0.m6153getPhrasejp8hJ3c()
            boolean r2 = androidx.compose.ui.text.style.LineBreak.WordBreak.m6148equalsimpl0(r2, r0)
            if (r2 == 0) goto L1b
            r1 = 1
        L1b:
            return r1
    }

    /* renamed from: toLayoutTextGranularity-duNsdkg  reason: not valid java name */
    private static final int m5634toLayoutTextGranularityduNsdkg(int r2) {
            androidx.compose.ui.text.TextGranularity$Companion r0 = androidx.compose.ui.text.TextGranularity.Companion
            int r0 = r0.m5748getCharacterDRrd7Zo()
            boolean r0 = androidx.compose.ui.text.TextGranularity.m5744equalsimpl0(r2, r0)
            r1 = 0
            if (r0 == 0) goto Le
            goto L1b
        Le:
            androidx.compose.ui.text.TextGranularity$Companion r0 = androidx.compose.ui.text.TextGranularity.Companion
            int r0 = r0.m5749getWordDRrd7Zo()
            boolean r2 = androidx.compose.ui.text.TextGranularity.m5744equalsimpl0(r2, r0)
            if (r2 == 0) goto L1b
            r1 = 1
        L1b:
            return r1
    }
}
