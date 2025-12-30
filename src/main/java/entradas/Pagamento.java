package entradas;
import java.math.BigDecimal;
import java.sql.Timestamp;

public class Pagamento {
    private int idPagamento;
    private int idPedido; // FK
    private BigDecimal valorPagamento;
    private String metodoPagamento;
    private String statusPagamento;
    private Timestamp dataPagamento;
    private String transacaoGatewayId;

    public Pagamento() {}

    // Getters e Setters
    public int getIdPagamento() { return idPagamento; }
    public void setIdPagamento(int idPagamento) { this.idPagamento = idPagamento; }
    public int getIdPedido() { return idPedido; }
    public void setIdPedido(int idPedido) { this.idPedido = idPedido; }
    public BigDecimal getValorPagamento() { return valorPagamento; }
    public void setValorPagamento(BigDecimal valorPagamento) { this.valorPagamento = valorPagamento; }
    public String getMetodoPagamento() { return metodoPagamento; }
    public void setMetodoPagamento(String metodoPagamento) { this.metodoPagamento = metodoPagamento; }
    public String getStatusPagamento() { return statusPagamento; }
    public void setStatusPagamento(String statusPagamento) { this.statusPagamento = statusPagamento; }
    public Timestamp getDataPagamento() { return dataPagamento; }
    public void setDataPagamento(Timestamp dataPagamento) { this.dataPagamento = dataPagamento; }
    public String getTransacaoGatewayId() { return transacaoGatewayId; }
    public void setTransacaoGatewayId(String transacaoGatewayId) { this.transacaoGatewayId = transacaoGatewayId; }
}