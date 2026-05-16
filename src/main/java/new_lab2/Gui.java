/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package new_lab2;

import MissionReport.FullMissionReport;
import MissionReport.MissionReport;
import new_lab2.Handlers.JsonFileHandler;
import new_lab2.Handlers.XmlFileHandler;
import new_lab2.Handlers.BaseFileHandler;
import new_lab2.Handlers.TxtFileHandler;
import new_lab2.MissionObjects.Mission;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import javax.swing.*;
import javax.swing.event.TreeSelectionEvent;
import javax.swing.event.TreeSelectionListener;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreeSelectionModel;
import new_lab2.Handlers.PlainFileHandler;
import new_lab2.Handlers.YamlFileHandler;

/**
 *
 * @author Ирина
 */
public class Gui extends JFrame{
    private final JTree jtree;
    private final DefaultMutableTreeNode missionsRoot;
    private DefaultTreeModel treeModel;
    private final JScrollPane treeScrollPane;
    private final JScrollPane detailsScrollPane;
    private final JTextArea detailsArea;
    private final JButton importButton;
    private final JButton clearButton;
    private final JButton closeButton;
    
    private final Map<String, DefaultMutableTreeNode> missionNodes = new HashMap<>();
    private final Map<String, Mission> missionsMap = new HashMap<>();
    private final MissionReport report = new FullMissionReport();
    
    public Gui() {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setSize(1000, 700);
        this.setTitle("Анализатор миссий магов - Токийский магический колледж");
        this.setLayout(new BorderLayout());
        
        this.missionsRoot = new DefaultMutableTreeNode("Миссии");
        this.treeModel = new DefaultTreeModel(missionsRoot);
        this.jtree = new JTree(this.treeModel);
        this.jtree.getSelectionModel().setSelectionMode(TreeSelectionModel.SINGLE_TREE_SELECTION);
        this.treeScrollPane = new JScrollPane(this.jtree);
        this.treeScrollPane.setPreferredSize(new Dimension(350, 0));
        
        this.detailsArea = new JTextArea();
        this.detailsArea.setEditable(false);
        this.detailsArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        this.detailsScrollPane = new JScrollPane(this.detailsArea);
        
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, 
                                               this.treeScrollPane, 
                                               this.detailsScrollPane);
        splitPane.setDividerLocation(350);
        this.add(splitPane, BorderLayout.CENTER);
        
        this.importButton = new JButton("Импортировать миссию");
        this.clearButton = new JButton("Очистить все");
        this.closeButton = new JButton("Выход");
        
        JPanel panel = new JPanel(new FlowLayout());
        panel.add(this.importButton);
        panel.add(this.clearButton);
        panel.add(this.closeButton);
        this.add(panel, BorderLayout.SOUTH);
        
        this.jtree.addTreeSelectionListener(new TreeSelectionListener() {
            @Override
            public void valueChanged(TreeSelectionEvent e) {
                DefaultMutableTreeNode selectedNode = (DefaultMutableTreeNode) jtree.getLastSelectedPathComponent();
                if (selectedNode != null && selectedNode.getParent() == missionsRoot) {
                
                    String missionId = selectedNode.getUserObject().toString();
                    Mission mission = missionsMap.get(missionId);
                    if (mission != null) {
                        displayMissionReport(mission);
                    }
                } else {
                    detailsArea.setText("Выберите миссию для просмотра деталей");
                }
            }
        });
        
        this.closeButton.addActionListener((ActionEvent e) -> {
            System.exit(0);
        });
        
        this.clearButton.addActionListener((ActionEvent e) -> {
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Вы уверены, что хотите очистить все загруженные миссии?",
                    "Подтверждение очистки",
                    JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                missionsRoot.removeAllChildren();
                missionNodes.clear();
                missionsMap.clear();
                treeModel.reload(missionsRoot);
                detailsArea.setText("");
                JOptionPane.showMessageDialog(this,
                        "Все миссии удалены",
                        "Очистка выполнена",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });
        
        this.importButton.addActionListener((var e) -> {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Выберите файл миссии");
            int returnValue = fileChooser.showOpenDialog(this);

            if (returnValue == JFileChooser.APPROVE_OPTION) {
                File selectedFile = fileChooser.getSelectedFile();
                String filePath = selectedFile.getPath();

                try {
                    BaseFileHandler jsonHandler = (BaseFileHandler) new JsonFileHandler()
                            .setNext(new XmlFileHandler()
                            .setNext(new TxtFileHandler()
                            .setNext(new YamlFileHandler()
                            .setNext(new PlainFileHandler()))));

                    Mission mission = jsonHandler.handleFile(filePath);

                    if (mission != null && mission.getMissionId() != null) {
                        addOrUpdateMission(mission);
                    } else {
                        JOptionPane.showMessageDialog(this,
                                "Не удалось загрузить миссию из файла",
                                "Предупреждение",
                                JOptionPane.WARNING_MESSAGE);
                    }

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this,
                            "Ошибка при чтении файла:\n" + ex.getMessage(),
                            "Ошибка файла",
                            JOptionPane.ERROR_MESSAGE);
                    ex.printStackTrace();
                }
            }
        });
    }

    private void addOrUpdateMission(Mission mission) {
        if (mission == null || mission.getMissionId() == null) {
            return;
        }

        String missionId = mission.getMissionId();

        missionsMap.put(missionId, mission);

        if (!missionNodes.containsKey(missionId)) {
            DefaultMutableTreeNode missionNode = new DefaultMutableTreeNode(missionId);
            missionsRoot.add(missionNode);
            missionNodes.put(missionId, missionNode);
            JOptionPane.showMessageDialog(this,
                    "Добавлена новая миссия: " + missionId,
                    "Миссия добавлена",
                    JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this,
                    "Миссия " + missionId + " обновлена",
                    "Миссия обновлена",
                    JOptionPane.INFORMATION_MESSAGE);
        }

        DefaultMutableTreeNode selectedNode = (DefaultMutableTreeNode) jtree.getLastSelectedPathComponent();
        if (selectedNode != null && selectedNode.getUserObject().toString().equals(missionId)) {
            displayMissionReport(mission);
        }

        treeModel.reload(missionsRoot);
        jtree.expandRow(0);
    }
    
    private void displayMissionReport(Mission mission) {
        if (mission == null) {
            detailsArea.setText("Ошибка: миссия не найдена");
            return;
        }
        
        String reportText = report.generate(mission);
        detailsArea.setText(reportText);
        detailsArea.setCaretPosition(0);
    }
    
}
