// Interface Strategy - Define o contrato para todas as estratégias
interface PaymentStrategy {
    void pay(double amount);
    String getPaymentType();
}

// Estratégia Concreta 1 - Pagamento com Cartão de Crédito
class CreditCardPayment implements PaymentStrategy {
    private String cardNumber;
    private String name;
    private String cvv;
    
    public CreditCardPayment(String cardNumber, String name, String cvv) {
        this.cardNumber = cardNumber;
        this.name = name;
        this.cvv = cvv;
    }
    
    @Override
    public void pay(double amount) {
        System.out.println("════════════════════════════════════════");
        System.out.println("Processando pagamento via CARTÃO DE CRÉDITO");
        System.out.println("Titular: " + name);
        System.out.println("Cartão: **** **** **** " + cardNumber.substring(cardNumber.length() - 4));
        System.out.println("Valor: R$ " + String.format("%.2f", amount));
        System.out.println("Status: ✓ APROVADO");
        System.out.println("════════════════════════════════════════\n");
    }
    
    @Override
    public String getPaymentType() {
        return "Cartão de Crédito";
    }
}

// Estratégia Concreta 2 - Pagamento com PIX
class PixPayment implements PaymentStrategy {
    private String pixKey;
    
    public PixPayment(String pixKey) {
        this.pixKey = pixKey;
    }
    
    @Override
    public void pay(double amount) {
        System.out.println("════════════════════════════════════════");
        System.out.println("Processando pagamento via PIX");
        System.out.println("Chave PIX: " + pixKey);
        System.out.println("Valor: R$ " + String.format("%.2f", amount));
        System.out.println("Status: ✓ TRANSFERÊNCIA INSTANTÂNEA REALIZADA");
        System.out.println("════════════════════════════════════════\n");
    }
    
    @Override
    public String getPaymentType() {
        return "PIX";
    }
}

// Estratégia Concreta 3 - Pagamento com Boleto
class BoletoPayment implements PaymentStrategy {
    private String cpf;
    
    public BoletoPayment(String cpf) {
        this.cpf = cpf;
    }
    
    @Override
    public void pay(double amount) {
        System.out.println("════════════════════════════════════════");
        System.out.println("Gerando BOLETO BANCÁRIO");
        System.out.println("CPF: " + cpf);
        System.out.println("Valor: R$ " + String.format("%.2f", amount));
        System.out.println("Código de Barras: 34191.79001 01043.510047 91020.150008 1 84130000002000");
        System.out.println("Vencimento: 3 dias úteis");
        System.out.println("Status: ✓ BOLETO GERADO COM SUCESSO");
        System.out.println("════════════════════════════════════════\n");
    }
    
    @Override
    public String getPaymentType() {
        return "Boleto Bancário";
    }
}

// Contexto - Classe que usa a estratégia
class ShoppingCart {
    private PaymentStrategy paymentStrategy;
    private double totalAmount;
    
    public ShoppingCart() {
        this.totalAmount = 0.0;
    }
    
    public void addItem(String item, double price) {
        System.out.println("✓ Item adicionado: " + item + " - R$ " + String.format("%.2f", price));
        totalAmount += price;
    }
    
    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
        System.out.println("\n→ Método de pagamento selecionado: " + paymentStrategy.getPaymentType() + "\n");
    }
    
    public void checkout() {
        if (paymentStrategy == null) {
            System.out.println("❌ Erro: Nenhum método de pagamento selecionado!");
            return;
        }
        
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║          FINALIZANDO COMPRA            ║");
        System.out.println("╚════════════════════════════════════════╝");
        paymentStrategy.pay(totalAmount);
    }
    
    public double getTotal() {
        return totalAmount;
    }
}

// Classe Principal - Demonstração do padrão Strategy
public class Main {
    public static void main(String[] args) {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║   SISTEMA DE PAGAMENTO - PADRÃO STRATEGY   ║");
        System.out.println("╚════════════════════════════════════════╝\n");
        
        // Cenário 1: Pagamento com Cartão de Crédito
        System.out.println("═══ CENÁRIO 1: Compra com Cartão de Crédito ═══");
        ShoppingCart cart1 = new ShoppingCart();
        cart1.addItem("Notebook Dell", 3500.00);
        cart1.addItem("Mouse Wireless", 85.00);
        
        PaymentStrategy creditCard = new CreditCardPayment("1234567812345678", "João Silva", "123");
        cart1.setPaymentStrategy(creditCard);
        cart1.checkout();
        
        // Cenário 2: Pagamento com PIX
        System.out.println("\n═══ CENÁRIO 2: Compra com PIX ═══");
        ShoppingCart cart2 = new ShoppingCart();
        cart2.addItem("Teclado Mecânico", 450.00);
        cart2.addItem("Headset Gamer", 320.00);
        
        PaymentStrategy pix = new PixPayment("joao.silva@email.com");
        cart2.setPaymentStrategy(pix);
        cart2.checkout();
        
        // Cenário 3: Pagamento com Boleto
        System.out.println("\n═══ CENÁRIO 3: Compra com Boleto ═══");
        ShoppingCart cart3 = new ShoppingCart();
        cart3.addItem("Cadeira Gamer", 1200.00);
        
        PaymentStrategy boleto = new BoletoPayment("123.456.789-00");
        cart3.setPaymentStrategy(boleto);
        cart3.checkout();
        
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║     DEMONSTRAÇÃO CONCLUÍDA COM SUCESSO     ║");
        System.out.println("╚════════════════════════════════════════╝\n");
    }
}