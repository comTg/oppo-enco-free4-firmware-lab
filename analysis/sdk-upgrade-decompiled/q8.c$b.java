package q8;
public final class c$b extends q8.c$a {
    public final synthetic q8.c b;

    public c$b(q8.c p1)
    {
        this.b = p1;
        super("CompleteState");
        return;
    }

    public final void a()
    {
        return;
    }

    public final boolean c(android.os.Message p7)
    {
        q8.c v0 = this.b;
        q8.c.h(v0, p7, this);
        int v1_2 = p7.what;
        int v2 = 0;
        if (v1_2 == 16777225) {
            int v1_0 = ((q8.a$b) v0.l.get());
            String v3_0 = v0.j;
            if (v1_0 == 0) {
                I8.a.a("UpgradeStateMachine", "listener is null when finish.");
            } else {
                v1_0.a(v3_0, v0.o, p7.arg1);
            }
            v0.c(33554433);
            v0.c(33554434);
            v0.c(33554436);
            v0.c(33554437);
            v0.c(33554436);
            v0.c(33554438);
            v0.c(33554439);
            v0.c(33554440);
            q8.c$c v7_8 = v0.m;
            int v1_4 = v7_8.size();
            while (v2 < v1_4) {
                v0.k.r0(v3_0, ((o8.a) v7_8.valueAt(v2)));
                v2++;
            }
            v7_8.clear();
            v0.g(v0.c);
        } else {
            switch (v1_2) {
                case 33554433:
                case 33554434:
                case 33554435:
                case 33554436:
                case 33554437:
                case 33554438:
                case 33554439:
                case 33554440:
                    v0.e(16777225, 5);
                    break;
                default:
                    return 0;
            }
        }
        return 1;
    }
}
