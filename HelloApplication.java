package com.example.project;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import java.util.ArrayList;

public class HelloApplication extends Application {

    Stage stg;
    box bx;
    savepast sp;
    foodlist fl;
    UserManager um;
    String currentUser;

    @Override
    public void start(Stage p) {
        stg = p;
        bx = new box();
        sp = new savepast();
        fl = new foodlist();
        um = new UserManager();
        currentUser = null;
        stg.setTitle("Restaurant Ordering System");
        showLoginPage();
        stg.show();
    }

    // LOGIN PAGE
    private void showLoginPage() {
        VBox v = new VBox(20);
        v.setAlignment(Pos.CENTER);
        v.setPadding(new Insets(50));
        v.setStyle("-fx-background-color: linear-gradient(to bottom, #2c3e50, #3498db);");

        Label title = new Label("🍽️ Restaurant System");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 36));
        title.setStyle("-fx-text-fill: white;");

        Label subtitle = new Label("Please Login or Register");
        subtitle.setFont(Font.font("Arial", 16));
        subtitle.setStyle("-fx-text-fill: lightgray;");

        // Login Form
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(25));
        grid.setStyle("-fx-background-color: white; -fx-background-radius: 10;");

        Label userLabel = new Label("Username:");
        TextField userField = new TextField();
        userField.setPromptText("Enter username");

        Label passLabel = new Label("Password:");
        PasswordField passField = new PasswordField();
        passField.setPromptText("Enter password");

        grid.add(userLabel, 0, 0);
        grid.add(userField, 1, 0);
        grid.add(passLabel, 0, 1);
        grid.add(passField, 1, 1);

        HBox btnBox = new HBox(10);
        btnBox.setAlignment(Pos.CENTER);

        Button loginBtn = new Button("Login");
        loginBtn.setStyle("-fx-background-color: seagreen; -fx-text-fill: white; -fx-font-size: 14px;");
        loginBtn.setPrefWidth(100);

        Button regBtn = new Button("Register");
        regBtn.setStyle("-fx-background-color: royalblue; -fx-text-fill: white; -fx-font-size: 14px;");
        regBtn.setPrefWidth(100);

        btnBox.getChildren().addAll(loginBtn, regBtn);

        loginBtn.setOnAction(e -> {
            String user = userField.getText();
            String pass = passField.getText();

            if (user.isEmpty() || pass.isEmpty()) {
                alert("Error", "Please fill all fields!");
            } else if (um.login(user, pass)) {
                currentUser = user;
                sp = um.getHistory(user);
                alert("Success", "Welcome back, " + user + "!");
                pg1();
            } else {
                alert("Error", "Invalid username or password!");
            }
        });

        regBtn.setOnAction(e -> showRegisterPage());

        v.getChildren().addAll(title, subtitle, grid, btnBox);

        Scene sc = new Scene(v, 800, 600);
        stg.setScene(sc);
    }

    // REGISTER PAGE
    private void showRegisterPage() {
        VBox v = new VBox(20);
        v.setAlignment(Pos.CENTER);
        v.setPadding(new Insets(50));
        v.setStyle("-fx-background-color: linear-gradient(to bottom, #2c3e50, #3498db);");

        Label title = new Label("Create New Account");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 32));
        title.setStyle("-fx-text-fill: white;");

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER_LEFT);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(25));
        grid.setStyle("-fx-background-color: white; -fx-background-radius: 10;");

        Label userLabel = new Label("Username:");
        TextField userField = new TextField();
        userField.setPromptText("Choose username");

        Label passLabel = new Label("Password:");
        PasswordField passField = new PasswordField();
        passField.setPromptText("Choose password");

        Label confirmLabel = new Label("Confirm:");
        PasswordField confirmField = new PasswordField();
        confirmField.setPromptText("Confirm password");

        Label emailLabel = new Label("Email:");
        TextField emailField = new TextField();
        emailField.setPromptText("Enter email");

        grid.add(userLabel, 0, 0);
        grid.add(userField, 1, 0);
        grid.add(passLabel, 0, 1);
        grid.add(passField, 1, 1);
        grid.add(confirmLabel, 0, 2);
        grid.add(confirmField, 1, 2);
        grid.add(emailLabel, 0, 3);
        grid.add(emailField, 1, 3);

        HBox btnBox = new HBox(10);
        btnBox.setAlignment(Pos.CENTER);

        Button regBtn = new Button("Register");
        regBtn.setStyle("-fx-background-color: seagreen; -fx-text-fill: white; -fx-font-size: 14px;");
        regBtn.setPrefWidth(120);

        Button backBtn = new Button("Back to Login");
        backBtn.setStyle("-fx-background-color: gray; -fx-text-fill: white; -fx-font-size: 14px;");
        backBtn.setPrefWidth(120);

        btnBox.getChildren().addAll(regBtn, backBtn);

        regBtn.setOnAction(e -> {
            String user = userField.getText();
            String pass = passField.getText();
            String confirm = confirmField.getText();
            String email = emailField.getText();

            if (user.isEmpty() || pass.isEmpty() || confirm.isEmpty() || email.isEmpty()) {
                alert("Error", "Please fill all fields!");
            } else if (!pass.equals(confirm)) {
                alert("Error", "Passwords don't match!");
            } else if (um.register(user, pass, email)) {
                alert("Success", "Account created! Please login.");
                showLoginPage();
            } else {
                alert("Error", "Username already exists!");
            }
        });

        backBtn.setOnAction(e -> showLoginPage());

        v.getChildren().addAll(title, grid, btnBox);

        Scene sc = new Scene(v, 800, 600);
        stg.setScene(sc);
    }

    // PROFILE PAGE
    private void showProfilePage() {
        BorderPane bp = new BorderPane();
        bp.setTop(topbar());

        VBox v = new VBox(20);
        v.setAlignment(Pos.CENTER);
        v.setPadding(new Insets(50));

        Label title = new Label("My Profile");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 32));

        VBox infoBox = new VBox(15);
        infoBox.setAlignment(Pos.CENTER_LEFT);
        infoBox.setPadding(new Insets(30));
        infoBox.setStyle("-fx-background-color: whitesmoke; -fx-border-color: gray; -fx-border-radius: 5;");
        infoBox.setMaxWidth(400);

        User user = um.getUser(currentUser);

        Label userInfo = new Label("👤 Username: " + user.username);
        userInfo.setFont(Font.font("Arial", 16));

        Label emailInfo = new Label("📧 Email: " + user.email);
        emailInfo.setFont(Font.font("Arial", 16));

        Label ordersInfo = new Label("📦 Total Orders: " + sp.getall().size());
        ordersInfo.setFont(Font.font("Arial", 16));

        infoBox.getChildren().addAll(userInfo, emailInfo, ordersInfo);

        Button logoutBtn = new Button("Logout");
        logoutBtn.setStyle("-fx-background-color: firebrick; -fx-text-fill: white; -fx-font-size: 16px;");
        logoutBtn.setPrefWidth(150);
        logoutBtn.setOnAction(e -> {
            currentUser = null;
            bx.clr();
            showLoginPage();
        });

        v.getChildren().addAll(title, infoBox, logoutBtn);
        bp.setCenter(v);

        Scene sc = new Scene(bp, 800, 600);
        stg.setScene(sc);
    }

    // ABOUT PAGE
    private void showAboutPage() {
        BorderPane bp = new BorderPane();
        bp.setTop(topbar());

        VBox v = new VBox(25);
        v.setAlignment(Pos.CENTER);
        v.setPadding(new Insets(50));

        Label title = new Label("About Our Restaurant");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 32));

        VBox infoBox = new VBox(15);
        infoBox.setAlignment(Pos.CENTER);
        infoBox.setPadding(new Insets(30));
        infoBox.setStyle("-fx-background-color: whitesmoke; -fx-border-color: gray; -fx-border-radius: 5;");
        infoBox.setMaxWidth(600);

        Label info1 = new Label("🍔 Welcome to the Best Restaurant!");
        info1.setFont(Font.font("Arial", FontWeight.BOLD, 18));

        Label info2 = new Label("We serve delicious food made with fresh ingredients.");
        info2.setFont(Font.font("Arial", 14));
        info2.setWrapText(true);

        Label info3 = new Label("📞 Contact: 123-4567");
        info3.setFont(Font.font("Arial", 14));

        Label info4 = new Label("📍 Address: 123 Food university, Comsats");
        info4.setFont(Font.font("Arial", 14));

        Label info5 = new Label("⏰ Hours: 9:00 AM - 10:00 PM");
        info5.setFont(Font.font("Arial", 14));

        infoBox.getChildren().addAll(info1, info2, info3, info4, info5);

        Button backBtn = new Button("Back to Home");
        backBtn.setStyle("-fx-background-color: royalblue; -fx-text-fill: white; -fx-font-size: 16px;");
        backBtn.setPrefWidth(150);
        backBtn.setOnAction(e -> pg1());

        v.getChildren().addAll(title, infoBox, backBtn);
        bp.setCenter(v);

        Scene sc = new Scene(bp, 800, 600);
        stg.setScene(sc);
    }

    private HBox topbar() {
        HBox h = new HBox(10);
        h.setPadding(new Insets(10));
        h.setStyle("-fx-background-color: darkslategray;");

        Button b1 = new Button("Home");
        Button b2 = new Button("Menu");
        Button b3 = new Button("Cart (" + bx.cnt() + ")");
        Button b4 = new Button("Orders");
        Button b5 = new Button("Profile");
        Button b6 = new Button("About");
        Button b7 = new Button("Exit");

        String st = "-fx-background-color: royalblue; -fx-text-fill: white; -fx-font-size: 12px;";
        b1.setStyle(st);
        b2.setStyle(st);
        b3.setStyle(st);
        b4.setStyle(st);
        b5.setStyle(st);
        b6.setStyle(st);
        b7.setStyle("-fx-background-color: firebrick; -fx-text-fill: white;");

        b1.setOnAction(e -> pg1());
        b2.setOnAction(e -> pg2());
        b3.setOnAction(e -> pg3());
        b4.setOnAction(e -> pg4());
        b5.setOnAction(e -> showProfilePage());
        b6.setOnAction(e -> showAboutPage());
        b7.setOnAction(e -> {
            Alert a = new Alert(Alert.AlertType.CONFIRMATION);
            a.setTitle("Exit");
            a.setHeaderText("Are you sure?");
            a.showAndWait().ifPresent(r -> {
                if (r == ButtonType.OK) stg.close();
            });
        });

        Region r = new Region();
        HBox.setHgrow(r, Priority.ALWAYS);

        Label userLabel = new Label("👤 " + currentUser);
        userLabel.setStyle("-fx-text-fill: white; -fx-font-size: 12px;");

        h.getChildren().addAll(b1, b2, b3, b4, b5, b6, r, userLabel, b7);
        return h;
    }

    private void pg1() {
        BorderPane bp = new BorderPane();
        bp.setTop(topbar());

        VBox v = new VBox(20);
        v.setAlignment(Pos.CENTER);
        v.setPadding(new Insets(50));

        Label l1 = new Label("Welcome to Our Restaurant!");
        l1.setFont(Font.font("Arial", FontWeight.BOLD, 36));

        Label l2 = new Label("Hello, " + currentUser + "! Delicious food at your fingertips");
        l2.setFont(Font.font("Arial", 18));

        Button b = new Button("Order Now");
        b.setStyle("-fx-background-color: seagreen; -fx-text-fill: white; -fx-font-size: 18;");
        b.setOnAction(e -> pg2());

        v.getChildren().addAll(l1, l2, b);
        bp.setCenter(v);

        Scene sc = new Scene(bp, 800, 600);
        stg.setScene(sc);
    }

    private void pg2() {
        BorderPane bp = new BorderPane();
        bp.setTop(topbar());

        VBox v = new VBox(15);
        v.setPadding(new Insets(20));

        Label l = new Label("Our Menu");
        l.setFont(Font.font("Arial", FontWeight.BOLD, 28));

        ScrollPane spn = new ScrollPane();
        VBox vb = new VBox(10);
        vb.setPadding(new Insets(10));

        for (int i = 0; i < fl.getall().size(); i++) {
            vb.getChildren().add(menuBox(fl.getall().get(i)));
        }

        spn.setContent(vb);
        spn.setFitToWidth(true);

        v.getChildren().addAll(l, spn);
        bp.setCenter(v);

        Scene sc = new Scene(bp, 800, 600);
        stg.setScene(sc);
    }

    public HBox menuBox(fooditem it) {
        HBox h = new HBox(15);
        h.setPadding(new Insets(10));
        h.setStyle("-fx-border-color: gray; -fx-background-color: whitesmoke;");
        h.setAlignment(Pos.CENTER_LEFT);
        VBox v = new VBox(5);
        Label n = new Label(it.getN());
        n.setFont(Font.font("Arial", FontWeight.BOLD, 16));

        Label p = new Label("$" + String.format("%.2f", it.getP()));
        v.getChildren().addAll(n, p);

        Region r = new Region();
        HBox.setHgrow(r, Priority.ALWAYS);

        Button b = new Button("Add to Cart");
        b.setStyle("-fx-background-color: forestgreen; -fx-text-fill:white;");
        b.setOnAction(e -> {
            bx.put(it);
            alert("Added", it.getN() + " added to cart!");
            pg2();
        });

        h.getChildren().addAll(v, r, b);
        return h;
    }

    private void pg3() {
        BorderPane bp = new BorderPane();
        bp.setTop(topbar());

        VBox v = new VBox(15);
        v.setPadding(new Insets(20));

        Label t = new Label("Your Cart");
        t.setFont(Font.font("Arial", FontWeight.BOLD, 28));

        if (bx.giv().isEmpty()) {
            Label emp = new Label("Your cart is empty!");
            v.getChildren().addAll(t, emp);
        } else {
            ScrollPane spn = new ScrollPane();
            VBox vb = new VBox(10);
            vb.setPadding(new Insets(10));

            for (int i = 0; i < bx.giv().size(); i++) {
                vb.getChildren().add(cartBox(bx.giv().get(i)));
            }

            spn.setContent(vb);
            spn.setFitToWidth(true);

            Label tot = new Label("Total: $" + String.format("%.2f", bx.tot()));
            tot.setFont(Font.font("Arial", FontWeight.BOLD, 20));

            HBox hb = new HBox(10);
            hb.setAlignment(Pos.CENTER);

            Button clr = new Button("Clear");
            clr.setStyle("-fx-background-color: crimson; -fx-text-fill:white;");
            clr.setOnAction(e -> {
                bx.clr();
                pg3();
            });

            Button plc = new Button("Place Order");
            plc.setStyle("-fx-background-color: seagreen; -fx-text-fill:white;");
            plc.setOnAction(e -> makeorder());

            hb.getChildren().addAll(clr, plc);

            v.getChildren().addAll(t, spn, tot, hb);
        }

        bp.setCenter(v);
        Scene sc = new Scene(bp, 800, 600);
        stg.setScene(sc);
    }

    private HBox cartBox(fooditem it) {
        HBox h = new HBox(15);
        h.setPadding(new Insets(10));
        h.setStyle("-fx-border-color: gray; -fx-background-color: whitesmoke;");
        h.setAlignment(Pos.CENTER_LEFT);

        Label n = new Label(it.getN());
        n.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        n.setPrefWidth(200);

        Label p = new Label("$" + String.format("%.2f", it.getP()));

        Region r = new Region();
        HBox.setHgrow(r, Priority.ALWAYS);

        Button rm = new Button("Remove");
        rm.setStyle("-fx-background-color: firebrick; -fx-text-fill:white;");
        rm.setOnAction(e -> {
            bx.del(it);
            pg3();
        });

        h.getChildren().addAll(n, p, r, rm);
        return h;
    }

    private void makeorder() {
        odr o = new odr(new ArrayList<>(bx.giv()), bx.tot());
        um.saveOrder(currentUser, o);
        bx.clr();
        alert("Order Placed", "Order ID: " + o.getid() + "\nThank you for your order!");
        pg4();
    }

    private void pg4() {
        BorderPane bp = new BorderPane();
        bp.setTop(topbar());

        VBox v = new VBox(15);
        v.setPadding(new Insets(20));

        Label t = new Label("Order History");
        t.setFont(Font.font("Arial", FontWeight.BOLD, 28));

        if (sp.getall().isEmpty()) {
            Label emp = new Label("No orders yet!");
            v.getChildren().addAll(t, emp);
        } else {
            ScrollPane spn = new ScrollPane();
            VBox vb = new VBox(15);
            vb.setPadding(new Insets(10));

            for (int i = 0; i < sp.getall().size(); i++) {
                vb.getChildren().add(orderbox(sp.getall().get(i)));
            }

            spn.setContent(vb);
            spn.setFitToWidth(true);

            v.getChildren().addAll(t, spn);
        }

        bp.setCenter(v);
        Scene sc = new Scene(bp, 800, 600);
        stg.setScene(sc);
    }

    private VBox orderbox(odr o) {
        VBox b = new VBox(10);
        b.setPadding(new Insets(15));
        b.setStyle("-fx-border-color: dimgray; -fx-background-color: ghostwhite;");

        Label id = new Label("Order ID: " + o.getid());
        Label dt = new Label("Date: " + o.getdt());
        Label itm = new Label("Items:");
        VBox itms = new VBox(5);

        for (int i = 0; i < o.getitm().size(); i++) {
            fooditem f = o.getitm().get(i);
            itms.getChildren().add(new Label(" • " + f.getN() + " - $" + f.getP()));
        }

        Label tot = new Label("Total: $" + o.gettot());

        b.getChildren().addAll(id, dt, itm, itms, tot);
        return b;
    }

    private void alert(String t, String m) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle(t);
        a.setHeaderText(null);
        a.setContentText(m);
        a.showAndWait();
    }

    public static void main(String[] a) {
        launch(a);
    }
}

