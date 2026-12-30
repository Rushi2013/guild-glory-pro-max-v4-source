.class public final LN1/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:I

.field public e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LM1/f;LN1/d;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LN1/c;->d:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LN1/c;->e:Ljava/lang/Object;

    iput-object p2, p0, LN1/c;->f:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LR1/h;Ljava/lang/Runnable;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LN1/c;->d:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LN1/c;->f:Ljava/lang/Object;

    iput-object p2, p0, LN1/c;->e:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/view/View;LY0/E;Ly/s;Landroid/animation/ValueAnimator;)V
    .locals 0

    const/4 p2, 0x2

    iput p2, p0, LN1/c;->d:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LN1/c;->e:Ljava/lang/Object;

    iput-object p4, p0, LN1/c;->f:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, LN1/c;->d:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LN1/c;->e:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Landroid/view/View;

    .line 9
    .line 10
    invoke-static {v0}, LY0/A;->g(Landroid/view/View;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, LN1/c;->f:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, Landroid/animation/ValueAnimator;

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->start()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :pswitch_0
    const/4 v0, 0x0

    .line 22
    :cond_0
    :try_start_0
    iget-object v1, p0, LN1/c;->e:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v1, Ljava/lang/Runnable;

    .line 25
    .line 26
    invoke-interface {v1}, Ljava/lang/Runnable;->run()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception v1

    .line 31
    sget-object v2, Lv1/j;->d:Lv1/j;

    .line 32
    .line 33
    invoke-static {v1, v2}, LM1/x;->k(Ljava/lang/Throwable;Lv1/i;)V

    .line 34
    .line 35
    .line 36
    :goto_0
    iget-object v1, p0, LN1/c;->f:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v1, LR1/h;

    .line 39
    .line 40
    invoke-virtual {v1}, LR1/h;->l()Ljava/lang/Runnable;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    if-nez v2, :cond_1

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    iput-object v2, p0, LN1/c;->e:Ljava/lang/Object;

    .line 48
    .line 49
    add-int/lit8 v0, v0, 0x1

    .line 50
    .line 51
    const/16 v2, 0x10

    .line 52
    .line 53
    if-lt v0, v2, :cond_0

    .line 54
    .line 55
    iget-object v0, v1, LR1/h;->f:LT1/l;

    .line 56
    .line 57
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v1, p0}, LT1/l;->i(Lv1/i;Ljava/lang/Runnable;)V

    .line 61
    .line 62
    .line 63
    :goto_1
    return-void

    .line 64
    :pswitch_1
    iget-object v0, p0, LN1/c;->e:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v0, LM1/f;

    .line 67
    .line 68
    iget-object v1, p0, LN1/c;->f:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast v1, LN1/d;

    .line 71
    .line 72
    invoke-virtual {v0, v1}, LM1/f;->E(LM1/s;)V

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    nop

    .line 77
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
