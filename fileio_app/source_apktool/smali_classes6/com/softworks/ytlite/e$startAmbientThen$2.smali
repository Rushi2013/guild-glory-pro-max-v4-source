.class final Lcom/softworks/ytlite/e$startAmbientThen$2;
.super Lkotlin/jvm/internal/Lambda;
.source "e.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/softworks/ytlite/e;->startAmbientThen(Lcom/softworks/ytlite/VideoEngine;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function0<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\u0008\u0002"
    }
    d2 = {
        "<anonymous>",
        "",
        "invoke"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $eng:Lcom/softworks/ytlite/VideoEngine;


# direct methods
.method constructor <init>(Lcom/softworks/ytlite/VideoEngine;)V
    .locals 1

    iput-object p1, p0, Lcom/softworks/ytlite/e$startAmbientThen$2;->$eng:Lcom/softworks/ytlite/VideoEngine;

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 491
    invoke-virtual {p0}, Lcom/softworks/ytlite/e$startAmbientThen$2;->invoke()V

    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 489
    const/4 v0, 0x6

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    const/16 v2, 0x29

    new-array v2, v2, [B

    fill-array-data v2, :array_2

    new-array v1, v1, [B

    fill-array-data v1, :array_3

    invoke-static {v2, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v0, p0, Lcom/softworks/ytlite/e$startAmbientThen$2;->$eng:Lcom/softworks/ytlite/VideoEngine;

    invoke-virtual {v0}, Lcom/softworks/ytlite/VideoEngine;->start()V

    return-void

    :array_0
    .array-data 1
        -0x28t
        0x22t
        -0x6ft
        0x22t
        0x17t
        -0x6t
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x7ft
        0x56t
        -0x23t
        0x4bt
        0x63t
        -0x61t
        -0x29t
        -0x57t
    .end array-data

    :array_2
    .array-data 1
        0x6at
        -0x48t
        -0x15t
        0x39t
        0x78t
        0x5ft
        -0x42t
        -0x68t
        0x6dt
        -0x4ct
        -0x20t
        0x3ct
        0x78t
        0x55t
        -0x16t
        0x5at
        -0x75t
        0x46t
        -0x57t
        0x23t
        0x69t
        0x50t
        -0x48t
        -0x34t
        0x62t
        -0x45t
        -0x12t
        0x70t
        0x78t
        0x5ft
        -0x53t
        -0x2ft
        0x65t
        -0x50t
        -0x57t
        0x31t
        0x73t
        0x48t
        -0x43t
        -0x27t
        0x72t
    .end array-data

    nop

    :array_3
    .array-data 1
        0xbt
        -0x2bt
        -0x77t
        0x50t
        0x1dt
        0x31t
        -0x36t
        -0x48t
    .end array-data
.end method
