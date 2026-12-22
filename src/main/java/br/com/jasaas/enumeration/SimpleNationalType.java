package br.com.jasaas.enumeration;

/**
 * Situação da empresa no Simples Nacional.
 *
 * @see <a href="https://docs.asaas.com/docs/configurar-informacoes-fiscais">Configurar informações fiscais</a>
 */
public enum SimpleNationalType {
    /** Não optante pelo Simples Nacional. */
    NOT_OPTANT,
    /** Microempreendedor individual. */
    MEI,
    /** Microempresa ou empresa de pequeno porte. */
    ME_EPP,
    /** Opção pendente. Em geral, aceita pelo Asaas somente a partir de 01/01/2027 (data prevista). */
    PENDING
}
