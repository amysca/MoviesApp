package com.example.livrable2;

import androidx.recyclerview.widget.RecyclerView;
import androidx.test.espresso.Espresso;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import android.widget.TextView;
import java.util.concurrent.atomic.AtomicReference;
import android.content.Context;
import androidx.test.platform.app.InstrumentationRegistry;
import com.example.livrable2.Modele.AccesLocal;
import com.example.livrable2.Modele.User;


import com.example.livrable2.Utils.ValidationUsername;
import com.example.livrable2.Vue.LoginActivity;

import org.junit.Assert;
import org.junit.Rule;
import org.junit.Test;

import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.Matchers.is;

public class Livrable3Test {

    @Rule
    public ActivityScenarioRule<LoginActivity> mActivityTestRule =
            new ActivityScenarioRule<>(LoginActivity.class);

    //preparation du compte
    private void preparerCompteTest() {
    //fait car il me demander a chaque fois de recréer un compte que j'avais deja créer
        Context context = InstrumentationRegistry
                .getInstrumentation().getTargetContext();

        AccesLocal accesLocal = new AccesLocal(context);

        // Verifier si le compte existe
        if (accesLocal.recupUser(usernameTest) == null) {

            // Creer le compte s'il n'existe pas
            User user = new User(
                    usernameTest,
                    passwordTest,
                    "test@gmail.com"
            );

            accesLocal.ajout(user);
        }
    }
    // Informations du compte de test
    private final String usernameTest = "Test123456";
    private final String passwordTest = "Test123456";

    //connexion
    private void connexion(String username, String password)
            throws InterruptedException {

        if (username.equals(usernameTest)) {
            preparerCompteTest();
        }

        Espresso.onView(withId(R.id.edUsernameLogin))
                .perform(replaceText(username));

        Espresso.closeSoftKeyboard();

        Espresso.onView(withId(R.id.edPassword))
                .perform(replaceText(password));

        Espresso.closeSoftKeyboard();

        Espresso.onView(withId(R.id.btnLogin))
                .perform(click());

        Thread.sleep(20000);

        Espresso.onView(withId(R.id.btnFilm))
                .check(matches(isDisplayed()));
    }
    //parti commun des 2 test
    private void ouvrirFilms() throws InterruptedException {

        connexion(usernameTest, passwordTest);

        Espresso.onView(withId(R.id.btnFilm))
                .perform(click());

        Thread.sleep(2000);

        Espresso.onView(withId(R.id.recycleview))
                .check(matches(isDisplayed()));
    }


   //Test 1: creation de compte

    @Test
    public void testCreationCompte() throws InterruptedException {

        String username = "Test" + System.currentTimeMillis();
        String email = "test@gmail.com";
        String password = passwordTest;

        // Cliquer sur le bouton d'enregistrement
        Espresso.onView(withId(R.id.btnRegister))
                .perform(click());

        // Entrer le username
        Espresso.onView(withId(R.id.edUsernameRegister))
                .perform(typeText(username));

        Espresso.closeSoftKeyboard();

        // Entrer le courriel
        Espresso.onView(withId(R.id.edMail))
                .perform(typeText(email));

        Espresso.closeSoftKeyboard();

        // Entrer le mot de passe
        Espresso.onView(withId(R.id.edPasswordRegister))
                .perform(typeText(password));

        Espresso.closeSoftKeyboard();

        // Créer le compte
        Espresso.onView(withId(R.id.btnRegister))
                .perform(click());

        // Cliquer sur Se connecter
        Espresso.onView(withText("Se connecter ?"))
                .perform(click());

        // Appeler la méthode commune de connexion
        connexion(username, password);

        // Vérifier l'affichage du menu
        Espresso.onView(withId(R.id.btnFilm))
                .check(matches(isDisplayed()));

        Espresso.onView(withId(R.id.btnQuiz))
                .check(matches(isDisplayed()));

        Espresso.onView(withId(R.id.btnContact))
                .check(matches(isDisplayed()));
    }

// Test 3: Validation du regex

