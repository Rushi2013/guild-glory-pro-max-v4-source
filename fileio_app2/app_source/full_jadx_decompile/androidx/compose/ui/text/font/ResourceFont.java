package androidx.compose.ui.text.font;
/* compiled from: Font.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B7\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0003\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ.\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJD\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\b\u001a\u00020\tH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0096\u0002J\b\u0010!\u001a\u00020\u0003H\u0016J\b\u0010\"\u001a\u00020#H\u0016R$\u0010\n\u001a\u00020\u000b8WX\u0097\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u0011\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u001c\u0010\u0006\u001a\u00020\u0007X\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\b\u001a\u00020\t8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006$"}, d2 = {"Landroidx/compose/ui/text/font/ResourceFont;", "Landroidx/compose/ui/text/font/Font;", "resId", "", "weight", "Landroidx/compose/ui/text/font/FontWeight;", "style", "Landroidx/compose/ui/text/font/FontStyle;", "variationSettings", "Landroidx/compose/ui/text/font/FontVariation$Settings;", "loadingStrategy", "Landroidx/compose/ui/text/font/FontLoadingStrategy;", "(ILandroidx/compose/ui/text/font/FontWeight;ILandroidx/compose/ui/text/font/FontVariation$Settings;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "getLoadingStrategy-PKNRLFQ$annotations", "()V", "getLoadingStrategy-PKNRLFQ", "()I", "I", "getResId", "getStyle-_-LCdwA", "getVariationSettings", "()Landroidx/compose/ui/text/font/FontVariation$Settings;", "getWeight", "()Landroidx/compose/ui/text/font/FontWeight;", "copy", "copy-RetOiIg", "(ILandroidx/compose/ui/text/font/FontWeight;I)Landroidx/compose/ui/text/font/ResourceFont;", "copy-F3nL8kk", "(ILandroidx/compose/ui/text/font/FontWeight;IILandroidx/compose/ui/text/font/FontVariation$Settings;)Landroidx/compose/ui/text/font/ResourceFont;", "equals", "", "other", "", "hashCode", "toString", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ResourceFont implements androidx.compose.ui.text.font.Font {
    public static final int $stable = 0;
    private final int loadingStrategy;
    private final int resId;
    private final int style;
    private final androidx.compose.ui.text.font.FontVariation.Settings variationSettings;
    private final androidx.compose.ui.text.font.FontWeight weight;

    static {
            return
    }

    private ResourceFont(int r1, androidx.compose.ui.text.font.FontWeight r2, int r3, androidx.compose.ui.text.font.FontVariation.Settings r4, int r5) {
            r0 = this;
            r0.<init>()
            r0.resId = r1
            r0.weight = r2
            r0.style = r3
            r0.variationSettings = r4
            r0.loadingStrategy = r5
            return
    }

    public /* synthetic */ ResourceFont(int r8, androidx.compose.ui.text.font.FontWeight r9, int r10, androidx.compose.ui.text.font.FontVariation.Settings r11, int r12, int r13, kotlin.jvm.internal.DefaultConstructorMarker r14) {
            r7 = this;
            r14 = r13 & 2
            if (r14 == 0) goto La
            androidx.compose.ui.text.font.FontWeight$Companion r9 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r9 = r9.getNormal()
        La:
            r2 = r9
            r9 = r13 & 4
            if (r9 == 0) goto L15
            androidx.compose.ui.text.font.FontStyle$Companion r9 = androidx.compose.ui.text.font.FontStyle.Companion
            int r10 = r9.m5901getNormal_LCdwA()
        L15:
            r3 = r10
            r9 = r13 & 8
            if (r9 == 0) goto L23
            androidx.compose.ui.text.font.FontVariation r9 = androidx.compose.ui.text.font.FontVariation.INSTANCE
            r10 = 0
            androidx.compose.ui.text.font.FontVariation$Setting[] r10 = new androidx.compose.ui.text.font.FontVariation.Setting[r10]
            androidx.compose.ui.text.font.FontVariation$Settings r11 = r9.m5916Settings6EWAqTQ(r2, r3, r10)
        L23:
            r4 = r11
            r9 = r13 & 16
            if (r9 == 0) goto L2e
            androidx.compose.ui.text.font.FontLoadingStrategy$Companion r9 = androidx.compose.ui.text.font.FontLoadingStrategy.Companion
            int r12 = r9.m5885getAsyncPKNRLFQ()
        L2e:
            r5 = r12
            r6 = 0
            r0 = r7
            r1 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public /* synthetic */ ResourceFont(int r1, androidx.compose.ui.text.font.FontWeight r2, int r3, androidx.compose.ui.text.font.FontVariation.Settings r4, int r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    /* renamed from: copy-F3nL8kk$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.font.ResourceFont m5930copyF3nL8kk$default(androidx.compose.ui.text.font.ResourceFont r3, int r4, androidx.compose.ui.text.font.FontWeight r5, int r6, int r7, androidx.compose.ui.text.font.FontVariation.Settings r8, int r9, java.lang.Object r10) {
            r10 = r9 & 1
            if (r10 == 0) goto L6
            int r4 = r3.resId
        L6:
            r10 = r9 & 2
            if (r10 == 0) goto Le
            androidx.compose.ui.text.font.FontWeight r5 = r3.getWeight()
        Le:
            r10 = r5
            r5 = r9 & 4
            if (r5 == 0) goto L17
            int r6 = r3.mo5849getStyle_LCdwA()
        L17:
            r0 = r6
            r5 = r9 & 8
            if (r5 == 0) goto L20
            int r7 = r3.mo5841getLoadingStrategyPKNRLFQ()
        L20:
            r1 = r7
            r5 = r9 & 16
            if (r5 == 0) goto L27
            androidx.compose.ui.text.font.FontVariation$Settings r8 = r3.variationSettings
        L27:
            r2 = r8
            r5 = r3
            r6 = r4
            r7 = r10
            r8 = r0
            r9 = r1
            r10 = r2
            androidx.compose.ui.text.font.ResourceFont r3 = r5.m5933copyF3nL8kk(r6, r7, r8, r9, r10)
            return r3
    }

    /* renamed from: copy-RetOiIg$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.font.ResourceFont m5931copyRetOiIg$default(androidx.compose.ui.text.font.ResourceFont r0, int r1, androidx.compose.ui.text.font.FontWeight r2, int r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L6
            int r1 = r0.resId
        L6:
            r5 = r4 & 2
            if (r5 == 0) goto Le
            androidx.compose.ui.text.font.FontWeight r2 = r0.getWeight()
        Le:
            r4 = r4 & 4
            if (r4 == 0) goto L16
            int r3 = r0.mo5849getStyle_LCdwA()
        L16:
            androidx.compose.ui.text.font.ResourceFont r0 = r0.m5934copyRetOiIg(r1, r2, r3)
            return r0
    }

    /* renamed from: getLoadingStrategy-PKNRLFQ$annotations  reason: not valid java name */
    public static /* synthetic */ void m5932getLoadingStrategyPKNRLFQ$annotations() {
            return
    }

    /* renamed from: copy-F3nL8kk  reason: not valid java name */
    public final androidx.compose.ui.text.font.ResourceFont m5933copyF3nL8kk(int r9, androidx.compose.ui.text.font.FontWeight r10, int r11, int r12, androidx.compose.ui.text.font.FontVariation.Settings r13) {
            r8 = this;
            androidx.compose.ui.text.font.ResourceFont r7 = new androidx.compose.ui.text.font.ResourceFont
            r6 = 0
            r0 = r7
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r13
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r7
    }

    /* renamed from: copy-RetOiIg  reason: not valid java name */
    public final androidx.compose.ui.text.font.ResourceFont m5934copyRetOiIg(int r9, androidx.compose.ui.text.font.FontWeight r10, int r11) {
            r8 = this;
            int r4 = r8.mo5841getLoadingStrategyPKNRLFQ()
            r6 = 16
            r7 = 0
            r5 = 0
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            androidx.compose.ui.text.font.ResourceFont r9 = m5930copyF3nL8kk$default(r0, r1, r2, r3, r4, r5, r6, r7)
            return r9
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.text.font.ResourceFont
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            int r1 = r4.resId
            androidx.compose.ui.text.font.ResourceFont r5 = (androidx.compose.ui.text.font.ResourceFont) r5
            int r3 = r5.resId
            if (r1 == r3) goto L13
            return r2
        L13:
            androidx.compose.ui.text.font.FontWeight r1 = r4.getWeight()
            androidx.compose.ui.text.font.FontWeight r3 = r5.getWeight()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            int r1 = r4.mo5849getStyle_LCdwA()
            int r3 = r5.mo5849getStyle_LCdwA()
            boolean r1 = androidx.compose.ui.text.font.FontStyle.m5894equalsimpl0(r1, r3)
            if (r1 != 0) goto L31
            return r2
        L31:
            androidx.compose.ui.text.font.FontVariation$Settings r1 = r4.variationSettings
            androidx.compose.ui.text.font.FontVariation$Settings r3 = r5.variationSettings
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L3c
            return r2
        L3c:
            int r1 = r4.mo5841getLoadingStrategyPKNRLFQ()
            int r5 = r5.mo5841getLoadingStrategyPKNRLFQ()
            boolean r5 = androidx.compose.ui.text.font.FontLoadingStrategy.m5881equalsimpl0(r1, r5)
            if (r5 != 0) goto L4b
            return r2
        L4b:
            return r0
    }

    @Override // androidx.compose.ui.text.font.Font
    /* renamed from: getLoadingStrategy-PKNRLFQ */
    public int mo5841getLoadingStrategyPKNRLFQ() {
            r1 = this;
            int r0 = r1.loadingStrategy
            return r0
    }

    public final int getResId() {
            r1 = this;
            int r0 = r1.resId
            return r0
    }

    @Override // androidx.compose.ui.text.font.Font
    /* renamed from: getStyle-_-LCdwA */
    public int mo5849getStyle_LCdwA() {
            r1 = this;
            int r0 = r1.style
            return r0
    }

    public final androidx.compose.ui.text.font.FontVariation.Settings getVariationSettings() {
            r1 = this;
            androidx.compose.ui.text.font.FontVariation$Settings r0 = r1.variationSettings
            return r0
    }

    @Override // androidx.compose.ui.text.font.Font
    public androidx.compose.ui.text.font.FontWeight getWeight() {
            r1 = this;
            androidx.compose.ui.text.font.FontWeight r0 = r1.weight
            return r0
    }

    public int hashCode() {
            r2 = this;
            int r0 = r2.resId
            int r0 = r0 * 31
            androidx.compose.ui.text.font.FontWeight r1 = r2.getWeight()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.mo5849getStyle_LCdwA()
            int r1 = androidx.compose.ui.text.font.FontStyle.m5895hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.mo5841getLoadingStrategyPKNRLFQ()
            int r1 = androidx.compose.ui.text.font.FontLoadingStrategy.m5882hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.font.FontVariation$Settings r1 = r2.variationSettings
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ResourceFont(resId="
            r0.<init>(r1)
            int r1 = r2.resId
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", weight="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.text.font.FontWeight r1 = r2.getWeight()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", style="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.mo5849getStyle_LCdwA()
            java.lang.String r1 = androidx.compose.ui.text.font.FontStyle.m5896toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", loadingStrategy="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.mo5841getLoadingStrategyPKNRLFQ()
            java.lang.String r1 = androidx.compose.ui.text.font.FontLoadingStrategy.m5883toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
