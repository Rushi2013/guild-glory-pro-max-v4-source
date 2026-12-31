package androidx.compose.ui.text.android;
/* compiled from: ListUtils.android.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u001a8\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\u0005H\u0080\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001\u001a]\u0010\u0006\u001a\u0002H\u0007\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\b\"\u0010\b\u0002\u0010\u0007*\n\u0012\u0006\b\u0000\u0012\u0002H\b0\t*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\n\u001a\u0002H\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\b0\u0005H\u0080\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0002\u0010\f\u001aJ\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\b0\u0003\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\b*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\b0\u000eH\u0080\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¨\u0006\u000f"}, d2 = {"fastForEach", "", "T", "", "action", "Lkotlin/Function1;", "fastMapTo", "C", "R", "", "destination", "transform", "(Ljava/util/List;Ljava/util/Collection;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;", "fastZipWithNext", "Lkotlin/Function2;", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ListUtils_androidKt {
    public static final <T> void fastForEach(java.util.List<? extends T> r3, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r4) {
            int r0 = r3.size()
            r1 = 0
        L5:
            if (r1 >= r0) goto L11
            java.lang.Object r2 = r3.get(r1)
            r4.invoke(r2)
            int r1 = r1 + 1
            goto L5
        L11:
            return
    }

    public static final <T, R, C extends java.util.Collection<? super R>> C fastMapTo(java.util.List<? extends T> r3, C r4, kotlin.jvm.functions.Function1<? super T, ? extends R> r5) {
            int r0 = r3.size()
            r1 = 0
        L5:
            if (r1 >= r0) goto L15
            java.lang.Object r2 = r3.get(r1)
            java.lang.Object r2 = r5.invoke(r2)
            r4.add(r2)
            int r1 = r1 + 1
            goto L5
        L15:
            return r4
    }

    public static final <T, R> java.util.List<R> fastZipWithNext(java.util.List<? extends T> r5, kotlin.jvm.functions.Function2<? super T, ? super T, ? extends R> r6) {
            int r0 = r5.size()
            if (r0 == 0) goto L30
            int r0 = r5.size()
            r1 = 1
            if (r0 != r1) goto Le
            goto L30
        Le:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
            r1 = 0
            java.lang.Object r2 = r5.get(r1)
            int r3 = kotlin.collections.CollectionsKt.getLastIndex(r5)
        L1e:
            if (r1 >= r3) goto L2f
            int r1 = r1 + 1
            java.lang.Object r4 = r5.get(r1)
            java.lang.Object r2 = r6.invoke(r2, r4)
            r0.add(r2)
            r2 = r4
            goto L1e
        L2f:
            return r0
        L30:
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
            return r5
    }
}
