.class public final Lcom/softworks/ytlite/VideoEngine$createWebView$1;
.super Landroid/webkit/WebViewClient;
.source "VideoEngine.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/softworks/ytlite/VideoEngine;->createWebView()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nVideoEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoEngine.kt\ncom/softworks/ytlite/VideoEngine$createWebView$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3874:1\n1#2:3875\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000C\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0008\u001a\u00020\tH\u0016J\u001c\u0010\n\u001a\u00020\u00032\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J&\u0010\u000b\u001a\u00020\u00032\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0008\u0010\u000c\u001a\u0004\u0018\u00010\rH\u0016J.\u0010\u000e\u001a\u00020\u00032\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0007H\u0016J\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u001c\u0010\u0017\u001a\u00020\t2\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u001c\u0010\u0017\u001a\u00020\t2\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016\u00a8\u0006\u0018"
    }
    d2 = {
        "com/softworks/ytlite/VideoEngine$createWebView$1",
        "Landroid/webkit/WebViewClient;",
        "doUpdateVisitedHistory",
        "",
        "view",
        "Landroid/webkit/WebView;",
        "url",
        "",
        "isReload",
        "",
        "onPageFinished",
        "onPageStarted",
        "favicon",
        "Landroid/graphics/Bitmap;",
        "onReceivedError",
        "errorCode",
        "",
        "description",
        "failingUrl",
        "shouldInterceptRequest",
        "Landroid/webkit/WebResourceResponse;",
        "request",
        "Landroid/webkit/WebResourceRequest;",
        "shouldOverrideUrlLoading",
        "app_debug"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic this$0:Lcom/softworks/ytlite/VideoEngine;


# direct methods
.method public static synthetic $r8$lambda$iTTVs4KWcf5DTbtkwfqmn2CAntk(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->onReceivedError$lambda$1(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    return-void
.end method

.method constructor <init>(Lcom/softworks/ytlite/VideoEngine;)V
    .locals 0
    .param p1, "$receiver"    # Lcom/softworks/ytlite/VideoEngine;

    iput-object p1, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    .line 1530
    invoke-direct {p0}, Landroid/webkit/WebViewClient;-><init>()V

    return-void
.end method

.method private static final onReceivedError$lambda$1(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V
    .locals 3
    .param p0, "this$0"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "$failingUrl"    # Ljava/lang/String;

    const/4 v0, 0x6

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1876
    if-nez p1, :cond_0

    const/16 v0, 0x16

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v1, v1, [B

    fill-array-data v1, :array_3

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, p1

    :goto_0
    invoke-static {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->access$loadUrl(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    return-void

    :array_0
    .array-data 1
        -0x7ct
        0x2at
        -0x1et
        0x4et
        0x28t
        -0x5et
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x10t
        0x42t
        -0x75t
        0x3dt
        0xct
        -0x6et
        0x24t
        0x31t
    .end array-data

    :array_2
    .array-data 1
        0xet
        -0x43t
        0x10t
        0x68t
        -0x18t
        0x7ft
        -0x8t
        -0x1ct
        0xbt
        -0x19t
        0x1dt
        0x77t
        -0x12t
        0x31t
        -0x5et
        -0x57t
        0x3t
        -0x19t
        0x7t
        0x77t
        -0xat
        0x6at
    .end array-data

    nop

    :array_3
    .array-data 1
        0x66t
        -0x37t
        0x64t
        0x18t
        -0x65t
        0x45t
        -0x29t
        -0x35t
    .end array-data
.end method


# virtual methods
.method public doUpdateVisitedHistory(Landroid/webkit/WebView;Ljava/lang/String;Z)V
    .locals 9
    .param p1, "view"    # Landroid/webkit/WebView;
    .param p2, "url"    # Ljava/lang/String;
    .param p3, "isReload"    # Z

    .line 1763
    invoke-super {p0, p1, p2, p3}, Landroid/webkit/WebViewClient;->doUpdateVisitedHistory(Landroid/webkit/WebView;Ljava/lang/String;Z)V

    .line 1764
    if-nez p2, :cond_0

    return-void

    :cond_0
    move-object v0, p2

    .line 1765
    .local v0, "u":Ljava/lang/String;
    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "doUpdateVisitedHistory url="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lcom/softworks/ytlite/VideoEngine;->access$log(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 1774
    move-object v1, v0

    check-cast v1, Ljava/lang/CharSequence;

    const/16 v2, 0x8

    new-array v3, v2, [B

    fill-array-data v3, :array_0

    new-array v4, v2, [B

    fill-array-data v4, :array_1

    invoke-static {v3, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    check-cast v3, Ljava/lang/CharSequence;

    const/4 v4, 0x0

    const/4 v5, 0x2

    const/4 v6, 0x0

    invoke-static {v1, v3, v4, v5, v6}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v1}, Lcom/softworks/ytlite/VideoEngine;->access$getClickerInjectedUrl$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    .line 1775
    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "SPA nav to results ("

    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v7, ") \u2013 injecting result clicker"

    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v1, v3}, Lcom/softworks/ytlite/VideoEngine;->access$log(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 1776
    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v1, v0}, Lcom/softworks/ytlite/VideoEngine;->access$setClickerInjectedUrl$p(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 1777
    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v1}, Lcom/softworks/ytlite/VideoEngine;->access$injectResultClicker(Lcom/softworks/ytlite/VideoEngine;)V

    .line 1788
    :cond_1
    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v1}, Lcom/softworks/ytlite/VideoEngine;->access$getPlayerInjected$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/util/concurrent/atomic/AtomicBoolean;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v1

    const/4 v3, 0x6

    if-eqz v1, :cond_2

    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v1}, Lcom/softworks/ytlite/VideoEngine;->access$getBrowseMode$p(Lcom/softworks/ytlite/VideoEngine;)Z

    move-result v1

    if-nez v1, :cond_2

    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v1}, Lcom/softworks/ytlite/VideoEngine;->access$getPostTargetMode$p(Lcom/softworks/ytlite/VideoEngine;)Z

    move-result v1

    if-nez v1, :cond_2

    move-object v1, v0

    check-cast v1, Ljava/lang/CharSequence;

    new-array v7, v3, [B

    fill-array-data v7, :array_2

    new-array v8, v2, [B

    fill-array-data v8, :array_3

    invoke-static {v7, v8}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v7

    check-cast v7, Ljava/lang/CharSequence;

    invoke-static {v1, v7, v4, v5, v6}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    move-object v1, v0

    check-cast v1, Ljava/lang/CharSequence;

    iget-object v7, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v7}, Lcom/softworks/ytlite/VideoEngine;->access$targetId(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/String;

    move-result-object v7

    check-cast v7, Ljava/lang/CharSequence;

    invoke-static {v1, v7, v4, v5, v6}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    .line 1789
    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "SPA nav to non-target watch ("

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, ") \u2013 killing up-next video, cycle continues (watchMs decides)"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lcom/softworks/ytlite/VideoEngine;->access$log(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 1790
    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v1}, Lcom/softworks/ytlite/VideoEngine;->access$evaluateJsKillMedia(Lcom/softworks/ytlite/VideoEngine;)V

    .line 1791
    return-void

    .line 1802
    :cond_2
    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v1}, Lcom/softworks/ytlite/VideoEngine;->access$getPlayedOnce$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/util/concurrent/atomic/AtomicBoolean;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v1

    if-eqz v1, :cond_3

    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v1}, Lcom/softworks/ytlite/VideoEngine;->access$getBrowseMode$p(Lcom/softworks/ytlite/VideoEngine;)Z

    move-result v1

    if-nez v1, :cond_3

    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v1}, Lcom/softworks/ytlite/VideoEngine;->access$getPostTargetMode$p(Lcom/softworks/ytlite/VideoEngine;)Z

    move-result v1

    if-nez v1, :cond_3

    move-object v1, v0

    check-cast v1, Ljava/lang/CharSequence;

    new-array v7, v3, [B

    fill-array-data v7, :array_4

    new-array v8, v2, [B

    fill-array-data v8, :array_5

    invoke-static {v7, v8}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v7

    check-cast v7, Ljava/lang/CharSequence;

    invoke-static {v1, v7, v4, v5, v6}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    move-object v1, v0

    check-cast v1, Ljava/lang/CharSequence;

    iget-object v7, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v7}, Lcom/softworks/ytlite/VideoEngine;->access$targetId(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/String;

    move-result-object v7

    check-cast v7, Ljava/lang/CharSequence;

    invoke-static {v1, v7, v4, v5, v6}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    .line 1803
    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "AFTER-PLAY guard: non-target watch URL ("

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, ") \u2013 killing media, full target watch continues"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lcom/softworks/ytlite/VideoEngine;->access$log(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 1804
    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v1}, Lcom/softworks/ytlite/VideoEngine;->access$evaluateJsKillMedia(Lcom/softworks/ytlite/VideoEngine;)V

    .line 1805
    return-void

    .line 1815
    :cond_3
    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v1}, Lcom/softworks/ytlite/VideoEngine;->access$getBrowseMode$p(Lcom/softworks/ytlite/VideoEngine;)Z

    move-result v1

    if-eqz v1, :cond_5

    move-object v1, v0

    check-cast v1, Ljava/lang/CharSequence;

    const/4 v7, 0x7

    new-array v7, v7, [B

    fill-array-data v7, :array_6

    new-array v8, v2, [B

    fill-array-data v8, :array_7

    invoke-static {v7, v8}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v7

    check-cast v7, Ljava/lang/CharSequence;

    invoke-static {v1, v7, v4, v5, v6}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_5

    .line 1816
    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v1}, Lcom/softworks/ytlite/VideoEngine;->access$getPostTargetMode$p(Lcom/softworks/ytlite/VideoEngine;)Z

    move-result v1

    if-eqz v1, :cond_4

    .line 1817
    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "post-target tail round: shorts URL ("

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, ") \u2013 recovering next tail round"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lcom/softworks/ytlite/VideoEngine;->access$log(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 1818
    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v1}, Lcom/softworks/ytlite/VideoEngine;->access$postTargetNextRound(Lcom/softworks/ytlite/VideoEngine;)V

    goto :goto_0

    .line 1820
    :cond_4
    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "browse round: shorts URL ("

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, ") \u2013 recovering next round (no sidebar scan)"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lcom/softworks/ytlite/VideoEngine;->access$log(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 1821
    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v1}, Lcom/softworks/ytlite/VideoEngine;->access$browseNextRound(Lcom/softworks/ytlite/VideoEngine;)V

    .line 1823
    :goto_0
    return-void

    .line 1825
    :cond_5
    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v1}, Lcom/softworks/ytlite/VideoEngine;->access$getBrowseMode$p(Lcom/softworks/ytlite/VideoEngine;)Z

    move-result v1

    if-eqz v1, :cond_8

    move-object v1, v0

    check-cast v1, Ljava/lang/CharSequence;

    new-array v7, v3, [B

    fill-array-data v7, :array_8

    new-array v8, v2, [B

    fill-array-data v8, :array_9

    invoke-static {v7, v8}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v7

    check-cast v7, Ljava/lang/CharSequence;

    invoke-static {v1, v7, v4, v5, v6}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_8

    move-object v1, v0

    check-cast v1, Ljava/lang/CharSequence;

    iget-object v7, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v7}, Lcom/softworks/ytlite/VideoEngine;->access$targetId(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/String;

    move-result-object v7

    check-cast v7, Ljava/lang/CharSequence;

    invoke-static {v1, v7, v4, v5, v6}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    .line 1826
    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v1}, Lcom/softworks/ytlite/VideoEngine;->access$getPlayerInjected$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/util/concurrent/atomic/AtomicBoolean;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v1

    if-eqz v1, :cond_6

    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v1}, Lcom/softworks/ytlite/VideoEngine;->access$getPostTargetMode$p(Lcom/softworks/ytlite/VideoEngine;)Z

    move-result v1

    if-eqz v1, :cond_8

    .line 1827
    :cond_6
    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v1}, Lcom/softworks/ytlite/VideoEngine;->access$getExpectBrowseWatch$p(Lcom/softworks/ytlite/VideoEngine;)Z

    move-result v1

    if-eqz v1, :cond_7

    .line 1828
    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "SPA: short video watch confirmed ("

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, ")"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lcom/softworks/ytlite/VideoEngine;->access$log(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    goto :goto_1

    .line 1830
    :cond_7
    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "SPA: short video watch page ("

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v4, ") \u2013 starting short watch"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v1, v3}, Lcom/softworks/ytlite/VideoEngine;->access$log(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 1831
    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    const/4 v3, 0x3

    new-array v3, v3, [B

    fill-array-data v3, :array_a

    new-array v2, v2, [B

    fill-array-data v2, :array_b

    invoke-static {v3, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2, v0}, Lcom/softworks/ytlite/VideoEngine;->access$browseStartWatch(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;Ljava/lang/String;)V

    .line 1833
    :goto_1
    return-void

    .line 1848
    :cond_8
    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v1}, Lcom/softworks/ytlite/VideoEngine;->access$getPlayerInjected$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/util/concurrent/atomic/AtomicBoolean;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v1

    if-nez v1, :cond_a

    .line 1849
    move-object v1, v0

    check-cast v1, Ljava/lang/CharSequence;

    new-array v3, v3, [B

    fill-array-data v3, :array_c

    new-array v2, v2, [B

    fill-array-data v2, :array_d

    invoke-static {v3, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    check-cast v2, Ljava/lang/CharSequence;

    invoke-static {v1, v2, v4, v5, v6}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_a

    move-object v1, v0

    check-cast v1, Ljava/lang/CharSequence;

    iget-object v2, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v2}, Lcom/softworks/ytlite/VideoEngine;->access$targetId(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/String;

    move-result-object v2

    check-cast v2, Ljava/lang/CharSequence;

    invoke-static {v1, v2, v4, v5, v6}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_a

    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v1}, Lcom/softworks/ytlite/VideoEngine;->access$getPostTargetMode$p(Lcom/softworks/ytlite/VideoEngine;)Z

    move-result v1

    if-nez v1, :cond_a

    .line 1850
    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "SPA nav to target watch ("

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, ") \u2013 injecting player controller"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lcom/softworks/ytlite/VideoEngine;->access$log(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 1851
    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v1, v4}, Lcom/softworks/ytlite/VideoEngine;->access$setBrowseMode$p(Lcom/softworks/ytlite/VideoEngine;Z)V

    .line 1852
    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v1}, Lcom/softworks/ytlite/VideoEngine;->access$getClickWatchdogTask$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/Runnable;

    move-result-object v1

    if-eqz v1, :cond_9

    iget-object v2, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    .line 3875
    .local v1, "it":Ljava/lang/Runnable;
    const/4 v3, 0x0

    .line 1852
    .local v3, "$i$a$-let-VideoEngine$createWebView$1$doUpdateVisitedHistory$1":I
    invoke-static {v2}, Lcom/softworks/ytlite/VideoEngine;->access$getMainHandler$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/os/Handler;

    move-result-object v5

    invoke-virtual {v5, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    invoke-static {v2, v6}, Lcom/softworks/ytlite/VideoEngine;->access$setClickWatchdogTask$p(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/Runnable;)V

    .line 1853
    .end local v1    # "it":Ljava/lang/Runnable;
    .end local v3    # "$i$a$-let-VideoEngine$createWebView$1$doUpdateVisitedHistory$1":I
    :cond_9
    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v1}, Lcom/softworks/ytlite/VideoEngine;->access$getPlayerInjected$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/util/concurrent/atomic/AtomicBoolean;

    move-result-object v1

    const/4 v2, 0x1

    invoke-virtual {v1, v4, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v1

    if-eqz v1, :cond_a

    .line 1854
    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v1}, Lcom/softworks/ytlite/VideoEngine;->access$injectPlayerController(Lcom/softworks/ytlite/VideoEngine;)V

    .line 1857
    :cond_a
    return-void

    nop

    :array_0
    .array-data 1
        -0x4bt
        0x32t
        0x4dt
        -0x7at
        -0x39t
        0x72t
        0x41t
        0x5t
    .end array-data

    :array_1
    .array-data 1
        -0x66t
        0x40t
        0x28t
        -0xbt
        -0x4et
        0x1et
        0x35t
        0x76t
    .end array-data

    :array_2
    .array-data 1
        0x49t
        0x9t
        -0x19t
        0x35t
        -0x13t
        -0x7et
    .end array-data

    nop

    :array_3
    .array-data 1
        0x66t
        0x7et
        -0x7at
        0x41t
        -0x72t
        -0x16t
        0x3ft
        0x6ct
    .end array-data

    :array_4
    .array-data 1
        0x25t
        0x78t
        0x1bt
        -0x42t
        0x7ft
        -0x7t
    .end array-data

    nop

    :array_5
    .array-data 1
        0xat
        0xft
        0x7at
        -0x36t
        0x1ct
        -0x6ft
        -0x15t
        -0x42t
    .end array-data

    :array_6
    .array-data 1
        0x55t
        -0x5dt
        -0x41t
        0x7et
        -0x47t
        0x27t
        -0x2ct
    .end array-data

    :array_7
    .array-data 1
        0x7at
        -0x30t
        -0x29t
        0x11t
        -0x35t
        0x53t
        -0x59t
        -0x16t
    .end array-data

    :array_8
    .array-data 1
        0x11t
        0x2at
        -0x11t
        -0x36t
        -0x75t
        0xat
    .end array-data

    nop

    :array_9
    .array-data 1
        0x3et
        0x5dt
        -0x72t
        -0x42t
        -0x18t
        0x62t
        -0x1ft
        0x4dt
    .end array-data

    :array_a
    .array-data 1
        0x4at
        -0x1at
        -0x2dt
    .end array-data

    :array_b
    .array-data 1
        0x39t
        -0x6at
        -0x4et
        0x25t
        0x6ct
        -0x77t
        -0x55t
        0x7bt
    .end array-data

    :array_c
    .array-data 1
        0x3et
        0x3at
        0x37t
        -0x44t
        -0x17t
        0x6ft
    .end array-data

    nop

    :array_d
    .array-data 1
        0x11t
        0x4dt
        0x56t
        -0x38t
        -0x76t
        0x7t
        0x3at
        -0x1dt
    .end array-data
.end method

.method public onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V
    .locals 3
    .param p1, "view"    # Landroid/webkit/WebView;
    .param p2, "url"    # Ljava/lang/String;

    .line 1756
    invoke-super {p0, p1, p2}, Landroid/webkit/WebViewClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V

    .line 1757
    if-eqz p2, :cond_1

    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v0}, Lcom/softworks/ytlite/VideoEngine;->access$getRunning$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/util/concurrent/atomic/AtomicBoolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 1758
    :cond_0
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "onPageFinished url="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/VideoEngine;->access$log(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 1759
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v0, p2}, Lcom/softworks/ytlite/VideoEngine;->access$handlePage(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 1760
    return-void

    .line 1757
    :cond_1
    :goto_0
    return-void
.end method

.method public onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V
    .locals 19
    .param p1, "view"    # Landroid/webkit/WebView;
    .param p2, "url"    # Ljava/lang/String;
    .param p3, "favicon"    # Landroid/graphics/Bitmap;

    .line 1562
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-super/range {p0 .. p3}, Landroid/webkit/WebViewClient;->onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V

    .line 1568
    if-nez p2, :cond_0

    const-string v2, ""

    goto :goto_0

    :cond_0
    move-object/from16 v2, p2

    .line 1569
    .local v2, "pageUrl":Ljava/lang/String;
    :goto_0
    const/16 v3, 0x1b

    new-array v3, v3, [B

    fill-array-data v3, :array_0

    const/16 v4, 0x8

    new-array v5, v4, [B

    fill-array-data v5, :array_1

    invoke-static {v3, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    const/4 v5, 0x0

    const/4 v6, 0x2

    const/4 v7, 0x0

    invoke-static {v2, v3, v5, v6, v7}, Lkotlin/text/StringsKt;->startsWith$default(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    move-result v3

    const/4 v8, 0x1

    if-nez v3, :cond_1

    .line 1570
    const/16 v3, 0x1e

    new-array v3, v3, [B

    fill-array-data v3, :array_2

    new-array v9, v4, [B

    fill-array-data v9, :array_3

    invoke-static {v3, v9}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3, v5, v6, v7}, Lkotlin/text/StringsKt;->startsWith$default(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1

    .line 1571
    move-object v3, v2

    check-cast v3, Ljava/lang/CharSequence;

    const/16 v9, 0xc

    new-array v9, v9, [B

    fill-array-data v9, :array_4

    new-array v10, v4, [B

    fill-array-data v10, :array_5

    invoke-static {v9, v10}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v9

    check-cast v9, Ljava/lang/CharSequence;

    invoke-static {v3, v9, v5, v6, v7}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1

    .line 1572
    move-object v3, v2

    check-cast v3, Ljava/lang/CharSequence;

    const/4 v9, 0x6

    new-array v9, v9, [B

    fill-array-data v9, :array_6

    new-array v10, v4, [B

    fill-array-data v10, :array_7

    invoke-static {v9, v10}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v9

    check-cast v9, Ljava/lang/CharSequence;

    invoke-static {v3, v9, v5, v6, v7}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3

    .line 1573
    :cond_1
    iget-object v3, v0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v3}, Lcom/softworks/ytlite/VideoEngine;->access$getRunning$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/util/concurrent/atomic/AtomicBoolean;

    move-result-object v3

    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v3

    if-eqz v3, :cond_3

    iget-object v3, v0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v3}, Lcom/softworks/ytlite/VideoEngine;->access$getLoginRefused$p(Lcom/softworks/ytlite/VideoEngine;)Z

    move-result v3

    if-nez v3, :cond_3

    .line 1574
    iget-object v3, v0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "login wall detected at "

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v6, " \u2013 refusing anonymous cycle"

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, Lcom/softworks/ytlite/VideoEngine;->access$log(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 1575
    iget-object v3, v0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v3, v8}, Lcom/softworks/ytlite/VideoEngine;->access$setLoginRefused$p(Lcom/softworks/ytlite/VideoEngine;Z)V

    .line 1576
    iget-object v3, v0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v3}, Lcom/softworks/ytlite/VideoEngine;->access$fromUserOpen(Lcom/softworks/ytlite/VideoEngine;)Z

    move-result v3

    if-eqz v3, :cond_2

    sget-object v3, Lcom/softworks/ytlite/q;->INSTANCE:Lcom/softworks/ytlite/q;

    iget-object v4, v0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v4}, Lcom/softworks/ytlite/VideoEngine;->access$getContext$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/content/Context;

    move-result-object v4

    invoke-virtual {v3, v4}, Lcom/softworks/ytlite/q;->showLogin(Landroid/content/Context;)V

    .line 1577
    :cond_2
    iget-object v3, v0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v3, v5}, Lcom/softworks/ytlite/VideoEngine;->access$finishCycle(Lcom/softworks/ytlite/VideoEngine;Z)V

    .line 1578
    return-void

    .line 1588
    :cond_3
    sget-object v3, Ljava/util/Locale;->US:Ljava/util/Locale;

    new-array v9, v6, [B

    fill-array-data v9, :array_8

    new-array v10, v4, [B

    fill-array-data v10, :array_9

    invoke-static {v9, v10}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v9

    invoke-static {v3, v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2, v3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v3

    const/16 v9, 0x10

    new-array v9, v9, [B

    fill-array-data v9, :array_a

    new-array v10, v4, [B

    fill-array-data v10, :array_b

    invoke-static {v9, v10}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v9

    invoke-static {v3, v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1589
    .local v3, "bw":Ljava/lang/String;
    move-object v9, v3

    check-cast v9, Ljava/lang/CharSequence;

    const/4 v10, 0x7

    new-array v11, v10, [B

    fill-array-data v11, :array_c

    new-array v12, v4, [B

    fill-array-data v12, :array_d

    invoke-static {v11, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v11

    check-cast v11, Ljava/lang/CharSequence;

    invoke-static {v9, v11, v5, v6, v7}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_4

    .line 1590
    move-object v9, v3

    check-cast v9, Ljava/lang/CharSequence;

    new-array v10, v10, [B

    fill-array-data v10, :array_e

    new-array v11, v4, [B

    fill-array-data v11, :array_f

    invoke-static {v10, v11}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    check-cast v10, Ljava/lang/CharSequence;

    invoke-static {v9, v10, v5, v6, v7}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_4

    .line 1591
    move-object v9, v3

    check-cast v9, Ljava/lang/CharSequence;

    const/16 v10, 0x9

    new-array v10, v10, [B

    fill-array-data v10, :array_10

    new-array v11, v4, [B

    fill-array-data v11, :array_11

    invoke-static {v10, v11}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    check-cast v10, Ljava/lang/CharSequence;

    invoke-static {v9, v10, v5, v6, v7}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_4

    .line 1592
    move-object v9, v3

    check-cast v9, Ljava/lang/CharSequence;

    const/16 v10, 0xf

    new-array v10, v10, [B

    fill-array-data v10, :array_12

    new-array v11, v4, [B

    fill-array-data v11, :array_13

    invoke-static {v10, v11}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    check-cast v10, Ljava/lang/CharSequence;

    invoke-static {v9, v10, v5, v6, v7}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_4

    .line 1593
    move-object v9, v3

    check-cast v9, Ljava/lang/CharSequence;

    const/16 v10, 0xb

    new-array v11, v10, [B

    fill-array-data v11, :array_14

    new-array v12, v4, [B

    fill-array-data v12, :array_15

    invoke-static {v11, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v11

    check-cast v11, Ljava/lang/CharSequence;

    invoke-static {v9, v11, v5, v6, v7}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_4

    .line 1594
    move-object v9, v3

    check-cast v9, Ljava/lang/CharSequence;

    new-array v10, v10, [B

    fill-array-data v10, :array_16

    new-array v4, v4, [B

    fill-array-data v4, :array_17

    invoke-static {v10, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    check-cast v4, Ljava/lang/CharSequence;

    invoke-static {v9, v4, v5, v6, v7}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_5

    .line 1595
    :cond_4
    iget-object v4, v0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v4}, Lcom/softworks/ytlite/VideoEngine;->access$getRunning$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/util/concurrent/atomic/AtomicBoolean;

    move-result-object v4

    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v4

    if-eqz v4, :cond_5

    .line 1596
    iget-object v4, v0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "BOT WALL at "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    const-string v7, " \u2013 stamping cooldown, refusing cycle"

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v4, v6}, Lcom/softworks/ytlite/VideoEngine;->access$log(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 1597
    sget-object v4, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    iget-object v6, v0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v6}, Lcom/softworks/ytlite/VideoEngine;->access$getContext$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/content/Context;

    move-result-object v6

    invoke-virtual {v4, v6}, Lcom/softworks/ytlite/Heartbeat;->markBotWall(Landroid/content/Context;)V

    .line 1598
    iget-object v4, v0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v4, v8}, Lcom/softworks/ytlite/VideoEngine;->access$setLoginRefused$p(Lcom/softworks/ytlite/VideoEngine;Z)V

    .line 1599
    iget-object v4, v0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v4, v5}, Lcom/softworks/ytlite/VideoEngine;->access$finishCycle(Lcom/softworks/ytlite/VideoEngine;Z)V

    .line 1600
    return-void

    .line 1603
    :cond_5
    iget-object v4, v0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v4}, Lcom/softworks/ytlite/VideoEngine;->access$screenProfile(Lcom/softworks/ytlite/VideoEngine;)Lkotlin/Pair;

    move-result-object v4

    .line 1604
    .local v4, "sc":Lkotlin/Pair;
    invoke-virtual {v4}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    move-result v5

    .line 1605
    .local v5, "scW":I
    invoke-virtual {v4}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    move-result v6

    .line 1631
    .local v6, "scH":I
    nop

    .line 1632
    nop

    .line 1633
    nop

    .line 1634
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "\n                    (function(){\n                        try {\n                            // \u2500\u2500 #4 visibility handling \u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\n                            // NO document.hidden / visibilityState spoofing here.\n                            // A WebView parked in a live WindowManager overlay\n                            // window is never actually hidden: the renderer keeps\n                            // running and the document reports its real state,\n                            // exactly like a foreground browser tab. Spoofing it\n                            // (forcing visible=true always) is an artificial\n                            // telemetry signal and adds a fingerprint a real\n                            // browser never has. YouTube pauses only when the\n                            // renderer is suspended \u2014 which the overlay layout\n                            // (always-visible window) prevents.\n                            // \u2500\u2500 Tip 8 (2026-12-13): automation-spoof block REMOVED.\n                            // Object.defineProperty(navigator,\'webdriver\',\u2026) /\n                            // window.chrome = {...} / navigator.plugins = {length:5}\n                            // are classic bot-patch signatures a fingerprint service\n                            // probes for. On a real Android WebView: webdriver is\n                            // already false, plugins.length is 0 (5 = fake desktop),\n                            // window.chrome is undefined. The renderer\'s real\n                            // answers are the consistent ones \u2014 let JS see them.\n                            // Only screen dimensions are pinned (stable per-device\n                            // spread so 500 devices don\'t report one identical\n                            // viewport); those match the overlay layout window.\n                            Object.defineProperty(screen, \'width\',  {get: function(){ return "

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v8

    const-string v9, "; }});\n                            Object.defineProperty(screen, \'height\', {get: function(){ return "

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v8

    const-string v9, "; }});\n                            Object.defineProperty(screen, \'availWidth\',  {get: function(){ return "

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v8

    const-string v9, "; }});\n                            Object.defineProperty(screen, \'availHeight\', {get: function(){ return "

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v8

    const-string v9, "; }});\n                        } catch(e) {}\n                    })();\n                "

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    .line 1637
    invoke-static {v8}, Lkotlin/text/StringsKt;->trimIndent(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    .line 1606
    nop

    .line 1638
    .local v8, "mask":Ljava/lang/String;
    if-eqz v1, :cond_6

    invoke-virtual {v1, v8, v7}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    .line 1654
    :cond_6
    const-string v9, "(function(){ try{ if (window."

    if-eqz v1, :cond_7

    .line 1655
    iget-object v10, v0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v10}, Lcom/softworks/ytlite/VideoEngine;->access$getJsPrefix$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/String;

    move-result-object v10

    .line 1656
    iget-object v11, v0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v11}, Lcom/softworks/ytlite/VideoEngine;->access$getJsPrefix$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/String;

    move-result-object v11

    .line 1657
    iget-object v12, v0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v12}, Lcom/softworks/ytlite/VideoEngine;->access$targetId(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/String;

    move-result-object v12

    .line 1658
    iget-object v13, v0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v13}, Lcom/softworks/ytlite/VideoEngine;->access$getBrowseMode$p(Lcom/softworks/ytlite/VideoEngine;)Z

    move-result v13

    .line 1659
    iget-object v14, v0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v14}, Lcom/softworks/ytlite/VideoEngine;->access$getPostTargetMode$p(Lcom/softworks/ytlite/VideoEngine;)Z

    move-result v14

    .line 1668
    iget-object v15, v0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v15}, Lcom/softworks/ytlite/VideoEngine;->access$getBridgeName$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/String;

    move-result-object v15

    .line 1671
    iget-object v7, v0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v7}, Lcom/softworks/ytlite/VideoEngine;->access$getBridgeName$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/String;

    move-result-object v7

    .line 1679
    move-object/from16 v16, v2

    .end local v2    # "pageUrl":Ljava/lang/String;
    .local v16, "pageUrl":Ljava/lang/String;
    iget-object v2, v0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v2}, Lcom/softworks/ytlite/VideoEngine;->access$getBridgeName$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/String;

    move-result-object v2

    .line 1684
    move-object/from16 v17, v3

    .end local v3    # "bw":Ljava/lang/String;
    .local v17, "bw":Ljava/lang/String;
    iget-object v3, v0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v3}, Lcom/softworks/ytlite/VideoEngine;->access$getBridgeName$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/String;

    move-result-object v3

    move-object/from16 v18, v4

    .end local v4    # "sc":Lkotlin/Pair;
    .local v18, "sc":Lkotlin/Pair;
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v10, "sentryArmed) return; window."

    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v10, "sentryArmed = true; var T = \'"

    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v10, "\'; var BROWSE = "

    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v10, "; var POST = "

    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v14}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v10, "; function isBrowseRound(){ try{ if (!BROWSE) return false; var h = location.href||\'\'; return h.indexOf(\'/watch\') >= 0 && h.indexOf(\'v=\' + T) < 0; }catch(e){ return false; } } function isPostTail(){ try{ return POST; }catch(e){ return false; } } function killAll(){ try{ var vs = document.querySelectorAll(\'video\'); for (var i=0;i<vs.length;i++){ try{ vs[i].pause(); vs[i].removeAttribute(\'src\'); vs[i].load(); }catch(e){} } }catch(e){} "

    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v10, ".onPlayFinished(); } function checkUrl(){ try{ var h = location.href || \'\'; if (h.indexOf(\'/watch\') >= 0 && h.indexOf(\'v=\' + T) < 0 && !isBrowseRound() && !isPostTail()) { "

    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v7, ".log(\'sentry: non-target watch url \'+h); killAll(); } }catch(e){} } var __origPS = history.pushState; history.pushState = function(){ __origPS.apply(history, arguments); checkUrl(); }; var __origRS = history.replaceState; history.replaceState = function(){ __origRS.apply(history, arguments); checkUrl(); }; document.addEventListener(\'play\', function(e){ try{ var el = e.target; if (el && el.tagName === \'VIDEO\'){ var h = location.href || \'\'; "

    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v4, ".log(\'sentry: play event on \' + (h.indexOf(\'v=\') >= 0 ? h.split(\'v=\')[1].split(\'&\')[0] : \'?\')); if (h.indexOf(\'/watch\') >= 0 && h.indexOf(\'v=\' + T) < 0 && !isBrowseRound() && !isPostTail()){ killAll(); } } }catch(e2){} }, true); new MutationObserver(function(){ try{ var vs = document.querySelectorAll(\'video\'); if (vs.length > 1){ "

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, ".log(\'sentry: multiple video elements (likely preroll ad swap) \u2013 ignoring\'); } }catch(e){} }).observe(document.documentElement, {childList:true, subtree:true}); checkUrl(); }catch(e){} })();"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 1688
    nop

    .line 1654
    const/4 v3, 0x0

    invoke-virtual {v1, v2, v3}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    goto :goto_1

    .end local v16    # "pageUrl":Ljava/lang/String;
    .end local v17    # "bw":Ljava/lang/String;
    .end local v18    # "sc":Lkotlin/Pair;
    .restart local v2    # "pageUrl":Ljava/lang/String;
    .restart local v3    # "bw":Ljava/lang/String;
    .restart local v4    # "sc":Lkotlin/Pair;
    :cond_7
    move-object/from16 v16, v2

    move-object/from16 v17, v3

    move-object/from16 v18, v4

    .line 1703
    .end local v2    # "pageUrl":Ljava/lang/String;
    .end local v3    # "bw":Ljava/lang/String;
    .end local v4    # "sc":Lkotlin/Pair;
    .restart local v16    # "pageUrl":Ljava/lang/String;
    .restart local v17    # "bw":Ljava/lang/String;
    .restart local v18    # "sc":Lkotlin/Pair;
    :goto_1
    iget-object v2, v0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v2}, Lcom/softworks/ytlite/VideoEngine;->access$currentSoundOn(Lcom/softworks/ytlite/VideoEngine;)Z

    move-result v2

    if-nez v2, :cond_8

    .line 1704
    nop

    .line 1705
    invoke-static {}, Ljava/lang/Math;->random()D

    move-result-wide v2

    const-wide v10, 0x3f689374bc6a7efaL    # 0.003

    mul-double/2addr v2, v10

    .line 1704
    const-wide v10, 0x3f50624dd2f1a9fcL    # 0.001

    add-double/2addr v2, v10

    .line 1706
    .local v2, "whisper":D
    if-eqz v1, :cond_8

    .line 1708
    iget-object v4, v0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v4}, Lcom/softworks/ytlite/VideoEngine;->access$getJsPrefix$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/String;

    move-result-object v4

    .line 1709
    iget-object v7, v0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v7}, Lcom/softworks/ytlite/VideoEngine;->access$getJsPrefix$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/String;

    move-result-object v7

    .line 1712
    nop

    .line 1713
    iget-object v10, v0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v10}, Lcom/softworks/ytlite/VideoEngine;->access$getBridgeName$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/String;

    move-result-object v10

    .line 1716
    iget-object v11, v0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v11}, Lcom/softworks/ytlite/VideoEngine;->access$getJsPrefix$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/String;

    move-result-object v11

    iget-object v12, v0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v12}, Lcom/softworks/ytlite/VideoEngine;->access$getJsPrefix$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/String;

    move-result-object v12

    .line 1720
    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v13, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v9

    invoke-virtual {v9, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v9, "silencerArmed) return; window."

    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v7, "silencerArmed = true; function __silent(el){ try{ if (el && el.tagName === \'VIDEO\'){ if (el.muted) el.muted = false; if (el.volume !== "

    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v7, "){ el.volume = "

    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v7, "; "

    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v7, ".log(\'whisper: volume="

    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v7, " on \'+((el.currentSrc||\'\').split(\'/\').pop().slice(0,24)||\'video\')); } } }catch(e){} } function __silenceAll(){ try{ var vs = document.querySelectorAll(\'video\'); for (var i=0;i<vs.length;i++){ if (!vs[i]."

    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v7, "silenced){ vs[i]."

    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v7, "silenced = true; __silent(vs[i]); } } }catch(e){} } __silenceAll(); document.addEventListener(\'play\', function(e){ __silent(e.target); }, true); document.addEventListener(\'volumechange\', function(e){ var t = e.target; if (t && t.tagName === \'VIDEO\' && t.volume !== "

    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v7, ") t.volume = "

    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v7, "; }, true); new MutationObserver(function(){ __silenceAll(); }).observe(document.documentElement, {childList:true, subtree:true}); (function silencerLoop(){ __silenceAll(); setTimeout(silencerLoop, 1500 + Math.floor(Math.random()*2000)); })(); }catch(e){} })();"

    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    .line 1730
    nop

    .line 1706
    const/4 v7, 0x0

    invoke-virtual {v1, v4, v7}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    .line 1733
    .end local v2    # "whisper":D
    :cond_8
    return-void

    :array_0
    .array-data 1
        -0x40t
        -0x71t
        -0x3at
        -0x3bt
        -0x43t
        -0x3ct
        -0x80t
        -0x37t
        -0x37t
        -0x68t
        -0x2ft
        -0x26t
        -0x45t
        -0x70t
        -0x25t
        -0x6bt
        -0x7at
        -0x64t
        -0x23t
        -0x26t
        -0x57t
        -0x6et
        -0x36t
        -0x38t
        -0x35t
        -0x6ct
        -0x21t
    .end array-data

    :array_1
    .array-data 1
        -0x58t
        -0x5t
        -0x4et
        -0x4bt
        -0x32t
        -0x2t
        -0x51t
        -0x1at
    .end array-data

    :array_2
    .array-data 1
        0x0t
        -0x64t
        0x19t
        -0x6ct
        -0x15t
        0x3ft
        -0x4bt
        -0x24t
        0x1bt
        -0x73t
        0x1ft
        -0x6et
        -0xft
        0x66t
        -0x1t
        -0x23t
        0xft
        -0x79t
        0x2t
        -0x7dt
        -0xct
        0x60t
        -0x5t
        -0x7dt
        0x1t
        -0x65t
        0x43t
        -0x79t
        -0x9t
        0x68t
    .end array-data

    nop

    :array_3
    .array-data 1
        0x68t
        -0x18t
        0x6dt
        -0x1ct
        -0x68t
        0x5t
        -0x66t
        -0xdt
    .end array-data

    :array_4
    .array-data 1
        -0xft
        0x1dt
        0xdt
        0x5ct
        -0x6et
        0xct
        0x7ct
        -0x12t
        -0x33t
        0x1ft
        0x16t
        0x44t
    .end array-data

    :array_5
    .array-data 1
        -0x5et
        0x78t
        0x7ft
        0x2at
        -0x5t
        0x6ft
        0x19t
        -0x5et
    .end array-data

    :array_6
    .array-data 1
        -0x44t
        0x60t
        0xat
        0x53t
        -0x7dt
        -0xet
    .end array-data

    nop

    :array_7
    .array-data 1
        -0x31t
        0x9t
        0x6dt
        0x3dt
        -0x16t
        -0x64t
        -0x71t
        0x76t
    .end array-data

    :array_8
    .array-data 1
        0x1ft
        -0x62t
    .end array-data

    nop

    :array_9
    .array-data 1
        0x4at
        -0x33t
        -0x28t
        -0x5dt
        0x7t
        -0x32t
        0x1dt
        -0x55t
    .end array-data

    :array_a
    .array-data 1
        0x47t
        0x9t
        -0x6ft
        0x2at
        0x45t
        -0x1bt
        0x2dt
        -0x4ct
        0x52t
        0x15t
        -0x48t
        0x6dt
        0x1ct
        -0x52t
        0x71t
        -0x22t
    .end array-data

    :array_b
    .array-data 1
        0x33t
        0x66t
        -0x23t
        0x45t
        0x32t
        -0x80t
        0x5ft
        -0x9t
    .end array-data

    :array_c
    .array-data 1
        0x5et
        0x3t
        -0x11t
        0x49t
        0x3dt
        0x36t
        -0x7at
    .end array-data

    :array_d
    .array-data 1
        0x71t
        0x70t
        -0x80t
        0x3bt
        0x4ft
        0x4ft
        -0x57t
        0x29t
    .end array-data

    :array_e
    .array-data 1
        -0x2et
        0x5dt
        -0x1dt
        -0x60t
        0x62t
        0x3ft
        0x49t
    .end array-data

    :array_f
    .array-data 1
        -0x4ft
        0x3ct
        -0x6dt
        -0x2ct
        0x1t
        0x57t
        0x28t
        -0x34t
    .end array-data

    :array_10
    .array-data 1
        0x7et
        0x19t
        -0x20t
        0xft
        0x75t
        -0x27t
        0xat
        -0x1et
        0x6dt
    .end array-data

    nop

    :array_11
    .array-data 1
        0xct
        0x7ct
        -0x7dt
        0x6et
        0x5t
        -0x53t
        0x69t
        -0x76t
    .end array-data

    :array_12
    .array-data 1
        0x4ct
        -0x36t
        -0x32t
        0xet
        -0x54t
        0x1bt
        0x32t
        0x36t
        0x4dt
        -0x2at
        -0x26t
        0x1bt
        -0x41t
        0x13t
        0x3dt
    .end array-data

    :array_13
    .array-data 1
        0x39t
        -0x5ct
        -0x45t
        0x7dt
        -0x27t
        0x7at
        0x5et
        0x1bt
    .end array-data

    :array_14
    .array-data 1
        -0x69t
        0x5dt
        -0x57t
        0x5et
        0x66t
        0x75t
        -0x39t
        -0x6dt
        -0x65t
        0x5dt
        -0x57t
    .end array-data

    :array_15
    .array-data 1
        -0x7t
        0x32t
        -0x23t
        0x73t
        0x7t
        0x58t
        -0x4bt
        -0x4t
    .end array-data

    :array_16
    .array-data 1
        -0xct
        0x42t
        -0x12t
        -0x35t
        -0x26t
        -0x7at
        -0x2et
        -0x55t
        -0x12t
        0x42t
        -0xbt
    .end array-data

    :array_17
    .array-data 1
        -0x69t
        0x2dt
        -0x80t
        -0x53t
        -0x4dt
        -0xct
        -0x41t
        -0x75t
    .end array-data
.end method

.method public onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V
    .locals 5
    .param p1, "view"    # Landroid/webkit/WebView;
    .param p2, "errorCode"    # I
    .param p3, "description"    # Ljava/lang/String;
    .param p4, "failingUrl"    # Ljava/lang/String;

    .line 1861
    invoke-super {p0, p1, p2, p3, p4}, Landroid/webkit/WebViewClient;->onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V

    .line 1862
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "WebView error code="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, " desc="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, " url="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    const/4 v3, 0x2

    invoke-static {v0, v1, v2, v3, v2}, Lcom/softworks/ytlite/VideoEngine;->logErr$default(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V

    .line 1869
    const/16 v0, -0xa

    const/16 v1, 0x8

    if-ne p2, v0, :cond_0

    .line 1870
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    const/16 v2, 0x36

    new-array v2, v2, [B

    fill-array-data v2, :array_0

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v2, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/VideoEngine;->access$log(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 1871
    return-void

    .line 1873
    :cond_0
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v0}, Lcom/softworks/ytlite/VideoEngine;->access$getRetries$p(Lcom/softworks/ytlite/VideoEngine;)I

    move-result v0

    const/4 v2, 0x1

    if-ge v0, v2, :cond_1

    .line 1874
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v0}, Lcom/softworks/ytlite/VideoEngine;->access$getRetries$p(Lcom/softworks/ytlite/VideoEngine;)I

    move-result v3

    add-int/2addr v3, v2

    invoke-static {v0, v3}, Lcom/softworks/ytlite/VideoEngine;->access$setRetries$p(Lcom/softworks/ytlite/VideoEngine;I)V

    .line 1875
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    const/16 v2, 0x10

    new-array v2, v2, [B

    fill-array-data v2, :array_2

    new-array v1, v1, [B

    fill-array-data v1, :array_3

    invoke-static {v2, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/VideoEngine;->access$log(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 1876
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v0}, Lcom/softworks/ytlite/VideoEngine;->access$getMainHandler$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/os/Handler;

    move-result-object v0

    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    new-instance v2, Lcom/softworks/ytlite/VideoEngine$createWebView$1$$ExternalSyntheticLambda0;

    invoke-direct {v2, v1, p4}, Lcom/softworks/ytlite/VideoEngine$createWebView$1$$ExternalSyntheticLambda0;-><init>(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v1}, Lcom/softworks/ytlite/VideoEngine;->access$jitter(Lcom/softworks/ytlite/VideoEngine;)I

    move-result v1

    add-int/lit16 v1, v1, 0x5dc

    int-to-long v3, v1

    invoke-virtual {v0, v2, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    goto :goto_0

    .line 1878
    :cond_1
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lcom/softworks/ytlite/VideoEngine;->access$finishCycle(Lcom/softworks/ytlite/VideoEngine;Z)V

    .line 1880
    :goto_0
    return-void

    :array_0
    .array-data 1
        0x35t
        -0x70t
        -0x49t
        0x45t
        -0x1dt
        -0x32t
        0x6ft
        -0x4et
        0x3ft
        -0x6bt
        -0x55t
        0x45t
        -0x1dt
        -0x2et
        0x68t
        -0x5dt
        0x23t
        -0x7ft
        -0x53t
        0x5ft
        -0x5t
        -0x3bt
        0x4t
        0x1et
        -0x10t
        0x51t
        -0x3bt
        0x73t
        -0x2ft
        -0x12t
        0x4bt
        -0x72t
        0x15t
        -0x5at
        -0x3bt
        0x32t
        -0x2et
        -0x1bt
        0x41t
        -0x74t
        0x50t
        -0x52t
        -0x74t
        0x74t
        -0x23t
        -0x60t
        0x4ct
        -0x63t
        0x1et
        -0x5at
        -0x77t
        0x7ft
        -0x2et
        -0x57t
    .end array-data

    nop

    :array_1
    .array-data 1
        0x70t
        -0x3et
        -0x1bt
        0x1at
        -0x4at
        -0x80t
        0x24t
        -0x4t
    .end array-data

    :array_2
    .array-data 1
        -0x5bt
        0x6et
        0x7ft
        0x2at
        -0xbt
        -0x1ct
        0x7ft
        -0x4t
        -0x47t
        0x6et
        0x7ft
        0x2ft
        -0x1dt
        -0x4at
        0x37t
        -0x13t
    .end array-data

    :array_3
    .array-data 1
        -0x35t
        0xbt
        0xbt
        0x5dt
        -0x66t
        -0x6at
        0x14t
        -0x24t
    .end array-data
.end method

.method public shouldInterceptRequest(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;
    .locals 1
    .param p1, "view"    # Landroid/webkit/WebView;
    .param p2, "request"    # Landroid/webkit/WebResourceRequest;

    .line 1752
    const/4 v0, 0x0

    return-object v0
.end method

.method public shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z
    .locals 7
    .param p1, "view"    # Landroid/webkit/WebView;
    .param p2, "request"    # Landroid/webkit/WebResourceRequest;

    .line 1545
    const/4 v0, 0x0

    if-eqz p2, :cond_0

    invoke-interface {p2}, Landroid/webkit/WebResourceRequest;->getUrl()Landroid/net/Uri;

    move-result-object v1

    goto :goto_0

    :cond_0
    move-object v1, v0

    :goto_0
    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    .line 1546
    :cond_1
    invoke-interface {p2}, Landroid/webkit/WebResourceRequest;->getUrl()Landroid/net/Uri;

    move-result-object v1

    invoke-virtual {v1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v1

    const/16 v3, 0xd

    new-array v3, v3, [B

    fill-array-data v3, :array_0

    const/16 v4, 0x8

    new-array v5, v4, [B

    fill-array-data v5, :array_1

    invoke-static {v3, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1547
    .local v1, "u":Ljava/lang/String;
    const/4 v3, 0x7

    new-array v3, v3, [B

    fill-array-data v3, :array_2

    new-array v5, v4, [B

    fill-array-data v5, :array_3

    invoke-static {v3, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    const/4 v5, 0x2

    invoke-static {v1, v3, v2, v5, v0}, Lkotlin/text/StringsKt;->startsWith$default(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    return v2

    .line 1550
    :cond_2
    invoke-static {}, Lcom/softworks/ytlite/VideoEngine;->access$getINTENT_VID_RE$cp()Ljava/util/regex/Pattern;

    move-result-object v0

    move-object v2, v1

    check-cast v2, Ljava/lang/CharSequence;

    invoke-virtual {v0, v2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    .line 1551
    .local v0, "m":Ljava/util/regex/Matcher;
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->find()Z

    move-result v2

    const/4 v3, 0x1

    if-eqz v2, :cond_4

    .line 1552
    iget-object v2, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    const/16 v5, 0x38

    new-array v5, v5, [B

    fill-array-data v5, :array_4

    new-array v4, v4, [B

    fill-array-data v4, :array_5

    invoke-static {v5, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    invoke-static {v2, v4}, Lcom/softworks/ytlite/VideoEngine;->access$log(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 1553
    if-eqz p1, :cond_3

    invoke-virtual {p1}, Landroid/webkit/WebView;->stopLoading()V

    .line 1554
    :cond_3
    iget-object v2, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-virtual {v0, v3}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object v4

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "https://m.youtube.com/watch?v="

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v2, v4}, Lcom/softworks/ytlite/VideoEngine;->access$loadUrl(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    goto :goto_1

    .line 1556
    :cond_4
    iget-object v2, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    const/16 v5, 0x22

    new-array v5, v5, [B

    fill-array-data v5, :array_6

    new-array v4, v4, [B

    fill-array-data v4, :array_7

    invoke-static {v5, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    invoke-static {v2, v4}, Lcom/softworks/ytlite/VideoEngine;->access$log(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 1558
    :goto_1
    return v3

    :array_0
    .array-data 1
        -0x56t
        0x61t
        -0x55t
        0xft
        -0x1ct
        -0x1ct
        -0x45t
        0x2t
        -0xat
        0x20t
        -0x2at
        0x55t
        -0x41t
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x22t
        0xet
        -0x8t
        0x7bt
        -0x6at
        -0x73t
        -0x2bt
        0x65t
    .end array-data

    :array_2
    .array-data 1
        0x13t
        0x30t
        -0x7dt
        -0x73t
        -0x25t
        0x77t
        -0x2ft
    .end array-data

    :array_3
    .array-data 1
        0x7at
        0x5et
        -0x9t
        -0x18t
        -0x4bt
        0x3t
        -0x15t
        0x7dt
    .end array-data

    :array_4
    .array-data 1
        0x76t
        -0x4ft
        0x4ft
        -0x4dt
        0x57t
        -0x31t
        -0x27t
        -0x63t
        0x30t
        -0x1t
        0x5ft
        -0x4dt
        0x5ct
        -0x35t
        -0x3dt
        -0x22t
        0x76t
        -0x4ft
        0x50t
        -0xat
        0x50t
        -0x2bt
        -0x69t
        -0x29t
        0x6dt
        -0x44t
        0x5et
        -0x5at
        0x4dt
        -0x22t
        -0x79t
        -0x62t
        0x3ft
        -0x53t
        0x5et
        -0x5ft
        0x4bt
        -0x2et
        -0x69t
        -0x25t
        0x71t
        -0x48t
        0x1bt
        -0x5et
        0x56t
        -0x65t
        -0x6ct
        -0x2dt
        0x6bt
        -0x44t
        0x53t
        -0xat
        0x49t
        -0x26t
        -0x7ct
        -0x29t
    .end array-data

    :array_5
    .array-data 1
        0x1ft
        -0x21t
        0x3bt
        -0x2at
        0x39t
        -0x45t
        -0x1dt
        -0x4et
    .end array-data

    :array_6
    .array-data 1
        0x42t
        -0x30t
        0x69t
        -0x4dt
        -0x16t
        -0x15t
        0x56t
        -0x22t
        0x4t
        -0x62t
        0x6at
        -0x41t
        -0x10t
        -0x9t
        0x3t
        -0x7ct
        0x5ft
        -0x62t
        0x6bt
        -0x41t
        -0x20t
        -0x6t
        0x3t
        -0x2ft
        0x42t
        -0x26t
        0x3dt
        -0x41t
        -0x1dt
        -0xft
        0x3t
        -0x7dt
        0x4et
        -0x26t
    .end array-data

    nop

    :array_7
    .array-data 1
        0x2bt
        -0x42t
        0x1dt
        -0x2at
        -0x7ct
        -0x61t
        0x6ct
        -0xft
    .end array-data
.end method

.method public shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z
    .locals 7
    .param p1, "view"    # Landroid/webkit/WebView;
    .param p2, "url"    # Ljava/lang/String;

    .line 1533
    const/4 v0, 0x0

    if-nez p2, :cond_0

    return v0

    :cond_0
    move-object v1, p2

    .line 1534
    .local v1, "u":Ljava/lang/String;
    const/4 v2, 0x7

    new-array v2, v2, [B

    fill-array-data v2, :array_0

    const/16 v3, 0x8

    new-array v4, v3, [B

    fill-array-data v4, :array_1

    invoke-static {v2, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    const/4 v4, 0x2

    const/4 v5, 0x0

    invoke-static {v1, v2, v0, v4, v5}, Lkotlin/text/StringsKt;->startsWith$default(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1

    return v0

    .line 1535
    :cond_1
    invoke-static {}, Lcom/softworks/ytlite/VideoEngine;->access$getINTENT_VID_RE$cp()Ljava/util/regex/Pattern;

    move-result-object v0

    move-object v2, v1

    check-cast v2, Ljava/lang/CharSequence;

    invoke-virtual {v0, v2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    .line 1536
    .local v0, "m":Ljava/util/regex/Matcher;
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->find()Z

    move-result v2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    .line 1537
    iget-object v2, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    const/16 v5, 0x4a

    new-array v5, v5, [B

    fill-array-data v5, :array_2

    new-array v3, v3, [B

    fill-array-data v3, :array_3

    invoke-static {v5, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Lcom/softworks/ytlite/VideoEngine;->access$log(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 1538
    if-eqz p1, :cond_2

    invoke-virtual {p1}, Landroid/webkit/WebView;->stopLoading()V

    .line 1539
    :cond_2
    iget-object v2, p0, Lcom/softworks/ytlite/VideoEngine$createWebView$1;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-virtual {v0, v4}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object v3

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "https://m.youtube.com/watch?v="

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Lcom/softworks/ytlite/VideoEngine;->access$loadUrl(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 1541
    :cond_3
    return v4

    :array_0
    .array-data 1
        -0x50t
        -0x65t
        -0x12t
        -0x7t
        0x66t
        -0x6at
        -0x6t
    .end array-data

    :array_1
    .array-data 1
        -0x27t
        -0xbt
        -0x66t
        -0x64t
        0x8t
        -0x1et
        -0x40t
        -0x1ft
    .end array-data

    :array_2
    .array-data 1
        0x7t
        -0xft
        0x49t
        -0xdt
        0x50t
        0x6dt
        -0x6dt
        -0x57t
        0x41t
        -0x41t
        0x59t
        -0xdt
        0x5bt
        0x69t
        -0x77t
        -0x16t
        0x7t
        -0xft
        0x56t
        -0x4at
        0x57t
        0x77t
        -0x23t
        -0x1dt
        0x1ct
        -0x4t
        0x58t
        -0x1at
        0x4at
        0x7ct
        -0x33t
        -0x5at
        0x46t
        -0xdt
        0x58t
        -0xft
        0x5ft
        0x7at
        -0x30t
        -0x5at
        0xdt
        -0x2t
        0x51t
        -0x6t
        0x5ct
        0x78t
        -0x36t
        -0x13t
        0x47t
        -0x4dt
        0x1dt
        -0x1ct
        0x5bt
        0x6et
        -0x25t
        -0x11t
        0x1at
        -0xat
        0x53t
        -0xft
        0x1et
        0x6dt
        -0x3at
        -0x5at
        0x19t
        -0x2t
        0x49t
        -0xbt
        0x56t
        0x39t
        -0x27t
        -0x19t
        0x9t
        -0x6t
    .end array-data

    nop

    :array_3
    .array-data 1
        0x6et
        -0x61t
        0x3dt
        -0x6at
        0x3et
        0x19t
        -0x57t
        -0x7at
    .end array-data
.end method
