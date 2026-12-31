package androidx.collection;
/* compiled from: FloatList.kt */
@kotlin.Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0014\u001a\u00020\u0015J:\u0010\u0014\u001a\u00020\u00152!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00150\u0017H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J\u0011\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0018H\u0086\u0002J\u000e\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u0000J\u0006\u0010\u001f\u001a\u00020\u0003J:\u0010\u001f\u001a\u00020\u00032!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00150\u0017H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J\u0010\u0010 \u001a\u00020\u00182\b\b\u0001\u0010!\u001a\u00020\u0003J9\u0010\"\u001a\u00020\u00182\b\b\u0001\u0010!\u001a\u00020\u00032!\u0010#\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\u00180\u0017H\u0086\bø\u0001\u0000J\u0013\u0010$\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u0006\u0010&\u001a\u00020\u0018J:\u0010&\u001a\u00020\u00182!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00150\u0017H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001Jb\u0010'\u001a\u0002H(\"\u0004\b\u0000\u0010(2\u0006\u0010)\u001a\u0002H(26\u0010*\u001a2\u0012\u0013\u0012\u0011H(¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(,\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u0002H(0+H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0002\u0010-Jw\u0010.\u001a\u0002H(\"\u0004\b\u0000\u0010(2\u0006\u0010)\u001a\u0002H(2K\u0010*\u001aG\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(!\u0012\u0013\u0012\u0011H(¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(,\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u0002H(0/H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0002\u00100Jb\u00101\u001a\u0002H(\"\u0004\b\u0000\u0010(2\u0006\u0010)\u001a\u0002H(26\u0010*\u001a2\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u0011H(¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(,\u0012\u0004\u0012\u0002H(0+H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0002\u0010-Jw\u00102\u001a\u0002H(\"\u0004\b\u0000\u0010(2\u0006\u0010)\u001a\u0002H(2K\u0010*\u001aG\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(!\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u0011H(¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(,\u0012\u0004\u0012\u0002H(0/H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0002\u00100J:\u00103\u001a\u0002042!\u00105\u001a\u001d\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u0002040\u0017H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001JO\u00106\u001a\u00020426\u00105\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(!\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u0002040+H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J:\u00107\u001a\u0002042!\u00105\u001a\u001d\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u0002040\u0017H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001JO\u00108\u001a\u00020426\u00105\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(!\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u0002040+H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J\u0013\u00109\u001a\u00020\u00182\b\b\u0001\u0010!\u001a\u00020\u0003H\u0086\u0002J\b\u0010:\u001a\u00020\u0003H\u0016J\u000e\u0010;\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0018J:\u0010<\u001a\u00020\u00032!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00150\u0017H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J:\u0010=\u001a\u00020\u00032!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00150\u0017H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J\u0006\u0010>\u001a\u00020\u0015J\u0006\u0010?\u001a\u00020\u0015J:\u0010@\u001a\u00020A2\b\b\u0002\u0010B\u001a\u00020C2\b\b\u0002\u0010D\u001a\u00020C2\b\b\u0002\u0010E\u001a\u00020C2\b\b\u0002\u0010F\u001a\u00020\u00032\b\b\u0002\u0010G\u001a\u00020CH\u0007JT\u0010@\u001a\u00020A2\b\b\u0002\u0010B\u001a\u00020C2\b\b\u0002\u0010D\u001a\u00020C2\b\b\u0002\u0010E\u001a\u00020C2\b\b\u0002\u0010F\u001a\u00020\u00032\b\b\u0002\u0010G\u001a\u00020C2\u0014\b\u0004\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020C0\u0017H\u0087\bø\u0001\u0000J\u0006\u0010I\u001a\u00020\u0018J:\u0010I\u001a\u00020\u00182!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00150\u0017H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J\u000e\u0010J\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0018J\u0006\u0010K\u001a\u00020\u0015J:\u0010L\u001a\u00020\u00152!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00150\u0017H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J\b\u0010M\u001a\u00020AH\u0016R\u0018\u0010\u0005\u001a\u00020\u00038\u0000@\u0000X\u0081\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u00020\t8\u0000@\u0000X\u0081\u000e¢\u0006\b\n\u0000\u0012\u0004\b\n\u0010\u0007R\u0012\u0010\u000b\u001a\u00020\f8Æ\u0002¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0012\u0010\u000f\u001a\u00020\u00038Ç\u0002¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00038G¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011\u0082\u0001\u0001N\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006O"}, d2 = {"Landroidx/collection/FloatList;", "", "initialCapacity", "", "(I)V", "_size", "get_size$annotations", "()V", "content", "", "getContent$annotations", "indices", "Lkotlin/ranges/IntRange;", "getIndices", "()Lkotlin/ranges/IntRange;", "lastIndex", "getLastIndex", "()I", "size", "getSize", "any", "", "predicate", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "element", "contains", "containsAll", "elements", "count", "elementAt", "index", "elementAtOrElse", "defaultValue", "equals", "other", "first", "fold", "R", "initial", "operation", "Lkotlin/Function2;", "acc", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "foldIndexed", "Lkotlin/Function3;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Ljava/lang/Object;", "foldRight", "foldRightIndexed", "forEach", "", "block", "forEachIndexed", "forEachReversed", "forEachReversedIndexed", "get", "hashCode", "indexOf", "indexOfFirst", "indexOfLast", "isEmpty", "isNotEmpty", "joinToString", "", "separator", "", "prefix", "postfix", "limit", "truncated", "transform", "last", "lastIndexOf", "none", "reversedAny", "toString", "Landroidx/collection/MutableFloatList;", "collection"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class FloatList {
    public int _size;
    public float[] content;

    private FloatList(int r1) {
            r0 = this;
            r0.<init>()
            if (r1 != 0) goto La
            float[] r1 = androidx.collection.FloatSetKt.getEmptyFloatArray()
            goto Lc
        La:
            float[] r1 = new float[r1]
        Lc:
            r0.content = r1
            return
    }

    public /* synthetic */ FloatList(int r1, kotlin.jvm.internal.DefaultConstructorMarker r2) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public static /* synthetic */ void getContent$annotations() {
            return
    }

    public static /* synthetic */ void get_size$annotations() {
            return
    }

    public static /* synthetic */ java.lang.String joinToString$default(androidx.collection.FloatList r3, java.lang.CharSequence r4, java.lang.CharSequence r5, java.lang.CharSequence r6, int r7, java.lang.CharSequence r8, int r9, java.lang.Object r10) {
            if (r10 != 0) goto L37
            r10 = r9 & 1
            if (r10 == 0) goto La
            java.lang.String r4 = ", "
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
        La:
            r10 = r9 & 2
            java.lang.String r0 = ""
            if (r10 == 0) goto L13
            r5 = r0
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
        L13:
            r10 = r5
            r5 = r9 & 4
            if (r5 == 0) goto L1b
            r6 = r0
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
        L1b:
            r0 = r6
            r5 = r9 & 8
            if (r5 == 0) goto L21
            r7 = -1
        L21:
            r1 = r7
            r5 = r9 & 16
            if (r5 == 0) goto L2b
            java.lang.String r5 = "..."
            r8 = r5
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
        L2b:
            r2 = r8
            r5 = r3
            r6 = r4
            r7 = r10
            r8 = r0
            r9 = r1
            r10 = r2
            java.lang.String r3 = r5.joinToString(r6, r7, r8, r9, r10)
            return r3
        L37:
            java.lang.UnsupportedOperationException r3 = new java.lang.UnsupportedOperationException
            java.lang.String r4 = "Super calls with default arguments not supported in this target, function: joinToString"
            r3.<init>(r4)
            throw r3
    }

    public static /* synthetic */ java.lang.String joinToString$default(androidx.collection.FloatList r1, java.lang.CharSequence r2, java.lang.CharSequence r3, java.lang.CharSequence r4, int r5, java.lang.CharSequence r6, kotlin.jvm.functions.Function1 r7, int r8, java.lang.Object r9) {
            if (r9 != 0) goto L7b
            r9 = r8 & 1
            if (r9 == 0) goto La
            java.lang.String r2 = ", "
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
        La:
            r9 = r8 & 2
            java.lang.String r0 = ""
            if (r9 == 0) goto L13
            r3 = r0
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
        L13:
            r9 = r8 & 4
            if (r9 == 0) goto L1a
            r4 = r0
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
        L1a:
            r9 = r8 & 8
            if (r9 == 0) goto L1f
            r5 = -1
        L1f:
            r8 = r8 & 16
            if (r8 == 0) goto L27
            java.lang.String r6 = "..."
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
        L27:
            java.lang.String r8 = "separator"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r8)
            java.lang.String r8 = "prefix"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r8)
            java.lang.String r8 = "postfix"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r8)
            java.lang.String r8 = "truncated"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r8)
            java.lang.String r8 = "transform"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r8)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r3)
            float[] r3 = r1.content
            int r1 = r1._size
            r9 = 0
        L4f:
            if (r9 >= r1) goto L6e
            r0 = r3[r9]
            if (r9 != r5) goto L59
            r8.append(r6)
            goto L71
        L59:
            if (r9 == 0) goto L5e
            r8.append(r2)
        L5e:
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Object r0 = r7.invoke(r0)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r8.append(r0)
            int r9 = r9 + 1
            goto L4f
        L6e:
            r8.append(r4)
        L71:
            java.lang.String r1 = r8.toString()
            java.lang.String r2 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            return r1
        L7b:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Super calls with default arguments not supported in this target, function: joinToString"
            r1.<init>(r2)
            throw r1
    }

    public final boolean any() {
            r1 = this;
            boolean r0 = r1.isNotEmpty()
            return r0
    }

    public final boolean any(kotlin.jvm.functions.Function1<? super java.lang.Float, java.lang.Boolean> r6) {
            r5 = this;
            java.lang.String r0 = "predicate"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            float[] r0 = r5.content
            int r1 = r5._size
            r2 = 0
            r3 = r2
        Lb:
            if (r3 >= r1) goto L24
            r4 = r0[r3]
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            java.lang.Object r4 = r6.invoke(r4)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L21
            r6 = 1
            return r6
        L21:
            int r3 = r3 + 1
            goto Lb
        L24:
            return r2
    }

    public final boolean contains(float r6) {
            r5 = this;
            float[] r0 = r5.content
            int r1 = r5._size
            r2 = 0
            r3 = r2
        L6:
            if (r3 >= r1) goto L13
            r4 = r0[r3]
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 != 0) goto L10
            r6 = 1
            return r6
        L10:
            int r3 = r3 + 1
            goto L6
        L13:
            return r2
    }

    public final boolean containsAll(androidx.collection.FloatList r5) {
            r4 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            int r0 = r5._size
            r1 = 0
            kotlin.ranges.IntRange r0 = kotlin.ranges.RangesKt.until(r1, r0)
            int r2 = r0.getFirst()
            int r0 = r0.getLast()
            if (r2 > r0) goto L26
        L16:
            float r3 = r5.get(r2)
            boolean r3 = r4.contains(r3)
            if (r3 != 0) goto L21
            return r1
        L21:
            if (r2 == r0) goto L26
            int r2 = r2 + 1
            goto L16
        L26:
            r5 = 1
            return r5
    }

    public final int count() {
            r1 = this;
            int r0 = r1._size
            return r0
    }

    public final int count(kotlin.jvm.functions.Function1<? super java.lang.Float, java.lang.Boolean> r6) {
            r5 = this;
            java.lang.String r0 = "predicate"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            float[] r0 = r5.content
            int r1 = r5._size
            r2 = 0
            r3 = r2
        Lb:
            if (r2 >= r1) goto L24
            r4 = r0[r2]
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            java.lang.Object r4 = r6.invoke(r4)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L21
            int r3 = r3 + 1
        L21:
            int r2 = r2 + 1
            goto Lb
        L24:
            return r3
    }

    public final float elementAt(int r4) {
            r3 = this;
            if (r4 < 0) goto Lb
            int r0 = r3._size
            if (r4 >= r0) goto Lb
            float[] r0 = r3.content
            r4 = r0[r4]
            return r4
        Lb:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Index "
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r1 = " must be in 0.."
            java.lang.StringBuilder r4 = r4.append(r1)
            int r1 = r3._size
            int r1 = r1 + (-1)
            java.lang.StringBuilder r4 = r4.append(r1)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
    }

    public final float elementAtOrElse(int r2, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Float> r3) {
            r1 = this;
            java.lang.String r0 = "defaultValue"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            if (r2 < 0) goto L10
            int r0 = r1._size
            if (r2 >= r0) goto L10
            float[] r3 = r1.content
            r2 = r3[r2]
            return r2
        L10:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r2 = r3.invoke(r2)
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            return r2
    }

    public boolean equals(java.lang.Object r7) {
            r6 = this;
            boolean r0 = r7 instanceof androidx.collection.FloatList
            r1 = 0
            if (r0 == 0) goto L30
            androidx.collection.FloatList r7 = (androidx.collection.FloatList) r7
            int r0 = r7._size
            int r2 = r6._size
            if (r0 == r2) goto Le
            goto L30
        Le:
            float[] r0 = r6.content
            float[] r7 = r7.content
            kotlin.ranges.IntRange r2 = kotlin.ranges.RangesKt.until(r1, r2)
            int r3 = r2.getFirst()
            int r2 = r2.getLast()
            if (r3 > r2) goto L2e
        L20:
            r4 = r0[r3]
            r5 = r7[r3]
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L2d
            if (r3 == r2) goto L2e
            int r3 = r3 + 1
            goto L20
        L2d:
            return r1
        L2e:
            r7 = 1
            return r7
        L30:
            return r1
    }

    public final float first() {
            r2 = this;
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto Lc
            float[] r0 = r2.content
            r1 = 0
            r0 = r0[r1]
            return r0
        Lc:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            java.lang.String r1 = "FloatList is empty."
            r0.<init>(r1)
            throw r0
    }

    public final float first(kotlin.jvm.functions.Function1<? super java.lang.Float, java.lang.Boolean> r6) {
            r5 = this;
            java.lang.String r0 = "predicate"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            float[] r0 = r5.content
            int r1 = r5._size
            r2 = 0
        La:
            if (r2 >= r1) goto L22
            r3 = r0[r2]
            java.lang.Float r4 = java.lang.Float.valueOf(r3)
            java.lang.Object r4 = r6.invoke(r4)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L1f
            return r3
        L1f:
            int r2 = r2 + 1
            goto La
        L22:
            java.util.NoSuchElementException r6 = new java.util.NoSuchElementException
            java.lang.String r0 = "FloatList contains no element matching the predicate."
            r6.<init>(r0)
            throw r6
    }

    public final <R> R fold(R r5, kotlin.jvm.functions.Function2<? super R, ? super java.lang.Float, ? extends R> r6) {
            r4 = this;
            java.lang.String r0 = "operation"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            float[] r0 = r4.content
            int r1 = r4._size
            r2 = 0
        La:
            if (r2 >= r1) goto L19
            r3 = r0[r2]
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            java.lang.Object r5 = r6.invoke(r5, r3)
            int r2 = r2 + 1
            goto La
        L19:
            return r5
    }

    public final <R> R foldIndexed(R r6, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super R, ? super java.lang.Float, ? extends R> r7) {
            r5 = this;
            java.lang.String r0 = "operation"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            float[] r0 = r5.content
            int r1 = r5._size
            r2 = 0
        La:
            if (r2 >= r1) goto L1d
            r3 = r0[r2]
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            java.lang.Object r6 = r7.invoke(r4, r6, r3)
            int r2 = r2 + 1
            goto La
        L1d:
            return r6
    }

    public final <R> R foldRight(R r4, kotlin.jvm.functions.Function2<? super java.lang.Float, ? super R, ? extends R> r5) {
            r3 = this;
            java.lang.String r0 = "operation"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            float[] r0 = r3.content
            int r1 = r3._size
            int r1 = r1 + (-1)
        Lb:
            r2 = -1
            if (r2 >= r1) goto L1b
            r2 = r0[r1]
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            java.lang.Object r4 = r5.invoke(r2, r4)
            int r1 = r1 + (-1)
            goto Lb
        L1b:
            return r4
    }

    public final <R> R foldRightIndexed(R r5, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super java.lang.Float, ? super R, ? extends R> r6) {
            r4 = this;
            java.lang.String r0 = "operation"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            float[] r0 = r4.content
            int r1 = r4._size
            int r1 = r1 + (-1)
        Lb:
            r2 = -1
            if (r2 >= r1) goto L1f
            r2 = r0[r1]
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            java.lang.Object r5 = r6.invoke(r3, r2, r5)
            int r1 = r1 + (-1)
            goto Lb
        L1f:
            return r5
    }

    public final void forEach(kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r5) {
            r4 = this;
            java.lang.String r0 = "block"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            float[] r0 = r4.content
            int r1 = r4._size
            r2 = 0
        La:
            if (r2 >= r1) goto L18
            r3 = r0[r2]
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            r5.invoke(r3)
            int r2 = r2 + 1
            goto La
        L18:
            return
    }

    public final void forEachIndexed(kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Float, kotlin.Unit> r6) {
            r5 = this;
            java.lang.String r0 = "block"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            float[] r0 = r5.content
            int r1 = r5._size
            r2 = 0
        La:
            if (r2 >= r1) goto L1c
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            r4 = r0[r2]
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            r6.invoke(r3, r4)
            int r2 = r2 + 1
            goto La
        L1c:
            return
    }

    public final void forEachReversed(kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r4) {
            r3 = this;
            java.lang.String r0 = "block"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            float[] r0 = r3.content
            int r1 = r3._size
            int r1 = r1 + (-1)
        Lb:
            r2 = -1
            if (r2 >= r1) goto L1a
            r2 = r0[r1]
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            r4.invoke(r2)
            int r1 = r1 + (-1)
            goto Lb
        L1a:
            return
    }

    public final void forEachReversedIndexed(kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Float, kotlin.Unit> r5) {
            r4 = this;
            java.lang.String r0 = "block"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            float[] r0 = r4.content
            int r1 = r4._size
            int r1 = r1 + (-1)
        Lb:
            r2 = -1
            if (r2 >= r1) goto L1e
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            r3 = r0[r1]
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            r5.invoke(r2, r3)
            int r1 = r1 + (-1)
            goto Lb
        L1e:
            return
    }

    public final float get(int r4) {
            r3 = this;
            if (r4 < 0) goto Lb
            int r0 = r3._size
            if (r4 >= r0) goto Lb
            float[] r0 = r3.content
            r4 = r0[r4]
            return r4
        Lb:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Index "
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r1 = " must be in 0.."
            java.lang.StringBuilder r4 = r4.append(r1)
            int r1 = r3._size
            int r1 = r1 + (-1)
            java.lang.StringBuilder r4 = r4.append(r1)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
    }

    public final kotlin.ranges.IntRange getIndices() {
            r2 = this;
            r0 = 0
            int r1 = r2._size
            kotlin.ranges.IntRange r0 = kotlin.ranges.RangesKt.until(r0, r1)
            return r0
    }

    public final int getLastIndex() {
            r1 = this;
            int r0 = r1._size
            int r0 = r0 + (-1)
            return r0
    }

    public final int getSize() {
            r1 = this;
            int r0 = r1._size
            return r0
    }

    public int hashCode() {
            r5 = this;
            float[] r0 = r5.content
            int r1 = r5._size
            r2 = 0
            r3 = r2
        L6:
            if (r2 >= r1) goto L14
            r4 = r0[r2]
            int r4 = java.lang.Float.hashCode(r4)
            int r4 = r4 * 31
            int r3 = r3 + r4
            int r2 = r2 + 1
            goto L6
        L14:
            return r3
    }

    public final int indexOf(float r5) {
            r4 = this;
            float[] r0 = r4.content
            int r1 = r4._size
            r2 = 0
        L5:
            if (r2 >= r1) goto L11
            r3 = r0[r2]
            int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r3 != 0) goto Le
            return r2
        Le:
            int r2 = r2 + 1
            goto L5
        L11:
            r5 = -1
            return r5
    }

    public final int indexOfFirst(kotlin.jvm.functions.Function1<? super java.lang.Float, java.lang.Boolean> r5) {
            r4 = this;
            java.lang.String r0 = "predicate"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            float[] r0 = r4.content
            int r1 = r4._size
            r2 = 0
        La:
            if (r2 >= r1) goto L22
            r3 = r0[r2]
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            java.lang.Object r3 = r5.invoke(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L1f
            return r2
        L1f:
            int r2 = r2 + 1
            goto La
        L22:
            r5 = -1
            return r5
    }

    public final int indexOfLast(kotlin.jvm.functions.Function1<? super java.lang.Float, java.lang.Boolean> r4) {
            r3 = this;
            java.lang.String r0 = "predicate"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            float[] r0 = r3.content
            int r1 = r3._size
            int r1 = r1 + (-1)
        Lb:
            r2 = -1
            if (r2 >= r1) goto L24
            r2 = r0[r1]
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            java.lang.Object r2 = r4.invoke(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L21
            return r1
        L21:
            int r1 = r1 + (-1)
            goto Lb
        L24:
            return r2
    }

    public final boolean isEmpty() {
            r1 = this;
            int r0 = r1._size
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public final boolean isNotEmpty() {
            r1 = this;
            int r0 = r1._size
            if (r0 == 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public final java.lang.String joinToString() {
            r8 = this;
            r6 = 31
            r7 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r0 = r8
            java.lang.String r0 = joinToString$default(r0, r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    public final java.lang.String joinToString(java.lang.CharSequence r10) {
            r9 = this;
            java.lang.String r0 = "separator"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r7 = 30
            r8 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r1 = r9
            r2 = r10
            java.lang.String r10 = joinToString$default(r1, r2, r3, r4, r5, r6, r7, r8)
            return r10
    }

    public final java.lang.String joinToString(java.lang.CharSequence r10, java.lang.CharSequence r11) {
            r9 = this;
            java.lang.String r0 = "separator"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "prefix"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            r7 = 28
            r8 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r1 = r9
            r2 = r10
            r3 = r11
            java.lang.String r10 = joinToString$default(r1, r2, r3, r4, r5, r6, r7, r8)
            return r10
    }

    public final java.lang.String joinToString(java.lang.CharSequence r10, java.lang.CharSequence r11, java.lang.CharSequence r12) {
            r9 = this;
            java.lang.String r0 = "separator"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "prefix"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "postfix"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            r7 = 24
            r8 = 0
            r5 = 0
            r6 = 0
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            java.lang.String r10 = joinToString$default(r1, r2, r3, r4, r5, r6, r7, r8)
            return r10
    }

    public final java.lang.String joinToString(java.lang.CharSequence r10, java.lang.CharSequence r11, java.lang.CharSequence r12, int r13) {
            r9 = this;
            java.lang.String r0 = "separator"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "prefix"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "postfix"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            r7 = 16
            r8 = 0
            r6 = 0
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            java.lang.String r10 = joinToString$default(r1, r2, r3, r4, r5, r6, r7, r8)
            return r10
    }

    public final java.lang.String joinToString(java.lang.CharSequence r5, java.lang.CharSequence r6, java.lang.CharSequence r7, int r8, java.lang.CharSequence r9) {
            r4 = this;
            java.lang.String r0 = "separator"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "prefix"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "postfix"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "truncated"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r6)
            float[] r6 = r4.content
            int r1 = r4._size
            r2 = 0
        L22:
            if (r2 >= r1) goto L37
            r3 = r6[r2]
            if (r2 != r8) goto L2c
            r0.append(r9)
            goto L3a
        L2c:
            if (r2 == 0) goto L31
            r0.append(r5)
        L31:
            r0.append(r3)
            int r2 = r2 + 1
            goto L22
        L37:
            r0.append(r7)
        L3a:
            java.lang.String r5 = r0.toString()
            java.lang.String r6 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            return r5
    }

    public final java.lang.String joinToString(java.lang.CharSequence r5, java.lang.CharSequence r6, java.lang.CharSequence r7, int r8, java.lang.CharSequence r9, kotlin.jvm.functions.Function1<? super java.lang.Float, ? extends java.lang.CharSequence> r10) {
            r4 = this;
            java.lang.String r0 = "separator"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "prefix"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "postfix"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "truncated"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "transform"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r6)
            float[] r6 = r4.content
            int r1 = r4._size
            r2 = 0
        L28:
            if (r2 >= r1) goto L47
            r3 = r6[r2]
            if (r2 != r8) goto L32
            r0.append(r9)
            goto L4a
        L32:
            if (r2 == 0) goto L37
            r0.append(r5)
        L37:
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            java.lang.Object r3 = r10.invoke(r3)
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            r0.append(r3)
            int r2 = r2 + 1
            goto L28
        L47:
            r0.append(r7)
        L4a:
            java.lang.String r5 = r0.toString()
            java.lang.String r6 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            return r5
    }

    public final java.lang.String joinToString(java.lang.CharSequence r6, java.lang.CharSequence r7, java.lang.CharSequence r8, int r9, kotlin.jvm.functions.Function1<? super java.lang.Float, ? extends java.lang.CharSequence> r10) {
            r5 = this;
            java.lang.String r0 = "separator"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "prefix"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "postfix"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "transform"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "..."
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r7)
            float[] r7 = r5.content
            int r2 = r5._size
            r3 = 0
        L26:
            if (r3 >= r2) goto L45
            r4 = r7[r3]
            if (r3 != r9) goto L30
            r1.append(r0)
            goto L48
        L30:
            if (r3 == 0) goto L35
            r1.append(r6)
        L35:
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            java.lang.Object r4 = r10.invoke(r4)
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r1.append(r4)
            int r3 = r3 + 1
            goto L26
        L45:
            r1.append(r8)
        L48:
            java.lang.String r6 = r1.toString()
            java.lang.String r7 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r7)
            return r6
    }

    public final java.lang.String joinToString(java.lang.CharSequence r7, java.lang.CharSequence r8, java.lang.CharSequence r9, kotlin.jvm.functions.Function1<? super java.lang.Float, ? extends java.lang.CharSequence> r10) {
            r6 = this;
            java.lang.String r0 = "separator"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "prefix"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "postfix"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "transform"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "..."
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r8)
            float[] r8 = r6.content
            int r2 = r6._size
            r3 = 0
        L26:
            if (r3 >= r2) goto L46
            r4 = r8[r3]
            r5 = -1
            if (r3 != r5) goto L31
            r1.append(r0)
            goto L49
        L31:
            if (r3 == 0) goto L36
            r1.append(r7)
        L36:
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            java.lang.Object r4 = r10.invoke(r4)
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r1.append(r4)
            int r3 = r3 + 1
            goto L26
        L46:
            r1.append(r9)
        L49:
            java.lang.String r7 = r1.toString()
            java.lang.String r8 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r8)
            return r7
    }

    public final java.lang.String joinToString(java.lang.CharSequence r8, java.lang.CharSequence r9, kotlin.jvm.functions.Function1<? super java.lang.Float, ? extends java.lang.CharSequence> r10) {
            r7 = this;
            java.lang.String r0 = "separator"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "prefix"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "transform"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = ""
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            java.lang.String r1 = "..."
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r9)
            float[] r9 = r7.content
            int r3 = r7._size
            r4 = 0
        L25:
            if (r4 >= r3) goto L45
            r5 = r9[r4]
            r6 = -1
            if (r4 != r6) goto L30
            r2.append(r1)
            goto L48
        L30:
            if (r4 == 0) goto L35
            r2.append(r8)
        L35:
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            java.lang.Object r5 = r10.invoke(r5)
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            r2.append(r5)
            int r4 = r4 + 1
            goto L25
        L45:
            r2.append(r0)
        L48:
            java.lang.String r8 = r2.toString()
            java.lang.String r9 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r9)
            return r8
    }

    public final java.lang.String joinToString(java.lang.CharSequence r9, kotlin.jvm.functions.Function1<? super java.lang.Float, ? extends java.lang.CharSequence> r10) {
            r8 = this;
            java.lang.String r0 = "separator"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "transform"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = ""
            r1 = r0
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            java.lang.String r2 = "..."
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r1)
            float[] r1 = r8.content
            int r4 = r8._size
            r5 = 0
        L23:
            if (r5 >= r4) goto L43
            r6 = r1[r5]
            r7 = -1
            if (r5 != r7) goto L2e
            r3.append(r2)
            goto L46
        L2e:
            if (r5 == 0) goto L33
            r3.append(r9)
        L33:
            java.lang.Float r6 = java.lang.Float.valueOf(r6)
            java.lang.Object r6 = r10.invoke(r6)
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            r3.append(r6)
            int r5 = r5 + 1
            goto L23
        L43:
            r3.append(r0)
        L46:
            java.lang.String r9 = r3.toString()
            java.lang.String r10 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r10)
            return r9
    }

    public final java.lang.String joinToString(kotlin.jvm.functions.Function1<? super java.lang.Float, ? extends java.lang.CharSequence> r10) {
            r9 = this;
            java.lang.String r0 = "transform"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = ", "
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            java.lang.String r1 = ""
            r2 = r1
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            java.lang.String r3 = "..."
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r2)
            float[] r2 = r9.content
            int r5 = r9._size
            r6 = 0
        L22:
            if (r6 >= r5) goto L42
            r7 = r2[r6]
            r8 = -1
            if (r6 != r8) goto L2d
            r4.append(r3)
            goto L45
        L2d:
            if (r6 == 0) goto L32
            r4.append(r0)
        L32:
            java.lang.Float r7 = java.lang.Float.valueOf(r7)
            java.lang.Object r7 = r10.invoke(r7)
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            r4.append(r7)
            int r6 = r6 + 1
            goto L22
        L42:
            r4.append(r1)
        L45:
            java.lang.String r10 = r4.toString()
            java.lang.String r0 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r0)
            return r10
    }

    public final float last() {
            r2 = this;
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto Lf
            float[] r0 = r2.content
            int r1 = r2._size
            int r1 = r1 + (-1)
            r0 = r0[r1]
            return r0
        Lf:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            java.lang.String r1 = "FloatList is empty."
            r0.<init>(r1)
            throw r0
    }

    public final float last(kotlin.jvm.functions.Function1<? super java.lang.Float, java.lang.Boolean> r5) {
            r4 = this;
            java.lang.String r0 = "predicate"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            float[] r0 = r4.content
            int r1 = r4._size
            int r1 = r1 + (-1)
        Lb:
            r2 = -1
            if (r2 >= r1) goto L24
            r2 = r0[r1]
            java.lang.Float r3 = java.lang.Float.valueOf(r2)
            java.lang.Object r3 = r5.invoke(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L21
            return r2
        L21:
            int r1 = r1 + (-1)
            goto Lb
        L24:
            java.util.NoSuchElementException r5 = new java.util.NoSuchElementException
            java.lang.String r0 = "FloatList contains no element matching the predicate."
            r5.<init>(r0)
            throw r5
    }

    public final int lastIndexOf(float r4) {
            r3 = this;
            float[] r0 = r3.content
            int r1 = r3._size
            int r1 = r1 + (-1)
        L6:
            r2 = -1
            if (r2 >= r1) goto L13
            r2 = r0[r1]
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L10
            return r1
        L10:
            int r1 = r1 + (-1)
            goto L6
        L13:
            return r2
    }

    public final boolean none() {
            r1 = this;
            boolean r0 = r1.isEmpty()
            return r0
    }

    public final boolean reversedAny(kotlin.jvm.functions.Function1<? super java.lang.Float, java.lang.Boolean> r5) {
            r4 = this;
            java.lang.String r0 = "predicate"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            float[] r0 = r4.content
            int r1 = r4._size
            r2 = 1
            int r1 = r1 - r2
        Lb:
            r3 = -1
            if (r3 >= r1) goto L24
            r3 = r0[r1]
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            java.lang.Object r3 = r5.invoke(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L21
            return r2
        L21:
            int r1 = r1 + (-1)
            goto Lb
        L24:
            r5 = 0
            return r5
    }

    public java.lang.String toString() {
            r9 = this;
            java.lang.String r0 = "["
            r3 = r0
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            java.lang.String r0 = "]"
            r4 = r0
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r7 = 25
            r8 = 0
            r2 = 0
            r5 = 0
            r6 = 0
            r1 = r9
            java.lang.String r0 = joinToString$default(r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }
}
