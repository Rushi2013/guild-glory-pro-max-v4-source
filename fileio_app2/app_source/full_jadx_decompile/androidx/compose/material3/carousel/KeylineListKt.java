package androidx.compose.material3.carousel;
/* compiled from: KeylineList.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0000\u001aC\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0000ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001aA\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00042\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0000\u001a \u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0004H\u0000\u001a \u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u0004H\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0019"}, d2 = {"emptyKeylineList", "Landroidx/compose/material3/carousel/KeylineList;", "keylineListOf", "carouselMainAxisSize", "", "itemSpacing", "carouselAlignment", "Landroidx/compose/material3/carousel/CarouselAlignment;", "keylines", "Lkotlin/Function1;", "Landroidx/compose/material3/carousel/KeylineListScope;", "", "Lkotlin/ExtensionFunctionType;", "keylineListOf-WNYm7Xg", "(FFILkotlin/jvm/functions/Function1;)Landroidx/compose/material3/carousel/KeylineList;", "pivotIndex", "", "pivotOffset", "lerp", "Landroidx/compose/material3/carousel/Keyline;", "start", "end", "fraction", "from", "to", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class KeylineListKt {
    public static final androidx.compose.material3.carousel.KeylineList emptyKeylineList() {
            androidx.compose.material3.carousel.KeylineList$Companion r0 = androidx.compose.material3.carousel.KeylineList.Companion
            androidx.compose.material3.carousel.KeylineList r0 = r0.getEmpty()
            return r0
    }

    public static final androidx.compose.material3.carousel.KeylineList keylineListOf(float r1, float r2, int r3, float r4, kotlin.jvm.functions.Function1<? super androidx.compose.material3.carousel.KeylineListScope, kotlin.Unit> r5) {
            androidx.compose.material3.carousel.KeylineListScopeImpl r0 = new androidx.compose.material3.carousel.KeylineListScopeImpl
            r0.<init>()
            r5.invoke(r0)
            androidx.compose.material3.carousel.KeylineList r1 = r0.createWithPivot(r1, r2, r3, r4)
            return r1
    }

    /* renamed from: keylineListOf-WNYm7Xg  reason: not valid java name */
    public static final androidx.compose.material3.carousel.KeylineList m2567keylineListOfWNYm7Xg(float r1, float r2, int r3, kotlin.jvm.functions.Function1<? super androidx.compose.material3.carousel.KeylineListScope, kotlin.Unit> r4) {
            androidx.compose.material3.carousel.KeylineListScopeImpl r0 = new androidx.compose.material3.carousel.KeylineListScopeImpl
            r0.<init>()
            r4.invoke(r0)
            androidx.compose.material3.carousel.KeylineList r1 = r0.m2568createWithAlignmentwaks0t8(r1, r2, r3)
            return r1
    }

    public static final androidx.compose.material3.carousel.Keyline lerp(androidx.compose.material3.carousel.Keyline r9, androidx.compose.material3.carousel.Keyline r10, float r11) {
            androidx.compose.material3.carousel.Keyline r8 = new androidx.compose.material3.carousel.Keyline
            float r0 = r9.getSize()
            float r1 = r10.getSize()
            float r1 = androidx.compose.ui.util.MathHelpersKt.lerp(r0, r1, r11)
            float r0 = r9.getOffset()
            float r2 = r10.getOffset()
            float r2 = androidx.compose.ui.util.MathHelpersKt.lerp(r0, r2, r11)
            float r0 = r9.getUnadjustedOffset()
            float r3 = r10.getUnadjustedOffset()
            float r3 = androidx.compose.ui.util.MathHelpersKt.lerp(r0, r3, r11)
            r0 = 1056964608(0x3f000000, float:0.5)
            int r0 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r0 >= 0) goto L31
            boolean r4 = r9.isFocal()
            goto L35
        L31:
            boolean r4 = r10.isFocal()
        L35:
            if (r0 >= 0) goto L3c
            boolean r5 = r9.isAnchor()
            goto L40
        L3c:
            boolean r5 = r10.isAnchor()
        L40:
            if (r0 >= 0) goto L47
            boolean r0 = r9.isPivot()
            goto L4b
        L47:
            boolean r0 = r10.isPivot()
        L4b:
            r6 = r0
            float r9 = r9.getCutoff()
            float r10 = r10.getCutoff()
            float r7 = androidx.compose.ui.util.MathHelpersKt.lerp(r9, r10, r11)
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r8
    }

    public static final androidx.compose.material3.carousel.KeylineList lerp(androidx.compose.material3.carousel.KeylineList r6, androidx.compose.material3.carousel.KeylineList r7, float r8) {
            java.util.List r6 = (java.util.List) r6
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r6.size()
            r0.<init>(r1)
            int r1 = r6.size()
            r2 = 0
        L10:
            if (r2 >= r1) goto L29
            java.lang.Object r3 = r6.get(r2)
            r4 = r0
            java.util.Collection r4 = (java.util.Collection) r4
            androidx.compose.material3.carousel.Keyline r3 = (androidx.compose.material3.carousel.Keyline) r3
            androidx.compose.material3.carousel.Keyline r5 = r7.get(r2)
            androidx.compose.material3.carousel.Keyline r3 = lerp(r3, r5, r8)
            r4.add(r3)
            int r2 = r2 + 1
            goto L10
        L29:
            java.util.List r0 = (java.util.List) r0
            androidx.compose.material3.carousel.KeylineList r6 = new androidx.compose.material3.carousel.KeylineList
            r6.<init>(r0)
            return r6
    }
}
