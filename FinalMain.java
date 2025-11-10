public class FinalMain {
    public static void main(String[] args) {
        FinalIDandPass idandPass = new FinalIDandPass();
        new FinalLoginMain(idandPass.getLoginInfo());
    }
}