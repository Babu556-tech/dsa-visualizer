import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.*;
import javafx.scene.control.*;
import javafx.geometry.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.List;

public class DSAVisualizerApp extends Application {

    private BorderPane root;

    @Override
    public void start(Stage primaryStage) {
        root = new BorderPane();
        root.setStyle("-fx-background-color: #e5f0ff;");

        Label title = new Label("DSA Visualizer - Arrays, Strings, Linked Lists");
        title.setFont(Font.font("System", FontWeight.BOLD, 26));
        title.setTextFill(Color.web("#1e293b"));

        HBox titleBox = new HBox(title);
        titleBox.setAlignment(Pos.CENTER);
        titleBox.setPadding(new Insets(12, 10, 4, 10));
        titleBox.setStyle("-fx-background-color: #dbeafe; -fx-border-color: #bfdbfe; -fx-border-width: 0 0 1 0;");

        Button arraysBtn = new Button("Arrays");
        Button stringsBtn = new Button("Strings");
        Button linkedBtn = new Button("Linked Lists");

        String tabButtonStyle =
                "-fx-background-color: #2563eb;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 18;" +
                        "-fx-padding: 6 18 6 18;";
        arraysBtn.setStyle(tabButtonStyle);
        stringsBtn.setStyle(tabButtonStyle);
        linkedBtn.setStyle(tabButtonStyle);

        arraysBtn.setPrefWidth(150);
        stringsBtn.setPrefWidth(150);
        linkedBtn.setPrefWidth(150);

        HBox topicButtons = new HBox(15, arraysBtn, stringsBtn, linkedBtn);
        topicButtons.setAlignment(Pos.CENTER);
        topicButtons.setPadding(new Insets(6, 10, 12, 10));
        topicButtons.setStyle("-fx-background-color: #eff6ff;");

        VBox top = new VBox(titleBox, topicButtons);
        root.setTop(top);

        Pane arraysView = createArraysView();
        Pane stringsView = createStringsView();
        Pane linkedView = createLinkedListView();
        Pane homeView = createHomeView();

        root.setCenter(homeView);

        arraysBtn.setOnAction(e -> root.setCenter(arraysView));
        stringsBtn.setOnAction(e -> root.setCenter(stringsView));
        linkedBtn.setOnAction(e -> root.setCenter(linkedView));

        Label about = new Label("RVCE | EL Project | Java + JavaFX | DSA Visualization");
        about.setTextFill(Color.web("#475569"));
        about.setPadding(new Insets(5));
        HBox bottomBox = new HBox(about);
        bottomBox.setAlignment(Pos.CENTER);
        bottomBox.setStyle("-fx-background-color: #e0f2fe; -fx-border-color: #bfdbfe; -fx-border-width: 1 0 0 0;");
        root.setBottom(bottomBox);

        Scene scene = new Scene(root, 1100, 750);
        primaryStage.setTitle("DSA Visualizer");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // ---------- HOME VIEW (first page: only title + buttons + message) ----------

    private Pane createHomeView() {
        VBox box = new VBox(15);
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(40));
        box.setStyle("-fx-background-color: linear-gradient(to bottom, #eff6ff, #e0f2fe);");

        Label msg = new Label(
                "Welcome to DSA Visualizer\n\n" +
                        "Click any topic button above to explore:\n" +
                        "• Arrays\n" +
                        "• Strings\n" +
                        "• Linked Lists"
        );
        msg.setFont(Font.font("System", FontWeight.SEMI_BOLD, 20));
        msg.setTextFill(Color.web("#1f2937"));
        msg.setAlignment(Pos.CENTER);

        box.getChildren().add(msg);
        return box;
    }

    // ---------------------- ARRAYS VIEW ----------------------

