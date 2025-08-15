public class Equacao
{
    float a;
    float b;
    float c;
    float delta;

    void calcDelta(){
        delta = (b * b) - 4 * a *c;
    }

    String raiz()
    {
        String texto;

        if (delta < 0)
        {
            texto = "Nao existe raiz real";
            return texto;
        }

        else if (delta == 0)
        {
            texto = "Existe uma raiz real";
            return texto;

        }
        else
        {
            texto = "Existe duas raizes reais";
            return texto;

        }

    }


}