    @Test
    public void testRegex() {

        // Username avec des majuscules
        Assert.assertThat("Erreur avec les majuscules",
                ValidationUsername.checkUsername("AMYCISSE"),
                is(true));

        // Username avec des minuscules
        Assert.assertThat("Erreur avec les minuscules",
                ValidationUsername.checkUsername("amycisse"),
                is(true));

        // Username avec des chiffres
        Assert.assertThat("Erreur avec les chiffres",
                ValidationUsername.checkUsername("AmyCisse123"),
                is(true));

        // Username avec un tiret
        Assert.assertThat("Erreur avec le tiret",
                ValidationUsername.checkUsername("Amy-Cisse"),
                is(true));

        // Username avec un espace
        Assert.assertThat("Erreur avec les espaces",
                ValidationUsername.checkUsername("Amy Cisse"),
                is(false));

        // Username avec un caractère spécial
        Assert.assertThat("Erreur avec les caracteres speciaux",
                ValidationUsername.checkUsername("Amy@Cisse"),
                is(false));

        // Username avec un underscore
        Assert.assertThat("Erreur avec underscore",
                ValidationUsername.checkUsername("Amy_Cisse"),
                is(false));

        // Username trop court
        Assert.assertThat("Erreur avec la longueur",
                ValidationUsername.checkUsername("Amy"),
                is(false));

        // Username vide
        Assert.assertThat("Erreur avec le username vide",
                ValidationUsername.checkUsername(""),
                is(false));
    }

  //Test 3:Affichage des films

    @Test
    public void testAffichageFilms() throws InterruptedException {

        ouvrirFilms();

        Espresso.onView(withId(R.id.recycleview))
                .check((view, noViewFoundException) -> {

                    if (noViewFoundException != null) {
                        throw noViewFoundException;
                    }

                    RecyclerView recyclerView = (RecyclerView) view;

                    Assert.assertNotNull(recyclerView.getAdapter());

                    Assert.assertTrue("La liste des films est vide",
                            recyclerView.getAdapter().getItemCount() > 0);
                });
    }
    //Test 4: Affichage des details d'un film
    @Test
    public void testDetailFilm() throws InterruptedException {

        // Se connecter et ouvrir la liste des films
        ouvrirFilms();

        AtomicReference<String> titreFilm = new AtomicReference<>();

        // Recuperer le titre du premier film
        Espresso.onView(withId(R.id.recycleview))
                .check((view, noViewFoundException) -> {

                    if (noViewFoundException != null) {
                        throw noViewFoundException;
                    }

                    RecyclerView recyclerView = (RecyclerView) view;

                    RecyclerView.ViewHolder holder = recyclerView.findViewHolderForAdapterPosition(0);

                    Assert.assertNotNull(holder);

                    TextView tvTitre = holder.itemView.findViewById(R.id.tvTitre);

                    titreFilm.set(tvTitre.getText().toString());
                });

        // Cliquer sur le premier film
        Espresso.onView(withText(titreFilm.get()))
                .perform(click());

        // Attendre le chargement des details
        Thread.sleep(2000);

        // Verifier le titre dans la page de details
        Espresso.onView(withId(R.id.tvTitre))
                .check(matches(withText(titreFilm.get())));

        Espresso.onView(withId(R.id.tvTitre))
                .check(matches(isDisplayed()));
    }
   //Test 5: la complétion du quiz

    @Test
    public void testQuiz() throws InterruptedException {

        // Se connecter
        connexion(usernameTest, passwordTest);

        // Ouvrir le quiz
        Espresso.onView(withId(R.id.btnQuiz))
                .perform(click());

        // Repondre aux cinq questions
        for (int i = 0; i < 5; i++) {

            Espresso.onView(withId(R.id.button1))
                    .perform(click());

            Espresso.onView(withId(R.id.btnNextS))
                    .perform(click());
        }

        // Verifier que le quiz est termine
        Espresso.onView(withId(R.id.tvQuestion))
                .check(matches(isDisplayed()));

        Espresso.onView(withId(R.id.tvQuestion))
                .check(matches(withText(
                        "QUIZ TERMINÉ !\nVotre score : 1 / 5")));
    }
   //Test 6 : l’activité de contact
    @Test
    public void testContact() throws InterruptedException {

        // Se connecter
        connexion(usernameTest, passwordTest);

        // Ouvrir la page de contact
        Espresso.onView(withId(R.id.btnContact))
                .perform(click());

        // Verifier les informations de contact
        Espresso.onView(withId(R.id.textView3))
                .check(matches(isDisplayed()));

        Espresso.onView(withId(R.id.textView5))
                .check(matches(isDisplayed()));

        Espresso.onView(withId(R.id.textView6))
                .check(matches(isDisplayed()));

        // Verifier le bouton Telephone
        Espresso.onView(withId(R.id.btnPhone))
                .check(matches(isDisplayed()));

        // Verifier le bouton SMS
        Espresso.onView(withId(R.id.btnSms))
                .check(matches(isDisplayed()));
    }
}