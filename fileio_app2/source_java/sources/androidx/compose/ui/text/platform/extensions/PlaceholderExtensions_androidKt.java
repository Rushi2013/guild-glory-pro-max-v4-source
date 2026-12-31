package androidx.compose.ui.text.platform.extensions;
/* compiled from: PlaceholderExtensions.android.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a,\u0010\r\u001a\u00020\u000e*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u0015H\u0002\u001a(\u0010\u0016\u001a\u00020\u000e*\u00020\u000f2\u0012\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00190\u00182\u0006\u0010\u0014\u001a\u00020\u0015H\u0000\"\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00028BX\u0082\u0004¢\u0006\f\u0012\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u001e\u0010\u0007\u001a\u00020\u0001*\u00020\b8BX\u0082\u0004¢\u0006\f\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u001a"}, d2 = {"spanUnit", "", "Landroidx/compose/ui/unit/TextUnit;", "getSpanUnit--R2X_6o$annotations", "(J)V", "getSpanUnit--R2X_6o", "(J)I", "spanVerticalAlign", "Landroidx/compose/ui/text/PlaceholderVerticalAlign;", "getSpanVerticalAlign-do9X-Gg$annotations", "(I)V", "getSpanVerticalAlign-do9X-Gg", "(I)I", "setPlaceholder", "", "Landroid/text/Spannable;", "placeholder", "Landroidx/compose/ui/text/Placeholder;", "start", "end", "density", "Landroidx/compose/ui/unit/Density;", "setPlaceholders", "placeholders", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PlaceholderExtensions_androidKt {
    /* renamed from: getSpanUnit--R2X_6o  reason: not valid java name */
    private static final int m6055getSpanUnitR2X_6o(long r2) {
            long r2 = androidx.compose.ui.unit.TextUnit.m6491getTypeUIouoOA(r2)
            androidx.compose.ui.unit.TextUnitType$Companion r0 = androidx.compose.ui.unit.TextUnitType.Companion
            long r0 = r0.m6525getSpUIouoOA()
            boolean r0 = androidx.compose.ui.unit.TextUnitType.m6520equalsimpl0(r2, r0)
            if (r0 == 0) goto L12
            r2 = 0
            goto L21
        L12:
            androidx.compose.ui.unit.TextUnitType$Companion r0 = androidx.compose.ui.unit.TextUnitType.Companion
            long r0 = r0.m6524getEmUIouoOA()
            boolean r2 = androidx.compose.ui.unit.TextUnitType.m6520equalsimpl0(r2, r0)
            if (r2 == 0) goto L20
            r2 = 1
            goto L21
        L20:
            r2 = 2
        L21:
            return r2
    }

    /* renamed from: getSpanUnit--R2X_6o$annotations  reason: not valid java name */
    private static /* synthetic */ void m6056getSpanUnitR2X_6o$annotations(long r0) {
            return
    }

    /* renamed from: getSpanVerticalAlign-do9X-Gg  reason: not valid java name */
    private static final int m6057getSpanVerticalAligndo9XGg(int r1) {
            androidx.compose.ui.text.PlaceholderVerticalAlign$Companion r0 = androidx.compose.ui.text.PlaceholderVerticalAlign.Companion
            int r0 = r0.m5706getAboveBaselineJ6kI3mc()
            boolean r0 = androidx.compose.ui.text.PlaceholderVerticalAlign.m5702equalsimpl0(r1, r0)
            if (r0 == 0) goto Le
            r1 = 0
            goto L61
        Le:
            androidx.compose.ui.text.PlaceholderVerticalAlign$Companion r0 = androidx.compose.ui.text.PlaceholderVerticalAlign.Companion
            int r0 = r0.m5712getTopJ6kI3mc()
            boolean r0 = androidx.compose.ui.text.PlaceholderVerticalAlign.m5702equalsimpl0(r1, r0)
            if (r0 == 0) goto L1c
            r1 = 1
            goto L61
        L1c:
            androidx.compose.ui.text.PlaceholderVerticalAlign$Companion r0 = androidx.compose.ui.text.PlaceholderVerticalAlign.Companion
            int r0 = r0.m5707getBottomJ6kI3mc()
            boolean r0 = androidx.compose.ui.text.PlaceholderVerticalAlign.m5702equalsimpl0(r1, r0)
            if (r0 == 0) goto L2a
            r1 = 2
            goto L61
        L2a:
            androidx.compose.ui.text.PlaceholderVerticalAlign$Companion r0 = androidx.compose.ui.text.PlaceholderVerticalAlign.Companion
            int r0 = r0.m5708getCenterJ6kI3mc()
            boolean r0 = androidx.compose.ui.text.PlaceholderVerticalAlign.m5702equalsimpl0(r1, r0)
            if (r0 == 0) goto L38
            r1 = 3
            goto L61
        L38:
            androidx.compose.ui.text.PlaceholderVerticalAlign$Companion r0 = androidx.compose.ui.text.PlaceholderVerticalAlign.Companion
            int r0 = r0.m5711getTextTopJ6kI3mc()
            boolean r0 = androidx.compose.ui.text.PlaceholderVerticalAlign.m5702equalsimpl0(r1, r0)
            if (r0 == 0) goto L46
            r1 = 4
            goto L61
        L46:
            androidx.compose.ui.text.PlaceholderVerticalAlign$Companion r0 = androidx.compose.ui.text.PlaceholderVerticalAlign.Companion
            int r0 = r0.m5709getTextBottomJ6kI3mc()
            boolean r0 = androidx.compose.ui.text.PlaceholderVerticalAlign.m5702equalsimpl0(r1, r0)
            if (r0 == 0) goto L54
            r1 = 5
            goto L61
        L54:
            androidx.compose.ui.text.PlaceholderVerticalAlign$Companion r0 = androidx.compose.ui.text.PlaceholderVerticalAlign.Companion
            int r0 = r0.m5710getTextCenterJ6kI3mc()
            boolean r1 = androidx.compose.ui.text.PlaceholderVerticalAlign.m5702equalsimpl0(r1, r0)
            if (r1 == 0) goto L62
            r1 = 6
        L61:
            return r1
        L62:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Invalid PlaceholderVerticalAlign"
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
    }

    /* renamed from: getSpanVerticalAlign-do9X-Gg$annotations  reason: not valid java name */
    private static /* synthetic */ void m6058getSpanVerticalAligndo9XGg$annotations(int r0) {
            return
    }

    private static final void setPlaceholder(android.text.Spannable r10, androidx.compose.ui.text.Placeholder r11, int r12, int r13, androidx.compose.ui.unit.Density r14) {
            java.lang.Class<androidx.emoji2.text.EmojiSpan> r0 = androidx.emoji2.text.EmojiSpan.class
            java.lang.Object[] r0 = r10.getSpans(r12, r13, r0)
            int r1 = r0.length
            r2 = 0
        L8:
            if (r2 >= r1) goto L14
            r3 = r0[r2]
            androidx.emoji2.text.EmojiSpan r3 = (androidx.emoji2.text.EmojiSpan) r3
            r10.removeSpan(r3)
            int r2 = r2 + 1
            goto L8
        L14:
            androidx.compose.ui.text.android.style.PlaceholderSpan r0 = new androidx.compose.ui.text.android.style.PlaceholderSpan
            long r1 = r11.m5698getWidthXSAIIZE()
            float r4 = androidx.compose.ui.unit.TextUnit.m6492getValueimpl(r1)
            long r1 = r11.m5698getWidthXSAIIZE()
            int r5 = m6055getSpanUnitR2X_6o(r1)
            long r1 = r11.m5696getHeightXSAIIZE()
            float r6 = androidx.compose.ui.unit.TextUnit.m6492getValueimpl(r1)
            long r1 = r11.m5696getHeightXSAIIZE()
            int r7 = m6055getSpanUnitR2X_6o(r1)
            float r1 = r14.getFontScale()
            float r14 = r14.getDensity()
            float r8 = r1 * r14
            int r11 = r11.m5697getPlaceholderVerticalAlignJ6kI3mc()
            int r9 = m6057getSpanVerticalAligndo9XGg(r11)
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8, r9)
            androidx.compose.ui.text.platform.extensions.SpannableExtensions_androidKt.setSpan(r10, r0, r12, r13)
            return
    }

    public static final void setPlaceholders(android.text.Spannable r5, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> r6, androidx.compose.ui.unit.Density r7) {
            int r0 = r6.size()
            r1 = 0
        L5:
            if (r1 >= r0) goto L21
            java.lang.Object r2 = r6.get(r1)
            androidx.compose.ui.text.AnnotatedString$Range r2 = (androidx.compose.ui.text.AnnotatedString.Range) r2
            java.lang.Object r3 = r2.component1()
            androidx.compose.ui.text.Placeholder r3 = (androidx.compose.ui.text.Placeholder) r3
            int r4 = r2.component2()
            int r2 = r2.component3()
            setPlaceholder(r5, r3, r4, r2, r7)
            int r1 = r1 + 1
            goto L5
        L21:
            return
    }
}
