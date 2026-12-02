/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Telas;

import com.formdev.flatlaf.extras.FlatSVGIcon;

/**
 *
 * @author GuiBaga
 */
public class TelaPrincipal extends javax.swing.JFrame {

    private javax.swing.JButton botaoSelecionado = null;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TelaPrincipal.class.getName());

    public TelaPrincipal() {
        initComponents();
        configurarLayout();
        limitarMovimentoTelas();
        configurarIcones();
        configurarBordas();
        setExtendedState(javax.swing.JFrame.MAXIMIZED_BOTH);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jSpinner1 = new javax.swing.JSpinner();
        pnlPrincipal = new javax.swing.JDesktopPane();
        pnlTopo = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        pnlMenu = new javax.swing.JPanel();
        btnAlunos = new javax.swing.JButton();
        btnExercicios = new javax.swing.JButton();
        btnEquipamentos = new javax.swing.JButton();
        btnTreinos = new javax.swing.JButton();
        btnTipoTreino = new javax.swing.JButton();
        btnTreinoExercicios = new javax.swing.JButton();
        btnAlunosTreino = new javax.swing.JButton();
        btnConfiguracao = new javax.swing.JButton();
        btnRelatorios = new javax.swing.JButton();
        jMenuBar1 = new javax.swing.JMenuBar();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pnlPrincipal.setBackground(new java.awt.Color(17, 17, 17));

        javax.swing.GroupLayout pnlPrincipalLayout = new javax.swing.GroupLayout(pnlPrincipal);
        pnlPrincipal.setLayout(pnlPrincipalLayout);
        pnlPrincipalLayout.setHorizontalGroup(
            pnlPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 652, Short.MAX_VALUE)
        );
        pnlPrincipalLayout.setVerticalGroup(
            pnlPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 628, Short.MAX_VALUE)
        );

        pnlTopo.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setText("ACADEMIA DO BAGA");
        pnlTopo.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, -1, 34));

        pnlMenu.setBackground(new java.awt.Color(51, 51, 51));
        pnlMenu.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        btnAlunos.setBackground(new java.awt.Color(23, 23, 23));
        btnAlunos.setText("Alunos");
        btnAlunos.setBorder(null);
        btnAlunos.setBorderPainted(false);
        btnAlunos.setContentAreaFilled(false);
        btnAlunos.setFocusPainted(false);
        btnAlunos.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnAlunos.addActionListener(this::btnAlunosActionPerformed);

        btnExercicios.setBackground(new java.awt.Color(23, 23, 23));
        btnExercicios.setText("Exercícios");
        btnExercicios.setBorder(null);
        btnExercicios.setBorderPainted(false);
        btnExercicios.setContentAreaFilled(false);
        btnExercicios.setFocusPainted(false);
        btnExercicios.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnExercicios.addActionListener(this::btnExerciciosActionPerformed);

        btnEquipamentos.setBackground(new java.awt.Color(23, 23, 23));
        btnEquipamentos.setText("Equipamentos");
        btnEquipamentos.setBorder(null);
        btnEquipamentos.setBorderPainted(false);
        btnEquipamentos.setContentAreaFilled(false);
        btnEquipamentos.setFocusPainted(false);
        btnEquipamentos.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnEquipamentos.addActionListener(this::btnEquipamentosActionPerformed);

        btnTreinos.setBackground(new java.awt.Color(23, 23, 23));
        btnTreinos.setText("Treinos");
        btnTreinos.setBorder(null);
        btnTreinos.setBorderPainted(false);
        btnTreinos.setContentAreaFilled(false);
        btnTreinos.setFocusPainted(false);
        btnTreinos.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnTreinos.addActionListener(this::btnTreinosActionPerformed);

        btnTipoTreino.setBackground(new java.awt.Color(23, 23, 23));
        btnTipoTreino.setText("Tipos de treino");
        btnTipoTreino.setBorder(null);
        btnTipoTreino.setBorderPainted(false);
        btnTipoTreino.setContentAreaFilled(false);
        btnTipoTreino.setFocusPainted(false);
        btnTipoTreino.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnTipoTreino.addActionListener(this::btnTipoTreinoActionPerformed);

        btnTreinoExercicios.setBackground(new java.awt.Color(23, 23, 23));
        btnTreinoExercicios.setText("Exercícios do treino");
        btnTreinoExercicios.setBorder(null);
        btnTreinoExercicios.setBorderPainted(false);
        btnTreinoExercicios.setContentAreaFilled(false);
        btnTreinoExercicios.setFocusPainted(false);
        btnTreinoExercicios.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnTreinoExercicios.addActionListener(this::btnTreinoExerciciosActionPerformed);

        btnAlunosTreino.setBackground(new java.awt.Color(23, 23, 23));
        btnAlunosTreino.setText("Alunos e Trreinos");
        btnAlunosTreino.setBorder(null);
        btnAlunosTreino.setBorderPainted(false);
        btnAlunosTreino.setContentAreaFilled(false);
        btnAlunosTreino.setFocusPainted(false);
        btnAlunosTreino.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnAlunosTreino.addActionListener(this::btnAlunosTreinoActionPerformed);

        btnConfiguracao.setBackground(new java.awt.Color(23, 23, 23));
        btnConfiguracao.setText("Configurações");
        btnConfiguracao.setBorder(null);
        btnConfiguracao.setBorderPainted(false);
        btnConfiguracao.setContentAreaFilled(false);
        btnConfiguracao.setFocusPainted(false);
        btnConfiguracao.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnConfiguracao.addActionListener(this::btnConfiguracaoActionPerformed);

        btnRelatorios.setBackground(new java.awt.Color(23, 23, 23));
        btnRelatorios.setText("Gerar Relatorios");
        btnRelatorios.setBorder(null);
        btnRelatorios.setBorderPainted(false);
        btnRelatorios.setContentAreaFilled(false);
        btnRelatorios.setFocusPainted(false);
        btnRelatorios.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnRelatorios.addActionListener(this::btnRelatoriosActionPerformed);

        javax.swing.GroupLayout pnlMenuLayout = new javax.swing.GroupLayout(pnlMenu);
        pnlMenu.setLayout(pnlMenuLayout);
        pnlMenuLayout.setHorizontalGroup(
            pnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMenuLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnAlunos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnEquipamentos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnExercicios, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnTreinos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnTipoTreino, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnTreinoExercicios, javax.swing.GroupLayout.DEFAULT_SIZE, 177, Short.MAX_VALUE)
                    .addComponent(btnAlunosTreino, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnConfiguracao, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnRelatorios, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        pnlMenuLayout.setVerticalGroup(
            pnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMenuLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(btnAlunos)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnEquipamentos)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnExercicios)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnTreinos)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnTipoTreino)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnTreinoExercicios)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnAlunosTreino)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnRelatorios)
                .addGap(18, 18, 18)
                .addComponent(btnConfiguracao)
                .addGap(15, 15, 15))
        );

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(pnlMenu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(pnlPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(pnlTopo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlTopo, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlMenu, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(pnlPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnConfiguracaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfiguracaoActionPerformed

    }//GEN-LAST:event_btnConfiguracaoActionPerformed

    private void btnAlunosTreinoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlunosTreinoActionPerformed
        abrirTela(new TelaAlunoTreinoInterna());
    }//GEN-LAST:event_btnAlunosTreinoActionPerformed

    private void btnTreinoExerciciosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTreinoExerciciosActionPerformed
        abrirTela(new TelaTreinoExercicioInterna());
    }//GEN-LAST:event_btnTreinoExerciciosActionPerformed

    private void btnTipoTreinoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTipoTreinoActionPerformed
        abrirTela(new TelaTipoTreinoInterna());
    }//GEN-LAST:event_btnTipoTreinoActionPerformed

    private void btnTreinosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTreinosActionPerformed
        abrirTela(new TelaTreinoInterna());
    }//GEN-LAST:event_btnTreinosActionPerformed

    private void btnEquipamentosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEquipamentosActionPerformed
        abrirTela(new TelaEquipamentoInterna());
    }//GEN-LAST:event_btnEquipamentosActionPerformed

    private void btnExerciciosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExerciciosActionPerformed
        abrirTela(new TelaExercicioInterna());
    }//GEN-LAST:event_btnExerciciosActionPerformed

    private void btnAlunosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlunosActionPerformed
        abrirTela(new TelaAlunoInterna());
    }//GEN-LAST:event_btnAlunosActionPerformed

    private void btnRelatoriosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRelatoriosActionPerformed
        abrirTela(new TelaRelatoriosInterna());
    }//GEN-LAST:event_btnRelatoriosActionPerformed

    private void configurarLayout() {

        getContentPane().removeAll();
        getContentPane().setLayout(new java.awt.BorderLayout(5, 5));
        pnlTopo.setPreferredSize(new java.awt.Dimension(0, 45));
        pnlMenu.setPreferredSize(new java.awt.Dimension(210, 0));

        getContentPane().add(pnlTopo, java.awt.BorderLayout.NORTH);
        getContentPane().add(pnlMenu, java.awt.BorderLayout.WEST);
        getContentPane().add(pnlPrincipal, java.awt.BorderLayout.CENTER);

        getContentPane().revalidate();
        getContentPane().repaint();
    }

    private void abrirTela(javax.swing.JInternalFrame tela) {
        for (javax.swing.JInternalFrame frame : pnlPrincipal.getAllFrames()) {
            if (frame.getClass().equals(tela.getClass())) {
                try {
                    frame.setSelected(true);
                    frame.toFront();
                } catch (java.beans.PropertyVetoException e) {
                    e.printStackTrace();
                }
                return;
            }
        }

        pnlPrincipal.add(tela);
        tela.setVisible(true);

        try {
            tela.setSelected(true);
        } catch (java.beans.PropertyVetoException e) {
            e.printStackTrace();
        }
    }

    private void limitarMovimentoTelas() {

        pnlPrincipal.addComponentListener(new java.awt.event.ComponentAdapter() {

            @Override
            public void componentResized(java.awt.event.ComponentEvent evt) {

                for (javax.swing.JInternalFrame tela : pnlPrincipal.getAllFrames()) {
                    limitarTela(tela);
                }
            }
        });
    }

    private void limitarTela(javax.swing.JInternalFrame tela) {

        int larguraMaxima = pnlPrincipal.getWidth() - tela.getWidth();
        int alturaMaxima = pnlPrincipal.getHeight() - tela.getHeight();

        int x = Math.max(0, Math.min(tela.getX(), larguraMaxima));
        int y = Math.max(0, Math.min(tela.getY(), alturaMaxima));

        tela.setLocation(x, y);
    }

    private void configurarBordas() {

        // Bordas arredondadas dos painéis
        pnlMenu.putClientProperty("FlatLaf.style", "arc: 20");
        pnlTopo.putClientProperty("FlatLaf.style", "arc: 20");
        pnlPrincipal.putClientProperty("FlatLaf.style", "arc: 20");

        // Bordas arredondadas dos botões
        javax.swing.JButton[] botoes = {
            btnAlunos,
            btnEquipamentos,
            btnExercicios,
            btnTreinos,
            btnTipoTreino,
            btnTreinoExercicios,
            btnAlunosTreino,
            btnConfiguracao
        };

        for (javax.swing.JButton botao : botoes) {
            botao.putClientProperty("FlatLaf.style", "arc: 12");
        }
    }

    private void configurarIcones() {

        btnAlunos.setIcon(
                new FlatSVGIcon("Icons/users-round.svg", 20, 20));

        btnEquipamentos.setIcon(
                new FlatSVGIcon("Icons/dumbbell.svg", 20, 20));

        btnExercicios.setIcon(
                new FlatSVGIcon("Icons/clipboard-list.svg", 20, 20));

        btnTreinos.setIcon(
                new FlatSVGIcon("Icons/calendar-days.svg", 20, 20));

        btnTipoTreino.setIcon(
                new FlatSVGIcon("Icons/layers-2.svg", 20, 20));

        btnTreinoExercicios.setIcon(
                new FlatSVGIcon("Icons/list-checks.svg", 20, 20));

        btnAlunosTreino.setIcon(
                new FlatSVGIcon("Icons/user-round-check.svg", 20, 20));

        btnConfiguracao.setIcon(
                new FlatSVGIcon("Icons/settings.svg", 20, 20));

        configurarAparenciaBotoes();
    }

    private void configurarAparenciaBotoes() {

        javax.swing.JButton[] botoes = {
            btnAlunos,
            btnEquipamentos,
            btnExercicios,
            btnTreinos,
            btnTipoTreino,
            btnTreinoExercicios,
            btnAlunosTreino,
            btnConfiguracao
        };

        for (javax.swing.JButton botao : botoes) {

            botao.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
            botao.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
            botao.setIconTextGap(12);

            botao.setFocusPainted(false);
            botao.setBorderPainted(false);
            botao.setContentAreaFilled(true);
            botao.setOpaque(true);

            botao.setBackground(new java.awt.Color(51, 51, 51));
            botao.setForeground(new java.awt.Color(220, 220, 220));

            botao.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

            botao.putClientProperty("JButton.buttonType", "roundRect");
            botao.putClientProperty("JButton.arc", 15);

            botao.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));

            botao.addMouseListener(new java.awt.event.MouseAdapter() {

                @Override
                public void mouseEntered(java.awt.event.MouseEvent evt) {
                    if (botao != botaoSelecionado) {
                        botao.setBackground(new java.awt.Color(65, 65, 65));
                    }
                }

                @Override
                public void mouseExited(java.awt.event.MouseEvent evt) {
                    if (botao != botaoSelecionado) {
                        botao.setBackground(new java.awt.Color(51, 51, 51));
                    }
                }
            });

            botao.addActionListener(e -> selecionarBotao(botao));
        }

        selecionarBotao(btnAlunos);
    }

    private void selecionarBotao(javax.swing.JButton botao) {

        if (botaoSelecionado != null) {
            botaoSelecionado.setBackground(new java.awt.Color(51, 51, 51));
            botaoSelecionado.setForeground(new java.awt.Color(220, 220, 220));
        }

        botaoSelecionado = botao;

        botaoSelecionado.setBackground(new java.awt.Color(22, 80, 55));
        botaoSelecionado.setForeground(java.awt.Color.WHITE);
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAlunos;
    private javax.swing.JButton btnAlunosTreino;
    private javax.swing.JButton btnConfiguracao;
    private javax.swing.JButton btnEquipamentos;
    private javax.swing.JButton btnExercicios;
    private javax.swing.JButton btnRelatorios;
    private javax.swing.JButton btnTipoTreino;
    private javax.swing.JButton btnTreinoExercicios;
    private javax.swing.JButton btnTreinos;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JSpinner jSpinner1;
    private javax.swing.JPanel pnlMenu;
    private javax.swing.JDesktopPane pnlPrincipal;
    private javax.swing.JPanel pnlTopo;
    // End of variables declaration//GEN-END:variables
}
