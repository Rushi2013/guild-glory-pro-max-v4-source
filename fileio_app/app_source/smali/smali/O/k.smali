.class public final LO/k;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:LO/o;

.field public final synthetic g:I

.field public final synthetic h:Ljava/lang/Object;

.field public final synthetic i:Ljava/lang/Object;

.field public final synthetic j:Ljava/lang/Object;

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LO/o;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LO/k;->e:I

    .line 1
    iput-object p1, p0, LO/k;->f:LO/o;

    iput-object p2, p0, LO/k;->h:Ljava/lang/Object;

    iput-object p3, p0, LO/k;->i:Ljava/lang/Object;

    iput-object p4, p0, LO/k;->j:Ljava/lang/Object;

    iput-object p5, p0, LO/k;->k:Ljava/lang/Object;

    iput-object p6, p0, LO/k;->l:Ljava/lang/Object;

    iput-object p7, p0, LO/k;->m:Ljava/lang/Object;

    iput p8, p0, LO/k;->g:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lr1/c;LO/o;II)V
    .locals 0

    .line 2
    iput p9, p0, LO/k;->e:I

    iput-object p1, p0, LO/k;->h:Ljava/lang/Object;

    iput-object p2, p0, LO/k;->i:Ljava/lang/Object;

    iput-object p3, p0, LO/k;->j:Ljava/lang/Object;

    iput-object p4, p0, LO/k;->k:Ljava/lang/Object;

    iput-object p5, p0, LO/k;->l:Ljava/lang/Object;

    iput-object p6, p0, LO/k;->m:Ljava/lang/Object;

    iput-object p7, p0, LO/k;->f:LO/o;

    iput p8, p0, LO/k;->g:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    iget v0, p0, LO/k;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    move-object v8, p1

    .line 7
    check-cast v8, LG/p;

    .line 8
    .line 9
    check-cast p2, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    iget p1, p0, LO/k;->g:I

    .line 15
    .line 16
    or-int/lit8 p1, p1, 0x1

    .line 17
    .line 18
    invoke-static {p1}, LG/d;->T(I)I

    .line 19
    .line 20
    .line 21
    move-result v9

    .line 22
    iget-object v7, p0, LO/k;->f:LO/o;

    .line 23
    .line 24
    iget-object p1, p0, LO/k;->h:Ljava/lang/Object;

    .line 25
    .line 26
    move-object v1, p1

    .line 27
    check-cast v1, Lm/h0;

    .line 28
    .line 29
    iget-object p1, p0, LO/k;->k:Ljava/lang/Object;

    .line 30
    .line 31
    move-object v4, p1

    .line 32
    check-cast v4, Ll/D;

    .line 33
    .line 34
    iget-object p1, p0, LO/k;->l:Ljava/lang/Object;

    .line 35
    .line 36
    move-object v5, p1

    .line 37
    check-cast v5, Ll/E;

    .line 38
    .line 39
    iget-object p1, p0, LO/k;->m:Ljava/lang/Object;

    .line 40
    .line 41
    move-object v6, p1

    .line 42
    check-cast v6, Lkotlin/jvm/functions/Function2;

    .line 43
    .line 44
    iget-object p1, p0, LO/k;->i:Ljava/lang/Object;

    .line 45
    .line 46
    move-object v2, p1

    .line 47
    check-cast v2, Lkotlin/jvm/functions/Function1;

    .line 48
    .line 49
    iget-object p1, p0, LO/k;->j:Ljava/lang/Object;

    .line 50
    .line 51
    move-object v3, p1

    .line 52
    check-cast v3, LS/q;

    .line 53
    .line 54
    invoke-static/range {v1 .. v9}, Landroidx/compose/animation/a;->a(Lm/h0;Lkotlin/jvm/functions/Function1;LS/q;Ll/D;Ll/E;Lkotlin/jvm/functions/Function2;LO/o;LG/p;I)V

    .line 55
    .line 56
    .line 57
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 58
    .line 59
    return-object p1

    .line 60
    :pswitch_0
    move-object v7, p1

    .line 61
    check-cast v7, LG/p;

    .line 62
    .line 63
    check-cast p2, Ljava/lang/Number;

    .line 64
    .line 65
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 66
    .line 67
    .line 68
    iget p1, p0, LO/k;->g:I

    .line 69
    .line 70
    or-int/lit8 p1, p1, 0x1

    .line 71
    .line 72
    invoke-static {p1}, LG/d;->T(I)I

    .line 73
    .line 74
    .line 75
    move-result v8

    .line 76
    iget-object v6, p0, LO/k;->f:LO/o;

    .line 77
    .line 78
    iget-object p1, p0, LO/k;->h:Ljava/lang/Object;

    .line 79
    .line 80
    move-object v0, p1

    .line 81
    check-cast v0, Ljava/lang/Integer;

    .line 82
    .line 83
    iget-object p1, p0, LO/k;->k:Ljava/lang/Object;

    .line 84
    .line 85
    move-object v3, p1

    .line 86
    check-cast v3, LS/d;

    .line 87
    .line 88
    iget-object p1, p0, LO/k;->l:Ljava/lang/Object;

    .line 89
    .line 90
    move-object v4, p1

    .line 91
    check-cast v4, Ljava/lang/String;

    .line 92
    .line 93
    iget-object p1, p0, LO/k;->i:Ljava/lang/Object;

    .line 94
    .line 95
    move-object v1, p1

    .line 96
    check-cast v1, LS/q;

    .line 97
    .line 98
    iget-object p1, p0, LO/k;->j:Ljava/lang/Object;

    .line 99
    .line 100
    move-object v2, p1

    .line 101
    check-cast v2, Lkotlin/jvm/functions/Function1;

    .line 102
    .line 103
    iget-object p1, p0, LO/k;->m:Ljava/lang/Object;

    .line 104
    .line 105
    move-object v5, p1

    .line 106
    check-cast v5, Lkotlin/jvm/functions/Function1;

    .line 107
    .line 108
    invoke-static/range {v0 .. v8}, LY/d;->h(Ljava/lang/Integer;LS/q;Lkotlin/jvm/functions/Function1;LS/d;Ljava/lang/String;Lkotlin/jvm/functions/Function1;LO/o;LG/p;I)V

    .line 109
    .line 110
    .line 111
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 112
    .line 113
    return-object p1

    .line 114
    :pswitch_1
    move-object v7, p1

    .line 115
    check-cast v7, LG/p;

    .line 116
    .line 117
    check-cast p2, Ljava/lang/Number;

    .line 118
    .line 119
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 120
    .line 121
    .line 122
    iget p1, p0, LO/k;->g:I

    .line 123
    .line 124
    invoke-static {p1}, LG/d;->T(I)I

    .line 125
    .line 126
    .line 127
    move-result p1

    .line 128
    or-int/lit8 v8, p1, 0x1

    .line 129
    .line 130
    iget-object v5, p0, LO/k;->l:Ljava/lang/Object;

    .line 131
    .line 132
    iget-object v6, p0, LO/k;->m:Ljava/lang/Object;

    .line 133
    .line 134
    iget-object v0, p0, LO/k;->f:LO/o;

    .line 135
    .line 136
    iget-object v1, p0, LO/k;->h:Ljava/lang/Object;

    .line 137
    .line 138
    iget-object v2, p0, LO/k;->i:Ljava/lang/Object;

    .line 139
    .line 140
    iget-object v3, p0, LO/k;->j:Ljava/lang/Object;

    .line 141
    .line 142
    iget-object v4, p0, LO/k;->k:Ljava/lang/Object;

    .line 143
    .line 144
    invoke-virtual/range {v0 .. v8}, LO/o;->f(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;LG/p;I)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 148
    .line 149
    return-object p1

    .line 150
    nop

    .line 151
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
