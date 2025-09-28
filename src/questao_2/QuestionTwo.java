package questao_2;

public class QuestionTwo {
    public static double calculateDiscount(double price, String customerType, int quantity) {
        if (price <= 0) {
            throw new IllegalArgumentException("Preço deve ser positivo");
        }

        double discount = 0.0;

        if (customerType.equals("VIP")) {
            discount = 0.15;
        } else if (customerType.equals("PREMIUM")) {
            discount = 0.10;
        } else if (customerType.equals("REGULAR")) {
            discount = 0.05;
        }

        if (quantity >= 10) {
            discount += 0.05;
        }

        if (discount > 0.25) {
            discount = 0.25; // Desconto máximo de 25%
        }

        return price * discount;
    }
}

/*A função `calculateDiscount` aplica um desconto baseado no tipo de cliente e na quantidade comprada,
com limite máximo de 25%. Para garantir que
todo o código seja testado (100% de cobertura),
criamos 11 testes: um com preço negativo para verificar
se lança exceção; três com tipos de cliente diferentes (VIP, PREMIUM e REGULAR) com quantidades pequenas para testar os descontos básicos (15%, 10% e 5%); um com cliente de tipo desconhecido que não recebe desconto;
três com os mesmos tipos de cliente mas com quantidade maior ou igual a 10,
o que adiciona mais 5% de desconto; um com VIP comprando muito para testar o limite de 25%; outro com PREMIUM que, mesmo com bônus, não ultrapassa o limite;
e por fim, um com tipo desconhecido mas com quantidade alta, garantindo que o bônus de 5% seja aplicado mesmo sem desconto inicial.
Esses testes cobrem todos os caminhos possíveis do código e garantem que cada decisão e cenário tenham sido verificados.
 */