    private Pane createArraysView() {
        BorderPane pane = new BorderPane();
        pane.setPadding(new Insets(10));
        pane.setStyle("-fx-background-color: #e5f0ff;");

        Label header = new Label("Arrays - Search, Insertion, Deletion, Bubble Sort");
        header.setFont(Font.font("System", FontWeight.BOLD, 20));
        header.setTextFill(Color.web("#1e293b"));
        HBox headerBox = new HBox(header);
        headerBox.setAlignment(Pos.CENTER_LEFT);
        headerBox.setPadding(new Insets(8));
        headerBox.setStyle("-fx-background-color: #dbeafe; -fx-border-color: #bfdbfe; -fx-border-width: 0 0 1 0;");
        pane.setTop(headerBox);
        BorderPane.setMargin(headerBox, new Insets(0, 0, 10, 0));

        String explanationText =
                "Arrays:\n" +
                        "- Stored in contiguous memory.\n" +
                        "- Fast index access: O(1).\n" +
                        "- Insertion/deletion in middle: O(n) due to shifting.\n\n" +
                        "Visualized operations:\n" +
                        "- Linear Search\n" +
                        "- Insert at index\n" +
                        "- Delete at index\n" +
                        "- Bubble Sort";

        TextArea explanationArea = new TextArea(explanationText);
        explanationArea.setEditable(false);
        explanationArea.setWrapText(true);
        explanationArea.setStyle(
                "-fx-control-inner-background: #ffffff;" +
                        "-fx-text-fill: #111827;" +
                        "-fx-border-color: #cbd5e1;");

        String codeText =
                "Linear Search:\n" +
                        "int linearSearch(int[] arr, int target) {\n" +
                        "    for (int i = 0; i < arr.length; i++) {\n" +
                        "        if (arr[i] == target) return i;\n" +
                        "    }\n" +
                        "    return -1;\n" +
                        "}\n\n" +
                        "Insert at index:\n" +
                        "int[] insertAt(int[] arr, int idx, int val) {\n" +
                        "    int[] res = new int[arr.length+1];\n" +
                        "    for (int i = 0; i < idx; i++) res[i] = arr[i];\n" +
                        "    res[idx] = val;\n" +
                        "    for (int i = idx; i < arr.length; i++) res[i+1] = arr[i];\n" +
                        "    return res;\n" +
                        "}\n\n" +
                        "Delete at index:\n" +
                        "int[] deleteAt(int[] arr, int idx) {\n" +
                        "    int[] res = new int[arr.length-1];\n" +
                        "    for (int i = 0; i < idx; i++) res[i] = arr[i];\n" +
                        "    for (int i = idx+1; i < arr.length; i++) res[i-1] = arr[i];\n" +
                        "    return res;\n" +
                        "}\n\n" +
                        "Bubble Sort:\n" +
                        "void bubbleSort(int[] arr) {\n" +
                        "    int n = arr.length;\n" +
                        "    for (int i = 0; i < n-1; i++) {\n" +
                        "        for (int j = 0; j < n-1-i; j++) {\n" +
                        "            if (arr[j] > arr[j+1]) {\n" +
                        "                int t = arr[j]; arr[j] = arr[j+1]; arr[j+1] = t;\n" +
                        "            }\n" +
                        "        }\n" +
                        "    }\n" +
                        "}";

        TextArea codeArea = new TextArea(codeText);
        codeArea.setEditable(false);
        codeArea.setWrapText(true);
        codeArea.setStyle(
                "-fx-control-inner-background: #ffffff;" +
                        "-fx-text-fill: #111827;" +
                        "-fx-border-color: #cbd5e1;");

        Label explLabel = new Label("Concept Explanation");
        explLabel.setTextFill(Color.web("#1f2937"));
        Label codeLabel = new Label("Code Snippet");
        codeLabel.setTextFill(Color.web("#1f2937"));

        VBox leftBox = new VBox(10, explLabel, explanationArea, codeLabel, codeArea);
        leftBox.setPrefWidth(400);
        leftBox.setPadding(new Insets(5));
        VBox.setVgrow(explanationArea, Priority.ALWAYS);
        VBox.setVgrow(codeArea, Priority.ALWAYS);

        VBox rightBox = new VBox(10);
        rightBox.setPadding(new Insets(10));
        rightBox.setStyle("-fx-background-color: #f9fafb; -fx-border-color: #cbd5e1; -fx-border-width: 1;");

        Label visTitle = new Label("Array Visualization");
        visTitle.setFont(Font.font("System", FontWeight.BOLD, 16));
        visTitle.setTextFill(Color.web("#1f2937"));

        HBox arrayBox = new HBox(8);
        arrayBox.setAlignment(Pos.CENTER);
        arrayBox.setPadding(new Insets(10));

        ScrollPane scroll = new ScrollPane(arrayBox);
        scroll.setFitToHeight(true);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scroll.setStyle("-fx-background: #f9fafb; -fx-border-color: #cbd5e1;");

        TextField arrayInput = new TextField();
        arrayInput.setPromptText("e.g. 3,5,1,9,2");

        TextField targetInput = new TextField();
        targetInput.setPromptText("Target");

        Button buildBtn = new Button("Build");
        Button searchNextBtn = new Button("Search: Next");
        Button resetBtn = new Button("Reset");

        TextField insIdxInput = new TextField();
        insIdxInput.setPromptText("Index");
        insIdxInput.setPrefColumnCount(4);
        TextField insValInput = new TextField();
        insValInput.setPromptText("Value");
        insValInput.setPrefColumnCount(4);
        Button insertBtn = new Button("Insert");

        TextField delIdxInput = new TextField();
        delIdxInput.setPromptText("Index");
        delIdxInput.setPrefColumnCount(4);
        Button deleteBtn = new Button("Delete");

        Button sortPrepBtn = new Button("Sort: Prepare");
        Button sortNextBtn = new Button("Sort: Next");

        String smallButtonStyle =
                "-fx-background-color: #93c5fd;" +
                        "-fx-text-fill: #1f2937;" +
                        "-fx-background-radius: 6;";
        for (Button b : new Button[]{buildBtn, searchNextBtn, resetBtn, insertBtn, deleteBtn, sortPrepBtn, sortNextBtn}) {
            b.setStyle(smallButtonStyle);
        }

        Label status = new Label("Status: Enter array and click Build.");
        status.setTextFill(Color.web("#1f2937"));

        HBox row1 = new HBox(10, new LabelWithColor("Array:"), arrayInput, buildBtn, resetBtn);
        HBox row2 = new HBox(10, new LabelWithColor("Search target:"), targetInput, searchNextBtn);
        HBox row3 = new HBox(10, new LabelWithColor("Insert:"), insIdxInput, insValInput, insertBtn);
        HBox row4 = new HBox(10, new LabelWithColor("Delete index:"), delIdxInput, deleteBtn);
        HBox row5 = new HBox(10, sortPrepBtn, sortNextBtn);

        for (HBox row : new HBox[]{row1, row2, row3, row4, row5}) {
            row.setAlignment(Pos.CENTER_LEFT);
        }

        rightBox.getChildren().addAll(visTitle, scroll, row1, row2, row3, row4, row5, status);
        VBox.setVgrow(scroll, Priority.ALWAYS);

        SplitPane splitPane = new SplitPane(leftBox, rightBox);
        splitPane.setDividerPositions(0.4);
        pane.setCenter(splitPane);

        class ArrayState {
            int[] arr;
            Label[] labels;
            int searchIdx = -1;
            Integer target = null;
            boolean searchDone = false;
            int i = 0, j = 0;
            boolean sortPrepared = false;
            boolean sortDone = false;
        }

        ArrayState state = new ArrayState();

        Runnable renderArray = () -> {
            arrayBox.getChildren().clear();
            if (state.arr == null || state.arr.length == 0) {
                Label empty = new Label("Empty array");
                empty.setTextFill(Color.web("#9ca3af"));
                arrayBox.getChildren().add(empty);
                return;
            }
            state.labels = new Label[state.arr.length];
            for (int i = 0; i < state.arr.length; i++) {
                VBox cell = new VBox(3);
                cell.setAlignment(Pos.CENTER);
                Label val = new Label(String.valueOf(state.arr[i]));
                val.setMinSize(45, 40);
                val.setAlignment(Pos.CENTER);
                val.setStyle("-fx-border-color: #93c5fd; -fx-padding: 6; -fx-background-color: #e0f2fe;");
                Label idx = new Label("[" + i + "]");
                idx.setTextFill(Color.web("#64748b"));
                cell.getChildren().addAll(val, idx);
                arrayBox.getChildren().add(cell);
                state.labels[i] = val;
            }
        };

        buildBtn.setOnAction(e -> {
            String text = arrayInput.getText().trim();
            if (text.isEmpty()) {
                status.setText("Status: Please enter array elements.");
                return;
            }
            String[] parts = text.split(",");
            List<Integer> list = new ArrayList<>();
            try {
                for (String p : parts) {
                    String s = p.trim();
                    if (!s.isEmpty()) list.add(Integer.parseInt(s));
                }
            } catch (NumberFormatException ex) {
                status.setText("Status: Invalid number in array.");
                return;
            }
            if (list.isEmpty()) {
                status.setText("Status: Array cannot be empty.");
                return;
            }
            state.arr = new int[list.size()];
            for (int i = 0; i < list.size(); i++) state.arr[i] = list.get(i);

            state.searchIdx = -1;
            state.searchDone = false;
            state.sortPrepared = false;
            state.sortDone = false;

            String t = targetInput.getText().trim();
            if (!t.isEmpty()) {
                try {
                    state.target = Integer.parseInt(t);
                } catch (NumberFormatException ex) {
                    state.target = null;
                    status.setText("Status: Invalid target, but array built.");
                }
            } else state.target = null;

            renderArray.run();
            status.setText("Status: Array built.");
        });

        resetBtn.setOnAction(e -> {
            state.arr = null;
            state.labels = null;
            state.searchIdx = -1;
            state.target = null;
            state.searchDone = false;
            state.i = state.j = 0;
            state.sortPrepared = false;
            state.sortDone = false;
            renderArray.run();
            status.setText("Status: Reset done.");
        });

        searchNextBtn.setOnAction(e -> {
            if (state.arr == null || state.labels == null) {
                status.setText("Status: Build array first.");
                return;
            }
            if (state.target == null) {
                status.setText("Status: Enter target and rebuild.");
                return;
            }
            if (state.searchDone) {
                status.setText("Status: Search finished.");
                return;
            }
            state.searchIdx++;
            if (state.searchIdx >= state.arr.length) {
                status.setText("Status: Target not found.");
                state.searchDone = true;
                return;
            }
            for (Label l : state.labels) {
                l.setStyle("-fx-border-color: #93c5fd; -fx-padding: 6; -fx-background-color: #e0f2fe;");
            }
            Label cur = state.labels[state.searchIdx];
            if (state.arr[state.searchIdx] == state.target) {
                cur.setStyle("-fx-border-color: #22c55e; -fx-padding: 6; -fx-background-color: #bbf7d0;");
                status.setText("Status: Target found at index " + state.searchIdx + ".");
                state.searchDone = true;
            } else {
                cur.setStyle("-fx-border-color: #facc15; -fx-padding: 6; -fx-background-color: #fef9c3;");
                status.setText("Status: Checked index " + state.searchIdx + ", not matched.");
            }
        });

        insertBtn.setOnAction(e -> {
            if (state.arr == null) {
                status.setText("Status: Build array first.");
                return;
            }
            try {
                int idx = Integer.parseInt(insIdxInput.getText().trim());
                int val = Integer.parseInt(insValInput.getText().trim());
                if (idx < 0 || idx > state.arr.length) {
                    status.setText("Status: Insert index must be between 0 and " + state.arr.length + ".");
                    return;
                }
                int[] res = new int[state.arr.length + 1];
                for (int i = 0; i < idx; i++) res[i] = state.arr[i];
                res[idx] = val;
                for (int i = idx; i < state.arr.length; i++) res[i + 1] = state.arr[i];
                state.arr = res;
                state.sortPrepared = false;
                state.sortDone = false;
                renderArray.run();
                if (state.labels != null && idx < state.labels.length) {
                    state.labels[idx].setStyle("-fx-border-color: #6366f1; -fx-padding: 6; -fx-background-color: #e0e7ff;");
                }
                status.setText("Status: Inserted " + val + " at index " + idx + ".");
            } catch (NumberFormatException ex) {
                status.setText("Status: Invalid index or value for insert.");
            }
        });

        deleteBtn.setOnAction(e -> {
            if (state.arr == null || state.arr.length == 0) {
                status.setText("Status: Array empty, nothing to delete.");
                return;
            }
            try {
                int idx = Integer.parseInt(delIdxInput.getText().trim());
                if (idx < 0 || idx >= state.arr.length) {
                    status.setText("Status: Delete index must be between 0 and " + (state.arr.length - 1) + ".");
                    return;
                }
                int deleted = state.arr[idx];
                if (state.arr.length == 1) {
                    state.arr = new int[0];
                } else {
                    int[] res = new int[state.arr.length - 1];
                    for (int i = 0; i < idx; i++) res[i] = state.arr[i];
                    for (int i = idx + 1; i < state.arr.length; i++) res[i - 1] = state.arr[i];
                    state.arr = res;
                }
                state.sortPrepared = false;
                state.sortDone = false;
                renderArray.run();
                status.setText("Status: Deleted value " + deleted + " at index " + idx + ".");
            } catch (NumberFormatException ex) {
                status.setText("Status: Invalid delete index.");
            }
        });

        sortPrepBtn.setOnAction(e -> {
            if (state.arr == null || state.arr.length == 0) {
                status.setText("Status: Build non-empty array first.");
                return;
            }
            state.i = 0;
            state.j = 0;
            state.sortPrepared = true;
            state.sortDone = false;
            renderArray.run();
            status.setText("Status: Bubble sort prepared. Click Sort: Next.");
        });

        sortNextBtn.setOnAction(e -> {
            if (state.arr == null || state.labels == null) {
                status.setText("Status: Build array first.");
                return;
            }
            if (!state.sortPrepared) {
                status.setText("Status: Click Sort: Prepare first.");
                return;
            }
            if (state.sortDone) {
                status.setText("Status: Array is already sorted.");
                return;
            }
            int n = state.arr.length;
            if (state.i >= n - 1) {
                for (Label l : state.labels) {
                    l.setStyle("-fx-border-color: #22c55e; -fx-padding: 6; -fx-background-color: #bbf7d0;");
                }
                status.setText("Status: Sorting complete.");
                state.sortDone = true;
                return;
            }
            for (Label l : state.labels) {
                l.setStyle("-fx-border-color: #93c5fd; -fx-padding: 6; -fx-background-color: #e0f2fe;");
            }
            if (state.j >= n - 1 - state.i) {
                state.j = 0;
                state.i++;
                status.setText("Status: Completed pass " + state.i + ".");
                return;
            }
            int j = state.j;
            Label l1 = state.labels[j];
            Label l2 = state.labels[j + 1];
            l1.setStyle("-fx-border-color: #facc15; -fx-padding: 6; -fx-background-color: #fef9c3;");
            l2.setStyle("-fx-border-color: #facc15; -fx-padding: 6; -fx-background-color: #fef9c3;");
            if (state.arr[j] > state.arr[j + 1]) {
                int t = state.arr[j];
                state.arr[j] = state.arr[j + 1];
                state.arr[j + 1] = t;
                l1.setText(String.valueOf(state.arr[j]));
                l2.setText(String.valueOf(state.arr[j + 1]));
                status.setText("Status: Swapped positions " + j + " and " + (j + 1) + ".");
            } else {
                status.setText("Status: No swap needed at " + j + ", " + (j + 1) + ".");
            }
            state.j++;
        });

        renderArray.run();
        return pane;
    }

