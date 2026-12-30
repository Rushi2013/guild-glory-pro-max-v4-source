.class public final synthetic Lp1/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lkotlin/jvm/functions/Function0;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function0;I)V
    .locals 0

    .line 1
    iput p2, p0, Lp1/d;->a:I

    iput-object p1, p0, Lp1/d;->b:Lkotlin/jvm/functions/Function0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget v0, p0, Lp1/d;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lp1/d;->b:Lkotlin/jvm/functions/Function0;

    invoke-static {v0, p1}, Lcom/guild/glory/updated/dbs3/engine/BotService;->c(Lkotlin/jvm/functions/Function0;Landroid/view/View;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lp1/d;->b:Lkotlin/jvm/functions/Function0;

    invoke-static {v0, p1}, Lcom/guild/glory/updated/dbs3/engine/BotService;->g(Lkotlin/jvm/functions/Function0;Landroid/view/View;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
