import java.util.List;

public class Intent {
    public String tag;
    public List<String> patterns;
    public String context;
    public List<String> responces;
    public List<String> followUpResponces;
    public String action;

    public Intent() {

    }

    public Intent(String _tag, List<String> _patterns,
        String _context, List<String> _responces,
        List<String> _followUpResponces, String _action) {
        tag = _tag;
        patterns = _patterns;
        context = _context;
        responces = _responces;
        followUpResponces = _followUpResponces;
        action = _action;
    }
}