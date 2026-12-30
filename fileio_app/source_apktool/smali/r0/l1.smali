.class public final Lr0/l1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/s;


# instance fields
.field public final synthetic d:LR1/d;

.field public final synthetic e:LG/l0;

.field public final synthetic f:LG/z0;

.field public final synthetic g:LD1/t;

.field public final synthetic h:Landroid/view/View;


# direct methods
.method public constructor <init>(LR1/d;LG/l0;LG/z0;LD1/t;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lr0/l1;->d:LR1/d;

    .line 5
    .line 6
    iput-object p2, p0, Lr0/l1;->e:LG/l0;

    .line 7
    .line 8
    iput-object p3, p0, Lr0/l1;->f:LG/z0;

    .line 9
    .line 10
    iput-object p4, p0, Lr0/l1;->g:LD1/t;

    .line 11
    .line 12
    iput-object p5, p0, Lr0/l1;->h:Landroid/view/View;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final b(Landroidx/lifecycle/u;Landroidx/lifecycle/n;)V
    .locals 11

    .line 1
    sget-object v0, Lr0/i1;->a:[I

    .line 2
    .line 3
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    aget p2, v0, p2

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    const/4 v1, 0x4

    .line 11
    const/4 v2, 0x1

    .line 12
    if-eq p2, v2, :cond_7

    .line 13
    .line 14
    const/4 p1, 0x2

    .line 15
    if-eq p2, p1, :cond_2

    .line 16
    .line 17
    const/4 p1, 0x3

    .line 18
    if-eq p2, p1, :cond_1

    .line 19
    .line 20
    if-eq p2, v1, :cond_0

    .line 21
    .line 22
    goto/16 :goto_5

    .line 23
    .line 24
    :cond_0
    iget-object p1, p0, Lr0/l1;->f:LG/z0;

    .line 25
    .line 26
    invoke-virtual {p1}, LG/z0;->s()V

    .line 27
    .line 28
    .line 29
    goto/16 :goto_5

    .line 30
    .line 31
    :cond_1
    iget-object p1, p0, Lr0/l1;->f:LG/z0;

    .line 32
    .line 33
    iget-object p2, p1, LG/z0;->b:Ljava/lang/Object;

    .line 34
    .line 35
    monitor-enter p2

    .line 36
    :try_start_0
    iput-boolean v2, p1, LG/z0;->q:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    .line 38
    monitor-exit p2

    .line 39
    goto/16 :goto_5

    .line 40
    .line 41
    :catchall_0
    move-exception p1

    .line 42
    monitor-exit p2

    .line 43
    throw p1

    .line 44
    :cond_2
    iget-object p1, p0, Lr0/l1;->e:LG/l0;

    .line 45
    .line 46
    const/4 p2, 0x0

    .line 47
    if-eqz p1, :cond_5

    .line 48
    .line 49
    iget-object p1, p1, LG/l0;->f:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p1, LG/S;

    .line 52
    .line 53
    iget-object v1, p1, LG/S;->a:Ljava/lang/Object;

    .line 54
    .line 55
    monitor-enter v1

    .line 56
    :try_start_1
    iget-object v3, p1, LG/S;->a:Ljava/lang/Object;

    .line 57
    .line 58
    monitor-enter v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 59
    :try_start_2
    iget-boolean v4, p1, LG/S;->d:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 60
    .line 61
    :try_start_3
    monitor-exit v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 62
    if-eqz v4, :cond_3

    .line 63
    .line 64
    monitor-exit v1

    .line 65
    goto :goto_2

    .line 66
    :cond_3
    :try_start_4
    iget-object v3, p1, LG/S;->b:Ljava/util/ArrayList;

    .line 67
    .line 68
    iget-object v4, p1, LG/S;->c:Ljava/util/ArrayList;

    .line 69
    .line 70
    iput-object v4, p1, LG/S;->b:Ljava/util/ArrayList;

    .line 71
    .line 72
    iput-object v3, p1, LG/S;->c:Ljava/util/ArrayList;

    .line 73
    .line 74
    iput-boolean v2, p1, LG/S;->d:Z

    .line 75
    .line 76
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    move v2, p2

    .line 81
    :goto_0
    if-ge v2, p1, :cond_4

    .line 82
    .line 83
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    check-cast v4, Lv1/d;

    .line 88
    .line 89
    sget-object v5, Lr1/m;->a:Lr1/m;

    .line 90
    .line 91
    invoke-interface {v4, v5}, Lv1/d;->r(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    add-int/lit8 v2, v2, 0x1

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :catchall_1
    move-exception p1

    .line 98
    goto :goto_1

    .line 99
    :cond_4
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 100
    .line 101
    .line 102
    monitor-exit v1

    .line 103
    goto :goto_2

    .line 104
    :catchall_2
    move-exception p1

    .line 105
    :try_start_5
    monitor-exit v3

    .line 106
    throw p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 107
    :goto_1
    monitor-exit v1

    .line 108
    throw p1

    .line 109
    :cond_5
    :goto_2
    iget-object p1, p0, Lr0/l1;->f:LG/z0;

    .line 110
    .line 111
    iget-object v1, p1, LG/z0;->b:Ljava/lang/Object;

    .line 112
    .line 113
    monitor-enter v1

    .line 114
    :try_start_6
    iget-boolean v2, p1, LG/z0;->q:Z

    .line 115
    .line 116
    if-eqz v2, :cond_6

    .line 117
    .line 118
    iput-boolean p2, p1, LG/z0;->q:Z

    .line 119
    .line 120
    invoke-virtual {p1}, LG/z0;->t()LM1/e;

    .line 121
    .line 122
    .line 123
    move-result-object v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 124
    goto :goto_3

    .line 125
    :catchall_3
    move-exception p1

    .line 126
    goto :goto_4

    .line 127
    :cond_6
    :goto_3
    monitor-exit v1

    .line 128
    if-eqz v0, :cond_8

    .line 129
    .line 130
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 131
    .line 132
    check-cast v0, LM1/f;

    .line 133
    .line 134
    invoke-virtual {v0, p1}, LM1/f;->r(Ljava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    goto :goto_5

    .line 138
    :goto_4
    monitor-exit v1

    .line 139
    throw p1

    .line 140
    :cond_7
    iget-object p2, p0, Lr0/l1;->d:LR1/d;

    .line 141
    .line 142
    new-instance v10, Lr0/k1;

    .line 143
    .line 144
    iget-object v4, p0, Lr0/l1;->g:LD1/t;

    .line 145
    .line 146
    iget-object v5, p0, Lr0/l1;->f:LG/z0;

    .line 147
    .line 148
    iget-object v8, p0, Lr0/l1;->h:Landroid/view/View;

    .line 149
    .line 150
    const/4 v9, 0x0

    .line 151
    move-object v3, v10

    .line 152
    move-object v6, p1

    .line 153
    move-object v7, p0

    .line 154
    invoke-direct/range {v3 .. v9}, Lr0/k1;-><init>(LD1/t;LG/z0;Landroidx/lifecycle/u;Lr0/l1;Landroid/view/View;Lv1/d;)V

    .line 155
    .line 156
    .line 157
    invoke-static {p2, v0, v1, v10, v2}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 158
    .line 159
    .line 160
    :cond_8
    :goto_5
    return-void
.end method
