package androidx.compose.ui.text;
/* compiled from: JvmAnnotatedString.jvm.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u001a*\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0018\u00010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002\u001a,\u0010\b\u001a\u00020\t*\u00020\t2\u001e\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000b0\nH\u0000¨\u0006\f"}, d2 = {"collectRangeTransitions", "", "ranges", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "target", "Ljava/util/SortedSet;", "", "transform", "Landroidx/compose/ui/text/AnnotatedString;", "Lkotlin/Function3;", "", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class JvmAnnotatedString_jvmKt {
    private static final void collectRangeTransitions(java.util.List<? extends androidx.compose.ui.text.AnnotatedString.Range<?>> r4, java.util.SortedSet<java.lang.Integer> r5) {
            if (r4 == 0) goto L28
            int r0 = r4.size()
            r1 = 0
        L7:
            if (r1 >= r0) goto L28
            java.lang.Object r2 = r4.get(r1)
            androidx.compose.ui.text.AnnotatedString$Range r2 = (androidx.compose.ui.text.AnnotatedString.Range) r2
            int r3 = r2.getStart()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r5.add(r3)
            int r2 = r2.getEnd()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r5.add(r2)
            int r1 = r1 + 1
            goto L7
        L28:
            return
    }

    public static final androidx.compose.ui.text.AnnotatedString transform(androidx.compose.ui.text.AnnotatedString r13, kotlin.jvm.functions.Function3<? super java.lang.String, ? super java.lang.Integer, ? super java.lang.Integer, java.lang.String> r14) {
            r0 = 2
            java.lang.Integer[] r0 = new java.lang.Integer[r0]
            r1 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            r0[r1] = r2
            java.lang.String r3 = r13.getText()
            int r3 = r3.length()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r4 = 1
            r0[r4] = r3
            java.util.TreeSet r0 = kotlin.collections.SetsKt.sortedSetOf(r0)
            java.util.List r3 = r13.getSpanStylesOrNull$ui_text_release()
            r5 = r0
            java.util.SortedSet r5 = (java.util.SortedSet) r5
            collectRangeTransitions(r3, r5)
            java.util.List r3 = r13.getParagraphStylesOrNull$ui_text_release()
            collectRangeTransitions(r3, r5)
            java.util.List r3 = r13.getAnnotations$ui_text_release()
            collectRangeTransitions(r3, r5)
            kotlin.jvm.internal.Ref$ObjectRef r3 = new kotlin.jvm.internal.Ref$ObjectRef
            r3.<init>()
            java.lang.String r5 = ""
            r3.element = r5
            kotlin.Pair[] r4 = new kotlin.Pair[r4]
            kotlin.Pair r2 = kotlin.TuplesKt.to(r2, r2)
            r4[r1] = r2
            java.util.Map r2 = kotlin.collections.MapsKt.mutableMapOf(r4)
            r4 = r0
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            androidx.compose.ui.text.JvmAnnotatedString_jvmKt$transform$1 r0 = new androidx.compose.ui.text.JvmAnnotatedString_jvmKt$transform$1
            r0.<init>(r3, r14, r13, r2)
            r8 = r0
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            r9 = 6
            r10 = 0
            r5 = 2
            r6 = 0
            r7 = 0
            kotlin.collections.CollectionsKt.windowed$default(r4, r5, r6, r7, r8, r9, r10)
            java.util.List r14 = r13.getSpanStylesOrNull$ui_text_release()
            r0 = 0
            if (r14 == 0) goto Lb9
            java.util.ArrayList r4 = new java.util.ArrayList
            int r5 = r14.size()
            r4.<init>(r5)
            int r5 = r14.size()
            r6 = r1
        L72:
            if (r6 >= r5) goto Lb6
            java.lang.Object r7 = r14.get(r6)
            r8 = r4
            java.util.Collection r8 = (java.util.Collection) r8
            androidx.compose.ui.text.AnnotatedString$Range r7 = (androidx.compose.ui.text.AnnotatedString.Range) r7
            androidx.compose.ui.text.AnnotatedString$Range r9 = new androidx.compose.ui.text.AnnotatedString$Range
            java.lang.Object r10 = r7.getItem()
            int r11 = r7.getStart()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            java.lang.Object r11 = r2.get(r11)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r11)
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            int r7 = r7.getEnd()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Object r7 = r2.get(r7)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            r9.<init>(r10, r11, r7)
            r8.add(r9)
            int r6 = r6 + 1
            goto L72
        Lb6:
            java.util.List r4 = (java.util.List) r4
            goto Lba
        Lb9:
            r4 = r0
        Lba:
            java.util.List r14 = r13.getParagraphStylesOrNull$ui_text_release()
            if (r14 == 0) goto L115
            java.util.ArrayList r5 = new java.util.ArrayList
            int r6 = r14.size()
            r5.<init>(r6)
            int r6 = r14.size()
            r7 = r1
        Lce:
            if (r7 >= r6) goto L112
            java.lang.Object r8 = r14.get(r7)
            r9 = r5
            java.util.Collection r9 = (java.util.Collection) r9
            androidx.compose.ui.text.AnnotatedString$Range r8 = (androidx.compose.ui.text.AnnotatedString.Range) r8
            androidx.compose.ui.text.AnnotatedString$Range r10 = new androidx.compose.ui.text.AnnotatedString$Range
            java.lang.Object r11 = r8.getItem()
            int r12 = r8.getStart()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.Object r12 = r2.get(r12)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r12)
            java.lang.Number r12 = (java.lang.Number) r12
            int r12 = r12.intValue()
            int r8 = r8.getEnd()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.Object r8 = r2.get(r8)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            r10.<init>(r11, r12, r8)
            r9.add(r10)
            int r7 = r7 + 1
            goto Lce
        L112:
            java.util.List r5 = (java.util.List) r5
            goto L116
        L115:
            r5 = r0
        L116:
            java.util.List r13 = r13.getAnnotations$ui_text_release()
            if (r13 == 0) goto L170
            java.util.ArrayList r14 = new java.util.ArrayList
            int r0 = r13.size()
            r14.<init>(r0)
            int r0 = r13.size()
        L129:
            if (r1 >= r0) goto L16d
            java.lang.Object r6 = r13.get(r1)
            r7 = r14
            java.util.Collection r7 = (java.util.Collection) r7
            androidx.compose.ui.text.AnnotatedString$Range r6 = (androidx.compose.ui.text.AnnotatedString.Range) r6
            androidx.compose.ui.text.AnnotatedString$Range r8 = new androidx.compose.ui.text.AnnotatedString$Range
            java.lang.Object r9 = r6.getItem()
            int r10 = r6.getStart()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.Object r10 = r2.get(r10)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r10)
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            int r6 = r6.getEnd()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Object r6 = r2.get(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            r8.<init>(r9, r10, r6)
            r7.add(r8)
            int r1 = r1 + 1
            goto L129
        L16d:
            r0 = r14
            java.util.List r0 = (java.util.List) r0
        L170:
            androidx.compose.ui.text.AnnotatedString r13 = new androidx.compose.ui.text.AnnotatedString
            T r14 = r3.element
            java.lang.String r14 = (java.lang.String) r14
            r13.<init>(r14, r4, r5, r0)
            return r13
    }
}
