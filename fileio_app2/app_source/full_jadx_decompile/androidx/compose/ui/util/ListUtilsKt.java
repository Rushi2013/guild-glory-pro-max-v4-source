package androidx.compose.ui.util;
/* compiled from: ListUtils.kt */
@kotlin.Metadata(d1 = {"\u0000h\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u001c\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u001f\n\u0002\b\u0003\n\u0002\u0010\u000f\n\u0002\b\u000e\u001a9\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00060\u0003j\u0002`\u00042\u0006\u0010\u0005\u001a\u0002H\u00022\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0002¢\u0006\u0002\u0010\t\u001a8\u0010\n\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u000b0\u0007H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001\u001a8\u0010\u000e\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u000b0\u0007H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001\u001aD\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00020\f\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00020\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00100\u0007H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001\u001a>\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00020\f\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u000b0\u0007H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001\u001a\"\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00020\f\"\b\b\u0000\u0010\u0002*\u00020\u0014*\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\f\u001a=\u0010\u0015\u001a\u0002H\u0002\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u000b0\u0007H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0002\u0010\u0016\u001a?\u0010\u0017\u001a\u0004\u0018\u0001H\u0002\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u000b0\u0007H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0002\u0010\u0016\u001aJ\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u00190\f\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0019*\b\u0012\u0004\u0012\u0002H\u00020\f2\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00190\u001a0\u0007H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001\u001a`\u0010\u001b\u001a\u0002H\u0019\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0019*\b\u0012\u0004\u0012\u0002H\u00020\f2\u0006\u0010\u001c\u001a\u0002H\u00192'\u0010\u001d\u001a#\u0012\u0013\u0012\u0011H\u0019¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00190\u001eH\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0002\u0010\"\u001a8\u0010#\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\f2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\u0007H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001\u001a>\u0010%\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\f2\u0018\u0010$\u001a\u0014\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\u001eH\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001\u001a8\u0010'\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\f2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\u0007H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001\u001a}\u0010(\u001a\u0002H)\"\u0004\b\u0000\u0010\u0002\"\f\b\u0001\u0010)*\u00060\u0003j\u0002`\u0004*\b\u0012\u0004\u0012\u0002H\u00020\f2\u0006\u0010*\u001a\u0002H)2\b\b\u0002\u0010+\u001a\u00020\b2\b\b\u0002\u0010,\u001a\u00020\b2\b\b\u0002\u0010-\u001a\u00020\b2\b\b\u0002\u0010.\u001a\u00020&2\b\b\u0002\u0010/\u001a\u00020\b2\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0002¢\u0006\u0002\u00100\u001a`\u00101\u001a\u000202\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\f2\b\b\u0002\u0010+\u001a\u00020\b2\b\b\u0002\u0010,\u001a\u00020\b2\b\b\u0002\u0010-\u001a\u00020\b2\b\b\u0002\u0010.\u001a\u00020&2\b\b\u0002\u0010/\u001a\u00020\b2\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u001a?\u00103\u001a\u0004\u0018\u0001H\u0002\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u000b0\u0007H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0002\u0010\u0016\u001aD\u00104\u001a\b\u0012\u0004\u0012\u0002H\u00190\f\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0019*\b\u0012\u0004\u0012\u0002H\u00020\f2\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00190\u0007H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001\u001aY\u00105\u001a\b\u0012\u0004\u0012\u0002H\u00190\f\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0019*\b\u0012\u0004\u0012\u0002H\u00020\f2'\u0010\u0006\u001a#\u0012\u0013\u0012\u00110&¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(6\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00190\u001eH\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001\u001a[\u00107\u001a\b\u0012\u0004\u0012\u0002H\u00190\f\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0019*\b\u0012\u0004\u0012\u0002H\u00020\f2)\u0010\u0006\u001a%\u0012\u0013\u0012\u00110&¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(6\u0012\u0004\u0012\u0002H\u0002\u0012\u0006\u0012\u0004\u0018\u0001H\u00190\u001eH\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001\u001aF\u00108\u001a\b\u0012\u0004\u0012\u0002H\u00190\f\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0019*\b\u0012\u0004\u0012\u0002H\u00020\f2\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u0002H\u0002\u0012\u0006\u0012\u0004\u0018\u0001H\u00190\u0007H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001\u001a]\u00109\u001a\u0002H:\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0019\"\u0010\b\u0002\u0010:*\n\u0012\u0006\b\u0000\u0012\u0002H\u00190;*\b\u0012\u0004\u0012\u0002H\u00020\f2\u0006\u0010<\u001a\u0002H:2\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00190\u0007H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0002\u0010=\u001aO\u0010>\u001a\u0004\u0018\u0001H\u0002\"\u0004\b\u0000\u0010\u0002\"\u000e\b\u0001\u0010\u0019*\b\u0012\u0004\u0012\u0002H\u00190?*\b\u0012\u0004\u0012\u0002H\u00020\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00190\u0007H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0002\u0010\u0016\u001aO\u0010@\u001a\u0004\u0018\u0001H\u0019\"\u0004\b\u0000\u0010\u0002\"\u000e\b\u0001\u0010\u0019*\b\u0012\u0004\u0012\u0002H\u00190?*\b\u0012\u0004\u0012\u0002H\u00020\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00190\u0007H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0002\u0010A\u001aO\u0010B\u001a\u0004\u0018\u0001H\u0002\"\u0004\b\u0000\u0010\u0002\"\u000e\b\u0001\u0010\u0019*\b\u0012\u0004\u0012\u0002H\u00190?*\b\u0012\u0004\u0012\u0002H\u00020\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00190\u0007H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0002\u0010\u0016\u001a\\\u0010C\u001a\u0002HD\"\u0004\b\u0000\u0010D\"\b\b\u0001\u0010\u0002*\u0002HD*\b\u0012\u0004\u0012\u0002H\u00020\f2'\u0010\u001d\u001a#\u0012\u0013\u0012\u0011HD¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002HD0\u001eH\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0002\u0010E\u001a8\u0010F\u001a\u00020&\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020&0\u0007H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001\u001a|\u0010G\u001a\b\u0012\u0004\u0012\u0002HH0\f\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0019\"\u0004\b\u0002\u0010H*\b\u0012\u0004\u0012\u0002H\u00020\f2\f\u0010I\u001a\b\u0012\u0004\u0012\u0002H\u00190\f26\u0010\u0006\u001a2\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(J\u0012\u0013\u0012\u0011H\u0019¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(K\u0012\u0004\u0012\u0002HH0\u001eH\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002\u001aJ\u0010L\u001a\b\u0012\u0004\u0012\u0002H\u00190\f\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0019*\b\u0012\u0004\u0012\u0002H\u00020\f2\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00190\u001eH\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¨\u0006M"}, d2 = {"appendElement", "", "T", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "element", "transform", "Lkotlin/Function1;", "", "(Ljava/lang/Appendable;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "fastAll", "", "", "predicate", "fastAny", "fastDistinctBy", "K", "selector", "fastFilter", "fastFilterNotNull", "", "fastFirst", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "fastFirstOrNull", "fastFlatMap", "R", "", "fastFold", "initial", "operation", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "acc", "(Ljava/util/List;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "fastForEach", "action", "fastForEachIndexed", "", "fastForEachReversed", "fastJoinTo", "A", "buffer", "separator", "prefix", "postfix", "limit", "truncated", "(Ljava/util/List;Ljava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/Appendable;", "fastJoinToString", "", "fastLastOrNull", "fastMap", "fastMapIndexed", "index", "fastMapIndexedNotNull", "fastMapNotNull", "fastMapTo", "C", "", "destination", "(Ljava/util/List;Ljava/util/Collection;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;", "fastMaxBy", "", "fastMaxOfOrNull", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Ljava/lang/Comparable;", "fastMinByOrNull", "fastReduce", "S", "(Ljava/util/List;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "fastSumBy", "fastZip", "V", "other", "a", "b", "fastZipWithNext", "ui-util_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ListUtilsKt {
    private static final <T> void appendElement(java.lang.Appendable r0, T r1, kotlin.jvm.functions.Function1<? super T, ? extends java.lang.CharSequence> r2) {
            if (r2 == 0) goto Lc
            java.lang.Object r1 = r2.invoke(r1)
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r0.append(r1)
            goto L31
        Lc:
            if (r1 != 0) goto L10
            r2 = 1
            goto L12
        L10:
            boolean r2 = r1 instanceof java.lang.CharSequence
        L12:
            if (r2 == 0) goto L1a
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r0.append(r1)
            goto L31
        L1a:
            boolean r2 = r1 instanceof java.lang.Character
            if (r2 == 0) goto L28
            java.lang.Character r1 = (java.lang.Character) r1
            char r1 = r1.charValue()
            r0.append(r1)
            goto L31
        L28:
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r0.append(r1)
        L31:
            return
    }

    public static final <T> boolean fastAll(java.util.List<? extends T> r4, kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r5) {
            int r0 = r4.size()
            r1 = 0
            r2 = r1
        L6:
            if (r2 >= r0) goto L1c
            java.lang.Object r3 = r4.get(r2)
            java.lang.Object r3 = r5.invoke(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 != 0) goto L19
            return r1
        L19:
            int r2 = r2 + 1
            goto L6
        L1c:
            r4 = 1
            return r4
    }

    public static final <T> boolean fastAny(java.util.List<? extends T> r4, kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r5) {
            int r0 = r4.size()
            r1 = 0
            r2 = r1
        L6:
            if (r2 >= r0) goto L1d
            java.lang.Object r3 = r4.get(r2)
            java.lang.Object r3 = r5.invoke(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L1a
            r4 = 1
            return r4
        L1a:
            int r2 = r2 + 1
            goto L6
        L1d:
            return r1
    }

    public static final <T, K> java.util.List<T> fastDistinctBy(java.util.List<? extends T> r6, kotlin.jvm.functions.Function1<? super T, ? extends K> r7) {
            java.util.HashSet r0 = new java.util.HashSet
            int r1 = r6.size()
            r0.<init>(r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r6.size()
            r1.<init>(r2)
            int r2 = r6.size()
            r3 = 0
        L17:
            if (r3 >= r2) goto L30
            java.lang.Object r4 = r6.get(r3)
            java.lang.Object r5 = r7.invoke(r4)
            boolean r5 = r0.add(r5)
            if (r5 == 0) goto L2d
            r5 = r1
            java.util.Collection r5 = (java.util.Collection) r5
            r5.add(r4)
        L2d:
            int r3 = r3 + 1
            goto L17
        L30:
            java.util.List r1 = (java.util.List) r1
            return r1
    }

    public static final <T> java.util.List<T> fastFilter(java.util.List<? extends T> r5, kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r6) {
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r5.size()
            r0.<init>(r1)
            int r1 = r5.size()
            r2 = 0
        Le:
            if (r2 >= r1) goto L29
            java.lang.Object r3 = r5.get(r2)
            java.lang.Object r4 = r6.invoke(r3)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L26
            r4 = r0
            java.util.Collection r4 = (java.util.Collection) r4
            r4.add(r3)
        L26:
            int r2 = r2 + 1
            goto Le
        L29:
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    public static final <T> java.util.List<T> fastFilterNotNull(java.util.List<? extends T> r5) {
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r5.size()
            r0.<init>(r1)
            int r1 = r5.size()
            r2 = 0
        Le:
            if (r2 >= r1) goto L1f
            java.lang.Object r3 = r5.get(r2)
            if (r3 == 0) goto L1c
            r4 = r0
            java.util.Collection r4 = (java.util.Collection) r4
            r4.add(r3)
        L1c:
            int r2 = r2 + 1
            goto Le
        L1f:
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    public static final <T> T fastFirst(java.util.List<? extends T> r4, kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r5) {
            int r0 = r4.size()
            r1 = 0
        L5:
            if (r1 >= r0) goto L1b
            java.lang.Object r2 = r4.get(r1)
            java.lang.Object r3 = r5.invoke(r2)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L18
            return r2
        L18:
            int r1 = r1 + 1
            goto L5
        L1b:
            java.util.NoSuchElementException r4 = new java.util.NoSuchElementException
            java.lang.String r5 = "Collection contains no element matching the predicate."
            r4.<init>(r5)
            throw r4
    }

    public static final <T> T fastFirstOrNull(java.util.List<? extends T> r4, kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r5) {
            int r0 = r4.size()
            r1 = 0
        L5:
            if (r1 >= r0) goto L1b
            java.lang.Object r2 = r4.get(r1)
            java.lang.Object r3 = r5.invoke(r2)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L18
            return r2
        L18:
            int r1 = r1 + 1
            goto L5
        L1b:
            r4 = 0
            return r4
    }

    public static final <T, R> java.util.List<R> fastFlatMap(java.util.List<? extends T> r5, kotlin.jvm.functions.Function1<? super T, ? extends java.lang.Iterable<? extends R>> r6) {
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r5.size()
            r0.<init>(r1)
            int r1 = r5.size()
            r2 = 0
        Le:
            if (r2 >= r1) goto L23
            java.lang.Object r3 = r5.get(r2)
            java.lang.Object r3 = r6.invoke(r3)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            r4 = r0
            java.util.Collection r4 = (java.util.Collection) r4
            kotlin.collections.CollectionsKt.addAll(r4, r3)
            int r2 = r2 + 1
            goto Le
        L23:
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    public static final <T, R> R fastFold(java.util.List<? extends T> r3, R r4, kotlin.jvm.functions.Function2<? super R, ? super T, ? extends R> r5) {
            int r0 = r3.size()
            r1 = 0
        L5:
            if (r1 >= r0) goto L12
            java.lang.Object r2 = r3.get(r1)
            java.lang.Object r4 = r5.invoke(r4, r2)
            int r1 = r1 + 1
            goto L5
        L12:
            return r4
    }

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

    public static final <T> void fastForEachIndexed(java.util.List<? extends T> r4, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super T, kotlin.Unit> r5) {
            int r0 = r4.size()
            r1 = 0
        L5:
            if (r1 >= r0) goto L15
            java.lang.Object r2 = r4.get(r1)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            r5.invoke(r3, r2)
            int r1 = r1 + 1
            goto L5
        L15:
            return
    }

    public static final <T> void fastForEachReversed(java.util.List<? extends T> r2, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r3) {
            int r0 = r2.size()
            int r0 = r0 + (-1)
            if (r0 < 0) goto L16
        L8:
            int r1 = r0 + (-1)
            java.lang.Object r0 = r2.get(r0)
            r3.invoke(r0)
            if (r1 >= 0) goto L14
            goto L16
        L14:
            r0 = r1
            goto L8
        L16:
            return
    }

    private static final <T, A extends java.lang.Appendable> A fastJoinTo(java.util.List<? extends T> r4, A r5, java.lang.CharSequence r6, java.lang.CharSequence r7, java.lang.CharSequence r8, int r9, java.lang.CharSequence r10, kotlin.jvm.functions.Function1<? super T, ? extends java.lang.CharSequence> r11) {
            r5.append(r7)
            int r7 = r4.size()
            r0 = 0
            r1 = r0
        L9:
            if (r0 >= r7) goto L21
            java.lang.Object r2 = r4.get(r0)
            int r1 = r1 + 1
            r3 = 1
            if (r1 <= r3) goto L17
            r5.append(r6)
        L17:
            if (r9 < 0) goto L1b
            if (r1 > r9) goto L21
        L1b:
            appendElement(r5, r2, r11)
            int r0 = r0 + 1
            goto L9
        L21:
            if (r9 < 0) goto L28
            if (r1 <= r9) goto L28
            r5.append(r10)
        L28:
            r5.append(r8)
            return r5
    }

    static /* synthetic */ java.lang.Appendable fastJoinTo$default(java.util.List r6, java.lang.Appendable r7, java.lang.CharSequence r8, java.lang.CharSequence r9, java.lang.CharSequence r10, int r11, java.lang.CharSequence r12, kotlin.jvm.functions.Function1 r13, int r14, java.lang.Object r15) {
            r0 = r14 & 2
            if (r0 == 0) goto L9
            java.lang.String r0 = ", "
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            goto La
        L9:
            r0 = r8
        La:
            r1 = r14 & 4
            java.lang.String r2 = ""
            if (r1 == 0) goto L14
            r1 = r2
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            goto L15
        L14:
            r1 = r9
        L15:
            r3 = r14 & 8
            if (r3 == 0) goto L1c
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            goto L1d
        L1c:
            r2 = r10
        L1d:
            r3 = r14 & 16
            if (r3 == 0) goto L23
            r3 = -1
            goto L24
        L23:
            r3 = r11
        L24:
            r4 = r14 & 32
            if (r4 == 0) goto L2d
            java.lang.String r4 = "..."
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            goto L2e
        L2d:
            r4 = r12
        L2e:
            r5 = r14 & 64
            if (r5 == 0) goto L34
            r5 = 0
            goto L35
        L34:
            r5 = r13
        L35:
            r8 = r6
            r9 = r7
            r10 = r0
            r11 = r1
            r12 = r2
            r13 = r3
            r14 = r4
            r15 = r5
            java.lang.Appendable r0 = fastJoinTo(r8, r9, r10, r11, r12, r13, r14, r15)
            return r0
    }

    public static final <T> java.lang.String fastJoinToString(java.util.List<? extends T> r9, java.lang.CharSequence r10, java.lang.CharSequence r11, java.lang.CharSequence r12, int r13, java.lang.CharSequence r14, kotlin.jvm.functions.Function1<? super T, ? extends java.lang.CharSequence> r15) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r2 = r0
            java.lang.Appendable r2 = (java.lang.Appendable) r2
            r1 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r7 = r14
            r8 = r15
            java.lang.Appendable r9 = fastJoinTo(r1, r2, r3, r4, r5, r6, r7, r8)
            java.lang.StringBuilder r9 = (java.lang.StringBuilder) r9
            java.lang.String r9 = r9.toString()
            return r9
    }

    public static /* synthetic */ java.lang.String fastJoinToString$default(java.util.List r4, java.lang.CharSequence r5, java.lang.CharSequence r6, java.lang.CharSequence r7, int r8, java.lang.CharSequence r9, kotlin.jvm.functions.Function1 r10, int r11, java.lang.Object r12) {
            r12 = r11 & 1
            if (r12 == 0) goto L8
            java.lang.String r5 = ", "
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
        L8:
            r12 = r11 & 2
            java.lang.String r0 = ""
            if (r12 == 0) goto L11
            r6 = r0
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
        L11:
            r12 = r6
            r6 = r11 & 4
            if (r6 == 0) goto L19
            r7 = r0
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
        L19:
            r0 = r7
            r6 = r11 & 8
            if (r6 == 0) goto L1f
            r8 = -1
        L1f:
            r1 = r8
            r6 = r11 & 16
            if (r6 == 0) goto L29
            java.lang.String r6 = "..."
            r9 = r6
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
        L29:
            r2 = r9
            r6 = r11 & 32
            if (r6 == 0) goto L2f
            r10 = 0
        L2f:
            r3 = r10
            r6 = r4
            r7 = r5
            r8 = r12
            r9 = r0
            r10 = r1
            r11 = r2
            r12 = r3
            java.lang.String r4 = fastJoinToString(r6, r7, r8, r9, r10, r11, r12)
            return r4
    }

    public static final <T> T fastLastOrNull(java.util.List<? extends T> r3, kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r4) {
            int r0 = r3.size()
            int r0 = r0 + (-1)
            if (r0 < 0) goto L20
        L8:
            int r1 = r0 + (-1)
            java.lang.Object r0 = r3.get(r0)
            java.lang.Object r2 = r4.invoke(r0)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L1b
            return r0
        L1b:
            if (r1 >= 0) goto L1e
            goto L20
        L1e:
            r0 = r1
            goto L8
        L20:
            r3 = 0
            return r3
    }

    public static final <T, R> java.util.List<R> fastMap(java.util.List<? extends T> r5, kotlin.jvm.functions.Function1<? super T, ? extends R> r6) {
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r5.size()
            r0.<init>(r1)
            int r1 = r5.size()
            r2 = 0
        Le:
            if (r2 >= r1) goto L21
            java.lang.Object r3 = r5.get(r2)
            r4 = r0
            java.util.Collection r4 = (java.util.Collection) r4
            java.lang.Object r3 = r6.invoke(r3)
            r4.add(r3)
            int r2 = r2 + 1
            goto Le
        L21:
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    public static final <T, R> java.util.List<R> fastMapIndexed(java.util.List<? extends T> r6, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super T, ? extends R> r7) {
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r6.size()
            r0.<init>(r1)
            int r1 = r6.size()
            r2 = 0
        Le:
            if (r2 >= r1) goto L25
            java.lang.Object r3 = r6.get(r2)
            r4 = r0
            java.util.Collection r4 = (java.util.Collection) r4
            java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
            java.lang.Object r3 = r7.invoke(r5, r3)
            r4.add(r3)
            int r2 = r2 + 1
            goto Le
        L25:
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    public static final <T, R> java.util.List<R> fastMapIndexedNotNull(java.util.List<? extends T> r5, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super T, ? extends R> r6) {
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r5.size()
            r0.<init>(r1)
            int r1 = r5.size()
            r2 = 0
        Le:
            if (r2 >= r1) goto L27
            java.lang.Object r3 = r5.get(r2)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            java.lang.Object r3 = r6.invoke(r4, r3)
            if (r3 == 0) goto L24
            r4 = r0
            java.util.Collection r4 = (java.util.Collection) r4
            r4.add(r3)
        L24:
            int r2 = r2 + 1
            goto Le
        L27:
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    public static final <T, R> java.util.List<R> fastMapNotNull(java.util.List<? extends T> r5, kotlin.jvm.functions.Function1<? super T, ? extends R> r6) {
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r5.size()
            r0.<init>(r1)
            int r1 = r5.size()
            r2 = 0
        Le:
            if (r2 >= r1) goto L23
            java.lang.Object r3 = r5.get(r2)
            java.lang.Object r3 = r6.invoke(r3)
            if (r3 == 0) goto L20
            r4 = r0
            java.util.Collection r4 = (java.util.Collection) r4
            r4.add(r3)
        L20:
            int r2 = r2 + 1
            goto Le
        L23:
            java.util.List r0 = (java.util.List) r0
            return r0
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

    public static final <T, R extends java.lang.Comparable<? super R>> T fastMaxBy(java.util.List<? extends T> r7, kotlin.jvm.functions.Function1<? super T, ? extends R> r8) {
            boolean r0 = r7.isEmpty()
            if (r0 == 0) goto L8
            r7 = 0
            return r7
        L8:
            r0 = 0
            java.lang.Object r0 = r7.get(r0)
            java.lang.Object r1 = r8.invoke(r0)
            java.lang.Comparable r1 = (java.lang.Comparable) r1
            int r2 = kotlin.collections.CollectionsKt.getLastIndex(r7)
            r3 = 1
            if (r3 > r2) goto L31
        L1a:
            java.lang.Object r4 = r7.get(r3)
            java.lang.Object r5 = r8.invoke(r4)
            java.lang.Comparable r5 = (java.lang.Comparable) r5
            int r6 = r1.compareTo(r5)
            if (r6 >= 0) goto L2c
            r0 = r4
            r1 = r5
        L2c:
            if (r3 == r2) goto L31
            int r3 = r3 + 1
            goto L1a
        L31:
            return r0
    }

    public static final <T, R extends java.lang.Comparable<? super R>> R fastMaxOfOrNull(java.util.List<? extends T> r5, kotlin.jvm.functions.Function1<? super T, ? extends R> r6) {
            boolean r0 = r5.isEmpty()
            if (r0 == 0) goto L8
            r5 = 0
            return r5
        L8:
            r0 = 0
            java.lang.Object r0 = r5.get(r0)
            java.lang.Object r0 = r6.invoke(r0)
            java.lang.Comparable r0 = (java.lang.Comparable) r0
            int r1 = kotlin.collections.CollectionsKt.getLastIndex(r5)
            r2 = 1
            if (r2 > r1) goto L30
        L1a:
            java.lang.Object r3 = r5.get(r2)
            java.lang.Object r3 = r6.invoke(r3)
            java.lang.Comparable r3 = (java.lang.Comparable) r3
            int r4 = r3.compareTo(r0)
            if (r4 <= 0) goto L2b
            r0 = r3
        L2b:
            if (r2 == r1) goto L30
            int r2 = r2 + 1
            goto L1a
        L30:
            return r0
    }

    public static final <T, R extends java.lang.Comparable<? super R>> T fastMinByOrNull(java.util.List<? extends T> r7, kotlin.jvm.functions.Function1<? super T, ? extends R> r8) {
            boolean r0 = r7.isEmpty()
            if (r0 == 0) goto L8
            r7 = 0
            return r7
        L8:
            r0 = 0
            java.lang.Object r0 = r7.get(r0)
            java.lang.Object r1 = r8.invoke(r0)
            java.lang.Comparable r1 = (java.lang.Comparable) r1
            int r2 = kotlin.collections.CollectionsKt.getLastIndex(r7)
            r3 = 1
            if (r3 > r2) goto L31
        L1a:
            java.lang.Object r4 = r7.get(r3)
            java.lang.Object r5 = r8.invoke(r4)
            java.lang.Comparable r5 = (java.lang.Comparable) r5
            int r6 = r1.compareTo(r5)
            if (r6 <= 0) goto L2c
            r0 = r4
            r1 = r5
        L2c:
            if (r3 == r2) goto L31
            int r3 = r3 + 1
            goto L1a
        L31:
            return r0
    }

    public static final <S, T extends S> S fastReduce(java.util.List<? extends T> r4, kotlin.jvm.functions.Function2<? super S, ? super T, ? extends S> r5) {
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L1f
            java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r4)
            int r1 = kotlin.collections.CollectionsKt.getLastIndex(r4)
            r2 = 1
            if (r2 > r1) goto L1e
        L11:
            java.lang.Object r3 = r4.get(r2)
            java.lang.Object r0 = r5.invoke(r0, r3)
            if (r2 == r1) goto L1e
            int r2 = r2 + 1
            goto L11
        L1e:
            return r0
        L1f:
            java.lang.UnsupportedOperationException r4 = new java.lang.UnsupportedOperationException
            java.lang.String r5 = "Empty collection can't be reduced."
            r4.<init>(r5)
            throw r4
    }

    public static final <T> int fastSumBy(java.util.List<? extends T> r4, kotlin.jvm.functions.Function1<? super T, java.lang.Integer> r5) {
            int r0 = r4.size()
            r1 = 0
            r2 = r1
        L6:
            if (r1 >= r0) goto L1a
            java.lang.Object r3 = r4.get(r1)
            java.lang.Object r3 = r5.invoke(r3)
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L6
        L1a:
            return r2
    }

    public static final <T, R, V> java.util.List<V> fastZip(java.util.List<? extends T> r6, java.util.List<? extends R> r7, kotlin.jvm.functions.Function2<? super T, ? super R, ? extends V> r8) {
            int r0 = r6.size()
            int r1 = r7.size()
            int r0 = java.lang.Math.min(r0, r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
            r2 = 0
        L12:
            if (r2 >= r0) goto L29
            r3 = r1
            java.util.Collection r3 = (java.util.Collection) r3
            java.lang.Object r4 = r6.get(r2)
            java.lang.Object r5 = r7.get(r2)
            java.lang.Object r4 = r8.invoke(r4, r5)
            r3.add(r4)
            int r2 = r2 + 1
            goto L12
        L29:
            java.util.List r1 = (java.util.List) r1
            return r1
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
