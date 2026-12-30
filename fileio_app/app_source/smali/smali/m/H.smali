.class public final Lm/H;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG/H;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lm/H;->a:I

    iput-object p1, p0, Lm/H;->b:Ljava/lang/Object;

    iput-object p3, p0, Lm/H;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lm/H;->c:Ljava/lang/Object;

    .line 3
    .line 4
    iget-object v2, p0, Lm/H;->b:Ljava/lang/Object;

    .line 5
    .line 6
    iget v3, p0, Lm/H;->a:I

    .line 7
    .line 8
    packed-switch v3, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast v2, LG/c0;

    .line 12
    .line 13
    invoke-interface {v2}, LG/S0;->getValue()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    check-cast v3, Lq/k;

    .line 18
    .line 19
    if-eqz v3, :cond_1

    .line 20
    .line 21
    new-instance v4, Lq/j;

    .line 22
    .line 23
    invoke-direct {v4, v3}, Lq/j;-><init>(Lq/k;)V

    .line 24
    .line 25
    .line 26
    check-cast v1, Lq/i;

    .line 27
    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    invoke-virtual {v1, v4}, Lq/i;->b(Lq/h;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    invoke-interface {v2, v0}, LG/c0;->setValue(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    return-void

    .line 37
    :pswitch_0
    check-cast v2, Lt/I;

    .line 38
    .line 39
    iget-object v0, v2, Lt/I;->c:Ljava/util/LinkedHashSet;

    .line 40
    .line 41
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :pswitch_1
    check-cast v2, Landroid/content/Context;

    .line 46
    .line 47
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v1, Lr0/U;

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Landroid/content/Context;->unregisterComponentCallbacks(Landroid/content/ComponentCallbacks;)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :pswitch_2
    check-cast v2, Landroid/content/Context;

    .line 58
    .line 59
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v1, Lr0/T;

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Landroid/content/Context;->unregisterComponentCallbacks(Landroid/content/ComponentCallbacks;)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :pswitch_3
    check-cast v2, Lr/U;

    .line 70
    .line 71
    iget v3, v2, Lr/U;->s:I

    .line 72
    .line 73
    add-int/lit8 v3, v3, -0x1

    .line 74
    .line 75
    iput v3, v2, Lr/U;->s:I

    .line 76
    .line 77
    if-nez v3, :cond_2

    .line 78
    .line 79
    sget v3, LY0/u;->a:I

    .line 80
    .line 81
    check-cast v1, Landroid/view/View;

    .line 82
    .line 83
    invoke-static {v1, v0}, LY0/p;->b(Landroid/view/View;LY0/j;)V

    .line 84
    .line 85
    .line 86
    invoke-static {v1, v0}, LY0/u;->a(Landroid/view/View;Lr/B;)V

    .line 87
    .line 88
    .line 89
    iget-object v0, v2, Lr/U;->t:Lr/B;

    .line 90
    .line 91
    invoke-virtual {v1, v0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 92
    .line 93
    .line 94
    :cond_2
    return-void

    .line 95
    :pswitch_4
    check-cast v2, Landroidx/lifecycle/u;

    .line 96
    .line 97
    invoke-interface {v2}, Landroidx/lifecycle/u;->getLifecycle()Landroidx/lifecycle/p;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    check-cast v1, LY0/f;

    .line 102
    .line 103
    invoke-virtual {v0, v1}, Landroidx/lifecycle/p;->b(Landroidx/lifecycle/t;)V

    .line 104
    .line 105
    .line 106
    return-void

    .line 107
    :pswitch_5
    check-cast v2, Lm/h0;

    .line 108
    .line 109
    iget-object v0, v2, Lm/h0;->i:LQ/s;

    .line 110
    .line 111
    check-cast v1, Lm/d0;

    .line 112
    .line 113
    invoke-virtual {v0, v1}, LQ/s;->remove(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    return-void

    .line 117
    :pswitch_6
    check-cast v2, Lm/h0;

    .line 118
    .line 119
    check-cast v1, Lm/a0;

    .line 120
    .line 121
    iget-object v0, v1, Lm/a0;->b:LG/j0;

    .line 122
    .line 123
    invoke-virtual {v0}, LG/j0;->getValue()Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    check-cast v0, Lm/Z;

    .line 128
    .line 129
    if-eqz v0, :cond_3

    .line 130
    .line 131
    iget-object v0, v0, Lm/Z;->d:Lm/d0;

    .line 132
    .line 133
    iget-object v1, v2, Lm/h0;->i:LQ/s;

    .line 134
    .line 135
    invoke-virtual {v1, v0}, LQ/s;->remove(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    :cond_3
    return-void

    .line 139
    :pswitch_7
    check-cast v2, Lm/h0;

    .line 140
    .line 141
    iget-object v0, v2, Lm/h0;->j:LQ/s;

    .line 142
    .line 143
    check-cast v1, Lm/h0;

    .line 144
    .line 145
    invoke-virtual {v0, v1}, LQ/s;->remove(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    return-void

    .line 149
    :pswitch_8
    check-cast v2, Lm/G;

    .line 150
    .line 151
    iget-object v0, v2, Lm/G;->a:LI/d;

    .line 152
    .line 153
    check-cast v1, Lm/D;

    .line 154
    .line 155
    invoke-virtual {v0, v1}, LI/d;->m(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    return-void

    .line 159
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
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
