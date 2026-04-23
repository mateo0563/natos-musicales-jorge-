import java.awt.Color;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.BufferedReader;
import java.io.FileReader;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class FrmMelodia extends JFrame {

    private JButton btnAbrir;
    private JButton btnGuardar;
    private JButton btnAgregar;
    private JButton btnEditar;
    private JButton btnEliminar;
    private JButton btnReproducir;

    private JComboBox<Nota> cbNota;
    private JComboBox<Figura> cbFigura;
    private JComboBox<Integer> cbOctava;

    private JTable tabla;
    private DefaultTableModel modelo;

    
    private ListaLigadaNotas melodia = new ListaLigadaNotas();

    public FrmMelodia() {

        setTitle("Editor de Melodías");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);

        getContentPane().setBackground(Color.WHITE);

        

        btnAbrir = new JButton("Abrir");
        btnAbrir.setBounds(20, 20, 100, 50);
        add(btnAbrir);

        btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(130, 20, 100, 50);
        add(btnGuardar);

        btnAgregar = new JButton("Agregar");
        btnAgregar.setBounds(240, 20, 100, 50);
        add(btnAgregar);

        

        cbNota = new JComboBox<>(Nota.values());
        cbNota.setBounds(360, 20, 120, 50);
        add(cbNota);

        cbFigura = new JComboBox<>(Figura.values());
        cbFigura.setBounds(490, 20, 150, 50);
        add(cbFigura);

        Integer[] octavas = {1, 2, 3, 4, 5, 6, 7};

        cbOctava = new JComboBox<>(octavas);
        cbOctava.setBounds(650, 20, 100, 50);
        add(cbOctava);

        

        btnEditar = new JButton("Editar");
        btnEditar.setBounds(760, 20, 100, 50);
        add(btnEditar);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(20, 90, 120, 40);
        add(btnEliminar);

        btnReproducir = new JButton("Reproducir");
        btnReproducir.setBounds(150, 90, 120, 40);
        add(btnReproducir);

        modelo = new DefaultTableModel();
        modelo.addColumn("Nota");
        modelo.addColumn("Figura");
        modelo.addColumn("Octava");

        tabla = new JTable(modelo);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(20, 150, 840, 370);
        add(scroll);

        

        btnAgregar.addActionListener(e -> agregarNota());

        btnEliminar.addActionListener(e -> eliminarNota());

        btnEditar.addActionListener(e -> editarNota());

        
        btnGuardar.addActionListener(e -> guardarMelodiaJSON());

        
        btnAbrir.addActionListener(e -> cargarMelodiaJSON());

        
        btnReproducir.addActionListener(e -> {
            melodia.reproducirMelodia();
            System.out.println("Reproduciendo melodía...");
        });
    }

    

    private void agregarNota() {

        Nota nota = (Nota) cbNota.getSelectedItem();
        Figura figura = (Figura) cbFigura.getSelectedItem();
        Integer octava = (Integer) cbOctava.getSelectedItem();

        NotaMusical nuevaNota = new NotaMusical(nota, figura, octava);

    
        melodia.agregar(nuevaNota);

        
        modelo.addRow(new Object[]{
                nota,
                figura,
                octava
        });

        System.out.println("Nota agregada correctamente");
    }

    

    private void eliminarNota() {

        int fila = tabla.getSelectedRow();

        if (fila >= 0) {
            modelo.removeRow(fila);
            System.out.println("Nota eliminada");
        }
    }


    private void editarNota() {

        int fila = tabla.getSelectedRow();

        if (fila >= 0) {

            Nota nota = (Nota) cbNota.getSelectedItem();
            Figura figura = (Figura) cbFigura.getSelectedItem();
            Integer octava = (Integer) cbOctava.getSelectedItem();

            modelo.setValueAt(nota, fila, 0);
            modelo.setValueAt(figura, fila, 1);
            modelo.setValueAt(octava, fila, 2);

            System.out.println("Nota modificada");
        }
    }

   

    private void guardarMelodiaJSON() {

        try {
            FileWriter archivo = new FileWriter("melodia.json");
            PrintWriter escritor = new PrintWriter(archivo);

            escritor.println("[");

            for (int i = 0; i < modelo.getRowCount(); i++) {

                String nota = modelo.getValueAt(i, 0).toString();
                String figura = modelo.getValueAt(i, 1).toString();
                String octava = modelo.getValueAt(i, 2).toString();

                escritor.println("  {");
                escritor.println("    \"nota\": \"" + nota + "\",");
                escritor.println("    \"figura\": \"" + figura + "\",");
                escritor.println("    \"octava\": " + octava);
                escritor.print("  }");

                if (i < modelo.getRowCount() - 1) {
                    escritor.println(",");
                } else {
                    escritor.println();
                }
            }

            escritor.println("]");
            escritor.close();

            System.out.println("Melodía guardada en melodia.json");

        } catch (IOException e) {
            System.out.println("Error al guardar JSON");
        }
    }

    

    private void cargarMelodiaJSON() {

        try {
            BufferedReader lector = new BufferedReader(new FileReader("melodia.json"));

            String linea;
            String nota = "";
            String figura = "";
            int octava = 0;

            
            modelo.setRowCount(0);

            
            melodia = new ListaLigadaNotas();

            while ((linea = lector.readLine()) != null) {

                linea = linea.trim();

                if (linea.contains("\"nota\"")) {
                    nota = linea.split("\"")[3];
                }

                if (linea.contains("\"figura\"")) {
                    figura = linea.split("\"")[3];
                }

                if (linea.contains("\"octava\"")) {
                    String numero = linea.replaceAll("[^0-9]", "");
                    octava = Integer.parseInt(numero);

                    Nota notaEnum = Nota.valueOf(nota);
                    Figura figuraEnum = Figura.valueOf(figura);

                    NotaMusical nuevaNota =
                            new NotaMusical(notaEnum, figuraEnum, octava);

                    
                    melodia.agregar(nuevaNota);

                    
                    modelo.addRow(new Object[]{
                            notaEnum,
                            figuraEnum,
                            octava
                    });
                }
            }

            lector.close();

            System.out.println("Melodía cargada desde melodia.json");

        } catch (Exception e) {
            System.out.println("Error al cargar JSON");
        }
    }
}