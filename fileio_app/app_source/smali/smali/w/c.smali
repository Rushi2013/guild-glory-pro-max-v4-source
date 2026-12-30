.class public final Lw/c;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# static fields
.field public static final e:Lw/c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lw/c;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-direct {v0, v1}, LD1/j;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lw/c;->e:Lw/c;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, LS/q;

    .line 2
    .line 3
    check-cast p2, LG/p;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    const p3, -0x7ec5e7f9

    .line 11
    .line 12
    .line 13
    invoke-virtual {p2, p3}, LG/p;->U(I)V

    .line 14
    .line 15
    .line 16
    sget-object p3, LA/m0;->a:LG/z;

    .line 17
    .line 18
    invoke-virtual {p2, p3}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p3

    .line 22
    check-cast p3, LA/l0;

    .line 23
    .line 24
    iget-wide v0, p3, LA/l0;->a:J

    .line 25
    .line 26
    sget-object p3, LS/n;->a:LS/n;

    .line 27
    .line 28
    invoke-virtual {p2, v0, v1}, LG/p;->e(J)Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    invoke-virtual {p2}, LG/p;->K()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    if-nez v2, :cond_0

    .line 37
    .line 38
    sget-object v2, LG/l;->a:LG/W;

    .line 39
    .line 40
    if-ne v3, v2, :cond_1

    .line 41
    .line 42
    :cond_0
    new-instance v3, Lw/b;

    .line 43
    .line 44
    const/4 v2, 0x0

    .line 45
    invoke-direct {v3, v0, v1, v2}, Lw/b;-><init>(JI)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p2, v3}, LG/p;->e0(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    :cond_1
    check-cast v3, Lkotlin/jvm/functions/Function1;

    .line 52
    .line 53
    invoke-static {p3, v3}, Landroidx/compose/ui/draw/a;->b(LS/q;Lkotlin/jvm/functions/Function1;)LS/q;

    .line 54
    .line 55
    .line 56
    move-result-object p3

    .line 57
    invoke-interface {p1, p3}, LS/q;->i(LS/q;)LS/q;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    const/4 p3, 0x0

    .line 62
    invoke-virtual {p2, p3}, LG/p;->p(Z)V

    .line 63
    .line 64
    .line 65
    return-object p1
.end method