// User class
class User {
    String username;
    String password;
    String email;

    public User(String u, String p, String e) {
        username = u;
        password = p;
        email = e;
    }
}

// UserManager class - using only ArrayList
class UserManager {
    ArrayList<User> users = new ArrayList<>();
    ArrayList<UserHistory> userOrders = new ArrayList<>();

    public UserManager() {
        // Default test account
      //  users.add(new User("admin", "admin123", "admin@restaurant.com"));
        //userOrders.add(new UserHistory("admin", new savepast()));
    }

    public boolean register(String user, String pass, String email) {
        // Check if username already exists
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).username.equals(user)) {
                return false;
            }
        }
        users.add(new User(user, pass, email));
        userOrders.add(new UserHistory(user, new savepast()));
        return true;
    }

    public boolean login(String user, String pass) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).username.equals(user) && users.get(i).password.equals(pass)) {
                return true;
            }
        }
        return false;
    }

    public User getUser(String username) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).username.equals(username)) {
                return users.get(i);
            }
        }
        return null;
    }

    public savepast getHistory(String user) {
        for (int i = 0; i < userOrders.size(); i++) {
            if (userOrders.get(i).username.equals(user)) {
                return userOrders.get(i).history;
            }
        }
        return new savepast();
    }

    public void saveOrder(String user, odr o) {
        for (int i = 0; i < userOrders.size(); i++) {
            if (userOrders.get(i).username.equals(user)) {
                userOrders.get(i).history.add(o);
            }
        }
    }
}

