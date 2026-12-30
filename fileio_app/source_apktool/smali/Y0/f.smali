.class public final synthetic LY0/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/s;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LY0/f;->d:I

    iput-object p2, p0, LY0/f;->e:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b(Landroidx/lifecycle/u;Landroidx/lifecycle/n;)V
    .locals 1

    .line 1
    iget p1, p0, LY0/f;->d:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    sget-object p1, Landroidx/lifecycle/n;->ON_START:Landroidx/lifecycle/n;

    .line 7
    .line 8
    if-eq p2, p1, :cond_0

    .line 9
    .line 10
    sget-object p1, Landroidx/lifecycle/n;->ON_RESUME:Landroidx/lifecycle/n;

    .line 11
    .line 12
    if-ne p2, p1, :cond_1

    .line 13
    .line 14
    :cond_0
    iget-object p1, p0, LY0/f;->e:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p1, Lq1/f;

    .line 17
    .line 18
    iget-object p2, p1, Lq1/f;->d:Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;

    .line 19
    .line 20
    invoke-virtual {p2}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->requestHonorRefresh()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Lq1/f;->k()V

    .line 24
    .line 25
    .line 26
    :cond_1
    return-void

    .line 27
    :pswitch_0
    iget-object p1, p0, LY0/f;->e:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p1, Lk1/e;

    .line 30
    .line 31
    const-string v0, "this$0"

    .line 32
    .line 33
    invoke-static {p1, v0}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    sget-object v0, Landroidx/lifecycle/n;->ON_START:Landroidx/lifecycle/n;

    .line 37
    .line 38
    if-ne p2, v0, :cond_2

    .line 39
    .line 40
    const/4 p2, 0x1

    .line 41
    iput-boolean p2, p1, Lk1/e;->f:Z

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    sget-object v0, Landroidx/lifecycle/n;->ON_STOP:Landroidx/lifecycle/n;

    .line 45
    .line 46
    if-ne p2, v0, :cond_3

    .line 47
    .line 48
    const/4 p2, 0x0

    .line 49
    iput-boolean p2, p1, Lk1/e;->f:Z

    .line 50
    .line 51
    :cond_3
    :goto_0
    return-void

    .line 52
    :pswitch_1
    sget-object p1, Landroidx/lifecycle/n;->ON_DESTROY:Landroidx/lifecycle/n;

    .line 53
    .line 54
    iget-object v0, p0, LY0/f;->e:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v0, LY0/h;

    .line 57
    .line 58
    if-ne p2, p1, :cond_4

    .line 59
    .line 60
    invoke-virtual {v0}, LY0/h;->a()V

    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_4
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    :goto_1
    return-void

    .line 68
    nop

    .line 69
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
