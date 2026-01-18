
record Request(String apiKey) {
}

record Response() {
  void write(String msg) {
    System.out.println("Response: " + msg);
  }
}

record FrameworkContext(String user) {
}

record PersistedObject(String data) {
}

class Database {
  PersistedObject readKey(String key, String user) {
    return new PersistedObject("Data for [" + key + "] accessed by user [" + user + "]");
  }
}

class Application {
  static void handle(Request request, Response response) {
    System.out.println("-> Application: Handling request...");
    Framework framework = new Framework();
    PersistedObject result = framework.readKey("secret_dashboard_data");
    response.write(result.data());
  }
}

class Framework {

  private static final ScopedValue<FrameworkContext> CONTEXT = ScopedValue.newInstance(); // (1)

  void serve(Request request, Response response) {
    System.out.println("-> Framework: Preparing context...");
    var context = new FrameworkContext("Alice_Admin");

    ScopedValue.where(CONTEXT, context) // (2)
        .run(() -> Application.handle(request, response));
    CONTEXT.get();
    System.out.println("-> Framework: Request finished.");
  }

  public PersistedObject readKey(String key) {
    FrameworkContext context = CONTEXT.get(); // (3)
    Database db = new Database();
    return db.readKey(key, context.user());
  }
}

public class ScopedValueDemo {
  public static void main(String[] args) {
    Framework myFramework = new Framework();
    Request req = new Request("xyz-123-token");
    Response res = new Response();
    myFramework.serve(req, res);
  }
}
