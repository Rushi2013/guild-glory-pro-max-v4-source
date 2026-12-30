.class final Lcom/softworks/ytlite/BridgeNames$randomChars$1;
.super Lkotlin/jvm/internal/Lambda;
.source "BridgeNames.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/softworks/ytlite/BridgeNames;->randomChars(I)Ljava/lang/String;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/lang/Integer;",
        "Ljava/lang/CharSequence;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0008\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\u0008\u0004"
    }
    d2 = {
        "<anonymous>",
        "",
        "it",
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
.field final synthetic $chars:Ljava/lang/String;

.field final synthetic $rnd:Ljava/util/Random;


# direct methods
.method constructor <init>(Ljava/lang/String;Ljava/util/Random;)V
    .locals 1

    iput-object p1, p0, Lcom/softworks/ytlite/BridgeNames$randomChars$1;->$chars:Ljava/lang/String;

    iput-object p2, p0, Lcom/softworks/ytlite/BridgeNames$randomChars$1;->$rnd:Ljava/util/Random;

    const/4 v0, 0x1

    invoke-direct {p0, v0}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(I)Ljava/lang/CharSequence;
    .locals 3
    .param p1, "it"    # I

    .line 58
    iget-object v0, p0, Lcom/softworks/ytlite/BridgeNames$randomChars$1;->$chars:Ljava/lang/String;

    iget-object v1, p0, Lcom/softworks/ytlite/BridgeNames$randomChars$1;->$rnd:Ljava/util/Random;

    iget-object v2, p0, Lcom/softworks/ytlite/BridgeNames$randomChars$1;->$chars:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/util/Random;->nextInt(I)I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->charAt(I)C

    move-result v0

    invoke-static {v0}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    move-result-object v0

    check-cast v0, Ljava/lang/CharSequence;

    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .param p1, "p1"    # Ljava/lang/Object;

    .line 58
    move-object v0, p1

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/softworks/ytlite/BridgeNames$randomChars$1;->invoke(I)Ljava/lang/CharSequence;

    move-result-object v0

    return-object v0
.end method
