.class public final synthetic Lp1/C;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;


# direct methods
.method public synthetic constructor <init>(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;I)V
    .locals 0

    .line 1
    iput p2, p0, Lp1/C;->d:I

    iput-object p1, p0, Lp1/C;->e:Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget v0, p0, Lp1/C;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lp1/C;->e:Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;

    invoke-static {v0}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->a(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lp1/C;->e:Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;

    invoke-static {v0}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->g(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;)V

    return-void

    :pswitch_1
    iget-object v0, p0, Lp1/C;->e:Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;

    invoke-static {v0}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->d(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
