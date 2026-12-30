.class public final synthetic LY0/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/s;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LY0/e;->d:I

    iput-object p1, p0, LY0/e;->e:Ljava/lang/Object;

    iput-object p3, p0, LY0/e;->f:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b(Landroidx/lifecycle/u;Landroidx/lifecycle/n;)V
    .locals 5

    .line 1
    iget p1, p0, LY0/e;->d:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LY0/e;->e:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, Lb/F;

    .line 9
    .line 10
    const-string v0, "$dispatcher"

    .line 11
    .line 12
    invoke-static {p1, v0}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, LY0/e;->f:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v0, Lb/p;

    .line 18
    .line 19
    const-string v1, "this$0"

    .line 20
    .line 21
    invoke-static {v0, v1}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    sget-object v1, Landroidx/lifecycle/n;->ON_CREATE:Landroidx/lifecycle/n;

    .line 25
    .line 26
    if-ne p2, v1, :cond_0

    .line 27
    .line 28
    sget-object p2, Lb/g;->a:Lb/g;

    .line 29
    .line 30
    invoke-virtual {p2, v0}, Lb/g;->a(Landroid/app/Activity;)Landroid/window/OnBackInvokedDispatcher;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    const-string v0, "invoker"

    .line 35
    .line 36
    invoke-static {p2, v0}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    iput-object p2, p1, Lb/F;->e:Landroid/window/OnBackInvokedDispatcher;

    .line 40
    .line 41
    iget-boolean p2, p1, Lb/F;->g:Z

    .line 42
    .line 43
    invoke-virtual {p1, p2}, Lb/F;->d(Z)V

    .line 44
    .line 45
    .line 46
    :cond_0
    return-void

    .line 47
    :pswitch_0
    iget-object p1, p0, LY0/e;->e:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast p1, LY0/h;

    .line 50
    .line 51
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    sget-object v0, Landroidx/lifecycle/n;->Companion:Landroidx/lifecycle/l;

    .line 55
    .line 56
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    .line 58
    .line 59
    iget-object v0, p0, LY0/e;->f:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v0, Landroidx/lifecycle/o;

    .line 62
    .line 63
    const-string v1, "state"

    .line 64
    .line 65
    invoke-static {v0, v1}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    const/4 v2, 0x2

    .line 73
    const/4 v3, 0x0

    .line 74
    if-eq v1, v2, :cond_3

    .line 75
    .line 76
    const/4 v2, 0x3

    .line 77
    if-eq v1, v2, :cond_2

    .line 78
    .line 79
    const/4 v2, 0x4

    .line 80
    if-eq v1, v2, :cond_1

    .line 81
    .line 82
    move-object v1, v3

    .line 83
    goto :goto_0

    .line 84
    :cond_1
    sget-object v1, Landroidx/lifecycle/n;->ON_RESUME:Landroidx/lifecycle/n;

    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_2
    sget-object v1, Landroidx/lifecycle/n;->ON_START:Landroidx/lifecycle/n;

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_3
    sget-object v1, Landroidx/lifecycle/n;->ON_CREATE:Landroidx/lifecycle/n;

    .line 91
    .line 92
    :goto_0
    iget-object v2, p1, LY0/h;->a:Lb/d;

    .line 93
    .line 94
    iget-object v4, p1, LY0/h;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 95
    .line 96
    if-ne p2, v1, :cond_4

    .line 97
    .line 98
    invoke-virtual {v4, v3}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    invoke-virtual {v2}, Lb/d;->run()V

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_4
    sget-object v1, Landroidx/lifecycle/n;->ON_DESTROY:Landroidx/lifecycle/n;

    .line 106
    .line 107
    if-ne p2, v1, :cond_5

    .line 108
    .line 109
    invoke-virtual {p1}, LY0/h;->a()V

    .line 110
    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_5
    invoke-static {v0}, Landroidx/lifecycle/l;->a(Landroidx/lifecycle/o;)Landroidx/lifecycle/n;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    if-ne p2, p1, :cond_6

    .line 118
    .line 119
    invoke-virtual {v4, v3}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    invoke-virtual {v2}, Lb/d;->run()V

    .line 123
    .line 124
    .line 125
    :cond_6
    :goto_1
    return-void

    .line 126
    nop

    .line 127
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
