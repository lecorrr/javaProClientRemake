package academy.prog;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;

public class GetThread implements Runnable {
    private int n;

    @Override
    public void run() {
        try {
            while (!Thread.interrupted()) {
                InputStream is = Utils.getMessages(n);
                if (is == null) continue;

                List<Message> list = new Gson().fromJson(new InputStreamReader(is),
                        new TypeToken<List<Message>>() {}.getType());
                if (list != null) {
                    for (Message m : list) {
                        System.out.println(m);
                        n++;
                    }
                }
                Thread.sleep(500);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}