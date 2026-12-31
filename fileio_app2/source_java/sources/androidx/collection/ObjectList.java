package androidx.collection;
/* compiled from: ObjectList.kt */
@kotlin.Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u001c\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0006\u0010\u0016\u001a\u00020\u0017J:\u0010\u0016\u001a\u00020\u00172!\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00170\u0019H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J\u000e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001eH&J\u0016\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0002\u0010 J\u0014\u0010!\u001a\u00020\u00172\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000J\u0019\u0010!\u001a\u00020\u00172\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0002\u0010#J\u0014\u0010!\u001a\u00020\u00172\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000$J\u0014\u0010!\u001a\u00020\u00172\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u001eJ\u0006\u0010%\u001a\u00020\u0004J:\u0010%\u001a\u00020\u00042!\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00170\u0019H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J\u0015\u0010&\u001a\u00028\u00002\b\b\u0001\u0010'\u001a\u00020\u0004¢\u0006\u0002\u0010(J>\u0010)\u001a\u00028\u00002\b\b\u0001\u0010'\u001a\u00020\u00042!\u0010*\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b('\u0012\u0004\u0012\u00028\u00000\u0019H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010+J\u0013\u0010,\u001a\u00020\u00172\b\u0010-\u001a\u0004\u0018\u00010\u0002H\u0096\u0002J\u000b\u0010.\u001a\u00028\u0000¢\u0006\u0002\u0010/J?\u0010.\u001a\u00028\u00002!\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00170\u0019H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0002\u00100J\u0010\u00101\u001a\u0004\u0018\u00018\u0000H\u0086\b¢\u0006\u0002\u0010/JA\u00101\u001a\u0004\u0018\u00018\u00002!\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00170\u0019H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0002\u00100Jb\u00102\u001a\u0002H3\"\u0004\b\u0001\u001032\u0006\u00104\u001a\u0002H326\u00105\u001a2\u0012\u0013\u0012\u0011H3¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(7\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u0002H306H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0002\u00108Jw\u00109\u001a\u0002H3\"\u0004\b\u0001\u001032\u0006\u00104\u001a\u0002H32K\u00105\u001aG\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b('\u0012\u0013\u0012\u0011H3¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(7\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u0002H30:H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0002\u0010;Jb\u0010<\u001a\u0002H3\"\u0004\b\u0001\u001032\u0006\u00104\u001a\u0002H326\u00105\u001a2\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u0011H3¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(7\u0012\u0004\u0012\u0002H306H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0002\u00108Jw\u0010=\u001a\u0002H3\"\u0004\b\u0001\u001032\u0006\u00104\u001a\u0002H32K\u00105\u001aG\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b('\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u0011H3¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(7\u0012\u0004\u0012\u0002H30:H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0002\u0010;J:\u0010>\u001a\u00020?2!\u0010@\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020?0\u0019H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001JO\u0010A\u001a\u00020?26\u0010@\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b('\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020?06H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J:\u0010B\u001a\u00020?2!\u0010@\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020?0\u0019H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001JO\u0010C\u001a\u00020?26\u0010@\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b('\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020?06H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J\u0018\u0010D\u001a\u00028\u00002\b\b\u0001\u0010'\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0002\u0010(J\b\u0010E\u001a\u00020\u0004H\u0016J\u0013\u0010F\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00028\u0000¢\u0006\u0002\u0010GJ:\u0010H\u001a\u00020\u00042!\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00170\u0019H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J:\u0010I\u001a\u00020\u00042!\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00170\u0019H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J\u0006\u0010J\u001a\u00020\u0017J\u0006\u0010K\u001a\u00020\u0017JR\u0010L\u001a\u00020M2\b\b\u0002\u0010N\u001a\u00020O2\b\b\u0002\u0010P\u001a\u00020O2\b\b\u0002\u0010Q\u001a\u00020O2\b\b\u0002\u0010R\u001a\u00020\u00042\b\b\u0002\u0010S\u001a\u00020O2\u0016\b\u0002\u0010T\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020O\u0018\u00010\u0019H\u0007J\u000b\u0010U\u001a\u00028\u0000¢\u0006\u0002\u0010/J?\u0010U\u001a\u00028\u00002!\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00170\u0019H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0002\u00100J\u0013\u0010V\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00028\u0000¢\u0006\u0002\u0010GJ\u0010\u0010W\u001a\u0004\u0018\u00018\u0000H\u0086\b¢\u0006\u0002\u0010/JA\u0010W\u001a\u0004\u0018\u00018\u00002!\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00170\u0019H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0002\u00100J\u0006\u0010X\u001a\u00020\u0017J:\u0010Y\u001a\u00020\u00172!\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00170\u0019H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J\b\u0010Z\u001a\u00020MH\u0016R\u0018\u0010\u0006\u001a\u00020\u00048\u0000@\u0000X\u0081\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\n8\u0000@\u0000X\u0081\u000e¢\u0006\n\n\u0002\u0010\f\u0012\u0004\b\u000b\u0010\bR\u0012\u0010\r\u001a\u00020\u000e8Æ\u0002¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0012\u0010\u0011\u001a\u00020\u00048Ç\u0002¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013\u0082\u0001\u0001[\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\\"}, d2 = {"Landroidx/collection/ObjectList;", "E", "", "initialCapacity", "", "(I)V", "_size", "get_size$annotations", "()V", "content", "", "getContent$annotations", "[Ljava/lang/Object;", "indices", "Lkotlin/ranges/IntRange;", "getIndices", "()Lkotlin/ranges/IntRange;", "lastIndex", "getLastIndex", "()I", "size", "getSize", "any", "", "predicate", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "element", "asList", "", "contains", "(Ljava/lang/Object;)Z", "containsAll", "elements", "([Ljava/lang/Object;)Z", "", "count", "elementAt", "index", "(I)Ljava/lang/Object;", "elementAtOrElse", "defaultValue", "(ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "equals", "other", "first", "()Ljava/lang/Object;", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "firstOrNull", "fold", "R", "initial", "operation", "Lkotlin/Function2;", "acc", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "foldIndexed", "Lkotlin/Function3;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Ljava/lang/Object;", "foldRight", "foldRightIndexed", "forEach", "", "block", "forEachIndexed", "forEachReversed", "forEachReversedIndexed", "get", "hashCode", "indexOf", "(Ljava/lang/Object;)I", "indexOfFirst", "indexOfLast", "isEmpty", "isNotEmpty", "joinToString", "", "separator", "", "prefix", "postfix", "limit", "truncated", "transform", "last", "lastIndexOf", "lastOrNull", "none", "reversedAny", "toString", "Landroidx/collection/MutableObjectList;", "collection"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class ObjectList<E> {
    public int _size;
    public java.lang.Object[] content;

    private ObjectList(int r1) {
            r0 = this;
            r0.<init>()
            if (r1 != 0) goto La
            java.lang.Object[] r1 = androidx.collection.ObjectListKt.access$getEmptyArray$p()
            goto Lc
        La:
            java.lang.Object[] r1 = new java.lang.Object[r1]
        Lc:
            r0.content = r1
            return
    }

    public /* synthetic */ ObjectList(int r1, kotlin.jvm.internal.DefaultConstructorMarker r2) {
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

    public static /* synthetic */ java.lang.String joinToString$default(androidx.collection.ObjectList r4, java.lang.CharSequence r5, java.lang.CharSequence r6, java.lang.CharSequence r7, int r8, java.lang.CharSequence r9, kotlin.jvm.functions.Function1 r10, int r11, java.lang.Object r12) {
            if (r12 != 0) goto L3e
            r12 = r11 & 1
            if (r12 == 0) goto La
            java.lang.String r5 = ", "
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
        La:
            r12 = r11 & 2
            java.lang.String r0 = ""
            if (r12 == 0) goto L13
            r6 = r0
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
        L13:
            r12 = r6
            r6 = r11 & 4
            if (r6 == 0) goto L1b
            r7 = r0
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
        L1b:
            r0 = r7
            r6 = r11 & 8
            if (r6 == 0) goto L21
            r8 = -1
        L21:
            r1 = r8
            r6 = r11 & 16
            if (r6 == 0) goto L2b
            java.lang.String r6 = "..."
            r9 = r6
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
        L2b:
            r2 = r9
            r6 = r11 & 32
            if (r6 == 0) goto L31
            r10 = 0
        L31:
            r3 = r10
            r6 = r4
            r7 = r5
            r8 = r12
            r9 = r0
            r10 = r1
            r11 = r2
            r12 = r3
            java.lang.String r4 = r6.joinToString(r7, r8, r9, r10, r11, r12)
            return r4
        L3e:
            java.lang.UnsupportedOperationException r4 = new java.lang.UnsupportedOperationException
            java.lang.String r5 = "Super calls with default arguments not supported in this target, function: joinToString"
            r4.<init>(r5)
            throw r4
    }

    public final boolean any() {
            r1 = this;
            boolean r0 = r1.isNotEmpty()
            return r0
    }

    public final boolean any(kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r6) {
            r5 = this;
            java.lang.String r0 = "predicate"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Object[] r0 = r5.content
            int r1 = r5._size
            r2 = 0
            r3 = r2
        Lb:
            if (r3 >= r1) goto L20
            r4 = r0[r3]
            java.lang.Object r4 = r6.invoke(r4)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L1d
            r6 = 1
            return r6
        L1d:
            int r3 = r3 + 1
            goto Lb
        L20:
            return r2
    }

    public abstract java.util.List<E> asList();

    public final boolean contains(E r1) {
            r0 = this;
            int r1 = r0.indexOf(r1)
            if (r1 < 0) goto L8
            r1 = 1
            goto L9
        L8:
            r1 = 0
        L9:
            return r1
    }

    public final boolean containsAll(androidx.collection.ObjectList<E> r5) {
            r4 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.Object[] r0 = r5.content
            int r5 = r5._size
            r1 = 0
            r2 = r1
        Lb:
            if (r2 >= r5) goto L19
            r3 = r0[r2]
            boolean r3 = r4.contains(r3)
            if (r3 != 0) goto L16
            return r1
        L16:
            int r2 = r2 + 1
            goto Lb
        L19:
            r5 = 1
            return r5
    }

    public final boolean containsAll(java.lang.Iterable<? extends E> r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.util.Iterator r2 = r2.iterator()
        L9:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L1b
            java.lang.Object r0 = r2.next()
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L9
            r2 = 0
            return r2
        L1b:
            r2 = 1
            return r2
    }

    public final boolean containsAll(java.util.List<? extends E> r5) {
            r4 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            int r0 = r5.size()
            r1 = 0
            r2 = r1
        Lb:
            if (r2 >= r0) goto L1b
            java.lang.Object r3 = r5.get(r2)
            boolean r3 = r4.contains(r3)
            if (r3 != 0) goto L18
            return r1
        L18:
            int r2 = r2 + 1
            goto Lb
        L1b:
            r5 = 1
            return r5
    }

    public final boolean containsAll(E[] r5) {
            r4 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            int r0 = r5.length
            r1 = 0
            r2 = r1
        L8:
            if (r2 >= r0) goto L16
            r3 = r5[r2]
            boolean r3 = r4.contains(r3)
            if (r3 != 0) goto L13
            return r1
        L13:
            int r2 = r2 + 1
            goto L8
        L16:
            r5 = 1
            return r5
    }

    public final int count() {
            r1 = this;
            int r0 = r1._size
            return r0
    }

    public final int count(kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r6) {
            r5 = this;
            java.lang.String r0 = "predicate"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Object[] r0 = r5.content
            int r1 = r5._size
            r2 = 0
            r3 = r2
        Lb:
            if (r2 >= r1) goto L20
            r4 = r0[r2]
            java.lang.Object r4 = r6.invoke(r4)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L1d
            int r3 = r3 + 1
        L1d:
            int r2 = r2 + 1
            goto Lb
        L20:
            return r3
    }

    public final E elementAt(int r4) {
            r3 = this;
            if (r4 < 0) goto Lb
            int r0 = r3._size
            if (r4 >= r0) goto Lb
            java.lang.Object[] r0 = r3.content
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

    public final E elementAtOrElse(int r2, kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends E> r3) {
            r1 = this;
            java.lang.String r0 = "defaultValue"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            if (r2 < 0) goto L10
            int r0 = r1._size
            if (r2 >= r0) goto L10
            java.lang.Object[] r3 = r1.content
            r2 = r3[r2]
            return r2
        L10:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r2 = r3.invoke(r2)
            return r2
    }

    public boolean equals(java.lang.Object r7) {
            r6 = this;
            boolean r0 = r7 instanceof androidx.collection.ObjectList
            r1 = 0
            if (r0 == 0) goto L32
            androidx.collection.ObjectList r7 = (androidx.collection.ObjectList) r7
            int r0 = r7._size
            int r2 = r6._size
            if (r0 == r2) goto Le
            goto L32
        Le:
            java.lang.Object[] r0 = r6.content
            java.lang.Object[] r7 = r7.content
            kotlin.ranges.IntRange r2 = kotlin.ranges.RangesKt.until(r1, r2)
            int r3 = r2.getFirst()
            int r2 = r2.getLast()
            if (r3 > r2) goto L30
        L20:
            r4 = r0[r3]
            r5 = r7[r3]
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r4 != 0) goto L2b
            return r1
        L2b:
            if (r3 == r2) goto L30
            int r3 = r3 + 1
            goto L20
        L30:
            r7 = 1
            return r7
        L32:
            return r1
    }

    public final E first() {
            r2 = this;
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto Lc
            java.lang.Object[] r0 = r2.content
            r1 = 0
            r0 = r0[r1]
            return r0
        Lc:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            java.lang.String r1 = "ObjectList is empty."
            r0.<init>(r1)
            throw r0
    }

    public final E first(kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r6) {
            r5 = this;
            java.lang.String r0 = "predicate"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Object[] r0 = r5.content
            int r1 = r5._size
            r2 = 0
        La:
            if (r2 >= r1) goto L1e
            r3 = r0[r2]
            java.lang.Object r4 = r6.invoke(r3)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L1b
            return r3
        L1b:
            int r2 = r2 + 1
            goto La
        L1e:
            java.util.NoSuchElementException r6 = new java.util.NoSuchElementException
            java.lang.String r0 = "ObjectList contains no element matching the predicate."
            r6.<init>(r0)
            throw r6
    }

    public final E firstOrNull() {
            r1 = this;
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L8
            r0 = 0
            goto Ld
        L8:
            r0 = 0
            java.lang.Object r0 = r1.get(r0)
        Ld:
            return r0
    }

    public final E firstOrNull(kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r6) {
            r5 = this;
            java.lang.String r0 = "predicate"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Object[] r0 = r5.content
            int r1 = r5._size
            r2 = 0
        La:
            if (r2 >= r1) goto L1e
            r3 = r0[r2]
            java.lang.Object r4 = r6.invoke(r3)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L1b
            return r3
        L1b:
            int r2 = r2 + 1
            goto La
        L1e:
            r6 = 0
            return r6
    }

    public final <R> R fold(R r5, kotlin.jvm.functions.Function2<? super R, ? super E, ? extends R> r6) {
            r4 = this;
            java.lang.String r0 = "operation"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Object[] r0 = r4.content
            int r1 = r4._size
            r2 = 0
        La:
            if (r2 >= r1) goto L15
            r3 = r0[r2]
            java.lang.Object r5 = r6.invoke(r5, r3)
            int r2 = r2 + 1
            goto La
        L15:
            return r5
    }

    public final <R> R foldIndexed(R r6, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super R, ? super E, ? extends R> r7) {
            r5 = this;
            java.lang.String r0 = "operation"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.Object[] r0 = r5.content
            int r1 = r5._size
            r2 = 0
        La:
            if (r2 >= r1) goto L19
            r3 = r0[r2]
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            java.lang.Object r6 = r7.invoke(r4, r6, r3)
            int r2 = r2 + 1
            goto La
        L19:
            return r6
    }

    public final <R> R foldRight(R r4, kotlin.jvm.functions.Function2<? super E, ? super R, ? extends R> r5) {
            r3 = this;
            java.lang.String r0 = "operation"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.Object[] r0 = r3.content
            int r1 = r3._size
            int r1 = r1 + (-1)
        Lb:
            r2 = -1
            if (r2 >= r1) goto L17
            r2 = r0[r1]
            java.lang.Object r4 = r5.invoke(r2, r4)
            int r1 = r1 + (-1)
            goto Lb
        L17:
            return r4
    }

    public final <R> R foldRightIndexed(R r5, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super E, ? super R, ? extends R> r6) {
            r4 = this;
            java.lang.String r0 = "operation"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Object[] r0 = r4.content
            int r1 = r4._size
            int r1 = r1 + (-1)
        Lb:
            r2 = -1
            if (r2 >= r1) goto L1b
            r2 = r0[r1]
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            java.lang.Object r5 = r6.invoke(r3, r2, r5)
            int r1 = r1 + (-1)
            goto Lb
        L1b:
            return r5
    }

    public final void forEach(kotlin.jvm.functions.Function1<? super E, kotlin.Unit> r5) {
            r4 = this;
            java.lang.String r0 = "block"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.Object[] r0 = r4.content
            int r1 = r4._size
            r2 = 0
        La:
            if (r2 >= r1) goto L14
            r3 = r0[r2]
            r5.invoke(r3)
            int r2 = r2 + 1
            goto La
        L14:
            return
    }

    public final void forEachIndexed(kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super E, kotlin.Unit> r6) {
            r5 = this;
            java.lang.String r0 = "block"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Object[] r0 = r5.content
            int r1 = r5._size
            r2 = 0
        La:
            if (r2 >= r1) goto L18
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            r4 = r0[r2]
            r6.invoke(r3, r4)
            int r2 = r2 + 1
            goto La
        L18:
            return
    }

    public final void forEachReversed(kotlin.jvm.functions.Function1<? super E, kotlin.Unit> r4) {
            r3 = this;
            java.lang.String r0 = "block"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.Object[] r0 = r3.content
            int r1 = r3._size
            int r1 = r1 + (-1)
        Lb:
            r2 = -1
            if (r2 >= r1) goto L16
            r2 = r0[r1]
            r4.invoke(r2)
            int r1 = r1 + (-1)
            goto Lb
        L16:
            return
    }

    public final void forEachReversedIndexed(kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super E, kotlin.Unit> r5) {
            r4 = this;
            java.lang.String r0 = "block"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.Object[] r0 = r4.content
            int r1 = r4._size
            int r1 = r1 + (-1)
        Lb:
            r2 = -1
            if (r2 >= r1) goto L1a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            r3 = r0[r1]
            r5.invoke(r2, r3)
            int r1 = r1 + (-1)
            goto Lb
        L1a:
            return
    }

    public final E get(int r4) {
            r3 = this;
            if (r4 < 0) goto Lb
            int r0 = r3._size
            if (r4 >= r0) goto Lb
            java.lang.Object[] r0 = r3.content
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
            r6 = this;
            java.lang.Object[] r0 = r6.content
            int r1 = r6._size
            r2 = 0
            r3 = r2
            r4 = r3
        L7:
            if (r3 >= r1) goto L19
            r5 = r0[r3]
            if (r5 == 0) goto L12
            int r5 = r5.hashCode()
            goto L13
        L12:
            r5 = r2
        L13:
            int r5 = r5 * 31
            int r4 = r4 + r5
            int r3 = r3 + 1
            goto L7
        L19:
            return r4
    }

    public final int indexOf(E r5) {
            r4 = this;
            r0 = 0
            if (r5 != 0) goto L11
            java.lang.Object[] r5 = r4.content
            int r1 = r4._size
        L7:
            if (r0 >= r1) goto L23
            r2 = r5[r0]
            if (r2 != 0) goto Le
            return r0
        Le:
            int r0 = r0 + 1
            goto L7
        L11:
            java.lang.Object[] r1 = r4.content
            int r2 = r4._size
        L15:
            if (r0 >= r2) goto L23
            r3 = r1[r0]
            boolean r3 = r5.equals(r3)
            if (r3 == 0) goto L20
            return r0
        L20:
            int r0 = r0 + 1
            goto L15
        L23:
            r5 = -1
            return r5
    }

    public final int indexOfFirst(kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r5) {
            r4 = this;
            java.lang.String r0 = "predicate"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.Object[] r0 = r4.content
            int r1 = r4._size
            r2 = 0
        La:
            if (r2 >= r1) goto L1e
            r3 = r0[r2]
            java.lang.Object r3 = r5.invoke(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L1b
            return r2
        L1b:
            int r2 = r2 + 1
            goto La
        L1e:
            r5 = -1
            return r5
    }

    public final int indexOfLast(kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r4) {
            r3 = this;
            java.lang.String r0 = "predicate"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.Object[] r0 = r3.content
            int r1 = r3._size
            int r1 = r1 + (-1)
        Lb:
            r2 = -1
            if (r2 >= r1) goto L20
            r2 = r0[r1]
            java.lang.Object r2 = r4.invoke(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L1d
            return r1
        L1d:
            int r1 = r1 + (-1)
            goto Lb
        L20:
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
            r9 = this;
            r7 = 63
            r8 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0 = r9
            java.lang.String r0 = joinToString$default(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }

    public final java.lang.String joinToString(java.lang.CharSequence r11) {
            r10 = this;
            java.lang.String r0 = "separator"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            r8 = 62
            r9 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r1 = r10
            r2 = r11
            java.lang.String r11 = joinToString$default(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r11
    }

    public final java.lang.String joinToString(java.lang.CharSequence r11, java.lang.CharSequence r12) {
            r10 = this;
            java.lang.String r0 = "separator"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "prefix"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            r8 = 60
            r9 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r1 = r10
            r2 = r11
            r3 = r12
            java.lang.String r11 = joinToString$default(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r11
    }

    public final java.lang.String joinToString(java.lang.CharSequence r11, java.lang.CharSequence r12, java.lang.CharSequence r13) {
            r10 = this;
            java.lang.String r0 = "separator"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "prefix"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "postfix"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            r8 = 56
            r9 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            java.lang.String r11 = joinToString$default(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r11
    }

    public final java.lang.String joinToString(java.lang.CharSequence r11, java.lang.CharSequence r12, java.lang.CharSequence r13, int r14) {
            r10 = this;
            java.lang.String r0 = "separator"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "prefix"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "postfix"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            r8 = 48
            r9 = 0
            r6 = 0
            r7 = 0
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            java.lang.String r11 = joinToString$default(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r11
    }

    public final java.lang.String joinToString(java.lang.CharSequence r11, java.lang.CharSequence r12, java.lang.CharSequence r13, int r14, java.lang.CharSequence r15) {
            r10 = this;
            java.lang.String r0 = "separator"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "prefix"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "postfix"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "truncated"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            r8 = 32
            r9 = 0
            r7 = 0
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            java.lang.String r11 = joinToString$default(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r11
    }

    public final java.lang.String joinToString(java.lang.CharSequence r5, java.lang.CharSequence r6, java.lang.CharSequence r7, int r8, java.lang.CharSequence r9, kotlin.jvm.functions.Function1<? super E, ? extends java.lang.CharSequence> r10) {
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
            java.lang.Object[] r6 = r4.content
            int r1 = r4._size
            r2 = 0
        L22:
            if (r2 >= r1) goto L43
            r3 = r6[r2]
            if (r2 != r8) goto L2c
            r0.append(r9)
            goto L46
        L2c:
            if (r2 == 0) goto L31
            r0.append(r5)
        L31:
            if (r10 != 0) goto L37
            r0.append(r3)
            goto L40
        L37:
            java.lang.Object r3 = r10.invoke(r3)
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            r0.append(r3)
        L40:
            int r2 = r2 + 1
            goto L22
        L43:
            r0.append(r7)
        L46:
            java.lang.String r5 = r0.toString()
            java.lang.String r6 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            return r5
    }

    public final E last() {
            r2 = this;
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto Lf
            java.lang.Object[] r0 = r2.content
            int r1 = r2._size
            int r1 = r1 + (-1)
            r0 = r0[r1]
            return r0
        Lf:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            java.lang.String r1 = "ObjectList is empty."
            r0.<init>(r1)
            throw r0
    }

    public final E last(kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r5) {
            r4 = this;
            java.lang.String r0 = "predicate"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.Object[] r0 = r4.content
            int r1 = r4._size
            int r1 = r1 + (-1)
        Lb:
            r2 = -1
            if (r2 >= r1) goto L20
            r2 = r0[r1]
            java.lang.Object r3 = r5.invoke(r2)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L1d
            return r2
        L1d:
            int r1 = r1 + (-1)
            goto Lb
        L20:
            java.util.NoSuchElementException r5 = new java.util.NoSuchElementException
            java.lang.String r0 = "ObjectList contains no element matching the predicate."
            r5.<init>(r0)
            throw r5
    }

    public final int lastIndexOf(E r5) {
            r4 = this;
            r0 = -1
            if (r5 != 0) goto L13
            java.lang.Object[] r5 = r4.content
            int r1 = r4._size
            int r1 = r1 + (-1)
        L9:
            if (r0 >= r1) goto L27
            r2 = r5[r1]
            if (r2 != 0) goto L10
            return r1
        L10:
            int r1 = r1 + (-1)
            goto L9
        L13:
            java.lang.Object[] r1 = r4.content
            int r2 = r4._size
            int r2 = r2 + (-1)
        L19:
            if (r0 >= r2) goto L27
            r3 = r1[r2]
            boolean r3 = r5.equals(r3)
            if (r3 == 0) goto L24
            return r2
        L24:
            int r2 = r2 + (-1)
            goto L19
        L27:
            return r0
    }

    public final E lastOrNull() {
            r2 = this;
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L8
            r0 = 0
            goto L10
        L8:
            java.lang.Object[] r0 = r2.content
            int r1 = r2._size
            int r1 = r1 + (-1)
            r0 = r0[r1]
        L10:
            return r0
    }

    public final E lastOrNull(kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r5) {
            r4 = this;
            java.lang.String r0 = "predicate"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.Object[] r0 = r4.content
            int r1 = r4._size
            int r1 = r1 + (-1)
        Lb:
            r2 = -1
            if (r2 >= r1) goto L20
            r2 = r0[r1]
            java.lang.Object r3 = r5.invoke(r2)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L1d
            return r2
        L1d:
            int r1 = r1 + (-1)
            goto Lb
        L20:
            r5 = 0
            return r5
    }

    public final boolean none() {
            r1 = this;
            boolean r0 = r1.isEmpty()
            return r0
    }

    public final boolean reversedAny(kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r5) {
            r4 = this;
            java.lang.String r0 = "predicate"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.Object[] r0 = r4.content
            int r1 = r4._size
            r2 = 1
            int r1 = r1 - r2
        Lb:
            r3 = -1
            if (r3 >= r1) goto L20
            r3 = r0[r1]
            java.lang.Object r3 = r5.invoke(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L1d
            return r2
        L1d:
            int r1 = r1 + (-1)
            goto Lb
        L20:
            r5 = 0
            return r5
    }

    public java.lang.String toString() {
            r10 = this;
            java.lang.String r0 = "["
            r3 = r0
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            java.lang.String r0 = "]"
            r4 = r0
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            androidx.collection.ObjectList$toString$1 r0 = new androidx.collection.ObjectList$toString$1
            r0.<init>(r10)
            r7 = r0
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            r8 = 25
            r9 = 0
            r2 = 0
            r5 = 0
            r6 = 0
            r1 = r10
            java.lang.String r0 = joinToString$default(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r0
    }
}
