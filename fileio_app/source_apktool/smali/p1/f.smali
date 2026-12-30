.class public final synthetic Lp1/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:Lcom/guild/glory/updated/dbs3/engine/BotService;

.field public final synthetic e:Landroid/widget/LinearLayout;

.field public final synthetic f:I

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(Lcom/guild/glory/updated/dbs3/engine/BotService;Landroid/widget/LinearLayout;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lp1/f;->d:Lcom/guild/glory/updated/dbs3/engine/BotService;

    iput-object p2, p0, Lp1/f;->e:Landroid/widget/LinearLayout;

    iput p3, p0, Lp1/f;->f:I

    iput p4, p0, Lp1/f;->g:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lp1/f;->e:Landroid/widget/LinearLayout;

    iget-object v1, p0, Lp1/f;->d:Lcom/guild/glory/updated/dbs3/engine/BotService;

    iget v2, p0, Lp1/f;->f:I

    iget v3, p0, Lp1/f;->g:I

    invoke-static {v1, v0, v2, v3}, Lcom/guild/glory/updated/dbs3/engine/BotService;->a(Lcom/guild/glory/updated/dbs3/engine/BotService;Landroid/widget/LinearLayout;II)V

    return-void
.end method
