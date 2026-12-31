package androidx.compose.ui.text.font;
/* compiled from: FontListFontFamilyTypefaceAdapter.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001aR\u0010\u0000\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00040\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\fH\u0002¨\u0006\r"}, d2 = {"firstImmediatelyAvailable", "Lkotlin/Pair;", "", "Landroidx/compose/ui/text/font/Font;", "", "typefaceRequest", "Landroidx/compose/ui/text/font/TypefaceRequest;", "asyncTypefaceCache", "Landroidx/compose/ui/text/font/AsyncTypefaceCache;", "platformFontLoader", "Landroidx/compose/ui/text/font/PlatformFontLoader;", "createDefaultTypeface", "Lkotlin/Function1;", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FontListFontFamilyTypefaceAdapterKt {
    public static final /* synthetic */ kotlin.Pair access$firstImmediatelyAvailable(java.util.List r0, androidx.compose.ui.text.font.TypefaceRequest r1, androidx.compose.ui.text.font.AsyncTypefaceCache r2, androidx.compose.ui.text.font.PlatformFontLoader r3, kotlin.jvm.functions.Function1 r4) {
            kotlin.Pair r0 = firstImmediatelyAvailable(r0, r1, r2, r3, r4)
            return r0
    }

    private static final kotlin.Pair<java.util.List<androidx.compose.ui.text.font.Font>, java.lang.Object> firstImmediatelyAvailable(java.util.List<? extends androidx.compose.ui.text.font.Font> r16, androidx.compose.ui.text.font.TypefaceRequest r17, androidx.compose.ui.text.font.AsyncTypefaceCache r18, androidx.compose.ui.text.font.PlatformFontLoader r19, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.font.TypefaceRequest, ? extends java.lang.Object> r20) {
            r8 = r19
            int r9 = r16.size()
            r10 = 0
            r11 = 0
            r13 = r10
            r12 = r11
        La:
            if (r12 >= r9) goto L198
            r14 = r16
            java.lang.Object r0 = r14.get(r12)
            r15 = r0
            androidx.compose.ui.text.font.Font r15 = (androidx.compose.ui.text.font.Font) r15
            int r0 = r15.mo5841getLoadingStrategyPKNRLFQ()
            androidx.compose.ui.text.font.FontLoadingStrategy$Companion r1 = androidx.compose.ui.text.font.FontLoadingStrategy.Companion
            int r1 = r1.m5886getBlockingPKNRLFQ()
            boolean r1 = androidx.compose.ui.text.font.FontLoadingStrategy.m5881equalsimpl0(r0, r1)
            if (r1 == 0) goto Lae
            androidx.compose.ui.text.platform.SynchronizedObject r1 = androidx.compose.ui.text.font.AsyncTypefaceCache.access$getCacheLock$p(r18)
            monitor-enter(r1)
            androidx.compose.ui.text.font.AsyncTypefaceCache$Key r0 = new androidx.compose.ui.text.font.AsyncTypefaceCache$Key     // Catch: java.lang.Throwable -> Lab
            java.lang.Object r2 = r19.getCacheKey()     // Catch: java.lang.Throwable -> Lab
            r0.<init>(r15, r2)     // Catch: java.lang.Throwable -> Lab
            androidx.compose.ui.text.caches.LruCache r2 = androidx.compose.ui.text.font.AsyncTypefaceCache.access$getResultCache$p(r18)     // Catch: java.lang.Throwable -> Lab
            java.lang.Object r2 = r2.get(r0)     // Catch: java.lang.Throwable -> Lab
            androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult r2 = (androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult) r2     // Catch: java.lang.Throwable -> Lab
            if (r2 != 0) goto L4a
            androidx.compose.ui.text.caches.SimpleArrayMap r2 = androidx.compose.ui.text.font.AsyncTypefaceCache.access$getPermanentCache$p(r18)     // Catch: java.lang.Throwable -> Lab
            java.lang.Object r0 = r2.get(r0)     // Catch: java.lang.Throwable -> Lab
            r2 = r0
            androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult r2 = (androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult) r2     // Catch: java.lang.Throwable -> Lab
        L4a:
            if (r2 == 0) goto L52
            java.lang.Object r0 = r2.m5858unboximpl()     // Catch: java.lang.Throwable -> Lab
            monitor-exit(r1)
            goto L66
        L52:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lab
            monitor-exit(r1)
            java.lang.Object r0 = r8.loadBlocking(r15)     // Catch: java.lang.Exception -> L92
            r6 = 8
            r7 = 0
            r5 = 0
            r1 = r18
            r2 = r15
            r3 = r19
            r4 = r0
            androidx.compose.ui.text.font.AsyncTypefaceCache.put$default(r1, r2, r3, r4, r5, r6, r7)
        L66:
            if (r0 == 0) goto L7d
            int r1 = r17.m5940getFontSynthesisGVVA2EU()
            androidx.compose.ui.text.font.FontWeight r2 = r17.getFontWeight()
            int r3 = r17.m5939getFontStyle_LCdwA()
            java.lang.Object r0 = androidx.compose.ui.text.font.FontSynthesis_androidKt.m5915synthesizeTypefaceFxwP2eA(r1, r0, r15, r2, r3)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r13, r0)
            return r0
        L7d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unable to load font "
            r1.<init>(r2)
            java.lang.StringBuilder r1 = r1.append(r15)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L92:
            r0 = move-exception
            r1 = r0
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Unable to load font "
            r2.<init>(r3)
            java.lang.StringBuilder r2 = r2.append(r15)
            java.lang.String r2 = r2.toString()
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            r0.<init>(r2, r1)
            throw r0
        Lab:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        Lae:
            androidx.compose.ui.text.font.FontLoadingStrategy$Companion r1 = androidx.compose.ui.text.font.FontLoadingStrategy.Companion
            int r1 = r1.m5887getOptionalLocalPKNRLFQ()
            boolean r1 = androidx.compose.ui.text.font.FontLoadingStrategy.m5881equalsimpl0(r0, r1)
            if (r1 == 0) goto L131
            androidx.compose.ui.text.platform.SynchronizedObject r1 = androidx.compose.ui.text.font.AsyncTypefaceCache.access$getCacheLock$p(r18)
            monitor-enter(r1)
            androidx.compose.ui.text.font.AsyncTypefaceCache$Key r0 = new androidx.compose.ui.text.font.AsyncTypefaceCache$Key     // Catch: java.lang.Throwable -> L12e
            java.lang.Object r2 = r19.getCacheKey()     // Catch: java.lang.Throwable -> L12e
            r0.<init>(r15, r2)     // Catch: java.lang.Throwable -> L12e
            androidx.compose.ui.text.caches.LruCache r2 = androidx.compose.ui.text.font.AsyncTypefaceCache.access$getResultCache$p(r18)     // Catch: java.lang.Throwable -> L12e
            java.lang.Object r2 = r2.get(r0)     // Catch: java.lang.Throwable -> L12e
            androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult r2 = (androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult) r2     // Catch: java.lang.Throwable -> L12e
            if (r2 != 0) goto Ldf
            androidx.compose.ui.text.caches.SimpleArrayMap r2 = androidx.compose.ui.text.font.AsyncTypefaceCache.access$getPermanentCache$p(r18)     // Catch: java.lang.Throwable -> L12e
            java.lang.Object r0 = r2.get(r0)     // Catch: java.lang.Throwable -> L12e
            r2 = r0
            androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult r2 = (androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult) r2     // Catch: java.lang.Throwable -> L12e
        Ldf:
            if (r2 == 0) goto Le7
            java.lang.Object r0 = r2.m5858unboximpl()     // Catch: java.lang.Throwable -> L12e
            monitor-exit(r1)
            goto L114
        Le7:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L12e
            monitor-exit(r1)
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> Lf5
            java.lang.Object r0 = r8.loadBlocking(r15)     // Catch: java.lang.Throwable -> Lf5
            java.lang.Object r0 = kotlin.Result.m6622constructorimpl(r0)     // Catch: java.lang.Throwable -> Lf5
            goto L100
        Lf5:
            r0 = move-exception
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m6622constructorimpl(r0)
        L100:
            boolean r1 = kotlin.Result.m6628isFailureimpl(r0)
            if (r1 == 0) goto L107
            r0 = r10
        L107:
            r6 = 8
            r7 = 0
            r5 = 0
            r1 = r18
            r2 = r15
            r3 = r19
            r4 = r0
            androidx.compose.ui.text.font.AsyncTypefaceCache.put$default(r1, r2, r3, r4, r5, r6, r7)
        L114:
            if (r0 == 0) goto L12b
            int r1 = r17.m5940getFontSynthesisGVVA2EU()
            androidx.compose.ui.text.font.FontWeight r2 = r17.getFontWeight()
            int r3 = r17.m5939getFontStyle_LCdwA()
            java.lang.Object r0 = androidx.compose.ui.text.font.FontSynthesis_androidKt.m5915synthesizeTypefaceFxwP2eA(r1, r0, r15, r2, r3)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r13, r0)
            return r0
        L12b:
            r1 = r18
            goto L17f
        L12e:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        L131:
            androidx.compose.ui.text.font.FontLoadingStrategy$Companion r1 = androidx.compose.ui.text.font.FontLoadingStrategy.Companion
            int r1 = r1.m5885getAsyncPKNRLFQ()
            boolean r0 = androidx.compose.ui.text.font.FontLoadingStrategy.m5881equalsimpl0(r0, r1)
            if (r0 == 0) goto L183
            r1 = r18
            androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult r0 = r1.m5850get1ASDuI8(r15, r8)
            if (r0 != 0) goto L155
            if (r13 != 0) goto L151
            r0 = 1
            androidx.compose.ui.text.font.Font[] r0 = new androidx.compose.ui.text.font.Font[r0]
            r0[r11] = r15
            java.util.List r13 = kotlin.collections.CollectionsKt.mutableListOf(r0)
            goto L17f
        L151:
            r13.add(r15)
            goto L17f
        L155:
            java.lang.Object r2 = r0.m5858unboximpl()
            boolean r2 = androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult.m5856isPermanentFailureimpl(r2)
            if (r2 == 0) goto L160
            goto L17f
        L160:
            java.lang.Object r2 = r0.m5858unboximpl()
            if (r2 == 0) goto L17f
            int r1 = r17.m5940getFontSynthesisGVVA2EU()
            java.lang.Object r0 = r0.m5858unboximpl()
            androidx.compose.ui.text.font.FontWeight r2 = r17.getFontWeight()
            int r3 = r17.m5939getFontStyle_LCdwA()
            java.lang.Object r0 = androidx.compose.ui.text.font.FontSynthesis_androidKt.m5915synthesizeTypefaceFxwP2eA(r1, r0, r15, r2, r3)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r13, r0)
            return r0
        L17f:
            int r12 = r12 + 1
            goto La
        L183:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unknown font type "
            r1.<init>(r2)
            java.lang.StringBuilder r1 = r1.append(r15)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L198:
            r1 = r17
            r2 = r20
            java.lang.Object r0 = r2.invoke(r1)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r13, r0)
            return r0
    }
}