// Helper class to store user order history
class UserHistory {
    String username;
    savepast history;

    public UserHistory(String u, savepast h) {
        username = u;
        history = h;
    }
}

class fooditem {
    String n;
    double p;
    public fooditem(String n,double p){this.n=n;this.p=p;}
    public String getN(){return n;}
    public double getP(){return p;}
}

class foodlist {
    ArrayList<fooditem> l=new ArrayList<>();
    public foodlist(){
        l.add(new fooditem("Burger",8.99));
        l.add(new fooditem("Pizza",12.99));
        l.add(new fooditem("Pasta",10.99));
        l.add(new fooditem("Salad",6.99));
        l.add(new fooditem("Fries",3.99));
        l.add(new fooditem("Soda",2.49));
        l.add(new fooditem("Ice Cream",4.99));
        l.add(new fooditem("Sandwich",7.99));
    }
    public ArrayList<fooditem> getall(){return l;}
}

class box {
    ArrayList<fooditem> l=new ArrayList<>();
    public void put(fooditem i){l.add(i);}
    public void del(fooditem i){l.remove(i);}
    public ArrayList<fooditem> giv(){return l;}
    public int cnt(){return l.size();}
    public double tot(){double t=0; for(int i=0;i<l.size();i++)t+=l.get(i).p; return t;}
    public void clr(){l.clear();}
}

class odr {
    static int k=1000;
    int id;
    ArrayList<fooditem> items;
    double tot;
    String d;
    public odr(ArrayList<fooditem> it,double t){
        id=k++;
        items=it;
        tot=t;
        d=java.time.LocalDateTime.now().toString();
    }
    public int getid(){return id;}
    public ArrayList<fooditem> getitm(){return items;}
    public double gettot(){return tot;}
    public String getdt(){return d;}
}

class savepast {
    ArrayList<odr> l=new ArrayList<>();
    public void add(odr o){l.add(o);}
    public ArrayList<odr> getall(){return l;}
}
