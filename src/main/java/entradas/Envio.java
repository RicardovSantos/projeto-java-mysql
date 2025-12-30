package entradas;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.LocalDate;

public class Envio {
    private int idEnvio;
    private int idPedido;
    private String metodoEnvio;
    private String codigoRastreio;
    private Timestamp dataEnvio;
    private BigDecimal custoFrete;
    private LocalDate previsaoEntrega;

    // Getters e Setters
    public int getIdEnvio() { return idEnvio; }
    public void setIdEnvio(int idEnvio) { this.idEnvio = idEnvio; }
    public int getIdPedido() { return idPedido; }
    public void setIdPedido(int idPedido) { this.idPedido = idPedido; }
    public String getMetodoEnvio() { return metodoEnvio; }
    public void setMetodoEnvio(String metodoEnvio) { this.metodoEnvio = metodoEnvio; }
    public String getCodigoRastreio() { return codigoRastreio; }
    public void setCodigoRastreio(String codigoRastreio) { this.codigoRastreio = codigoRastreio; }
    public Timestamp getDataEnvio() { return dataEnvio; }
    public void setDataEnvio(Timestamp dataEnvio) { this.dataEnvio = dataEnvio; }
    public BigDecimal getCustoFrete() { return custoFrete; }
    public void setCustoFrete(BigDecimal custoFrete) { this.custoFrete = custoFrete; }
    public LocalDate getPrevisaoEntrega() { return previsaoEntrega; }
    public void setPrevisaoEntrega(LocalDate previsaoEntrega) { this.previsaoEntrega = previsaoEntrega; }
}