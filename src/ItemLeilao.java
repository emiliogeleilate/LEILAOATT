import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;

public class ItemLeilao {

    private int idItem;
    private Leilao leilao;
    private String descricaoItem;
    private Double lanceMinimoItem;
    private Boolean itemArrematado;
    private Lance lanceArrematante;

    public ItemLeilao() {
    }

    public ItemLeilao(int idItem, Leilao leilao, String descricaoItem,
                      Double lanceMinimoItem, Boolean itemArrematado, Lance lanceArrematante) {
        this.idItem = idItem;
        this.leilao = leilao;
        this.descricaoItem = descricaoItem;
        this.lanceMinimoItem = lanceMinimoItem;
        this.itemArrematado = itemArrematado;
        this.lanceArrematante = lanceArrematante;
    }

    public int getIdItem() { return idItem; }
    public void setIdItem(int idItem) { this.idItem = idItem; }

    public Leilao getLeilao() { return leilao; }
    public void setLeilao(Leilao leilao) { this.leilao = leilao; }

    public String getDescricaoItem() { return descricaoItem; }
    public void setDescricaoItem(String descricaoItem) { this.descricaoItem = descricaoItem; }

    public Double getLanceMinimoItem() { return lanceMinimoItem; }
    public void setLanceMinimoItem(Double lanceMinimoItem) { this.lanceMinimoItem = lanceMinimoItem; }

    public Boolean getItemArrematado() { return itemArrematado; }
    public void setItemArrematado(Boolean itemArrematado) { this.itemArrematado = itemArrematado; }

    public Lance getLanceArrematante() { return lanceArrematante; }
    public void setLanceArrematante(Lance lanceArrematante) { this.lanceArrematante = lanceArrematante; }



    public void arrematarItem(Lance lance) {
        this.itemArrematado = true;
        
        this.lanceArrematante = lance;
        atualizarArquivo();
    }

    public Boolean registrarItem() {
        try {
            FileWriter fw = new FileWriter("itens_leilao.txt", true);
            BufferedWriter bw = new BufferedWriter(fw);

            int idLeilaoVinculado = (this.leilao != null) ? this.leilao.getIdLeilao() : 0;
            
            int idLanceVencedor = (this.lanceArrematante != null) ? this.lanceArrematante.getIdLance() : 0;

            String linha = this.idItem + ";" +
                           idLeilaoVinculado + ";" +
                           this.descricaoItem + ";" +
                           this.lanceMinimoItem + ";" +
                           this.itemArrematado + ";" +
                           idLanceVencedor;

            bw.write(linha);
            bw.newLine();
            bw.close();
            return true;

        } catch (Exception e) {
            System.out.println("Erro ao registrar item: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<ItemLeilao> listarItens() {
        ArrayList<ItemLeilao> lista = new ArrayList<>();
        try {
            FileReader fr = new FileReader("itens_leilao.txt");
            BufferedReader br = new BufferedReader(fr);
            String linha;

            while ((linha = br.readLine()) != null) {
                if (linha.trim().isEmpty()) continue;

                String[] dados = linha.split(";");
                ItemLeilao item = new ItemLeilao();

                item.setIdItem(Integer.parseInt(dados[0]));

                Leilao l = new Leilao();
                l.setIdLeilao(Integer.parseInt(dados[1]));
                item.setLeilao(l);

                item.setDescricaoItem(dados[2]);
                item.setLanceMinimoItem(Double.parseDouble(dados[3]));
                item.setItemArrematado(Boolean.parseBoolean(dados[4]));

                // Se o ID do lance for maior que 0, significa que tem um vencedor
                int idLanceVenc = Integer.parseInt(dados[5]);
                if (idLanceVenc > 0) {
                    Lance lanc = new Lance();
                    lanc.setIdLance(idLanceVenc);
                    item.setLanceArrematante(lanc);
                } else {
                    item.setLanceArrematante(null);
                }

                lista.add(item);
            }
            br.close();

        } catch (Exception e) {
        }
        return lista;
    }


    public ItemLeilao consultarItem() {
        ArrayList<ItemLeilao> todos = listarItens();
        for (ItemLeilao item : todos) {
            if (item.getIdItem() == this.idItem) {
                return item;
            }
        }
        return null;
    }

    private void atualizarArquivo() {
        ArrayList<ItemLeilao> todos = listarItens();
        
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("itens_leilao.txt", false))) {
            for (ItemLeilao item : todos) {
                
                if (item.getIdItem() == this.idItem) {
                    item.setItemArrematado(this.itemArrematado);
                    item.setLanceArrematante(this.lanceArrematante);
                }

                int idLeilao = (item.getLeilao() != null) ? item.getLeilao().getIdLeilao() : 0;
                int idLance = (item.getLanceArrematante() != null) ? item.getLanceArrematante().getIdLance() : 0;

                String linha = item.getIdItem() + ";" +
                               idLeilao + ";" +
                               item.getDescricaoItem() + ";" +
                               item.getLanceMinimoItem() + ";" +
                               item.getItemArrematado() + ";" +
                               idLance;
                
                bw.write(linha);
                bw.newLine();
            }
        } catch (Exception e) {
            System.out.println("Erro ao atualizar arquivo de itens: " + e.getMessage());
        }
    }
}
