.class public final synthetic Lp1/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# instance fields
.field public final synthetic a:Lcom/guild/glory/updated/dbs3/engine/BotService;

.field public final synthetic b:LD1/q;

.field public final synthetic c:LD1/q;

.field public final synthetic d:LD1/r;

.field public final synthetic e:LD1/r;

.field public final synthetic f:LD1/p;

.field public final synthetic g:Landroid/view/View;

.field public final synthetic h:Landroid/view/View;

.field public final synthetic i:Lkotlin/jvm/functions/Function0;


# direct methods
.method public synthetic constructor <init>(Lcom/guild/glory/updated/dbs3/engine/BotService;LD1/q;LD1/q;LD1/r;LD1/r;LD1/p;Landroid/view/View;Landroid/view/View;Lkotlin/jvm/functions/Function0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lp1/c;->a:Lcom/guild/glory/updated/dbs3/engine/BotService;

    iput-object p2, p0, Lp1/c;->b:LD1/q;

    iput-object p3, p0, Lp1/c;->c:LD1/q;

    iput-object p4, p0, Lp1/c;->d:LD1/r;

    iput-object p5, p0, Lp1/c;->e:LD1/r;

    iput-object p6, p0, Lp1/c;->f:LD1/p;

    iput-object p7, p0, Lp1/c;->g:Landroid/view/View;

    iput-object p8, p0, Lp1/c;->h:Landroid/view/View;

    iput-object p9, p0, Lp1/c;->i:Lkotlin/jvm/functions/Function0;

    return-void
.end method


# virtual methods
.method public final onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 11

    .line 1
    iget-object v1, p0, Lp1/c;->b:LD1/q;

    iget-object v2, p0, Lp1/c;->c:LD1/q;

    iget-object v3, p0, Lp1/c;->d:LD1/r;

    iget-object v4, p0, Lp1/c;->e:LD1/r;

    iget-object v5, p0, Lp1/c;->f:LD1/p;

    iget-object v6, p0, Lp1/c;->g:Landroid/view/View;

    iget-object v0, p0, Lp1/c;->a:Lcom/guild/glory/updated/dbs3/engine/BotService;

    iget-object v7, p0, Lp1/c;->h:Landroid/view/View;

    iget-object v8, p0, Lp1/c;->i:Lkotlin/jvm/functions/Function0;

    move-object v9, p1

    move-object v10, p2

    invoke-static/range {v0 .. v10}, Lcom/guild/glory/updated/dbs3/engine/BotService;->f(Lcom/guild/glory/updated/dbs3/engine/BotService;LD1/q;LD1/q;LD1/r;LD1/r;LD1/p;Landroid/view/View;Landroid/view/View;Lkotlin/jvm/functions/Function0;Landroid/view/View;Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method
