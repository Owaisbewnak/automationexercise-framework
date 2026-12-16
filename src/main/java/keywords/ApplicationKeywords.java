package keywords;

public class ApplicationKeywords extends ValidationKeywords {

    private static final ThreadLocal<ApplicationKeywords> CURRENT = new ThreadLocal<>();

    public ApplicationKeywords() {
        initProperties();
        CURRENT.set(this);
    }

    public static ApplicationKeywords get() {
        return CURRENT.get();
    }

    public static void clear() {
        CURRENT.remove();
    }
}