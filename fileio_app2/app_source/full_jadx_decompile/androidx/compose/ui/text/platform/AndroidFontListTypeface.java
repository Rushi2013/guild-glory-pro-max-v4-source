package androidx.compose.ui.text.platform;
/* compiled from: AndroidFontListTypeface.android.kt */
@kotlin.Deprecated(message = "This is not supported after downloadable fonts.")
@kotlin.Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ*\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0002\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u000b\u001a\u00020\f¢\u0006\n\n\u0002\b\u0013\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006 "}, d2 = {"Landroidx/compose/ui/text/platform/AndroidFontListTypeface;", "Landroidx/compose/ui/text/platform/AndroidTypeface;", "fontFamily", "Landroidx/compose/ui/text/font/FontListFontFamily;", "context", "Landroid/content/Context;", "necessaryStyles", "", "Lkotlin/Pair;", "Landroidx/compose/ui/text/font/FontWeight;", "Landroidx/compose/ui/text/font/FontStyle;", "fontMatcher", "Landroidx/compose/ui/text/font/FontMatcher;", "(Landroidx/compose/ui/text/font/FontListFontFamily;Landroid/content/Context;Ljava/util/List;Landroidx/compose/ui/text/font/FontMatcher;)V", "Landroidx/compose/ui/text/font/FontFamily;", "getFontFamily", "()Landroidx/compose/ui/text/font/FontFamily;", "getFontMatcher", "()Landroidx/compose/ui/text/font/FontMatcher;", "fontMatcher$1", "loadedTypefaces", "", "Landroidx/compose/ui/text/font/Font;", "Landroid/graphics/Typeface;", "getNativeTypeface", "fontWeight", "fontStyle", "synthesis", "Landroidx/compose/ui/text/font/FontSynthesis;", "getNativeTypeface-PYhJU0U", "(Landroidx/compose/ui/text/font/FontWeight;II)Landroid/graphics/Typeface;", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidFontListTypeface implements androidx.compose.ui.text.platform.AndroidTypeface {
    public static final int $stable = 0;
    private static final androidx.compose.ui.text.platform.AndroidFontListTypeface.Companion Companion = null;
    private static final androidx.compose.ui.text.font.FontMatcher fontMatcher = null;
    private final androidx.compose.ui.text.font.FontFamily fontFamily;
    private final androidx.compose.ui.text.font.FontMatcher fontMatcher$1;
    private final java.util.Map<androidx.compose.ui.text.font.Font, android.graphics.Typeface> loadedTypefaces;

    /* compiled from: AndroidFontListTypeface.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/text/platform/AndroidFontListTypeface$Companion;", "", "()V", "fontMatcher", "Landroidx/compose/ui/text/font/FontMatcher;", "getFontMatcher", "()Landroidx/compose/ui/text/font/FontMatcher;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final androidx.compose.ui.text.font.FontMatcher getFontMatcher() {
                r1 = this;
                androidx.compose.ui.text.font.FontMatcher r0 = androidx.compose.ui.text.platform.AndroidFontListTypeface.access$getFontMatcher$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.text.platform.AndroidFontListTypeface$Companion r0 = new androidx.compose.ui.text.platform.AndroidFontListTypeface$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.text.platform.AndroidFontListTypeface.Companion = r0
            r0 = 8
            androidx.compose.ui.text.platform.AndroidFontListTypeface.$stable = r0
            androidx.compose.ui.text.font.FontMatcher r0 = new androidx.compose.ui.text.font.FontMatcher
            r0.<init>()
            androidx.compose.ui.text.platform.AndroidFontListTypeface.fontMatcher = r0
            return
    }

    public AndroidFontListTypeface(androidx.compose.ui.text.font.FontListFontFamily r9, android.content.Context r10, java.util.List<kotlin.Pair<androidx.compose.ui.text.font.FontWeight, androidx.compose.ui.text.font.FontStyle>> r11, androidx.compose.ui.text.font.FontMatcher r12) {
            r8 = this;
            r8.<init>()
            r8.fontMatcher$1 = r12
            java.util.List r12 = r9.getFonts()
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r12.size()
            r0.<init>(r1)
            int r1 = r12.size()
            r2 = 0
            r3 = r2
        L18:
            if (r3 >= r1) goto L3a
            java.lang.Object r4 = r12.get(r3)
            r5 = r4
            androidx.compose.ui.text.font.Font r5 = (androidx.compose.ui.text.font.Font) r5
            int r5 = r5.mo5841getLoadingStrategyPKNRLFQ()
            androidx.compose.ui.text.font.FontLoadingStrategy$Companion r6 = androidx.compose.ui.text.font.FontLoadingStrategy.Companion
            int r6 = r6.m5886getBlockingPKNRLFQ()
            boolean r5 = androidx.compose.ui.text.font.FontLoadingStrategy.m5881equalsimpl0(r5, r6)
            if (r5 == 0) goto L37
            r5 = r0
            java.util.Collection r5 = (java.util.Collection) r5
            r5.add(r4)
        L37:
            int r3 = r3 + 1
            goto L18
        L3a:
            java.util.List r0 = (java.util.List) r0
            if (r11 == 0) goto Lb3
            java.util.ArrayList r12 = new java.util.ArrayList
            int r1 = r11.size()
            r12.<init>(r1)
            int r1 = r11.size()
            r3 = r2
        L4c:
            if (r3 >= r1) goto L79
            java.lang.Object r4 = r11.get(r3)
            r5 = r12
            java.util.Collection r5 = (java.util.Collection) r5
            kotlin.Pair r4 = (kotlin.Pair) r4
            java.lang.Object r6 = r4.component1()
            androidx.compose.ui.text.font.FontWeight r6 = (androidx.compose.ui.text.font.FontWeight) r6
            java.lang.Object r4 = r4.component2()
            androidx.compose.ui.text.font.FontStyle r4 = (androidx.compose.ui.text.font.FontStyle) r4
            int r4 = r4.m5897unboximpl()
            androidx.compose.ui.text.font.FontMatcher r7 = r8.fontMatcher$1
            java.util.List r4 = r7.m5890matchFontRetOiIg(r0, r6, r4)
            java.lang.Object r4 = kotlin.collections.CollectionsKt.firstOrNull(r4)
            androidx.compose.ui.text.font.Font r4 = (androidx.compose.ui.text.font.Font) r4
            r5.add(r4)
            int r3 = r3 + 1
            goto L4c
        L79:
            java.util.List r12 = (java.util.List) r12
            java.util.List r11 = androidx.compose.ui.util.ListUtilsKt.fastFilterNotNull(r12)
            if (r11 == 0) goto Lb3
            java.util.HashSet r12 = new java.util.HashSet
            int r1 = r11.size()
            r12.<init>(r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            int r3 = r11.size()
            r1.<init>(r3)
            int r3 = r11.size()
            r4 = r2
        L98:
            if (r4 >= r3) goto Lb0
            java.lang.Object r5 = r11.get(r4)
            r6 = r5
            androidx.compose.ui.text.font.Font r6 = (androidx.compose.ui.text.font.Font) r6
            boolean r6 = r12.add(r6)
            if (r6 == 0) goto Lad
            r6 = r1
            java.util.Collection r6 = (java.util.Collection) r6
            r6.add(r5)
        Lad:
            int r4 = r4 + 1
            goto L98
        Lb0:
            java.util.List r1 = (java.util.List) r1
            goto Lb4
        Lb3:
            r1 = 0
        Lb4:
            if (r1 != 0) goto Lb7
            goto Lb8
        Lb7:
            r0 = r1
        Lb8:
            r11 = r0
            java.util.Collection r11 = (java.util.Collection) r11
            boolean r11 = r11.isEmpty()
            if (r11 != 0) goto Lfc
            java.util.LinkedHashMap r11 = new java.util.LinkedHashMap
            r11.<init>()
            java.util.Map r11 = (java.util.Map) r11
            int r12 = r0.size()
        Lcc:
            if (r2 >= r12) goto Lf5
            java.lang.Object r1 = r0.get(r2)
            androidx.compose.ui.text.font.Font r1 = (androidx.compose.ui.text.font.Font) r1
            androidx.compose.ui.text.platform.AndroidTypefaceCache r3 = androidx.compose.ui.text.platform.AndroidTypefaceCache.INSTANCE     // Catch: java.lang.Exception -> Le0
            android.graphics.Typeface r3 = r3.getOrCreate(r10, r1)     // Catch: java.lang.Exception -> Le0
            r11.put(r1, r3)     // Catch: java.lang.Exception -> Le0
            int r2 = r2 + 1
            goto Lcc
        Le0:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "Cannot create Typeface from "
            r10.<init>(r11)
            java.lang.StringBuilder r10 = r10.append(r1)
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        Lf5:
            r8.loadedTypefaces = r11
            androidx.compose.ui.text.font.FontFamily r9 = (androidx.compose.ui.text.font.FontFamily) r9
            r8.fontFamily = r9
            return
        Lfc:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Could not match font"
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
    }

    public /* synthetic */ AndroidFontListTypeface(androidx.compose.ui.text.font.FontListFontFamily r1, android.content.Context r2, java.util.List r3, androidx.compose.ui.text.font.FontMatcher r4, int r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r6 = r5 & 4
            if (r6 == 0) goto L5
            r3 = 0
        L5:
            r5 = r5 & 8
            if (r5 == 0) goto Lb
            androidx.compose.ui.text.font.FontMatcher r4 = androidx.compose.ui.text.platform.AndroidFontListTypeface.fontMatcher
        Lb:
            r0.<init>(r1, r2, r3, r4)
            return
    }

    public static final /* synthetic */ androidx.compose.ui.text.font.FontMatcher access$getFontMatcher$cp() {
            androidx.compose.ui.text.font.FontMatcher r0 = androidx.compose.ui.text.platform.AndroidFontListTypeface.fontMatcher
            return r0
    }

    @Override // androidx.compose.ui.text.font.Typeface
    public androidx.compose.ui.text.font.FontFamily getFontFamily() {
            r1 = this;
            androidx.compose.ui.text.font.FontFamily r0 = r1.fontFamily
            return r0
    }

    public final androidx.compose.ui.text.font.FontMatcher getFontMatcher() {
            r1 = this;
            androidx.compose.ui.text.font.FontMatcher r0 = r1.fontMatcher$1
            return r0
    }

    @Override // androidx.compose.ui.text.platform.AndroidTypeface
    /* renamed from: getNativeTypeface-PYhJU0U */
    public android.graphics.Typeface mo6036getNativeTypefacePYhJU0U(androidx.compose.ui.text.font.FontWeight r4, int r5, int r6) {
            r3 = this;
            androidx.compose.ui.text.font.FontMatcher r0 = r3.fontMatcher$1
            java.util.ArrayList r1 = new java.util.ArrayList
            java.util.Map<androidx.compose.ui.text.font.Font, android.graphics.Typeface> r2 = r3.loadedTypefaces
            java.util.Set r2 = r2.keySet()
            java.util.Collection r2 = (java.util.Collection) r2
            r1.<init>(r2)
            java.util.List r1 = (java.util.List) r1
            java.util.List r0 = r0.m5890matchFontRetOiIg(r1, r4, r5)
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            androidx.compose.ui.text.font.Font r0 = (androidx.compose.ui.text.font.Font) r0
            if (r0 == 0) goto L3f
            java.util.Map<androidx.compose.ui.text.font.Font, android.graphics.Typeface> r1 = r3.loadedTypefaces
            java.lang.Object r1 = r1.get(r0)
            android.graphics.Typeface r1 = (android.graphics.Typeface) r1
            if (r1 == 0) goto L33
            java.lang.Object r4 = androidx.compose.ui.text.font.FontSynthesis_androidKt.m5915synthesizeTypefaceFxwP2eA(r6, r1, r0, r4, r5)
            java.lang.String r5 = "null cannot be cast to non-null type android.graphics.Typeface"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r5)
            android.graphics.Typeface r4 = (android.graphics.Typeface) r4
            return r4
        L33:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "Could not load typeface"
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L3f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "Could not load font"
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
    }
}
