package com.mycompany.tetris.ui;

import com.mycompany.tetris.confing.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.*;
import java.util.List;
import java.util.stream.Collectors;


public class SettingsDialog extends JDialog {
    private final ConfigurationManager cfgMgr = ConfigurationManager.getInstance();
    private final ConfigData cfg = cfgMgr.getConfig();

    private final JTextField rowsField = new JTextField(5);
    private final JTextField colsField = new JTextField(5);
    private final JTextField speedField = new JTextField(5);
    private final JCheckBox rotChk = new JCheckBox("Allow Rotation");
    private final JComboBox<String> resBox;
    private List<ConfigData.Resolution> suggestedRes;

    private final DefaultListModel<String> shapeModel = new DefaultListModel<>();
    private final JList<String> shapeList = new JList<>(shapeModel);

    public SettingsDialog(Window parent) {
        super(parent, "Settings", ModalityType.APPLICATION_MODAL);
        rowsField.setText(String.valueOf(cfg.getRows()));
        colsField.setText(String.valueOf(cfg.getCols()));
        speedField.setText(String.valueOf(cfg.getSpeed()));
        rotChk.setSelected(cfg.isAllowRotation());

        suggestedRes = buildResolutionSuggestions();
        resBox = new JComboBox<>(suggestedRes.stream().map(r -> r.getWidth() + "x" + r.getHeight()).toArray(String[]::new));
        resBox.setSelectedItem(cfg.getWindow().getWidth() + "x" + cfg.getWindow().getHeight());

        cfg.getRotationMap().keySet().forEach(shapeModel::addElement);
        shapeList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        shapeList.setVisibleRowCount(8);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("General", buildGeneralPanel());
        tabs.addTab("Shapes", buildShapesPanel());
        add(tabs, BorderLayout.CENTER);

        JPanel bottom = new JPanel();
        JButton saveBtn = new JButton("Save");
        JButton cancelBtn = new JButton("Cancel");
        bottom.add(saveBtn);
        bottom.add(cancelBtn);
        add(bottom, BorderLayout.SOUTH);
        saveBtn.addActionListener(this::onSave);
        cancelBtn.addActionListener(e -> dispose());

        pack();
        setLocationRelativeTo(parent);
    }

