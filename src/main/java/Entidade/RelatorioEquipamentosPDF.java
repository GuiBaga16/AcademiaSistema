package Entidades;

import Entidades.dao.EquipamentoDAO;
import Entidades.dao.EquipamentoDAOjdbc;
import Entidade.Equipamento;

import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Element;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfWriter;

import java.io.FileOutputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class RelatorioEquipamentosPDF {

    public void gerarRelatorio(String caminhoArquivo) throws Exception {

        EquipamentoDAO dao = new EquipamentoDAOjdbc();
        ArrayList<Equipamento> equipamentos = dao.recuperaTodos();

        Document documento = new Document();

        try {
            PdfWriter.getInstance(documento, new FileOutputStream(caminhoArquivo));
            documento.open();

            Font titulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
            Font normal = FontFactory.getFont(FontFactory.HELVETICA, 10);
            Font cabecalho = FontFactory.getFont(
                    FontFactory.HELVETICA_BOLD, 10, java.awt.Color.WHITE);

            Paragraph nomeSistema = new Paragraph("ACADEMIA DO BAGA", titulo);
            nomeSistema.setAlignment(Element.ALIGN_CENTER);
            documento.add(nomeSistema);

            Paragraph subtitulo = new Paragraph("RELATORIO DE EQUIPAMENTOS", normal);
            subtitulo.setAlignment(Element.ALIGN_CENTER);
            documento.add(subtitulo);

            documento.add(new Paragraph(" "));

            String dataAtual = LocalDate.now().format(
                    DateTimeFormatter.ofPattern("dd/MM/yyyy"));

            documento.add(new Paragraph("Data de emissao: " + dataAtual, normal));
            documento.add(new Paragraph("Total de equipamentos: " + equipamentos.size(), normal));
            documento.add(new Paragraph(" "));

            PdfPTable tabela = new PdfPTable(6);
            tabela.setWidthPercentage(100);
            tabela.setWidths(new float[]{0.7f, 2f, 1.5f, 1.5f, 1f, 1.5f});

            String[] colunas = {
                "ID", "Nome", "Tipo", "Marca", "Quantidade", "Status"
            };

            for (String coluna : colunas) {
                PdfPCell celula = new PdfPCell(new Phrase(coluna, cabecalho));
                celula.setBackgroundColor(new java.awt.Color(22, 80, 55));
                celula.setPadding(7);
                tabela.addCell(celula);
            }

            for (Equipamento equipamento : equipamentos) {
                tabela.addCell(new Phrase(String.valueOf(equipamento.getId()), normal));
                tabela.addCell(new Phrase(
                        equipamento.getNome() != null ? equipamento.getNome() : "", normal));
                tabela.addCell(new Phrase(
                        equipamento.getTipo() != null ? equipamento.getTipo() : "", normal));
                tabela.addCell(new Phrase(
                        equipamento.getMarca() != null ? equipamento.getMarca() : "", normal));
                tabela.addCell(new Phrase(
                        String.valueOf(equipamento.getQuantidade()), normal));
                tabela.addCell(new Phrase(
                        equipamento.getStatusAtual() != null ? equipamento.getStatusAtual() : "", normal));
            }

            documento.add(tabela);
            documento.close();

        } catch (Exception e) {
            if (documento.isOpen()) {
                documento.close();
            }
            throw e;
        }
    }
}
