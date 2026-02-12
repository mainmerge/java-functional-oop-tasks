package task8;

import java.io.ObjectStreamException;
import java.io.Serializable;

public final class Config implements Serializable {

    private static final long serialVersionUID = 1L;

    private static volatile Config instance;

    private Config() {
        if (instance != null)
            throw new RuntimeException("Use getInstance()");
    }

    public static Config getInstance() {
        if (instance == null) {
            synchronized (Config.class) {
                if (instance == null)
                    instance = new Config();
            }
        }
        return instance;
    }

    protected Object readResolve() throws ObjectStreamException {
        return getInstance();
    }

    private Object writeReplace() throws ObjectStreamException {
        return getInstance();
    }
}
