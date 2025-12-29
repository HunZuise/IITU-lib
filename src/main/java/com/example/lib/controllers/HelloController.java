package com.example.lib;

import javafx.scene.control.Alert;
import javafx.scene.input.MouseEvent;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import javafx.scene.control.Label;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.image.ImageView;
import javafx.scene.image.Image;
import com.example.lib.Book;
import javafx.scene.control.Button;


public class HelloController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;



    public void GoToTheAccount(MouseEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/lib/account.fxml"));

        Scene scene = new Scene(root, 1280, 832);

        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        stage.setScene(scene);

        stage.centerOnScreen();
        stage.show();
    }

    public void GoToTheCartOfHome(MouseEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/lib/cart-view.fxml"));

        Scene scene = new Scene(root, 1280, 832);

        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        stage.setScene(scene);

        stage.centerOnScreen();
        stage.show();
    }


    public void GoToTheSettingsOfHome(MouseEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/lib/settings-view.fxml"));

        Scene scene = new Scene(root, 1280, 832);

        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        stage.setScene(scene);

        stage.centerOnScreen();
        stage.show();
    }


    @FXML
    private FlowPane container;

    public void initialize() {
        List<Book> library = new ArrayList<>();
        library.add(new Book("Махаббат қызық мол жылдар", "Әзілхан Нұршайықовтың", 1970, 2990, "/com/example/lib/images/MAHABBAT-KYZYK-MOL-JYLDAR.jpg",
                "“Mahabbat, kyzyk mol zhyldar” is a Kazakh novel about Erbol, a young man who returns from World War II and becomes a student in Almaty. There he falls deeply in love with his classmate Mengtai, and their sincere but difficult love story shows student life, moral choices, and how true love and responsibility can shape a person’s character..."));
        library.add(new Book("Менің атым қожа", "Бердібек Соқпақбаев", 1957, 1100, "/com/example/lib/images/MENIN-ATYM-KOZHA.jpg",
                "“My Name is Kozha” is a Kazakh story about Kozha, a smart but naughty schoolboy from a village who often gets into trouble with teachers and adults because of his pranks. He quarrels with classmates, falls in love with the good student Zhanar, and finally decides to change his behavior, trying to become more responsible and kind..."));
        library.add(new Book("Балалық шаққа саяхат", "Бердібек Соқпақбаев", 1968, 2390, "/com/example/lib/images/BALALYK-SHAKKA-SAIAHAT.jpg",
                "“Journey to Childhood” is a Kazakh story in which the writer remembers his difficult childhood in a poor village in the 1930s. Through the boy Berdibek’s eyes, the book shows hunger, hard work, school life, and the dreams of children who want education and a better future, even in such harsh times..."));
        library.add(new Book("Игра престолов", "George R. R. Martin", 1996, 3590, "/com/example/lib/images/igra-pristolov.jpg",
                "“A Game of Thrones” is a fantasy novel about powerful families fighting for the Iron Throne in the land of Westeros. While Lord Ned Stark tries to rule honestly in a corrupt court, far in the east the exiled princess Daenerys Targaryen gains dragons and prepares to claim the throne, and in the far North a supernatural danger rises beyond the Wall..."));
        library.add(new Book("Assassin's Creed", "Oliver North", 1992, 6590, "/com/example/lib/images/Assassins.jpg",
                "Ezio Auditore, a master Assassin, travels to Rome to destroy the corrupt Borgia family and weaken the power of the Templars. There he rebuilds the Assassin Brotherhood, recruiting allies from the oppressed citizens and turning them into skilled fighters against tyranny. Over several years Ezio liberates districts of the ruined city, breaks Cesare Borgia’s control, and ultimately defeats him, restoring hope and freedom to Rome..."));

        library.add(new Book("Harry Potter", "J. K. Rowling", 1997, 4590, "/com/example/lib/images/harry-potter.jpg",
                "Harry Potter is an orphan who discovers on his eleventh birthday that he is a wizard and begins to study at Hogwarts School of Witchcraft and Wizardry, a hidden castle full of spells, ghosts, and moving staircases. Together with his loyal friends Ron and Hermione, he protects the powerful Philosopher’s Stone from Voldemort, proves his bravery in dangerous adventures, and finds a real home, friendship, and family in the wizarding world..."));
        library.add(new Book("Қар қызы", "Оралхан Бөкей", 1984, 1690, "/com/example/lib/images/KAR-KYZY.jpg",
                "“Snow Girl” is a Kazakh novella about three young men sent in the harsh Altai winter to bring hay from a distant place for their hungry village. On the way back they get lost in the endless snowy steppe because an unfriendly old man shows them the wrong road.\n" +
                        "\u200B\n" +
                        "\n" +
                        "Frozen and close to death, they fall asleep in the snow, but the mysterious Snow Girl appears in the blizzard and wakes the main hero, Nurzhan, helping the friends survive and return home. The story shows the beauty and danger of nature, the loneliness of post‑war youth, and the thin line between reality and myth..."));
        library.add(new Book("Wiedźmin", "Andrzej Sapkowski", 1986, 4590, "/com/example/lib/images/vedmak.jpg",
                "Geralt of Rivia is a mutated witcher, a monster hunter who travels a dark medieval world killing dangerous creatures for pay while people still fear and mistrust him. In one kingdom he must face a terrifying cursed monster and choose whether to simply kill it or try to break the curse, deciding who the real monster is: the beast or the humans..."));
        library.add(new Book("Гауһар тас", "Дулат Исабеков", 1984, 1990, "/com/example/lib/images/GAUHAR-TAS.jpg",
                "“Gauhar Tas” is a Kazakh story about two brothers: strict Tastan and kind Kairken, who live with Tastan’s wife Saltanat in a shepherd’s family. Tastan treats Saltanat coldly, she silently suffers, and only after her tragic death does he understand that she was a real “precious stone” whom he failed to appreciate..."));
        library.add(new Book("Жабайы алма", "Сайын Мұратбековтың", 1972, 2590, "/com/example/lib/images/ZHABAIY-ALMA.jpg",
                "“Wild Apple” is a Kazakh story about children growing up in a poor village during the war, where life is very hard but people try to stay kind and honest. Through the lives of Kanat, Toktar, Nazira and others, the author shows the struggle between goodness and cruelty, hope and despair, like a wild apple tree that survives in a harsh climate..."));
        library.add(new Book("Sherlock Holmes", "Arthur Conan Doyly", 1887, 5990, "/com/example/lib/images/sherlok-holms.jpg",
                "Sherlock Holmes is a brilliant detective in London who lives at 221B Baker Street with his friend Dr Watson and helps the police solve difficult crimes. Using careful observation and logical thinking, he notices small details that others miss and always uncovers the truth behind each mystery...."));
        library.add(new Book("The Invisible Man", "H. G. Wells", 1897, 4590, "/com/example/lib/images/chelovek-nevedimka.jpg",
                "“The Invisible Man” is a science‑fiction novel about Griffin, a scientist who makes himself invisible with a special experiment but cannot reverse it. As he becomes more isolated and angry, he uses his invisibility to steal and threaten people in a small English village, and in the end his violence leads to his capture and death..."));

        for (Book book : library) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("BookCard.fxml"));
                VBox card = loader.load();
                ((Label) card.lookup("#bookName")).setText(book.getTitle());
                ((Label) card.lookup("#authorName")).setText(book.getAuthor());
                ((Label) card.lookup("#yearLabel")).setText(book.getYear() + " year");
                ((Label) card.lookup("#priceLabel")).setText(book.getPrice() + " 〒");

                ImageView imgView = (ImageView) card.lookup("#bookImage");
                imgView.setImage(new Image(getClass().getResourceAsStream(book.getImagePath())));

                Button addBtn = (Button) card.lookup("#addBtn");
                addBtn.setOnAction(e -> saveToCart(book));

                container.getChildren().add(card);
                card.setOnMouseClicked(event -> {
                    if (!(event.getTarget() instanceof Button)) {
                        showDetails(book);
                    }
                });

            } catch (IOException e) {
                e.printStackTrace();
            }
        }


    }
    private void saveToCart(Book book) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("cart.txt", true))) {
            String info = book.getTitle() + "|" + book.getAuthor() + "|" + book.getPrice() + "\n";
            writer.write(info);
            System.out.println("Added to cart: " + book.getTitle());
        } catch (IOException e) {
            System.out.println("Error: file no writed");
        }
    }

    private void showDetails(Book book) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Information of book");
        alert.setHeaderText(book.getTitle());
        String content = "Author: " + book.getAuthor() + "\n" +
                "Year: " + book.getYear() + "\n\n" +
                "Description: \n" + book.description;

        alert.setContentText(content);
        alert.showAndWait();
    }

}