    // ---------------------- STRINGS VIEW ----------------------

    private Pane createStringsView() {
        BorderPane pane = new BorderPane();
        pane.setPadding(new Insets(10));
        pane.setStyle("-fx-background-color: #e5f0ff;");

        Label header = new Label("Strings - Palindrome & Character Frequency");
        header.setFont(Font.font("System", FontWeight.BOLD, 20));
        header.setTextFill(Color.web("#1e293b"));
        HBox headerBox = new HBox(header);
        headerBox.setAlignment(Pos.CENTER_LEFT);
        headerBox.setPadding(new Insets(8));
        headerBox.setStyle("-fx-background-color: #dbeafe; -fx-border-color: #bfdbfe; -fx-border-width: 0 0 1 0;");
        pane.setTop(headerBox);
        BorderPane.setMargin(headerBox, new Insets(0, 0, 10, 0));

        String explanationText =
                "Strings:\n" +
                        "- A string is a sequence of characters.\n" +
                        "- Many DSA problems use simple character operations.\n\n" +
                        "Visualized algorithms:\n" +
                        "- Palindrome check: compare characters from both ends.\n" +
                        "- Character frequency count: scan and count matches.";

        TextArea explanationArea = new TextArea(explanationText);
        explanationArea.setEditable(false);
        explanationArea.setWrapText(true);
        explanationArea.setStyle(
                "-fx-control-inner-background: #ffffff;" +
                        "-fx-text-fill: #111827;" +
                        "-fx-border-color: #cbd5e1;");

        String codeText =
                "Palindrome check:\n" +
                        "boolean isPalindrome(String s) {\n" +
                        "    int i = 0, j = s.length()-1;\n" +
                        "    while (i < j) {\n" +
                        "        if (s.charAt(i) != s.charAt(j)) return false;\n" +
                        "        i++; j--;\n" +
                        "    }\n" +
                        "    return true;\n" +
                        "}\n\n" +
                        "Character frequency:\n" +
                        "int countChar(String s, char c) {\n" +
                        "    int cnt = 0;\n" +
                        "    for (int i = 0; i < s.length(); i++)\n" +
                        "        if (s.charAt(i) == c) cnt++;\n" +
                        "    return cnt;\n" +
                        "}";

        TextArea codeArea = new TextArea(codeText);
        codeArea.setEditable(false);
        codeArea.setWrapText(true);
        codeArea.setStyle(
                "-fx-control-inner-background: #ffffff;" +
                        "-fx-text-fill: #111827;" +
                        "-fx-border-color: #cbd5e1;");

        Label explLabel = new Label("Concept Explanation");
        explLabel.setTextFill(Color.web("#1f2937"));
        Label codeLabel = new Label("Code Snippet");
        codeLabel.setTextFill(Color.web("#1f2937"));

        VBox leftBox = new VBox(10, explLabel, explanationArea, codeLabel, codeArea);
        leftBox.setPrefWidth(400);
        leftBox.setPadding(new Insets(5));
        VBox.setVgrow(explanationArea, Priority.ALWAYS);
        VBox.setVgrow(codeArea, Priority.ALWAYS);

        VBox rightBox = new VBox(10);
        rightBox.setPadding(new Insets(10));
        rightBox.setStyle("-fx-background-color: #f9fafb; -fx-border-color: #cbd5e1; -fx-border-width: 1;");

        Label visTitle = new Label("String Visualization");
        visTitle.setFont(Font.font("System", FontWeight.BOLD, 16));
        visTitle.setTextFill(Color.web("#1f2937"));

        HBox strBox = new HBox(8);
        strBox.setAlignment(Pos.CENTER);
        strBox.setPadding(new Insets(10));

        ScrollPane scroll = new ScrollPane(strBox);
        scroll.setFitToHeight(true);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scroll.setStyle("-fx-background: #f9fafb; -fx-border-color: #cbd5e1;");

        TextField strInput = new TextField();
        strInput.setPromptText("Enter a string");

        Button buildBtn = new Button("Build");
        Button palNextBtn = new Button("Palindrome: Next");
        Button resetBtn = new Button("Reset");

        TextField chInput = new TextField();
        chInput.setPromptText("Char");
        chInput.setPrefColumnCount(2);
        Button countStartBtn = new Button("Count: Start");
        Button countNextBtn = new Button("Count: Next");

        String smallButtonStyle =
                "-fx-background-color: #93c5fd;" +
                        "-fx-text-fill: #1f2937;" +
                        "-fx-background-radius: 6;";
        for (Button b : new Button[]{buildBtn, palNextBtn, resetBtn, countStartBtn, countNextBtn}) {
            b.setStyle(smallButtonStyle);
        }

        Label palStatus = new Label("Palindrome: Build a string first.");
        palStatus.setTextFill(Color.web("#1f2937"));
        Label countStatus = new Label("Count: Build string, enter char, then Start.");
        countStatus.setTextFill(Color.web("#1f2937"));

        HBox row1 = new HBox(10, new LabelWithColor("String:"), strInput, buildBtn, resetBtn);
        row1.setAlignment(Pos.CENTER_LEFT);
        HBox row2 = new HBox(10, palNextBtn);
        row2.setAlignment(Pos.CENTER_LEFT);
        HBox row3 = new HBox(10, new LabelWithColor("Char:"), chInput, countStartBtn, countNextBtn);
        row3.setAlignment(Pos.CENTER_LEFT);

        rightBox.getChildren().addAll(visTitle, scroll, row1, row2, palStatus, new Separator(), row3, countStatus);
        VBox.setVgrow(scroll, Priority.ALWAYS);

        SplitPane splitPane = new SplitPane(leftBox, rightBox);
        splitPane.setDividerPositions(0.4);
        pane.setCenter(splitPane);

        class StrState {
            String s;
            Label[] labels;
            int left = -1, right = -1;
            boolean palDone = false;
            boolean palMismatch = false;
            boolean countActive = false;
            int countIdx = -1;
            int countTotal = 0;
            Character target = null;
            boolean countDone = false;
        }

        StrState state = new StrState();

        Runnable renderString = () -> {
            strBox.getChildren().clear();
            if (state.s == null || state.s.isEmpty()) {
                Label empty = new Label("No string");
                empty.setTextFill(Color.web("#9ca3af"));
                strBox.getChildren().add(empty);
                return;
            }
            int n = state.s.length();
            state.labels = new Label[n];
            for (int i = 0; i < n; i++) {
                VBox cell = new VBox(3);
                cell.setAlignment(Pos.CENTER);
                Label c = new Label(String.valueOf(state.s.charAt(i)));
                c.setMinSize(40, 35);
                c.setAlignment(Pos.CENTER);
                c.setStyle("-fx-border-color: #93c5fd; -fx-padding: 6; -fx-background-color: #e0f2fe;");
                Label idx = new Label("[" + i + "]");
                idx.setTextFill(Color.web("#64748b"));
                cell.getChildren().addAll(c, idx);
                strBox.getChildren().add(cell);
                state.labels[i] = c;
            }
        };

        buildBtn.setOnAction(e -> {
            String s = strInput.getText();
            if (s == null) s = "";
            s = s.trim();
            if (s.isEmpty()) {
                palStatus.setText("Palindrome: Please enter a string.");
                countStatus.setText("Count: Please enter a string.");
                return;
            }
            state.s = s;
            state.left = 0;
            state.right = s.length() - 1;
            state.palDone = false;
            state.palMismatch = false;

            state.countActive = false;
            state.countIdx = -1;
            state.countTotal = 0;
            state.target = null;
            state.countDone = false;

            renderString.run();
            palStatus.setText("Palindrome: String built. Click Next.");
            countStatus.setText("Count: String built. Enter char and click Start.");
        });

        resetBtn.setOnAction(e -> {
            state.s = null;
            state.labels = null;
            state.left = state.right = -1;
            state.palDone = false;
            state.palMismatch = false;
            state.countActive = false;
            state.countIdx = -1;
            state.countTotal = 0;
            state.target = null;
            state.countDone = false;
            renderString.run();
            palStatus.setText("Palindrome: Reset. Enter a new string.");
            countStatus.setText("Count: Reset. Enter a new string.");
        });

        palNextBtn.setOnAction(e -> {
            if (state.s == null || state.labels == null) {
                palStatus.setText("Palindrome: Build the string first.");
                return;
            }
            if (state.palDone) {
                palStatus.setText(state.palMismatch ?
                        "Palindrome: Already determined NOT a palindrome." :
                        "Palindrome: Already determined it IS a palindrome.");
                return;
            }
            for (Label l : state.labels) {
                l.setStyle("-fx-border-color: #93c5fd; -fx-padding: 6; -fx-background-color: #e0f2fe;");
            }
            if (state.left > state.right) {
                palStatus.setText("Palindrome: All characters matched. Palindrome.");
                state.palDone = true;
                return;
            }
            Label L = state.labels[state.left];
            Label R = state.labels[state.right];
            L.setStyle("-fx-border-color: #facc15; -fx-padding: 6; -fx-background-color: #fef9c3;");
            R.setStyle("-fx-border-color: #facc15; -fx-padding: 6; -fx-background-color: #fef9c3;");
            char c1 = state.s.charAt(state.left);
            char c2 = state.s.charAt(state.right);
            if (c1 != c2) {
                L.setStyle("-fx-border-color: #f97373; -fx-padding: 6; -fx-background-color: #fee2e2;");
                R.setStyle("-fx-border-color: #f97373; -fx-padding: 6; -fx-background-color: #fee2e2;");
                palStatus.setText("Palindrome: Mismatch '" + c1 + "' and '" + c2 + "'. Not a palindrome.");
                state.palDone = true;
                state.palMismatch = true;
            } else {
                palStatus.setText("Palindrome: Matched '" + c1 + "' and '" + c2 + "'.");
                state.left++;
                state.right--;
                if (state.left >= state.right) {
                    palStatus.setText("Palindrome: All pairs matched. It is a palindrome.");
                    state.palDone = true;
                }
            }
        });

        countStartBtn.setOnAction(e -> {
            if (state.s == null || state.labels == null) {
                countStatus.setText("Count: Build the string first.");
                return;
            }
            String t = chInput.getText();
            if (t == null || t.length() != 1) {
                countStatus.setText("Count: Enter exactly one character.");
                return;
            }
            state.target = t.charAt(0);
            state.countIdx = -1;
            state.countTotal = 0;
            state.countActive = true;
            state.countDone = false;
            for (Label l : state.labels) {
                l.setStyle("-fx-border-color: #93c5fd; -fx-padding: 6; -fx-background-color: #e0f2fe;");
            }
            countStatus.setText("Count: Counting '" + state.target + "'. Click Next.");
        });

        countNextBtn.setOnAction(e -> {
            if (!state.countActive || state.target == null) {
                countStatus.setText("Count: Click Start first.");
                return;
            }
            if (state.s == null || state.labels == null) {
                countStatus.setText("Count: Build the string first.");
                return;
            }
            if (state.countDone) {
                countStatus.setText("Count: Done. Total '" + state.target + "' = " + state.countTotal + ".");
                return;
            }
            for (Label l : state.labels) {
                l.setStyle("-fx-border-color: #93c5fd; -fx-padding: 6; -fx-background-color: #e0f2fe;");
            }
            state.countIdx++;
            if (state.countIdx >= state.s.length()) {
                countStatus.setText("Count: Finished. Total '" + state.target + "' = " + state.countTotal + ".");
                state.countDone = true;
                state.countActive = false;
                return;
            }
            Label cur = state.labels[state.countIdx];
            cur.setStyle("-fx-border-color: #facc15; -fx-padding: 6; -fx-background-color: #fef9c3;");
            char c = state.s.charAt(state.countIdx);
            if (c == state.target) {
                state.countTotal++;
                cur.setStyle("-fx-border-color: #22c55e; -fx-padding: 6; -fx-background-color: #bbf7d0;");
                countStatus.setText("Count: Matched '" + c + "'. Current total = " + state.countTotal + ".");
            } else {
                countStatus.setText("Count: '" + c + "' != '" + state.target + "'. Current total = " + state.countTotal + ".");
            }
        });

        renderString.run();
        return pane;
    }

