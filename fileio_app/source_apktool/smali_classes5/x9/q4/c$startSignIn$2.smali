.class public final Lx9/q4/c$startSignIn$2;
.super Landroid/webkit/WebViewClient;
.source "c.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lx9/q4/c;->startSignIn()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J&\u0010\u0008\u001a\u00020\u00032\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0008\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u001c\u0010\u000b\u001a\u00020\u000c2\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016\u00a8\u0006\r"
    }
    d2 = {
        "x9/q4/c$startSignIn$2",
        "Landroid/webkit/WebViewClient;",
        "onPageFinished",
        "",
        "view",
        "Landroid/webkit/WebView;",
        "url",
        "",
        "onPageStarted",
        "favicon",
        "Landroid/graphics/Bitmap;",
        "shouldOverrideUrlLoading",
        "",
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
.field final synthetic this$0:Lx9/q4/c;


# direct methods
.method constructor <init>(Lx9/q4/c;)V
    .locals 0
    .param p1, "$receiver"    # Lx9/q4/c;

    iput-object p1, p0, Lx9/q4/c$startSignIn$2;->this$0:Lx9/q4/c;

    .line 467
    invoke-direct {p0}, Landroid/webkit/WebViewClient;-><init>()V

    return-void
.end method


# virtual methods
.method public onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V
    .locals 7
    .param p1, "view"    # Landroid/webkit/WebView;
    .param p2, "url"    # Ljava/lang/String;

    .line 495
    invoke-super {p0, p1, p2}, Landroid/webkit/WebViewClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V

    .line 496
    if-nez p2, :cond_0

    return-void

    :cond_0
    move-object v0, p2

    .line 497
    .local v0, "u":Ljava/lang/String;
    const/4 v1, 0x1

    new-array v1, v1, [B

    const/16 v2, 0x3f

    const/4 v3, 0x0

    aput-byte v2, v1, v3

    const/16 v2, 0x8

    new-array v4, v2, [B

    fill-array-data v4, :array_0

    invoke-static {v1, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    const/16 v4, 0x5a

    invoke-static {v0, v4}, Lkotlin/text/StringsKt;->take(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v4

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "sign-in page: "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v1, v4}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 500
    const/16 v1, 0x16

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    new-array v2, v2, [B

    fill-array-data v2, :array_2

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x2

    const/4 v4, 0x0

    invoke-static {v0, v1, v3, v2, v4}, Lkotlin/text/StringsKt;->startsWith$default(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    sget-object v1, Lcom/softworks/ytlite/q;->INSTANCE:Lcom/softworks/ytlite/q;

    iget-object v2, p0, Lx9/q4/c$startSignIn$2;->this$0:Lx9/q4/c;

    check-cast v2, Landroid/content/Context;

    invoke-virtual {v1, v2}, Lcom/softworks/ytlite/q;->hasSessionCookie(Landroid/content/Context;)Z

    move-result v1

    if-eqz v1, :cond_1

    .line 501
    iget-object v1, p0, Lx9/q4/c$startSignIn$2;->this$0:Lx9/q4/c;

    invoke-static {v1}, Lx9/q4/c;->access$onSignInDone(Lx9/q4/c;)V

    .line 503
    :cond_1
    return-void

    :array_0
    .array-data 1
        0x5ct
        0x33t
        0xft
        -0x65t
        -0x1t
        -0x7t
        0x7bt
        -0x4et
    .end array-data

    :array_1
    .array-data 1
        -0x6at
        0x72t
        -0x18t
        -0x53t
        0x15t
        0x6at
        -0x1ft
        0x1et
        -0x6dt
        0x28t
        -0x1bt
        -0x4et
        0x13t
        0x24t
        -0x45t
        0x53t
        -0x65t
        0x28t
        -0x1t
        -0x4et
        0xbt
        0x7ft
    .end array-data

    nop

    :array_2
    .array-data 1
        -0x2t
        0x6t
        -0x64t
        -0x23t
        0x66t
        0x50t
        -0x32t
        0x31t
    .end array-data
.end method

.method public onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V
    .locals 5
    .param p1, "view"    # Landroid/webkit/WebView;
    .param p2, "url"    # Ljava/lang/String;
    .param p3, "favicon"    # Landroid/graphics/Bitmap;

    .line 484
    invoke-super {p0, p1, p2, p3}, Landroid/webkit/WebViewClient;->onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V

    .line 488
    if-nez p2, :cond_0

    return-void

    :cond_0
    move-object v0, p2

    .line 489
    .local v0, "u":Ljava/lang/String;
    const/16 v1, 0x16

    new-array v1, v1, [B

    fill-array-data v1, :array_0

    const/16 v2, 0x8

    new-array v2, v2, [B

    fill-array-data v2, :array_1

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-static {v0, v1, v4, v2, v3}, Lkotlin/text/StringsKt;->startsWith$default(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    sget-object v1, Lcom/softworks/ytlite/q;->INSTANCE:Lcom/softworks/ytlite/q;

    iget-object v2, p0, Lx9/q4/c$startSignIn$2;->this$0:Lx9/q4/c;

    check-cast v2, Landroid/content/Context;

    invoke-virtual {v1, v2}, Lcom/softworks/ytlite/q;->hasSessionCookie(Landroid/content/Context;)Z

    move-result v1

    if-eqz v1, :cond_1

    .line 490
    iget-object v1, p0, Lx9/q4/c$startSignIn$2;->this$0:Lx9/q4/c;

    invoke-static {v1}, Lx9/q4/c;->access$onSignInDone(Lx9/q4/c;)V

    .line 492
    :cond_1
    return-void

    :array_0
    .array-data 1
        0x2bt
        -0x41t
        0x4ft
        -0x71t
        0x4dt
        0x3et
        -0x70t
        0x25t
        0x2et
        -0x1bt
        0x42t
        -0x70t
        0x4bt
        0x70t
        -0x36t
        0x68t
        0x26t
        -0x1bt
        0x58t
        -0x70t
        0x53t
        0x2bt
    .end array-data

    nop

    :array_1
    .array-data 1
        0x43t
        -0x35t
        0x3bt
        -0x1t
        0x3et
        0x4t
        -0x41t
        0xat
    .end array-data
.end method

.method public shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z
    .locals 6
    .param p1, "view"    # Landroid/webkit/WebView;
    .param p2, "url"    # Ljava/lang/String;

    .line 470
    const/4 v0, 0x0

    if-nez p2, :cond_0

    return v0

    :cond_0
    move-object v1, p2

    .line 473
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

    if-eqz v2, :cond_2

    .line 474
    const/16 v0, 0x19

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v2, v3, [B

    fill-array-data v2, :array_3

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v0

    move-object v2, v1

    check-cast v2, Ljava/lang/CharSequence;

    invoke-virtual {v0, v2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    .line 475
    .local v0, "m":Ljava/util/regex/Matcher;
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->find()Z

    move-result v2

    const/4 v3, 0x1

    if-eqz v2, :cond_1

    .line 476
    if-eqz p1, :cond_1

    invoke-virtual {v0, v3}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object v2

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "https://m.youtube.com/watch?v="

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    .line 478
    :cond_1
    return v3

    .line 480
    .end local v0    # "m":Ljava/util/regex/Matcher;
    :cond_2
    return v0

    :array_0
    .array-data 1
        -0x5bt
        0x18t
        0x7dt
        0x23t
        -0x65t
        -0x3t
        -0x18t
    .end array-data

    :array_1
    .array-data 1
        -0x34t
        0x76t
        0x9t
        0x46t
        -0xbt
        -0x77t
        -0x2et
        0xbt
    .end array-data

    :array_2
    .array-data 1
        0x1et
        0x46t
        0x2t
        -0x7t
        -0x5at
        -0x4ft
        -0x7dt
        -0x23t
        0x4t
        0x54t
        0x7et
        -0x3bt
        -0x3t
        -0xat
        -0x65t
        -0x55t
        0x7ct
        0x26t
        0x9t
        -0x7t
        -0x55t
        -0x46t
        -0x79t
        -0x5t
        0x6ct
    .end array-data

    nop

    :array_3
    .array-data 1
        0x45t
        0x79t
        0x24t
        -0x5ct
        -0x30t
        -0x74t
        -0x55t
        -0x7at
    .end array-data
.end method
