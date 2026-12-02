package Entidade;

import Entidades.dao.TreinoDAO;
import Entidades.dao.TreinoDAOjdbc;
import Entidade.Treino;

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

public class RelatorioTreinosPDF {

    public void gerarRelatorio(String caminhoArquivo) throws Exception {

        TreinoDAO dao = new TreinoDAOjdbc();
        ArrayList<Treino> treinos = dao.recuperaTodos();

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

            Paragraph subtitulo = new Paragraph("RELATORIO DE TREINOS", normal);
            subtitulo.setAlignment(Element.ALIGN_CENTER);
            documento.add(subtitulo);

            documento.add(new Paragraph(" "));

            String dataAtual = LocalDate.now().format(
                    DateTimeFormatter.ofPattern("dd/MM/yyyy"));

            documento.add(new Paragraph("Data de emissao: " + dataAtual, normal));
            documento.add(new Paragraph("Total de treinos: " + treinos.size(), normal));
            documento.add(new Paragraph(" "));

            PdfPTable tabela = new PdfPTable(4);
            tabela.setWidthPercentage(100);
            tabela.setWidths(new float[]{0.7f, 2f, 2f, 3f});

            String[] colunas = {
                "ID", "Nome", "Tipo de treino", "Descricao"
            };

            for (String coluna : colunas) {
                PdfPCell celula = new PdfPCell(new Phrase(coluna, cabecalho));
                celula.setBackgroundColor(new java.awt.Color(22, 80, 55));
                celula.setPadding(7);
                tabela.addCell(celula);
            }

            for (Treino treino : treinos) {

                tabela.addCell(new Phrase(
                        String.valueOf(treino.getId()), normal));

                tabela.addCell(new Phrase(
                        treino.getNome() != null ? treino.getNome() : "", normal));

                tabela.addCell(new Phrase(
                        treino.getTipoTreinoNome() != null
                        ? treino.getTipoTreinoNome() : "", normal));

                tabela.addCell(new Phrase(
                        treino.getDescricao() != null
                        ? treino.getDescricao() : "", normal));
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
