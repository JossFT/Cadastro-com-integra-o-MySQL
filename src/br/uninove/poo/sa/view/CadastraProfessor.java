package br.uninove.poo.sa.view;

import br.uninove.poo.sa.dao.ProfessorDAO;
import br.uninove.poo.sa.negocio.Professor;
import br.uninove.poo.sa.negocio.Endereco;
import java.sql.SQLException;
import java.awt.Component;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;


public class CadastraProfessor extends javax.swing.JFrame {

    private javax.swing.JTextField jTxtDtContratacao;

    public CadastraProfessor() {
        jTxtDataContratacao = new javax.swing.JTextField();

        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLbNome = new javax.swing.JLabel();
        jTxtNome = new javax.swing.JTextField();
        JLabel jLbMatricula = new javax.swing.JLabel();
        jTxtMatricula = new javax.swing.JTextField();
        jLbCPF = new javax.swing.JLabel();
        jTxtCPF = new javax.swing.JTextField();
        jLbRG = new javax.swing.JLabel();
        jTxtRG = new javax.swing.JTextField();
        Component jLbDtContratacao = new javax.swing.JLabel();
        JTextField jTxtDataContratacao = new javax.swing.JTextField();
        jPnEndereco = new javax.swing.JPanel();
        jLbTituloPnEndereco = new javax.swing.JLabel();
        jLbLogradouro = new javax.swing.JLabel();
        jLbBairro = new javax.swing.JLabel();
        jTxtLogradouro = new javax.swing.JTextField();
        jLbNum = new javax.swing.JLabel();
        jTxtNumero = new javax.swing.JTextField();
        jTxtBairro = new javax.swing.JTextField();
        jLbCidade = new javax.swing.JLabel();
        jTxtCidade = new javax.swing.JTextField();
        jLbEstado = new javax.swing.JLabel();
        jTxtEstado = new javax.swing.JTextField();
        jLbComplemento = new javax.swing.JLabel();
        jTxtComplemento = new javax.swing.JTextField();
        jLBCEP = new javax.swing.JLabel();
        jTxtCEP = new javax.swing.JTextField();
        jBtCadastrar = new javax.swing.JButton();
        jBtLimparCampos = new javax.swing.JButton();
        jLbSalario = new javax.swing.JLabel();
        jTxtSalario = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Cadastro de Professor");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        jLbNome.setText("Nome:");

        jLbMatricula.setText("Matrícula:");

        jLbCPF.setText("CPF:");

        jLbRG.setText("RG:");

        ((JLabel) jLbDtContratacao).setText("Dt. Contratação:");

        jPnEndereco.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jLbTituloPnEndereco.setText("Endereço do Professor:");
        jLbTituloPnEndereco.setToolTipText("");

        jLbLogradouro.setText("Logradouro:");

        jLbBairro.setText("Bairro:");

        jLbNum.setText("Nº: ");

        jLbCidade.setText("Cidade:");

        jLbEstado.setText("Estado:");

        jLbComplemento.setText("Complemento:");

        jLBCEP.setText("CEP: ");

        javax.swing.GroupLayout jPnEnderecoLayout = new javax.swing.GroupLayout(jPnEndereco);
        jPnEndereco.setLayout(jPnEnderecoLayout);
        jPnEnderecoLayout.setHorizontalGroup(
            jPnEnderecoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPnEnderecoLayout.createSequentialGroup()
                .addComponent(jLbTituloPnEndereco)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPnEnderecoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPnEnderecoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLbBairro)
                    .addComponent(jLbLogradouro)
                    .addComponent(jLbCidade)
                    .addComponent(jLBCEP))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPnEnderecoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPnEnderecoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(jPnEnderecoLayout.createSequentialGroup()
                            .addComponent(jTxtLogradouro, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(jLbNum)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(jTxtNumero, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPnEnderecoLayout.createSequentialGroup()
                            .addGroup(jPnEnderecoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(jTxtCidade, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 180, Short.MAX_VALUE)
                                .addComponent(jTxtBairro, javax.swing.GroupLayout.Alignment.LEADING))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addGroup(jPnEnderecoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(jPnEnderecoLayout.createSequentialGroup()
                                    .addComponent(jLbEstado)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(jTxtEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPnEnderecoLayout.createSequentialGroup()
                                    .addComponent(jLbComplemento)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(jTxtComplemento)))))
                    .addComponent(jTxtCEP, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(95, Short.MAX_VALUE))
        );
        jPnEnderecoLayout.setVerticalGroup(
            jPnEnderecoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPnEnderecoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLbTituloPnEndereco)
                .addGap(18, 18, 18)
                .addGroup(jPnEnderecoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLbLogradouro)
                    .addComponent(jTxtLogradouro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLbNum)
                    .addComponent(jTxtNumero, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPnEnderecoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLbBairro)
                    .addComponent(jTxtBairro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLbComplemento)
                    .addComponent(jTxtComplemento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPnEnderecoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLbCidade)
                    .addComponent(jTxtCidade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLbEstado)
                    .addComponent(jTxtEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPnEnderecoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLBCEP)
                    .addComponent(jTxtCEP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jBtCadastrar.setText("Cadastrar");
        jBtCadastrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtCadastrarActionPerformed(evt);
            }
        });

        jBtLimparCampos.setText("Limpar todos os campos");
        jBtLimparCampos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtLimparCamposActionPerformed(evt);
            }
        });

        jLbSalario.setText("Salário: ");
        jLbSalario.setToolTipText("");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        
        // CORREÇÃO: Removido o (null) e iniciado o grupo corretamente
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLbDtContratacao)
                    .addComponent(jLbRG)
                    .addComponent(jLbCPF)
                    .addComponent(jLbMatricula)
                    .addComponent(jLbNome))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jTxtMatricula, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(jTxtRG, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
                        .addComponent(jTxtCPF, javax.swing.GroupLayout.Alignment.LEADING))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jTxtDataContratacao, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLbSalario)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTxtSalario, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jTxtNome, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(40, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPnEndereco, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jBtLimparCampos)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jBtCadastrar)))
                .addContainerGap())
        );

        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLbMatricula)
                    .addComponent(jTxtMatricula, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLbNome)
                    .addComponent(jTxtNome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLbCPF)
                    .addComponent(jTxtCPF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLbRG)
                    .addComponent(jTxtRG, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLbDtContratacao)
                    .addComponent(jTxtDataContratacao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLbSalario)
                    .addComponent(jTxtSalario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jPnEndereco, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jBtCadastrar)
                    .addComponent(jBtLimparCampos))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jBtCadastrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtCadastrarActionPerformed
        Professor p = new Professor();

        try{
            p.setNome(jTxtNome.getText());
            p.setCpf(jTxtCPF.getText());
            p.setRg(jTxtRG.getText());
            p.setDtContratacao(jTxtDataContratacao.getText());
            p.setSalario(Float.parseFloat(jTxtSalario.getText()));
            p.setMatricula(Float.parseFloat(jTxtMatricula.getText()));

            Endereco e = new Endereco();
            e.setBairro(jTxtBairro.getText());
            long cep = Long.parseLong(jTxtCEP.getText());
            e.setCep(cep);
            e.setCidade(jTxtCidade.getText());
            e.setComplemento(jTxtComplemento.getText());
            e.setEstado(jTxtEstado.getText());
            e.setLogradouro(jTxtLogradouro.getText());
            e.setNumero(Integer.parseInt(jTxtNumero.getText()));
            e.setPais("Brasil");
            
            p.setEndereco(e);
            p.setSalario(Float.parseFloat(jTxtSalario.getText()));
            p.setDtContratacao(jTxtDataContratacao.getText());
            p.setMatricula(Float.parseFloat(jTxtMatricula.getText()));
            // Localize onde você coleta os dados e garanta que esta linha existe:
            String data = jTxtDataContratacao.getText(); 
            p.setDtContratacao(data); // "p" é o seu objeto Professor
            
            try {
        // Instancia o DAO de Professor
        ProfessorDAO dao = new ProfessorDAO();
        
        // Envia o objeto 'p' (que você preencheu acima) para o MySQL
        dao.cadastrar(p);
        
        JOptionPane.showMessageDialog(this, "Professor cadastrado com sucesso no banco de dados!");
        
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this, "Erro ao salvar no MySQL: " + ex.getMessage());
    }
           
        }catch(Exception ex){
            System.out.println(ex.getMessage());
        }
        finally{
            //Aqui precisa fazer algo com o professor (p), ex, grava-lo no BD
            JOptionPane.showMessageDialog(this, "Professor criado com sucesso!",
                    "Professor criado", JOptionPane.INFORMATION_MESSAGE);
            
        }
        
    }//GEN-LAST:event_jBtCadastrarActionPerformed

    private void jBtLimparCamposActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtLimparCamposActionPerformed
        int opc = JOptionPane.showConfirmDialog(this, "Você quer mesmo limpar?", "Limpar",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

        if (opc == 0) {
            jTxtBairro.setText("");
            jTxtCEP.setText("");
            jTxtCPF.setText("");
            jTxtCidade.setText("");
            jTxtComplemento.setText("");
            jTxtDataContratacao.setText("");
            jTxtEstado.setText("");
            jTxtLogradouro.setText("");
            jTxtNome.setText("");
            jTxtNumero.setText("");
            jTxtMatricula.setText("");
            jTxtRG.setText("");
        }
    }//GEN-LAST:event_jBtLimparCamposActionPerformed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
    }//GEN-LAST:event_formWindowOpened

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(CadastraProfessor.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(CadastraProfessor.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(CadastraProfessor.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(CadastraProfessor.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new CadastraProfessor().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jBtCadastrar;
    private javax.swing.JButton jBtLimparCampos;
    private javax.swing.JLabel jLBCEP;
    private javax.swing.JLabel jLbBairro;
    private javax.swing.JLabel jLbCPF;
    private javax.swing.JLabel jLbCidade;
    private javax.swing.JLabel jLbComplemento;
    private javax.swing.JLabel jLbEstado;
    private javax.swing.JLabel jLbLogradouro;
    private javax.swing.JLabel jLbNome;
    private javax.swing.JLabel jLbSalario;
    private javax.swing.JLabel jLbNum;
    private javax.swing.JLabel jLbRG;
    private javax.swing.JLabel jLbTituloPnEndereco;
    private javax.swing.JPanel jPnEndereco;
    private javax.swing.JTextField jTxtBairro;
    private javax.swing.JTextField jTxtCEP;
    private javax.swing.JTextField jTxtCPF;
    private javax.swing.JTextField jTxtCidade;
    private javax.swing.JTextField jTxtComplemento;
    private javax.swing.JTextField jTxtDataContratacao;
    private javax.swing.JTextField jTxtEstado;
    private javax.swing.JTextField jTxtLogradouro;
    private javax.swing.JTextField jTxtNome;
    private javax.swing.JTextField jTxtSalario;
    private javax.swing.JTextField jTxtNumero;
    private javax.swing.JTextField jTxtMatricula;
    private javax.swing.JTextField jTxtRG;
    // End of variables declaration//GEN-END:variables
}