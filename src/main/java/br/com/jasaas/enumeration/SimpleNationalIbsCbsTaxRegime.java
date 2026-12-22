package br.com.jasaas.enumeration;

/**
 * Forma de tributação do IBS e da CBS. Só pode ser enviada para {@link SimpleNationalType#ME_EPP} e
 * {@link SimpleNationalType#PENDING}.
 *
 * @see <a href="https://docs.asaas.com/docs/configurar-informacoes-fiscais">Configurar informações fiscais</a>
 */
public enum SimpleNationalIbsCbsTaxRegime {
    /** IBS e CBS pelo Simples Nacional. */
    IBS_CBS_SIMPLE_NATIONAL,
    /** CBS pelo Simples Nacional e IBS pelo regime regular. */
    CBS_SIMPLE_NATIONAL_IBS_REGULAR,
    /** IBS e CBS pelo regime regular. */
    IBS_CBS_REGULAR
}
