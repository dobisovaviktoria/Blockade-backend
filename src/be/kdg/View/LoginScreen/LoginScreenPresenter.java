package be.kdg.View.LoginScreen;


public class LoginScreenPresenter {

    LoginScreenView loginScreenView = new LoginScreenView();

    public LoginScreenPresenter( LoginScreenView loginScreenView) {

        this.loginScreenView = loginScreenView;
    }
    public void addEventHandelers(){
        loginScreenView.getGoBackButton().setOnAction(actionEvent -> {});
        loginScreenView.getStartButton().setOnAction(actionEvent -> {});

    }
}
