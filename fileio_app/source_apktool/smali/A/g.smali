.class public final LA/g;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Z

.field public final synthetic g:I

.field public final synthetic h:Ljava/lang/Object;

.field public final synthetic i:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LS/q;Lkotlin/jvm/functions/Function0;ZI)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LA/g;->e:I

    .line 1
    iput-object p1, p0, LA/g;->h:Ljava/lang/Object;

    iput-object p2, p0, LA/g;->i:Ljava/lang/Object;

    iput-boolean p3, p0, LA/g;->f:Z

    iput p4, p0, LA/g;->g:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method

.method public constructor <init>(ZLK0/f;LA/b0;I)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LA/g;->e:I

    .line 2
    iput-boolean p1, p0, LA/g;->f:Z

    iput-object p2, p0, LA/g;->h:Ljava/lang/Object;

    iput-object p3, p0, LA/g;->i:Ljava/lang/Object;

    iput p4, p0, LA/g;->g:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, LA/g;->e:I

    .line 2
    .line 3
    check-cast p1, LG/p;

    .line 4
    .line 5
    check-cast p2, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    packed-switch v0, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    iget p2, p0, LA/g;->g:I

    .line 14
    .line 15
    or-int/lit8 p2, p2, 0x1

    .line 16
    .line 17
    invoke-static {p2}, LG/d;->T(I)I

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    iget-object v0, p0, LA/g;->h:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, LK0/f;

    .line 24
    .line 25
    iget-object v1, p0, LA/g;->i:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v1, LA/b0;

    .line 28
    .line 29
    iget-boolean v2, p0, LA/g;->f:Z

    .line 30
    .line 31
    invoke-static {v2, v0, v1, p1, p2}, La/a;->e(ZLK0/f;LA/b0;LG/p;I)V

    .line 32
    .line 33
    .line 34
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 35
    .line 36
    return-object p1

    .line 37
    :pswitch_0
    iget p2, p0, LA/g;->g:I

    .line 38
    .line 39
    or-int/lit8 p2, p2, 0x1

    .line 40
    .line 41
    invoke-static {p2}, LG/d;->T(I)I

    .line 42
    .line 43
    .line 44
    move-result p2

    .line 45
    iget-object v0, p0, LA/g;->i:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v0, Lkotlin/jvm/functions/Function0;

    .line 48
    .line 49
    iget-boolean v1, p0, LA/g;->f:Z

    .line 50
    .line 51
    iget-object v2, p0, LA/g;->h:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v2, LS/q;

    .line 54
    .line 55
    invoke-static {v2, v0, v1, p1, p2}, LF1/a;->e(LS/q;Lkotlin/jvm/functions/Function0;ZLG/p;I)V

    .line 56
    .line 57
    .line 58
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 59
    .line 60
    return-object p1

    .line 61
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
