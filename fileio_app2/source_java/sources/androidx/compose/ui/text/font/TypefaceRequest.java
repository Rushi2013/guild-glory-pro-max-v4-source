package androidx.compose.ui.text.font;
/* compiled from: FontFamilyResolver.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u0016\u0010\u0018\u001a\u00020\u0007HÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u000fJ\u0016\u0010\u001a\u001a\u00020\tHÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u000fJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÆ\u0003JI\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0001HÆ\u0001ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0006\u001a\u00020\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\b\u001a\u00020\tø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006'"}, d2 = {"Landroidx/compose/ui/text/font/TypefaceRequest;", "", "fontFamily", "Landroidx/compose/ui/text/font/FontFamily;", "fontWeight", "Landroidx/compose/ui/text/font/FontWeight;", "fontStyle", "Landroidx/compose/ui/text/font/FontStyle;", "fontSynthesis", "Landroidx/compose/ui/text/font/FontSynthesis;", "resourceLoaderCacheKey", "(Landroidx/compose/ui/text/font/FontFamily;Landroidx/compose/ui/text/font/FontWeight;IILjava/lang/Object;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getFontFamily", "()Landroidx/compose/ui/text/font/FontFamily;", "getFontStyle-_-LCdwA", "()I", "I", "getFontSynthesis-GVVA2EU", "getFontWeight", "()Landroidx/compose/ui/text/font/FontWeight;", "getResourceLoaderCacheKey", "()Ljava/lang/Object;", "component1", "component2", "component3", "component3-_-LCdwA", "component4", "component4-GVVA2EU", "component5", "copy", "copy-e1PVR60", "(Landroidx/compose/ui/text/font/FontFamily;Landroidx/compose/ui/text/font/FontWeight;IILjava/lang/Object;)Landroidx/compose/ui/text/font/TypefaceRequest;", "equals", "", "other", "hashCode", "", "toString", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TypefaceRequest {
    public static final int $stable = 8;
    private final androidx.compose.ui.text.font.FontFamily fontFamily;
    private final int fontStyle;
    private final int fontSynthesis;
    private final androidx.compose.ui.text.font.FontWeight fontWeight;
    private final java.lang.Object resourceLoaderCacheKey;

    static {
            return
    }

    private TypefaceRequest(androidx.compose.ui.text.font.FontFamily r1, androidx.compose.ui.text.font.FontWeight r2, int r3, int r4, java.lang.Object r5) {
            r0 = this;
            r0.<init>()
            r0.fontFamily = r1
            r0.fontWeight = r2
            r0.fontStyle = r3
            r0.fontSynthesis = r4
            r0.resourceLoaderCacheKey = r5
            return
    }

    public /* synthetic */ TypefaceRequest(androidx.compose.ui.text.font.FontFamily r1, androidx.compose.ui.text.font.FontWeight r2, int r3, int r4, java.lang.Object r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    /* renamed from: copy-e1PVR60$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.font.TypefaceRequest m5935copye1PVR60$default(androidx.compose.ui.text.font.TypefaceRequest r3, androidx.compose.ui.text.font.FontFamily r4, androidx.compose.ui.text.font.FontWeight r5, int r6, int r7, java.lang.Object r8, int r9, java.lang.Object r10) {
            r10 = r9 & 1
            if (r10 == 0) goto L6
            androidx.compose.ui.text.font.FontFamily r4 = r3.fontFamily
        L6:
            r10 = r9 & 2
            if (r10 == 0) goto Lc
            androidx.compose.ui.text.font.FontWeight r5 = r3.fontWeight
        Lc:
            r10 = r5
            r5 = r9 & 4
            if (r5 == 0) goto L13
            int r6 = r3.fontStyle
        L13:
            r0 = r6
            r5 = r9 & 8
            if (r5 == 0) goto L1a
            int r7 = r3.fontSynthesis
        L1a:
            r1 = r7
            r5 = r9 & 16
            if (r5 == 0) goto L21
            java.lang.Object r8 = r3.resourceLoaderCacheKey
        L21:
            r2 = r8
            r5 = r3
            r6 = r4
            r7 = r10
            r8 = r0
            r9 = r1
            r10 = r2
            androidx.compose.ui.text.font.TypefaceRequest r3 = r5.m5938copye1PVR60(r6, r7, r8, r9, r10)
            return r3
    }

    public final androidx.compose.ui.text.font.FontFamily component1() {
            r1 = this;
            androidx.compose.ui.text.font.FontFamily r0 = r1.fontFamily
            return r0
    }

    public final androidx.compose.ui.text.font.FontWeight component2() {
            r1 = this;
            androidx.compose.ui.text.font.FontWeight r0 = r1.fontWeight
            return r0
    }

    /* renamed from: component3-_-LCdwA  reason: not valid java name */
    public final int m5936component3_LCdwA() {
            r1 = this;
            int r0 = r1.fontStyle
            return r0
    }

    /* renamed from: component4-GVVA2EU  reason: not valid java name */
    public final int m5937component4GVVA2EU() {
            r1 = this;
            int r0 = r1.fontSynthesis
            return r0
    }

    public final java.lang.Object component5() {
            r1 = this;
            java.lang.Object r0 = r1.resourceLoaderCacheKey
            return r0
    }

    /* renamed from: copy-e1PVR60  reason: not valid java name */
    public final androidx.compose.ui.text.font.TypefaceRequest m5938copye1PVR60(androidx.compose.ui.text.font.FontFamily r9, androidx.compose.ui.text.font.FontWeight r10, int r11, int r12, java.lang.Object r13) {
            r8 = this;
            androidx.compose.ui.text.font.TypefaceRequest r7 = new androidx.compose.ui.text.font.TypefaceRequest
            r6 = 0
            r0 = r7
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r7
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.text.font.TypefaceRequest
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.text.font.TypefaceRequest r5 = (androidx.compose.ui.text.font.TypefaceRequest) r5
            androidx.compose.ui.text.font.FontFamily r1 = r4.fontFamily
            androidx.compose.ui.text.font.FontFamily r3 = r5.fontFamily
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            androidx.compose.ui.text.font.FontWeight r1 = r4.fontWeight
            androidx.compose.ui.text.font.FontWeight r3 = r5.fontWeight
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            int r1 = r4.fontStyle
            int r3 = r5.fontStyle
            boolean r1 = androidx.compose.ui.text.font.FontStyle.m5894equalsimpl0(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            int r1 = r4.fontSynthesis
            int r3 = r5.fontSynthesis
            boolean r1 = androidx.compose.ui.text.font.FontSynthesis.m5905equalsimpl0(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.lang.Object r1 = r4.resourceLoaderCacheKey
            java.lang.Object r5 = r5.resourceLoaderCacheKey
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L43
            return r2
        L43:
            return r0
    }

    public final androidx.compose.ui.text.font.FontFamily getFontFamily() {
            r1 = this;
            androidx.compose.ui.text.font.FontFamily r0 = r1.fontFamily
            return r0
    }

    /* renamed from: getFontStyle-_-LCdwA  reason: not valid java name */
    public final int m5939getFontStyle_LCdwA() {
            r1 = this;
            int r0 = r1.fontStyle
            return r0
    }

    /* renamed from: getFontSynthesis-GVVA2EU  reason: not valid java name */
    public final int m5940getFontSynthesisGVVA2EU() {
            r1 = this;
            int r0 = r1.fontSynthesis
            return r0
    }

    public final androidx.compose.ui.text.font.FontWeight getFontWeight() {
            r1 = this;
            androidx.compose.ui.text.font.FontWeight r0 = r1.fontWeight
            return r0
    }

    public final java.lang.Object getResourceLoaderCacheKey() {
            r1 = this;
            java.lang.Object r0 = r1.resourceLoaderCacheKey
            return r0
    }

    public int hashCode() {
            r3 = this;
            androidx.compose.ui.text.font.FontFamily r0 = r3.fontFamily
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            androidx.compose.ui.text.font.FontWeight r2 = r3.fontWeight
            int r2 = r2.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * 31
            int r2 = r3.fontStyle
            int r2 = androidx.compose.ui.text.font.FontStyle.m5895hashCodeimpl(r2)
            int r0 = r0 + r2
            int r0 = r0 * 31
            int r2 = r3.fontSynthesis
            int r2 = androidx.compose.ui.text.font.FontSynthesis.m5906hashCodeimpl(r2)
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Object r2 = r3.resourceLoaderCacheKey
            if (r2 != 0) goto L2d
            goto L31
        L2d:
            int r1 = r2.hashCode()
        L31:
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TypefaceRequest(fontFamily="
            r0.<init>(r1)
            androidx.compose.ui.text.font.FontFamily r1 = r2.fontFamily
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", fontWeight="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.text.font.FontWeight r1 = r2.fontWeight
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", fontStyle="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.fontStyle
            java.lang.String r1 = androidx.compose.ui.text.font.FontStyle.m5896toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", fontSynthesis="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.fontSynthesis
            java.lang.String r1 = androidx.compose.ui.text.font.FontSynthesis.m5909toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", resourceLoaderCacheKey="
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.Object r1 = r2.resourceLoaderCacheKey
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
