package androidx.compose.runtime.collection;
/* compiled from: ScatterSetWrapper.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\"\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a'\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0005H\u0080\b\u001a1\u0010\u0006\u001a\u00020\u0007\"\b\b\u0000\u0010\b*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\b0\u00022\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u00020\u00070\u0005H\u0080\b\u001a\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\b0\u0002\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u0002H\b0\nH\u0000¨\u0006\u000b"}, d2 = {"fastAny", "", "", "", "block", "Lkotlin/Function1;", "fastForEach", "", "T", "wrapIntoSet", "Landroidx/collection/ScatterSet;", "runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ScatterSetWrapperKt {
    public static final boolean fastAny(java.util.Set<? extends java.lang.Object> r14, kotlin.jvm.functions.Function1<java.lang.Object, java.lang.Boolean> r15) {
            boolean r0 = r14 instanceof androidx.compose.runtime.collection.ScatterSetWrapper
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L58
            androidx.compose.runtime.collection.ScatterSetWrapper r14 = (androidx.compose.runtime.collection.ScatterSetWrapper) r14
            androidx.collection.ScatterSet r14 = r14.getSet$runtime_release()
            java.lang.Object[] r0 = r14.elements
            long[] r14 = r14.metadata
            int r3 = r14.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto L67
            r4 = r2
        L16:
            r5 = r14[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L53
            int r7 = r4 - r3
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r2
        L30:
            if (r9 >= r7) goto L51
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L4d
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r0[r10]
            java.lang.Object r10 = r15.invoke(r10)
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L4d
            goto L83
        L4d:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L30
        L51:
            if (r7 != r8) goto L67
        L53:
            if (r4 == r3) goto L67
            int r4 = r4 + 1
            goto L16
        L58:
            java.lang.Iterable r14 = (java.lang.Iterable) r14
            boolean r0 = r14 instanceof java.util.Collection
            if (r0 == 0) goto L69
            r0 = r14
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L69
        L67:
            r1 = r2
            goto L83
        L69:
            java.util.Iterator r14 = r14.iterator()
        L6d:
            boolean r0 = r14.hasNext()
            if (r0 == 0) goto L67
            java.lang.Object r0 = r14.next()
            java.lang.Object r0 = r15.invoke(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L6d
        L83:
            return r1
    }

    public static final <T> void fastForEach(java.util.Set<? extends T> r13, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r14) {
            boolean r0 = r13 instanceof androidx.compose.runtime.collection.ScatterSetWrapper
            if (r0 == 0) goto L4d
            androidx.compose.runtime.collection.ScatterSetWrapper r13 = (androidx.compose.runtime.collection.ScatterSetWrapper) r13
            androidx.collection.ScatterSet r13 = r13.getSet$runtime_release()
            java.lang.Object[] r0 = r13.elements
            long[] r13 = r13.metadata
            int r1 = r13.length
            int r1 = r1 + (-2)
            if (r1 < 0) goto L61
            r2 = 0
            r3 = r2
        L15:
            r4 = r13[r3]
            long r6 = ~r4
            r8 = 7
            long r6 = r6 << r8
            long r6 = r6 & r4
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto L48
            int r6 = r3 - r1
            int r6 = ~r6
            int r6 = r6 >>> 31
            r7 = 8
            int r6 = 8 - r6
            r8 = r2
        L2f:
            if (r8 >= r6) goto L46
            r9 = 255(0xff, double:1.26E-321)
            long r9 = r9 & r4
            r11 = 128(0x80, double:6.3E-322)
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 >= 0) goto L42
            int r9 = r3 << 3
            int r9 = r9 + r8
            r9 = r0[r9]
            r14.invoke(r9)
        L42:
            long r4 = r4 >> r7
            int r8 = r8 + 1
            goto L2f
        L46:
            if (r6 != r7) goto L61
        L48:
            if (r3 == r1) goto L61
            int r3 = r3 + 1
            goto L15
        L4d:
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.Iterator r13 = r13.iterator()
        L53:
            boolean r0 = r13.hasNext()
            if (r0 == 0) goto L61
            java.lang.Object r0 = r13.next()
            r14.invoke(r0)
            goto L53
        L61:
            return
    }

    public static final <T> java.util.Set<T> wrapIntoSet(androidx.collection.ScatterSet<T> r1) {
            androidx.compose.runtime.collection.ScatterSetWrapper r0 = new androidx.compose.runtime.collection.ScatterSetWrapper
            r0.<init>(r1)
            java.util.Set r0 = (java.util.Set) r0
            return r0
    }
}
