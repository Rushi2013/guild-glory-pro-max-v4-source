.class public final LO0/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG/H;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LO0/a;->a:I

    iput-object p2, p0, LO0/a;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 1
    iget v0, p0, LO0/a;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LO0/a;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, LA/b0;

    .line 9
    .line 10
    invoke-virtual {v0}, LA/b0;->k()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object v0, p0, LO0/a;->b:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Lt/w;

    .line 17
    .line 18
    iget-object v1, v0, Lt/w;->d:LG/g0;

    .line 19
    .line 20
    invoke-virtual {v1}, LG/g0;->g()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    const/4 v2, 0x0

    .line 25
    :goto_0
    if-ge v2, v1, :cond_0

    .line 26
    .line 27
    invoke-virtual {v0}, Lt/w;->b()V

    .line 28
    .line 29
    .line 30
    add-int/lit8 v2, v2, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return-void

    .line 34
    :pswitch_1
    iget-object v0, p0, LO0/a;->b:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v0, Lt/A;

    .line 37
    .line 38
    const/4 v1, 0x0

    .line 39
    iput-object v1, v0, Lt/A;->c:LF0/n;

    .line 40
    .line 41
    return-void

    .line 42
    :pswitch_2
    iget-object v0, p0, LO0/a;->b:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v0, Lt/q;

    .line 45
    .line 46
    const/4 v1, 0x0

    .line 47
    iput-object v1, v0, Lt/q;->d:LO/o;

    .line 48
    .line 49
    return-void

    .line 50
    :pswitch_3
    iget-object v0, p0, LO0/a;->b:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v0, Lr0/p0;

    .line 53
    .line 54
    iget-object v0, v0, Lr0/p0;->a:Lr0/q0;

    .line 55
    .line 56
    invoke-virtual {v0}, Lr0/q0;->invoke()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :pswitch_4
    iget-object v0, p0, LO0/a;->b:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v0, Lc/e;

    .line 63
    .line 64
    iget-object v0, v0, Lb/x;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 65
    .line 66
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-eqz v1, :cond_1

    .line 75
    .line 76
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    check-cast v1, Lb/c;

    .line 81
    .line 82
    invoke-interface {v1}, Lb/c;->cancel()V

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_1
    return-void

    .line 87
    :pswitch_5
    iget-object v0, p0, LO0/a;->b:Ljava/lang/Object;

    .line 88
    .line 89
    check-cast v0, Lc/a;

    .line 90
    .line 91
    iget-object v0, v0, Lc/a;->a:Le/j;

    .line 92
    .line 93
    if-eqz v0, :cond_2

    .line 94
    .line 95
    iget-object v1, v0, Le/j;->a:Le/k;

    .line 96
    .line 97
    iget-object v0, v0, Le/j;->b:Ljava/lang/String;

    .line 98
    .line 99
    invoke-virtual {v1, v0}, Le/k;->d(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_2
    const/4 v0, 0x0

    .line 106
    :goto_2
    if-eqz v0, :cond_3

    .line 107
    .line 108
    return-void

    .line 109
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 110
    .line 111
    const-string v1, "Launcher has not been initialized"

    .line 112
    .line 113
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    throw v0

    .line 117
    :pswitch_6
    iget-object v0, p0, LO0/a;->b:Ljava/lang/Object;

    .line 118
    .line 119
    check-cast v0, LO0/B;

    .line 120
    .line 121
    iget-object v1, v0, Lr0/a;->f:Lr0/s1;

    .line 122
    .line 123
    if-eqz v1, :cond_4

    .line 124
    .line 125
    invoke-virtual {v1}, Lr0/s1;->e()V

    .line 126
    .line 127
    .line 128
    :cond_4
    const/4 v1, 0x0

    .line 129
    iput-object v1, v0, Lr0/a;->f:Lr0/s1;

    .line 130
    .line 131
    invoke-virtual {v0}, Landroid/view/View;->requestLayout()V

    .line 132
    .line 133
    .line 134
    invoke-static {v0, v1}, Landroidx/lifecycle/J;->h(Landroid/view/View;Landroidx/lifecycle/u;)V

    .line 135
    .line 136
    .line 137
    iget-object v1, v0, LO0/B;->q:Landroid/view/WindowManager;

    .line 138
    .line 139
    invoke-interface {v1, v0}, Landroid/view/WindowManager;->removeViewImmediate(Landroid/view/View;)V

    .line 140
    .line 141
    .line 142
    return-void

    .line 143
    :pswitch_7
    iget-object v0, p0, LO0/a;->b:Ljava/lang/Object;

    .line 144
    .line 145
    check-cast v0, LO0/y;

    .line 146
    .line 147
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 148
    .line 149
    .line 150
    iget-object v0, v0, LO0/y;->j:LO0/v;

    .line 151
    .line 152
    iget-object v1, v0, Lr0/a;->f:Lr0/s1;

    .line 153
    .line 154
    if-eqz v1, :cond_5

    .line 155
    .line 156
    invoke-virtual {v1}, Lr0/s1;->e()V

    .line 157
    .line 158
    .line 159
    :cond_5
    const/4 v1, 0x0

    .line 160
    iput-object v1, v0, Lr0/a;->f:Lr0/s1;

    .line 161
    .line 162
    invoke-virtual {v0}, Landroid/view/View;->requestLayout()V

    .line 163
    .line 164
    .line 165
    return-void

    .line 166
    nop

    .line 167
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
