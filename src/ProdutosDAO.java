/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Adm
 */

import java.sql.PreparedStatement;
import java.sql.Connection;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.util.ArrayList;


public class ProdutosDAO {
    
    Connection conn;
    PreparedStatement prep;
    ResultSet resultset;
    ArrayList<ProdutosDTO> listagem = new ArrayList<>();
    
    public void cadastrarProduto (ProdutosDTO produto){
        
        
        //conn = new conectaDAO().connectDB();
        
        
    }
    
    public ArrayList<ProdutosDTO> listarProdutos(){
        
        return listagem;
    }
    
    public void venderProduto(int id){
    try {
        java.sql.Connection conn = Conexao.getConnection();
        String sql = "UPDATE produtos SET status = 'Vendido' WHERE id = ?";
        java.sql.PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        ps.execute();
    } catch (Exception e) {
        javax.swing.JOptionPane.showMessageDialog(null, "Erro ao vender produto");
    }
}
    public ArrayList<ProdutosDTO> listarProdutosVendidos(){
    ArrayList<ProdutosDTO> lista = new ArrayList<>();

    try {
        java.sql.Connection conn = Conexao.getConnection();
        String sql = "SELECT * FROM produtos WHERE status = 'Vendido'";
        java.sql.PreparedStatement ps = conn.prepareStatement(sql);
        java.sql.ResultSet rs = ps.executeQuery();

        while(rs.next()){
            ProdutosDTO p = new ProdutosDTO();
            p.setId(rs.getInt("id"));
            p.setNome(rs.getString("nome"));
            p.setValor(rs.getInt("valor"));
            p.setStatus(rs.getString("status"));
            lista.add(p);
        }

    } catch (Exception e) {}

    return lista;
}
    
        
}

