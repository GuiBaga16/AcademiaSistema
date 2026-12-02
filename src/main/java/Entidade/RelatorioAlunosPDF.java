package Entidades;

import Entidades.dao.AlunoDAO;
import Entidades.dao.AlunoDAOjdbc;
import Entidade.Aluno;

import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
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

public class RelatorioAlunosPDF {

    public void gerarRelatorio(String caminhoArquivo) throws Exception {

        AlunoDAO dao = new AlunoDAOjdbc();
        ArrayList<Aluno> alunos = dao.recuperaTodos();

        Document documento = new Document();

        try {
            PdfWriter.getInstance(
                    documento,
                    new FileOutputStream(caminhoArquivo)
            );

            documento.open();

            Font titulo = FontFactory.getFont(
                    FontFactory.HELVETICA_BOLD, 18
            );

            Font normal = FontFactory.getFont(
                    FontFactory.HELVETICA, 10
            );

            Font cabecalho = FontFactory.getFont(
                    FontFactory.HELVETICA_BOLD, 10,
                    java.awt.Color.WHITE
            );

            Paragraph nomeSistema = new Paragraph(
                    "ACADEMIA DO BAGA", titulo
            );
            nomeSistema.setAlignment(Element.ALIGN_CENTER);
            documento.add(nomeSistema);

            Paragraph subtitulo = new Paragraph(
                    "RELATORIO DE ALUNOS CADASTRADOS", normal
            );
            subtitulo.setAlignment(Element.ALIGN_CENTER);
            documento.add(subtitulo);

            documento.add(new Paragraph(" "));

            String dataAtual = LocalDate.now().format(
                    DateTimeFormatter.ofPattern("dd/MM/yyyy")
            );

            documento.add(new Paragraph(
                    "Data de emissao: " + dataAtual, normal
            ));

            documento.add(new Paragraph(
                    "Total de alunos: " + alunos.size(), normal
            ));

            documento.add(new Paragraph(" "));

            PdfPTable tabela = new PdfPTable(5);
            tabela.setWidthPercentage(100);

            tabela.setWidths(new float[]{0.7f, 2f, 1.5f, 2f, 1.5f});

            String[] colunas = {
                "ID", "Nome", "Documento", "Email", "Telefone"
            };

            for (String coluna : colunas) {
                PdfPCell celula = new PdfPCell(
                        new Phrase(coluna, cabecalho)
                );

                celula.setBackgroundColor(
                        new java.awt.Color(22, 80, 55)
                );

                celula.setPadding(7);
                tabela.addCell(celula);
            }

            for (Aluno aluno : alunos) {

                tabela.addCell(new Phrase(
                        String.valueOf(aluno.getId()), normal
                ));

                tabela.addCell(new Phrase(
                        aluno.getNome() != null ? aluno.getNome() : "", normal
                ));

                tabela.addCell(new Phrase(
                        aluno.getDocumento() != null ? aluno.getDocumento() : "", normal
                ));

                tabela.addCell(new Phrase(
                        aluno.getEmail() != null ? aluno.getEmail() : "", normal
                ));

                tabela.addCell(new Phrase(
                        aluno.getTelefone() != null ? aluno.getTelefone() : "", normal
                ));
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
