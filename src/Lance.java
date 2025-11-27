import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public class Lance {

    private int idLance;
    private Participante participante;
    private ItemLeilao itemLeilao;
    private Double valorLance;
    private LocalDate dataLance;
    private LocalTime horaLance;

    public Lance() {
    }


    public Lance(int idLance, Participante participante, ItemLeilao itemLeilao,
Double valorLance, LocalDate dataLance, LocalTime horaLance) {
        this.idLance = idLance;
        this.participante = participante;
        this.itemLeilao = itemLeilao;
        this.valorLance = valorLance;
        this.dataLance = dataLance;
        this.horaLance = horaLance;
    }


    public int getIdLance() { return idLance; }
    public void setIdLance(int idLance) { this.idLance = idLance; }

    public Participante getParticipante() { return participante; }
    public void setParticipante(Participante participante) { this.participante = participante; }

    public ItemLeilao getItemLeilao() { return itemLeilao; }
    public void setItemLeilao(ItemLeilao itemLeilao) { this.itemLeilao = itemLeilao; }

    public Double getValorLance() { return valorLance; }
    public void setValorLance(Double valorLance) { this.valorLance = valorLance; }

    public LocalDate getDataLance() { return dataLance; }
    public void setDataLance(LocalDate dataLance) { this.dataLance = dataLance; }

    public LocalTime getHoraLance() { return horaLance; }
    public void setHoraLance(LocalTime horaLance) { this.horaLance = horaLance; }



    public boolean registrarLance() {
        try {
            FileWriter fw = new FileWriter("lances.txt", true);
            BufferedWriter bw = new BufferedWriter(fw);

            // LÓGICA IMPORTANTE:
            // No arquivo de texto, salvamos o ID do Participante e o ID do Item,
            // não o objeto inteiro. Isso cria o vínculo.
            
            int idPart = (this.participante != null) ? this.participante.getIdParticipante() : 0;
            int idItem = (this.itemLeilao != null) ? this.itemLeilao.getIdItem() : 0;

            String linha = this.idLance + ";" +
                           idPart + ";" +       // Salva o ID do participante
                           idItem + ";" +       // Salva o ID do item
                           this.valorLance + ";" +
                           this.dataLance + ";" +
                           this.horaLance;

            bw.write(linha);
            bw.newLine();
            bw.close();
            return true;

        } catch (Exception e) {
            System.out.println("Erro ao registrar lance: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<Lance> listarLances() {
        ArrayList<Lance> lista = new ArrayList<>();
        try {
            FileReader fr = new FileReader("lances.txt");
            BufferedReader br = new BufferedReader(fr);
            String linha;

            while ((linha = br.readLine()) != null) {
                if (linha.trim().isEmpty()) continue;

                String[] dados = linha.split(";");
                Lance lance = new Lance();

                // 1. ID do Lance
                lance.setIdLance(Integer.parseInt(dados[0]));

                // 2. Recuperando o Participante pelo ID
                // Como não temos banco de dados, criamos um objeto Participante 
                // e colocamos o ID que estava no arquivo nele.
                Participante p = new Participante();
                p.setIdParticipante(Integer.parseInt(dados[1]));
                lance.setParticipante(p);

                // 3. Recuperando o ItemLeilao pelo ID
                ItemLeilao i = new ItemLeilao();
                i.setIdItem(Integer.parseInt(dados[2]));
                lance.setItemLeilao(i);

                // 4. Valor, Data e Hora
                lance.setValorLance(Double.parseDouble(dados[3]));
                lance.setDataLance(LocalDate.parse(dados[4]));
                lance.setHoraLance(LocalTime.parse(dados[5]));

                lista.add(lance);
            }
            br.close();

        } catch (Exception e) {
            System.out.println("Erro ao listar lances: " + e.getMessage());
        }
        return lista;
    }
}