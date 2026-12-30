.class public final synthetic Lp1/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Lcom/guild/glory/updated/dbs3/engine/BotService;


# direct methods
.method public synthetic constructor <init>(Lcom/guild/glory/updated/dbs3/engine/BotService;I)V
    .locals 0

    .line 1
    iput p2, p0, Lp1/e;->d:I

    iput-object p1, p0, Lp1/e;->e:Lcom/guild/glory/updated/dbs3/engine/BotService;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lp1/e;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lp1/e;->e:Lcom/guild/glory/updated/dbs3/engine/BotService;

    invoke-static {v0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->d(Lcom/guild/glory/updated/dbs3/engine/BotService;)Lr1/m;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, Lp1/e;->e:Lcom/guild/glory/updated/dbs3/engine/BotService;

    invoke-static {v0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->e(Lcom/guild/glory/updated/dbs3/engine/BotService;)Lr1/m;

    move-result-object v0

    return-object v0

    :pswitch_1
    iget-object v0, p0, Lp1/e;->e:Lcom/guild/glory/updated/dbs3/engine/BotService;

    invoke-static {v0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->b(Lcom/guild/glory/updated/dbs3/engine/BotService;)Lr1/m;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