    private JPanel buildGeneralPanel() {
        JPanel p = new JPanel(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(4, 4, 4, 4);
        g.anchor = GridBagConstraints.WEST;
        int y = 0;
        g.gridx = 0;
        g.gridy = y;
        p.add(new JLabel("Rows:"), g);
        g.gridx = 1;
        p.add(rowsField, g);
        y++;
        g.gridx = 0;
        g.gridy = y;
        p.add(new JLabel("Cols:"), g);
        g.gridx = 1;
        p.add(colsField, g);
        y++;
        g.gridx = 0;
        g.gridy = y;
        p.add(new JLabel("Speed (ms):"), g);
        g.gridx = 1;
        p.add(speedField, g);
        y++;
        g.gridx = 0;
        g.gridy = y;
        p.add(rotChk, g);
        y++;
        g.gridx = 0;
        g.gridy = y;
        p.add(new JLabel("Resolution:"), g);
        g.gridx = 1;
        p.add(resBox, g);
        return p;
    }

    private JPanel buildShapesPanel() {
        JPanel p = new JPanel(new BorderLayout(5, 5));
        p.add(new JScrollPane(shapeList), BorderLayout.CENTER);
        JPanel btns = new JPanel(new GridLayout(1, 2, 5, 5));
        JButton add = new JButton("Add");
        JButton del = new JButton("Delete");
        btns.add(add);
        btns.add(del);
        add.addActionListener(e -> onAddShape());
        del.addActionListener(e -> onDeleteShape());
        p.add(btns, BorderLayout.SOUTH);
        return p;
    }

    private List<ConfigData.Resolution> buildResolutionSuggestions() {
        Dimension scr = Toolkit.getDefaultToolkit().getScreenSize();
        int sw = scr.width;
        int sh = scr.height;
        int[] percent = {100, 75, 50};
        List<ConfigData.Resolution> list = new ArrayList<>();
        for (int p : percent) {
            list.add(new ConfigData.Resolution(sw * p / 100, sh * p / 100));
        }
        if (list.stream().noneMatch(r -> r.getWidth() == cfg.getWindow().getWidth() && r.getHeight() == cfg.getWindow().getHeight()))
            list.add(new ConfigData.Resolution(cfg.getWindow().getWidth(), cfg.getWindow().getHeight()));
        return list;
    }

    private void onSave(ActionEvent e) {
        try {
            cfg.setRows(Integer.parseInt(rowsField.getText()));
            cfg.setCols(Integer.parseInt(colsField.getText()));
            cfg.setSpeed(Integer.parseInt(speedField.getText()));
            cfg.setAllowRotation(rotChk.isSelected());
            ConfigData.Resolution chosen = suggestedRes.get(resBox.getSelectedIndex());
            cfg.getWindow().setWidth(chosen.getWidth());
            cfg.getWindow().setHeight(chosen.getHeight());
            cfg.setPresetResolutions(suggestedRes);
            cfgMgr.saveConfig();
            dispose();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numeric values!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onDeleteShape() {
        String sel = shapeList.getSelectedValue();
        if (sel == null) return;
        if (isDefault(sel)) {
            JOptionPane.showMessageDialog(this, "Cannot delete default shape", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        cfg.getRotationMap().remove(sel);
        shapeModel.removeElement(sel);
    }

    private boolean isDefault(String id) {
        return Set.of("I", "O", "T", "S", "Z", "J", "L").contains(id);
    }

    private void onAddShape() {
        AddShapeDialog d = new AddShapeDialog(this);
        d.setVisible(true);
        if (!d.isOk()) return;
        String id = d.getShapeId();
        if (id.isBlank() || cfg.getRotationMap().containsKey(id)) {
            JOptionPane.showMessageDialog(this, "Invalid or duplicate name", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        List<Point> pts = d.getPoints();
        if (pts.size() != 4) {
            JOptionPane.showMessageDialog(this, "Select exactly 4 blocks", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        normalize(pts);
        cfg.getRotationMap().put(id, rotations(pts));
        shapeModel.addElement(id);
    }

    private static class Point {
        int x, y; Point(int x, int y) {
            this.x = x; this.y = y; } }
    private void normalize(List<Point> pts) {
        int minX = pts.stream().mapToInt(p -> p.x).min().orElse(0);
        int minY = pts.stream().mapToInt(p -> p.y).min().orElse(0);
        pts.replaceAll(p -> new Point(p.x - minX, p.y - minY)); }
    private List<List<Integer>> rotations(List<Point> base) {
        List<List<Integer>> st = new ArrayList<>();
        List<Point> cur = base;
        for (int i = 0; i < 4; i++) {
            st.add(flat(cur)); cur = rot90(cur); }
        return st.stream().distinct().collect(Collectors.toList()); }
    private List<Integer> flat(List<Point> pts) {
        List<Integer> o = new ArrayList<>();
        pts.forEach(p -> { o.add(p.x); o.add(p.y); });
        return o; }
    private List<Point> rot90(List<Point> pts) {
        return pts.stream().map(p -> new Point(p.y, 3 - p.x)).collect(Collectors.toList()); }

    private class AddShapeDialog extends JDialog {
        private final JToggleButton[][] grid = new JToggleButton[4][4];
        private final JTextField nameField = new JTextField(10);
        private boolean ok = false;
        AddShapeDialog(Window owner) {
            super(owner, "New Shape", ModalityType.APPLICATION_MODAL);
            setLayout(new BorderLayout(5, 5));
            JPanel g = new JPanel(new GridLayout(4, 4, 2, 2));
            for (int y = 0; y < 4; y++)
                for (int x = 0; x < 4; x++) {
                    grid[y][x] = new JToggleButton();
                    g.add(grid[y][x]); }
            add(g, BorderLayout.CENTER);
            JPanel south = new JPanel();
            south.add(new JLabel("Name:"));
            south.add(nameField);
            JButton okBtn = new JButton("OK");
            JButton cancel = new JButton("Cancel");
            south.add(okBtn);
            south.add(cancel);
            add(south, BorderLayout.SOUTH);
            okBtn.addActionListener(e -> { ok = true; dispose(); });
            cancel.addActionListener(e -> dispose());
            pack();
            setLocationRelativeTo(owner);
        }
        boolean isOk() { return ok; }
        String getShapeId() { return nameField.getText().trim(); }
        List<Point> getPoints() { List<Point> out = new ArrayList<>();
            for (int y = 0; y < 4; y++)
                for (int x = 0; x < 4; x++)
                    if (grid[y][x].isSelected())
                        out.add(new Point(x, y)); return out; }
    }
}
