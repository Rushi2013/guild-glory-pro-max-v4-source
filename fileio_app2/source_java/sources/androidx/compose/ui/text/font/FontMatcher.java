package androidx.compose.ui.text.font;
/* compiled from: FontMatcher.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J.\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ.\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bø\u0001\u0000¢\u0006\u0004\b\f\u0010\u000fJ4\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bø\u0001\u0000¢\u0006\u0004\b\f\u0010\u0011JF\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004*\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\tH\u0080\b¢\u0006\u0002\b\u0017\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/text/font/FontMatcher;", "", "()V", "matchFont", "", "Landroidx/compose/ui/text/font/Font;", "fontFamily", "Landroidx/compose/ui/text/font/FontFamily;", "fontWeight", "Landroidx/compose/ui/text/font/FontWeight;", "fontStyle", "Landroidx/compose/ui/text/font/FontStyle;", "matchFont-RetOiIg", "(Landroidx/compose/ui/text/font/FontFamily;Landroidx/compose/ui/text/font/FontWeight;I)Ljava/util/List;", "Landroidx/compose/ui/text/font/FontListFontFamily;", "(Landroidx/compose/ui/text/font/FontListFontFamily;Landroidx/compose/ui/text/font/FontWeight;I)Ljava/util/List;", "fontList", "(Ljava/util/List;Landroidx/compose/ui/text/font/FontWeight;I)Ljava/util/List;", "filterByClosestWeight", "preferBelow", "", "minSearchRange", "maxSearchRange", "filterByClosestWeight$ui_text_release", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FontMatcher {
    public static final int $stable = 0;

    static {
            return
    }

    public FontMatcher() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ java.util.List filterByClosestWeight$ui_text_release$default(androidx.compose.ui.text.font.FontMatcher r4, java.util.List r5, androidx.compose.ui.text.font.FontWeight r6, boolean r7, androidx.compose.ui.text.font.FontWeight r8, androidx.compose.ui.text.font.FontWeight r9, int r10, java.lang.Object r11) {
            r4 = r10 & 4
            r11 = 0
            if (r4 == 0) goto L6
            r8 = r11
        L6:
            r4 = r10 & 8
            if (r4 == 0) goto Lb
            r9 = r11
        Lb:
            int r4 = r5.size()
            r10 = 0
            r1 = r10
            r0 = r11
        L12:
            if (r1 >= r4) goto L52
            java.lang.Object r2 = r5.get(r1)
            androidx.compose.ui.text.font.Font r2 = (androidx.compose.ui.text.font.Font) r2
            androidx.compose.ui.text.font.FontWeight r2 = r2.getWeight()
            if (r8 == 0) goto L26
            int r3 = r2.compareTo2(r8)
            if (r3 < 0) goto L4d
        L26:
            if (r9 == 0) goto L2e
            int r3 = r2.compareTo2(r9)
            if (r3 > 0) goto L4d
        L2e:
            int r3 = r2.compareTo2(r6)
            if (r3 >= 0) goto L3e
            if (r11 == 0) goto L3c
            int r3 = r2.compareTo2(r11)
            if (r3 <= 0) goto L4d
        L3c:
            r11 = r2
            goto L4d
        L3e:
            int r3 = r2.compareTo2(r6)
            if (r3 <= 0) goto L50
            if (r0 == 0) goto L4c
            int r3 = r2.compareTo2(r0)
            if (r3 >= 0) goto L4d
        L4c:
            r0 = r2
        L4d:
            int r1 = r1 + 1
            goto L12
        L50:
            r11 = r2
            r0 = r11
        L52:
            if (r7 == 0) goto L57
            if (r11 != 0) goto L5b
            goto L5a
        L57:
            if (r0 != 0) goto L5a
            goto L5b
        L5a:
            r11 = r0
        L5b:
            java.util.ArrayList r4 = new java.util.ArrayList
            int r6 = r5.size()
            r4.<init>(r6)
            int r6 = r5.size()
        L68:
            if (r10 >= r6) goto L84
            java.lang.Object r7 = r5.get(r10)
            r8 = r7
            androidx.compose.ui.text.font.Font r8 = (androidx.compose.ui.text.font.Font) r8
            androidx.compose.ui.text.font.FontWeight r8 = r8.getWeight()
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r11)
            if (r8 == 0) goto L81
            r8 = r4
            java.util.Collection r8 = (java.util.Collection) r8
            r8.add(r7)
        L81:
            int r10 = r10 + 1
            goto L68
        L84:
            java.util.List r4 = (java.util.List) r4
            return r4
    }

    public final java.util.List<androidx.compose.ui.text.font.Font> filterByClosestWeight$ui_text_release(java.util.List<? extends androidx.compose.ui.text.font.Font> r8, androidx.compose.ui.text.font.FontWeight r9, boolean r10, androidx.compose.ui.text.font.FontWeight r11, androidx.compose.ui.text.font.FontWeight r12) {
            r7 = this;
            int r0 = r8.size()
            r1 = 0
            r2 = 0
            r3 = r1
            r4 = r2
        L8:
            if (r4 >= r0) goto L48
            java.lang.Object r5 = r8.get(r4)
            androidx.compose.ui.text.font.Font r5 = (androidx.compose.ui.text.font.Font) r5
            androidx.compose.ui.text.font.FontWeight r5 = r5.getWeight()
            if (r11 == 0) goto L1c
            int r6 = r5.compareTo2(r11)
            if (r6 < 0) goto L43
        L1c:
            if (r12 == 0) goto L24
            int r6 = r5.compareTo2(r12)
            if (r6 > 0) goto L43
        L24:
            int r6 = r5.compareTo2(r9)
            if (r6 >= 0) goto L34
            if (r1 == 0) goto L32
            int r6 = r5.compareTo2(r1)
            if (r6 <= 0) goto L43
        L32:
            r1 = r5
            goto L43
        L34:
            int r6 = r5.compareTo2(r9)
            if (r6 <= 0) goto L46
            if (r3 == 0) goto L42
            int r6 = r5.compareTo2(r3)
            if (r6 >= 0) goto L43
        L42:
            r3 = r5
        L43:
            int r4 = r4 + 1
            goto L8
        L46:
            r1 = r5
            r3 = r1
        L48:
            if (r10 == 0) goto L4d
            if (r1 != 0) goto L51
            goto L50
        L4d:
            if (r3 != 0) goto L50
            goto L51
        L50:
            r1 = r3
        L51:
            java.util.ArrayList r9 = new java.util.ArrayList
            int r10 = r8.size()
            r9.<init>(r10)
            int r10 = r8.size()
        L5e:
            if (r2 >= r10) goto L7a
            java.lang.Object r11 = r8.get(r2)
            r12 = r11
            androidx.compose.ui.text.font.Font r12 = (androidx.compose.ui.text.font.Font) r12
            androidx.compose.ui.text.font.FontWeight r12 = r12.getWeight()
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r1)
            if (r12 == 0) goto L77
            r12 = r9
            java.util.Collection r12 = (java.util.Collection) r12
            r12.add(r11)
        L77:
            int r2 = r2 + 1
            goto L5e
        L7a:
            java.util.List r9 = (java.util.List) r9
            return r9
    }

    /* renamed from: matchFont-RetOiIg  reason: not valid java name */
    public final java.util.List<androidx.compose.ui.text.font.Font> m5888matchFontRetOiIg(androidx.compose.ui.text.font.FontFamily r2, androidx.compose.ui.text.font.FontWeight r3, int r4) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.compose.ui.text.font.FontListFontFamily
            if (r0 == 0) goto Lb
            androidx.compose.ui.text.font.FontListFontFamily r2 = (androidx.compose.ui.text.font.FontListFontFamily) r2
            java.util.List r2 = r1.m5889matchFontRetOiIg(r2, r3, r4)
            return r2
        Lb:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Only FontFamily instances that presents a list of Fonts can be used"
            r2.<init>(r3)
            throw r2
    }

    /* renamed from: matchFont-RetOiIg  reason: not valid java name */
    public final java.util.List<androidx.compose.ui.text.font.Font> m5889matchFontRetOiIg(androidx.compose.ui.text.font.FontListFontFamily r1, androidx.compose.ui.text.font.FontWeight r2, int r3) {
            r0 = this;
            java.util.List r1 = r1.getFonts()
            java.util.List r1 = r0.m5890matchFontRetOiIg(r1, r2, r3)
            return r1
    }

    /* renamed from: matchFont-RetOiIg  reason: not valid java name */
    public final java.util.List<androidx.compose.ui.text.font.Font> m5890matchFontRetOiIg(java.util.List<? extends androidx.compose.ui.text.font.Font> r9, androidx.compose.ui.text.font.FontWeight r10, int r11) {
            r8 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r9.size()
            r0.<init>(r1)
            int r1 = r9.size()
            r2 = 0
            r3 = r2
        Lf:
            if (r3 >= r1) goto L35
            java.lang.Object r4 = r9.get(r3)
            r5 = r4
            androidx.compose.ui.text.font.Font r5 = (androidx.compose.ui.text.font.Font) r5
            androidx.compose.ui.text.font.FontWeight r6 = r5.getWeight()
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r10)
            if (r6 == 0) goto L32
            int r5 = r5.mo5849getStyle_LCdwA()
            boolean r5 = androidx.compose.ui.text.font.FontStyle.m5894equalsimpl0(r5, r11)
            if (r5 == 0) goto L32
            r5 = r0
            java.util.Collection r5 = (java.util.Collection) r5
            r5.add(r4)
        L32:
            int r3 = r3 + 1
            goto Lf
        L35:
            java.util.List r0 = (java.util.List) r0
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L41
            return r0
        L41:
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r9.size()
            r0.<init>(r1)
            int r1 = r9.size()
            r3 = r2
        L4f:
            if (r3 >= r1) goto L6b
            java.lang.Object r4 = r9.get(r3)
            r5 = r4
            androidx.compose.ui.text.font.Font r5 = (androidx.compose.ui.text.font.Font) r5
            int r5 = r5.mo5849getStyle_LCdwA()
            boolean r5 = androidx.compose.ui.text.font.FontStyle.m5894equalsimpl0(r5, r11)
            if (r5 == 0) goto L68
            r5 = r0
            java.util.Collection r5 = (java.util.Collection) r5
            r5.add(r4)
        L68:
            int r3 = r3 + 1
            goto L4f
        L6b:
            java.util.List r0 = (java.util.List) r0
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r11 = r0.isEmpty()
            if (r11 == 0) goto L76
            goto L77
        L76:
            r9 = r0
        L77:
            java.util.List r9 = (java.util.List) r9
            androidx.compose.ui.text.font.FontWeight$Companion r11 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r11 = r11.getW400()
            int r11 = r10.compareTo2(r11)
            r0 = 0
            if (r11 >= 0) goto Lec
            int r11 = r9.size()
            r1 = r0
            r3 = r2
        L8c:
            if (r3 >= r11) goto Lbc
            java.lang.Object r4 = r9.get(r3)
            androidx.compose.ui.text.font.Font r4 = (androidx.compose.ui.text.font.Font) r4
            androidx.compose.ui.text.font.FontWeight r4 = r4.getWeight()
            int r5 = r4.compareTo2(r10)
            if (r5 >= 0) goto La8
            if (r0 == 0) goto La6
            int r5 = r4.compareTo2(r0)
            if (r5 <= 0) goto Lb7
        La6:
            r0 = r4
            goto Lb7
        La8:
            int r5 = r4.compareTo2(r10)
            if (r5 <= 0) goto Lba
            if (r1 == 0) goto Lb6
            int r5 = r4.compareTo2(r1)
            if (r5 >= 0) goto Lb7
        Lb6:
            r1 = r4
        Lb7:
            int r3 = r3 + 1
            goto L8c
        Lba:
            r0 = r4
            r1 = r0
        Lbc:
            if (r0 != 0) goto Lbf
            r0 = r1
        Lbf:
            java.util.ArrayList r10 = new java.util.ArrayList
            int r11 = r9.size()
            r10.<init>(r11)
            int r11 = r9.size()
        Lcc:
            if (r2 >= r11) goto Le8
            java.lang.Object r1 = r9.get(r2)
            r3 = r1
            androidx.compose.ui.text.font.Font r3 = (androidx.compose.ui.text.font.Font) r3
            androidx.compose.ui.text.font.FontWeight r3 = r3.getWeight()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r3 == 0) goto Le5
            r3 = r10
            java.util.Collection r3 = (java.util.Collection) r3
            r3.add(r1)
        Le5:
            int r2 = r2 + 1
            goto Lcc
        Le8:
            java.util.List r10 = (java.util.List) r10
            goto L253
        Lec:
            androidx.compose.ui.text.font.FontWeight$Companion r11 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r11 = r11.getW500()
            int r11 = r10.compareTo2(r11)
            if (r11 <= 0) goto L15f
            int r11 = r9.size()
            r1 = r0
            r3 = r2
        Lfe:
            if (r3 >= r11) goto L12e
            java.lang.Object r4 = r9.get(r3)
            androidx.compose.ui.text.font.Font r4 = (androidx.compose.ui.text.font.Font) r4
            androidx.compose.ui.text.font.FontWeight r4 = r4.getWeight()
            int r5 = r4.compareTo2(r10)
            if (r5 >= 0) goto L11a
            if (r0 == 0) goto L118
            int r5 = r4.compareTo2(r0)
            if (r5 <= 0) goto L129
        L118:
            r0 = r4
            goto L129
        L11a:
            int r5 = r4.compareTo2(r10)
            if (r5 <= 0) goto L12c
            if (r1 == 0) goto L128
            int r5 = r4.compareTo2(r1)
            if (r5 >= 0) goto L129
        L128:
            r1 = r4
        L129:
            int r3 = r3 + 1
            goto Lfe
        L12c:
            r0 = r4
            r1 = r0
        L12e:
            if (r1 != 0) goto L131
            goto L132
        L131:
            r0 = r1
        L132:
            java.util.ArrayList r10 = new java.util.ArrayList
            int r11 = r9.size()
            r10.<init>(r11)
            int r11 = r9.size()
        L13f:
            if (r2 >= r11) goto L15b
            java.lang.Object r1 = r9.get(r2)
            r3 = r1
            androidx.compose.ui.text.font.Font r3 = (androidx.compose.ui.text.font.Font) r3
            androidx.compose.ui.text.font.FontWeight r3 = r3.getWeight()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r3 == 0) goto L158
            r3 = r10
            java.util.Collection r3 = (java.util.Collection) r3
            r3.add(r1)
        L158:
            int r2 = r2 + 1
            goto L13f
        L15b:
            java.util.List r10 = (java.util.List) r10
            goto L253
        L15f:
            androidx.compose.ui.text.font.FontWeight$Companion r11 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r11 = r11.getW500()
            int r1 = r9.size()
            r4 = r0
            r5 = r4
            r3 = r2
        L16c:
            if (r3 >= r1) goto L1a4
            java.lang.Object r6 = r9.get(r3)
            androidx.compose.ui.text.font.Font r6 = (androidx.compose.ui.text.font.Font) r6
            androidx.compose.ui.text.font.FontWeight r6 = r6.getWeight()
            if (r11 == 0) goto L180
            int r7 = r6.compareTo2(r11)
            if (r7 > 0) goto L19f
        L180:
            int r7 = r6.compareTo2(r10)
            if (r7 >= 0) goto L190
            if (r4 == 0) goto L18e
            int r7 = r6.compareTo2(r4)
            if (r7 <= 0) goto L19f
        L18e:
            r4 = r6
            goto L19f
        L190:
            int r7 = r6.compareTo2(r10)
            if (r7 <= 0) goto L1a2
            if (r5 == 0) goto L19e
            int r7 = r6.compareTo2(r5)
            if (r7 >= 0) goto L19f
        L19e:
            r5 = r6
        L19f:
            int r3 = r3 + 1
            goto L16c
        L1a2:
            r4 = r6
            r5 = r4
        L1a4:
            if (r5 != 0) goto L1a7
            goto L1a8
        L1a7:
            r4 = r5
        L1a8:
            java.util.ArrayList r11 = new java.util.ArrayList
            int r1 = r9.size()
            r11.<init>(r1)
            int r1 = r9.size()
            r3 = r2
        L1b6:
            if (r3 >= r1) goto L1d2
            java.lang.Object r5 = r9.get(r3)
            r6 = r5
            androidx.compose.ui.text.font.Font r6 = (androidx.compose.ui.text.font.Font) r6
            androidx.compose.ui.text.font.FontWeight r6 = r6.getWeight()
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r4)
            if (r6 == 0) goto L1cf
            r6 = r11
            java.util.Collection r6 = (java.util.Collection) r6
            r6.add(r5)
        L1cf:
            int r3 = r3 + 1
            goto L1b6
        L1d2:
            java.util.List r11 = (java.util.List) r11
            java.util.Collection r11 = (java.util.Collection) r11
            boolean r1 = r11.isEmpty()
            if (r1 == 0) goto L250
            androidx.compose.ui.text.font.FontWeight$Companion r11 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r11 = r11.getW500()
            int r1 = r9.size()
            r3 = r0
            r4 = r2
        L1e8:
            if (r4 >= r1) goto L220
            java.lang.Object r5 = r9.get(r4)
            androidx.compose.ui.text.font.Font r5 = (androidx.compose.ui.text.font.Font) r5
            androidx.compose.ui.text.font.FontWeight r5 = r5.getWeight()
            if (r11 == 0) goto L1fc
            int r6 = r5.compareTo2(r11)
            if (r6 < 0) goto L21b
        L1fc:
            int r6 = r5.compareTo2(r10)
            if (r6 >= 0) goto L20c
            if (r0 == 0) goto L20a
            int r6 = r5.compareTo2(r0)
            if (r6 <= 0) goto L21b
        L20a:
            r0 = r5
            goto L21b
        L20c:
            int r6 = r5.compareTo2(r10)
            if (r6 <= 0) goto L21e
            if (r3 == 0) goto L21a
            int r6 = r5.compareTo2(r3)
            if (r6 >= 0) goto L21b
        L21a:
            r3 = r5
        L21b:
            int r4 = r4 + 1
            goto L1e8
        L21e:
            r0 = r5
            r3 = r0
        L220:
            if (r3 != 0) goto L223
            goto L224
        L223:
            r0 = r3
        L224:
            java.util.ArrayList r10 = new java.util.ArrayList
            int r11 = r9.size()
            r10.<init>(r11)
            int r11 = r9.size()
        L231:
            if (r2 >= r11) goto L24d
            java.lang.Object r1 = r9.get(r2)
            r3 = r1
            androidx.compose.ui.text.font.Font r3 = (androidx.compose.ui.text.font.Font) r3
            androidx.compose.ui.text.font.FontWeight r3 = r3.getWeight()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r3 == 0) goto L24a
            r3 = r10
            java.util.Collection r3 = (java.util.Collection) r3
            r3.add(r1)
        L24a:
            int r2 = r2 + 1
            goto L231
        L24d:
            r11 = r10
            java.util.List r11 = (java.util.List) r11
        L250:
            r10 = r11
            java.util.List r10 = (java.util.List) r10
        L253:
            return r10
    }
}