    // ---------------------- LINKED LIST VIEW ----------------------

    private Pane createLinkedListView() {
        BorderPane pane = new BorderPane();
        pane.setPadding(new Insets(10));
        pane.setStyle("-fx-background-color: #e5f0ff;");

        Label header = new Label("Linked Lists - Insert, Search, Delete");
        header.setFont(Font.font("System", FontWeight.BOLD, 20));
        header.setTextFill(Color.web("#1e293b"));
        HBox headerBox = new HBox(header);
        headerBox.setAlignment(Pos.CENTER_LEFT);
        headerBox.setPadding(new Insets(8));
        headerBox.setStyle("-fx-background-color: #dbeafe; -fx-border-color: #bfdbfe; -fx-border-width: 0 0 1 0;");
        pane.setTop(headerBox);
        BorderPane.setMargin(headerBox, new Insets(0, 0, 10, 0));

        String explanationText =
                "Singly Linked List:\n" +
                        "- Each node stores data and a reference to next node.\n" +
                        "- Not contiguous in memory like arrays.\n" +
                        "- Insert at head: O(1)\n" +
                        "- Insert at tail: O(n)\n" +
                        "- Search: O(n)\n" +
                        "- Delete by value: O(n)";

        TextArea explanationArea = new TextArea(explanationText);
        explanationArea.setEditable(false);
        explanationArea.setWrapText(true);
        explanationArea.setStyle(
                "-fx-control-inner-background: #ffffff;" +
                        "-fx-text-fill: #111827;" +
                        "-fx-border-color: #cbd5e1;");

        String codeText =
                "class Node {\n" +
                        "    int data;\n" +
                        "    Node next;\n" +
                        "    Node(int d) { data = d; }\n" +
                        "}\n\n" +
                        "Node insertHead(Node head, int x) {\n" +
                        "    Node node = new Node(x);\n" +
                        "    node.next = head;\n" +
                        "    return node;\n" +
                        "}\n\n" +
                        "Node insertTail(Node head, int x) {\n" +
                        "    if (head == null) return new Node(x);\n" +
                        "    Node cur = head;\n" +
                        "    while (cur.next != null) cur = cur.next;\n" +
                        "    cur.next = new Node(x);\n" +
                        "    return head;\n" +
                        "}";

        TextArea codeArea = new TextArea(codeText);
        codeArea.setEditable(false);
        codeArea.setWrapText(true);
        codeArea.setStyle(
                "-fx-control-inner-background: #ffffff;" +
                        "-fx-text-fill: #111827;" +
                        "-fx-border-color: #cbd5e1;");

        Label explLabel = new Label("Concept Explanation");
        explLabel.setTextFill(Color.web("#1f2937"));
        Label codeLabel = new Label("Code Snippet");
        codeLabel.setTextFill(Color.web("#1f2937"));

        VBox leftBox = new VBox(10, explLabel, explanationArea, codeLabel, codeArea);
        leftBox.setPrefWidth(400);
        leftBox.setPadding(new Insets(5));
        VBox.setVgrow(explanationArea, Priority.ALWAYS);
        VBox.setVgrow(codeArea, Priority.ALWAYS);

        VBox rightBox = new VBox(10);
        rightBox.setPadding(new Insets(10));
        rightBox.setStyle("-fx-background-color: #f9fafb; -fx-border-color: #cbd5e1; -fx-border-width: 1;");

        Label visTitle = new Label("Linked List Visualization");
        visTitle.setFont(Font.font("System", FontWeight.BOLD, 16));
        visTitle.setTextFill(Color.web("#1f2937"));

        HBox listBox = new HBox(10);
        listBox.setAlignment(Pos.CENTER);
        listBox.setPadding(new Insets(10));

        ScrollPane scroll = new ScrollPane(listBox);
        scroll.setFitToHeight(true);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scroll.setStyle("-fx-background: #f9fafb; -fx-border-color: #cbd5e1;");

        TextField valInput = new TextField();
        valInput.setPromptText("Value");
        Button insHeadBtn = new Button("Insert Head");
        Button insTailBtn = new Button("Insert Tail");

        TextField searchInput = new TextField();
        searchInput.setPromptText("Search value");
        Button searchNextBtn = new Button("Search: Next");

        TextField delInput = new TextField();
        delInput.setPromptText("Delete value");
        Button delBtn = new Button("Delete");
        Button resetBtn = new Button("Reset");

        String smallButtonStyle =
                "-fx-background-color: #93c5fd;" +
                        "-fx-text-fill: #1f2937;" +
                        "-fx-background-radius: 6;";
        for (Button b : new Button[]{insHeadBtn, insTailBtn, searchNextBtn, delBtn, resetBtn}) {
            b.setStyle(smallButtonStyle);
        }

        Label status = new Label("Status: Insert some nodes to start.");
        status.setTextFill(Color.web("#1f2937"));

        HBox row1 = new HBox(10, new LabelWithColor("Value:"), valInput, insHeadBtn, insTailBtn);
        HBox row2 = new HBox(10, new LabelWithColor("Search:"), searchInput, searchNextBtn);
        HBox row3 = new HBox(10, new LabelWithColor("Delete:"), delInput, delBtn, resetBtn);
        for (HBox r : new HBox[]{row1, row2, row3}) r.setAlignment(Pos.CENTER_LEFT);

        rightBox.getChildren().addAll(visTitle, scroll, row1, row2, row3, status);
        VBox.setVgrow(scroll, Priority.ALWAYS);

        SplitPane splitPane = new SplitPane(leftBox, rightBox);
        splitPane.setDividerPositions(0.4);
        pane.setCenter(splitPane);

        class LLState {
            List<Integer> values = new ArrayList<>();
            List<Label> labels = new ArrayList<>();
            int searchIdx = -1;
            Integer searchTarget = null;
        }

        LLState state = new LLState();

        Runnable renderList = () -> {
            listBox.getChildren().clear();
            state.labels.clear();
            if (state.values.isEmpty()) {
                Label empty = new Label("Empty list");
                empty.setTextFill(Color.web("#9ca3af"));
                listBox.getChildren().add(empty);
                return;
            }
            for (int i = 0; i < state.values.size(); i++) {
                VBox nodeBox = new VBox(3);
                nodeBox.setAlignment(Pos.CENTER);
                Label nodeLabel = new Label(String.valueOf(state.values.get(i)));
                nodeLabel.setMinSize(60, 40);
                nodeLabel.setAlignment(Pos.CENTER);
                nodeLabel.setStyle("-fx-border-color: #93c5fd; -fx-padding: 6; -fx-background-color: #e0f2fe;");
                Label nextLabel = new Label(i == state.values.size() - 1 ? "null" : "next →");
                nextLabel.setTextFill(Color.web("#64748b"));
                nodeBox.getChildren().addAll(nodeLabel, nextLabel);
                listBox.getChildren().add(nodeBox);
                state.labels.add(nodeLabel);
                if (i != state.values.size() - 1) {
                    Label arrow = new Label("→");
                    arrow.setFont(Font.font(18));
                    arrow.setTextFill(Color.web("#475569"));
                    listBox.getChildren().add(arrow);
                }
            }
        };

        insHeadBtn.setOnAction(e -> {
            String t = valInput.getText().trim();
            if (t.isEmpty()) {
                status.setText("Status: Enter value to insert at head.");
                return;
            }
            try {
                int v = Integer.parseInt(t);
                state.values.add(0, v);
                state.searchIdx = -1;
                state.searchTarget = null;
                renderList.run();
                status.setText("Status: Inserted " + v + " at head.");
            } catch (NumberFormatException ex) {
                status.setText("Status: Invalid value.");
            }
        });

        insTailBtn.setOnAction(e -> {
            String t = valInput.getText().trim();
            if (t.isEmpty()) {
                status.setText("Status: Enter value to insert at tail.");
                return;
            }
            try {
                int v = Integer.parseInt(t);
                state.values.add(v);
                state.searchIdx = -1;
                state.searchTarget = null;
                renderList.run();
                status.setText("Status: Inserted " + v + " at tail.");
            } catch (NumberFormatException ex) {
                status.setText("Status: Invalid value.");
            }
        });

        searchNextBtn.setOnAction(e -> {
            if (state.values.isEmpty()) {
                status.setText("Status: List is empty.");
                return;
            }
            String t = searchInput.getText().trim();
            if (t.isEmpty()) {
                status.setText("Status: Enter search value.");
                return;
            }
            try {
                int v = Integer.parseInt(t);
                if (state.searchTarget == null || !state.searchTarget.equals(v)) {
                    state.searchTarget = v;
                    state.searchIdx = -1;
                }
                state.searchIdx++;
                if (state.searchIdx >= state.values.size()) {
                    for (Label l : state.labels) {
                        l.setStyle("-fx-border-color: #f97373; -fx-padding: 6; -fx-background-color: #fee2e2;");
                    }
                    status.setText("Status: Value " + v + " not found.");
                    state.searchTarget = null;
                    state.searchIdx = -1;
                    return;
                }
                for (Label l : state.labels) {
                    l.setStyle("-fx-border-color: #93c5fd; -fx-padding: 6; -fx-background-color: #e0f2fe;");
                }
                Label cur = state.labels.get(state.searchIdx);
                cur.setStyle("-fx-border-color: #facc15; -fx-padding: 6; -fx-background-color: #fef9c3;");
                int val = state.values.get(state.searchIdx);
                if (val == v) {
                    cur.setStyle("-fx-border-color: #22c55e; -fx-padding: 6; -fx-background-color: #bbf7d0;");
                    status.setText("Status: Found " + v + " at position " + state.searchIdx + ".");
                    state.searchTarget = null;
                    state.searchIdx = -1;
                } else {
                    status.setText("Status: Checked node " + state.searchIdx + " with value " + val + ".");
                }
            } catch (NumberFormatException ex) {
                status.setText("Status: Invalid search value.");
            }
        });

        delBtn.setOnAction(e -> {
            if (state.values.isEmpty()) {
                status.setText("Status: List is empty.");
                return;
            }
            String t = delInput.getText().trim();
            if (t.isEmpty()) {
                status.setText("Status: Enter value to delete.");
                return;
            }
            try {
                int v = Integer.parseInt(t);
                int idx = state.values.indexOf(v);
                if (idx == -1) {
                    status.setText("Status: Value " + v + " not found.");
                } else {
                    state.values.remove(idx);
                    state.searchIdx = -1;
                    state.searchTarget = null;
                    renderList.run();
                    status.setText("Status: Deleted first occurrence of " + v + ".");
                }
            } catch (NumberFormatException ex) {
                status.setText("Status: Invalid delete value.");
            }
        });

        resetBtn.setOnAction(e -> {
            state.values.clear();
            state.searchIdx = -1;
            state.searchTarget = null;
            renderList.run();
            status.setText("Status: List reset.");
        });

        renderList.run();
        return pane;
    }

    private static class LabelWithColor extends Label {
        LabelWithColor(String text) {
            super(text);
            setTextFill(Color.web("#1f2937"));
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
